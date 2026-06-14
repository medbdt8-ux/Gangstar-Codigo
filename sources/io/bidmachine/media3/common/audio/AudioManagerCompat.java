package io.bidmachine.media3.common.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import androidx.annotation.IntRange;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.BackgroundExecutor;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class AudioManagerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AudioManager f57799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f57800b;

    public static int abandonAudioFocusRequest(AudioManager audioManager, a aVar) {
        return Util.f58026a >= 26 ? audioManager.abandonAudioFocusRequest(aVar.a()) : audioManager.abandonAudioFocus(aVar.getOnAudioFocusChangeListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Context context, io.bidmachine.media3.common.util.g gVar) {
        f57799a = (AudioManager) context.getSystemService("audio");
        gVar.open();
    }

    public static synchronized AudioManager getAudioManager(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f57800b != applicationContext) {
                f57799a = null;
            }
            AudioManager audioManager = f57799a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final io.bidmachine.media3.common.util.g gVar = new io.bidmachine.media3.common.util.g();
                BackgroundExecutor.get().execute(new Runnable() { // from class: io.bidmachine.media3.common.audio.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioManagerCompat.b(applicationContext, gVar);
                    }
                });
                gVar.blockUninterruptible();
                return (AudioManager) Assertions.checkNotNull(f57799a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            f57799a = audioManager2;
            return (AudioManager) Assertions.checkNotNull(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    @IntRange(from = 0)
    public static int getStreamMaxVolume(AudioManager audioManager, int i10) {
        return audioManager.getStreamMaxVolume(i10);
    }

    @IntRange(from = 0)
    public static int getStreamMinVolume(AudioManager audioManager, int i10) {
        if (Util.f58026a >= 28) {
            return audioManager.getStreamMinVolume(i10);
        }
        return 0;
    }

    public static int getStreamVolume(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            Log.w("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public static boolean isStreamMute(AudioManager audioManager, int i10) {
        return Util.f58026a >= 23 ? audioManager.isStreamMute(i10) : getStreamVolume(audioManager, i10) == 0;
    }

    public static int requestAudioFocus(AudioManager audioManager, a aVar) {
        return Util.f58026a >= 26 ? audioManager.requestAudioFocus(aVar.a()) : audioManager.requestAudioFocus(aVar.getOnAudioFocusChangeListener(), aVar.getAudioAttributes().getStreamType(), aVar.getFocusGain());
    }
}
