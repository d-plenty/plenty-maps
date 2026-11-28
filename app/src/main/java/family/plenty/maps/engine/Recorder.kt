package family.plenty.maps.engine

import android.content.Context
import android.util.Log
import app.organicmaps.sdk.location.TrackRecorder
import family.plenty.maps.nav.RecordService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.DateFormat
import java.util.Date

/** Recording where you go as a track. The CoMaps engine does the recording; this keeps it running and saves it. */
object Recorder {
    private const val TAG = "PlentyRecorder"

    /** When the current recording started (ms), or null when not recording. */
    private val _startedAt = MutableStateFlow<Long?>(null)
    val startedAt: StateFlow<Long?> = _startedAt.asStateFlow()

    val isRecording: Boolean get() = try { TrackRecorder.nativeIsTrackRecordingEnabled() } catch (e: Throwable) { false }

    /** After a restart, pick up a recording the engine is still doing. */
    fun refresh() {
        if (Engine.state.value != Engine.State.Ready) return
        if (isRecording && _startedAt.value == null) _startedAt.value = System.currentTimeMillis()
        if (!isRecording) _startedAt.value = null
    }

    /** Returns false if location isn't allowed yet. */
    fun start(context: Context): Boolean {
        if (!LocationControl.hasPermission(context)) return false
        LocationControl.findMe()
        TrackRecorder.nativeStartTrackRecording()
        _startedAt.value = System.currentTimeMillis()
        RecordService.start(context)
        return true
    }

    val hasPoints: Boolean get() = try { !TrackRecorder.nativeIsTrackRecordingEmpty() } catch (e: Throwable) { false }

    fun defaultName(): String = "Track " + DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date())

    /** Stop and save under [name]. Returns false if there was nothing recorded to save. */
    fun stopAndSave(context: Context, name: String): Boolean {
        val had = hasPoints
        try {
            if (had) TrackRecorder.nativeSaveTrackRecordingWithName(name.ifBlank { defaultName() })
            TrackRecorder.nativeStopTrackRecording()
        } catch (e: Throwable) {
            Log.w(TAG, "Couldn't stop recording", e)
        }
        finish(context)
        Saved.bump()
        return had
    }

    fun discard(context: Context) {
        try { TrackRecorder.nativeStopTrackRecording() } catch (e: Throwable) { Log.w(TAG, "Stop", e) }
        finish(context)
    }

    private fun finish(context: Context) {
        _startedAt.value = null
        RecordService.stop(context)
    }
}
