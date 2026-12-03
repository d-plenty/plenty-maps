package org.plentysoftware.maps

import android.content.Context
import android.content.pm.ShortcutManager
import android.util.Log
import java.io.File

/**
 * Plenty Maps 0.1 and 0.2 were their own app on top of the CoMaps engine; since 0.4 it's CoMaps' own app. Your
 * saved places, lists, tracks and downloaded maps were always in the engine's files, so they carry straight over.
 * This takes what only the old app had (Home, Work and where you parked) into the new one, once, and clears away
 * the old app's own leftovers (its settings file and launcher shortcuts to screens that no longer exist).
 */
object PlentyUpgrade {
    private const val TAG = "PlentyUpgrade"

    fun run(context: Context) {
        val old = File(context.filesDir, "datastore/plenty.preferences_pb")
        if (!old.exists()) return
        try {
            val values = readStrings(old.readBytes())
            for ((key, which) in listOf("home_place" to PlentyPlaces.HOME, "work_place" to PlentyPlaces.WORK)) {
                if (PlentyPlaces.get(context, which) != null) continue
                PlentyPlaces.Place.decode(values[key])?.let { PlentyPlaces.set(context, which, it) }
            }
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't read the old settings", e)
        }
        try {
            context.getSystemService(ShortcutManager::class.java)?.removeAllDynamicShortcuts()
        } catch (e: Exception) {
            Log.w(TAG, "Couldn't remove old shortcuts", e)
        }
        File(context.filesDir, "datastore").deleteRecursively()
    }

    /**
     * The string settings in a DataStore Preferences file (protobuf: map<string, Value> on field 1, a Value's
     * string on its field 5). Only what's needed here, so no extra library for a one-off read.
     */
    internal fun readStrings(bytes: ByteArray): Map<String, String> {
        val out = HashMap<String, String>()
        val top = Reader(bytes, 0, bytes.size)
        while (top.more()) {
            val (field, type) = top.tag()
            if (field == 1 && type == 2) {
                val entry = top.sub()
                var key: String? = null
                var value: String? = null
                while (entry.more()) {
                    val (f, t) = entry.tag()
                    when {
                        f == 1 && t == 2 -> key = String(entry.bytes(), Charsets.UTF_8)
                        f == 2 && t == 2 -> {
                            val v = entry.sub()
                            while (v.more()) {
                                val (vf, vt) = v.tag()
                                if (vf == 5 && vt == 2) value = String(v.bytes(), Charsets.UTF_8) else v.skip(vt)
                            }
                        }
                        else -> entry.skip(t)
                    }
                }
                if (key != null && value != null) out[key] = value
            } else {
                top.skip(type)
            }
        }
        return out
    }

    private class Reader(val b: ByteArray, var pos: Int, val end: Int) {
        fun more() = pos < end

        fun varint(): Long {
            var shift = 0
            var result = 0L
            while (true) {
                require(pos < end) { "truncated" }
                val x = b[pos++].toInt() and 0xFF
                result = result or ((x and 0x7F).toLong() shl shift)
                if (x and 0x80 == 0) return result
                shift += 7
                require(shift < 64) { "bad varint" }
            }
        }

        fun tag(): Pair<Int, Int> {
            val t = varint()
            return (t ushr 3).toInt() to (t and 7).toInt()
        }

        fun bytes(): ByteArray {
            val n = varint().toInt()
            require(n in 0..(end - pos)) { "bad length" }
            return b.copyOfRange(pos, pos + n).also { pos += n }
        }

        fun sub(): Reader {
            val n = varint().toInt()
            require(n in 0..(end - pos)) { "bad length" }
            return Reader(b, pos, pos + n).also { pos += n }
        }

        fun skip(type: Int) {
            when (type) {
                0 -> varint()
                1 -> pos += 8
                2 -> sub()
                5 -> pos += 4
                else -> throw IllegalArgumentException("unknown wire type $type")
            }
            require(pos <= end) { "truncated" }
        }
    }
}
