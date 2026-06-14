package gadsme.support;

import android.app.Activity;
import android.media.AudioManager;
import gadsme.bind.Support;
import gadsme.support.audio.AudioResource;
import gadsme.support.resource.Resource;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public class Audio {
    private static final ExecutorService sResolveAudioVolumeExecutor = Executors.newSingleThreadExecutor();
    public static double sLastResolvedAudioVolume = 0.0d;

    public static void load(int i10, String str, boolean z10, final Support.Func4<Boolean, Boolean, Double, Double, Void> func4, Support.Func1<String, Void> func1, final Support.Func2<String, Integer, Void> func2) {
        if (((AudioResource) Resource.getInstance(i10)) == null) {
            new AudioResource(i10, (Activity) Support.getContext()).load(str, z10, new AudioResource.Listener() { // from class: gadsme.support.Audio.1
                @Override // gadsme.support.audio.AudioResource.Listener
                public void onError(String str2, int i11) {
                    func2.run(str2, Integer.valueOf(i11));
                }

                @Override // gadsme.support.audio.AudioResource.Listener
                public void onProgress(boolean z11, boolean z12, double d10, double d11) {
                    func4.run(Boolean.valueOf(z11), Boolean.valueOf(z12), Double.valueOf(d10), Double.valueOf(d11));
                }
            });
        } else {
            throw new RuntimeException("Cannot request the same audio resource id: " + i10);
        }
    }

    public static void pause(int i10) {
        AudioResource audioResource = (AudioResource) Resource.getInstance(i10);
        if (audioResource != null) {
            audioResource.pause();
        }
    }

    public static void play(int i10) {
        AudioResource audioResource = (AudioResource) Resource.getInstance(i10);
        if (audioResource != null) {
            audioResource.play();
        }
    }

    public static void release(int i10, Support.Func2<Boolean, String, Void> func2) {
        AudioResource audioResource = (AudioResource) Resource.getInstance(i10);
        if (audioResource == null) {
            func2.run(Boolean.FALSE, "No audio resource to release associated with resource id #" + i10);
            return;
        }
        try {
            audioResource.destroy();
            func2.run(Boolean.TRUE, null);
        } catch (Throwable th) {
            th.printStackTrace();
            func2.run(Boolean.FALSE, "Failed to release audio resource #" + i10 + ": " + th);
        }
    }

    public static void resolveDeviceAudioVolume(final Support.Func1<Double, Void> func1) {
        try {
            final AudioManager audioManager = (AudioManager) ((Activity) Support.getContext()).getSystemService("audio");
            if (audioManager == null) {
                Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.Audio.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Audio.sLastResolvedAudioVolume = 0.0d;
                        func1.run(Double.valueOf(0.0d));
                    }
                });
            } else {
                sResolveAudioVolumeExecutor.execute(new Runnable() { // from class: gadsme.support.Audio.3
                    @Override // java.lang.Runnable
                    public void run() {
                        final double d10 = 0.0d;
                        try {
                            int streamVolume = audioManager.getStreamVolume(3);
                            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                            if (streamMaxVolume > 0) {
                                d10 = (streamVolume * 1.0f) / streamMaxVolume;
                            }
                        } catch (Throwable unused) {
                        }
                        Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.Audio.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                double d11 = d10;
                                Audio.sLastResolvedAudioVolume = d11;
                                func1.run(Double.valueOf(d11));
                            }
                        });
                    }
                });
            }
        } catch (Throwable unused) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.Audio.4
                @Override // java.lang.Runnable
                public void run() {
                    Audio.sLastResolvedAudioVolume = 0.0d;
                    func1.run(Double.valueOf(0.0d));
                }
            });
        }
    }

    public static void setAudioVolumeAndPan(int i10, double d10, double d11) {
        AudioResource audioResource = (AudioResource) Resource.getInstance(i10);
        if (audioResource != null) {
            audioResource.setAudioVolumeAndPan((float) d10, (float) d11);
        }
    }
}
