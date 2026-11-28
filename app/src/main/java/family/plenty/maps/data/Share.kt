package family.plenty.maps.data

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.content.FileProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import family.plenty.maps.BuildConfig
import java.io.File
import java.net.URLDecoder
import java.net.URLEncoder
import java.util.Locale

/** Sending places, files and codes to other apps and phones. */
object Share {
    /** A link anyone can open: in a maps app if they have one, otherwise on OpenStreetMap's website. */
    fun osmLink(lat: Double, lon: Double, zoom: Int = 17) =
        String.format(Locale.ROOT, "https://www.openstreetmap.org/?mlat=%.6f&mlon=%.6f#map=%d/%.6f/%.6f", lat, lon, zoom, lat, lon)

    /** A geo: link, which every Android maps app (and most phone cameras) understand. */
    fun geoUri(lat: Double, lon: Double, name: String?): String {
        val ll = String.format(Locale.ROOT, "%.6f,%.6f", lat, lon)
        val label = name?.takeIf { it.isNotBlank() }?.let { "(" + URLEncoder.encode(it, "UTF-8").replace("+", "%20") + ")" } ?: ""
        return "geo:$ll?q=$ll$label"
    }

    fun coordinates(lat: Double, lon: Double) = String.format(Locale.ROOT, "%.6f, %.6f", lat, lon)

    fun placeText(lat: Double, lon: Double, name: String?): String = buildString {
        if (!name.isNullOrBlank()) append(name).append('\n')
        append(osmLink(lat, lon))
    }

    fun text(context: Context, text: String, subject: String? = null) {
        val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
        if (subject != null) send.putExtra(Intent.EXTRA_SUBJECT, subject)
        context.startActivity(Intent.createChooser(send, null).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    fun uriFor(context: Context, file: File): Uri =
        FileProvider.getUriForFile(context, BuildConfig.FILE_PROVIDER_AUTHORITY, file)

    fun file(context: Context, file: File, mime: String) {
        val send = Intent(Intent.ACTION_SEND).setType(mime).putExtra(Intent.EXTRA_STREAM, uriFor(context, file))
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(Intent.createChooser(send, null).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    fun copy(context: Context, label: String, text: String) {
        val cm = context.getSystemService(ClipboardManager::class.java) ?: return
        cm.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    /** A black-on-white QR code for [text]. */
    fun qr(text: String, size: Int = 720): ImageBitmap {
        val hints = mapOf(EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M, EncodeHintType.MARGIN to 1,
            EncodeHintType.CHARACTER_SET to "UTF-8")
        val m = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints)
        val px = IntArray(m.width * m.height)
        for (y in 0 until m.height) for (x in 0 until m.width) px[y * m.width + x] = if (m.get(x, y)) 0xFF000000.toInt() else -1
        return Bitmap.createBitmap(px, m.width, m.height, Bitmap.Config.ARGB_8888).asImageBitmap()
    }

    /** A place someone sent: from a geo: link, an OpenStreetMap link, or plain "lat, lon". */
    data class SharedPlace(val lat: Double, val lon: Double, val name: String?)

    fun parsePlace(raw: String): SharedPlace? {
        val s = raw.trim()
        try {
            if (s.startsWith("geo:", ignoreCase = true)) {
                val body = s.substring(4)
                val q = Uri.parse(s).let { runCatching { it.getQueryParameter("q") }.getOrNull() }
                // geo:0,0?q=lat,lon(name) is common; otherwise the coordinates come first.
                val fromQ = q?.let { Regex("""^\s*(-?\d+(?:\.\d+)?)\s*,\s*(-?\d+(?:\.\d+)?)\s*(?:\((.*)\))?""").find(it) }
                if (fromQ != null) {
                    val (la, lo, nm) = fromQ.destructured
                    return valid(la.toDouble(), lo.toDouble(), nm.ifBlank { null })
                }
                val m = Regex("""^(-?\d+(?:\.\d+)?),(-?\d+(?:\.\d+)?)""").find(body) ?: return null
                return valid(m.groupValues[1].toDouble(), m.groupValues[2].toDouble(), null)
            }
            if (s.startsWith("http", ignoreCase = true)) {
                val u = Uri.parse(s)
                val mlat = u.getQueryParameter("mlat")?.toDoubleOrNull()
                val mlon = u.getQueryParameter("mlon")?.toDoubleOrNull()
                if (mlat != null && mlon != null) return valid(mlat, mlon, null)
                val frag = u.fragment ?: ""
                Regex("""map=\d+/(-?\d+(?:\.\d+)?)/(-?\d+(?:\.\d+)?)""").find(frag)?.let {
                    return valid(it.groupValues[1].toDouble(), it.groupValues[2].toDouble(), null)
                }
                return null
            }
            Regex("""^(-?\d+(?:\.\d+)?)\s*,\s*(-?\d+(?:\.\d+)?)$""").find(s)?.let {
                return valid(it.groupValues[1].toDouble(), it.groupValues[2].toDouble(), null)
            }
        } catch (e: Exception) {
            return null
        }
        return null
    }

    private fun valid(lat: Double, lon: Double, name: String?): SharedPlace? =
        if (lat in -90.0..90.0 && lon in -180.0..180.0) SharedPlace(lat, lon, name?.let { URLDecoder.decode(it, "UTF-8") }) else null
}
