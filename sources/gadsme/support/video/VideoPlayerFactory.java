package gadsme.support.video;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPlayerFactory {
    private static final String TAG = "GadsmeVideoPlayer";
    private static Boolean sExoPlayerAvailable;

    public static VideoPlayer create(Context context) {
        if (isExoPlayerAvailable()) {
            Log.d(TAG, "Creating ExoPlayer instance");
            return createExoPlayer(context);
        }
        Log.d(TAG, "Creating MediaPlayer instance");
        return new MediaPlayerAdapter();
    }

    private static VideoPlayer createExoPlayer(Context context) {
        try {
            return (VideoPlayer) ExoPlayerAdapter.class.getConstructor(Context.class).newInstance(context);
        } catch (Exception unused) {
            return new MediaPlayerAdapter();
        }
    }

    public static boolean isExoPlayerAvailable() {
        if (sExoPlayerAvailable == null) {
            try {
                sExoPlayerAvailable = Boolean.TRUE;
                Log.i(TAG, "ExoPlayer detected - will use ExoPlayer for video playback");
            } catch (ClassNotFoundException unused) {
                sExoPlayerAvailable = Boolean.FALSE;
                Log.i(TAG, "ExoPlayer not available - will use MediaPlayer for video playback");
            }
        }
        return sExoPlayerAvailable.booleanValue();
    }
}
