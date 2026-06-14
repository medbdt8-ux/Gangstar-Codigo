package gadsme.support;

import android.app.Activity;
import android.graphics.Bitmap;
import gadsme.bind.Support;
import gadsme.support.resource.Resource;
import gadsme.support.video.VideoResource;

/* JADX INFO: loaded from: classes8.dex */
public class Video {
    public static void load(int i10, int i11, int i12, int i13, String str, boolean z10, final Support.Func4<Boolean, Boolean, Double, Double, Void> func4, final Support.Func3<Integer, Integer, Integer, Void> func3, Support.Func1<String, Void> func1, final Support.Func2<String, Integer, Void> func2) {
        VideoResource videoResource;
        final VideoResource videoResource2 = (VideoResource) Resource.getInstance(i10);
        if (videoResource2 == null) {
            videoResource = new VideoResource(i10, (Activity) Support.getContext(), i11, i12);
        } else {
            if (videoResource2.getWidth() != i11 || videoResource2.getHeight() != i12) {
                throw new RuntimeException("Requesting a texture size different from the initial call for the same resource id: " + i10);
            }
            videoResource = null;
        }
        if (videoResource2 == null) {
            videoResource2 = videoResource;
        }
        if (videoResource != null) {
            Bitmap.Config config = Bitmap.Config.RGB_565;
            if (i13 != 1) {
                config = Bitmap.Config.ARGB_8888;
            }
            videoResource.initBitmap(config, i13);
            videoResource.requestBitmapRender();
        }
        videoResource2.loadVideo(str, true, z10, new VideoResource.Listener() { // from class: gadsme.support.Video.1
            @Override // gadsme.support.video.VideoResource.Listener
            public void onBitmapReady(Bitmap.Config config2, int i14, int i15) {
                func3.run(Integer.valueOf(videoResource2.getTargetBitmapFormat()), Integer.valueOf(i14), Integer.valueOf(i15));
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onError(String str2, int i14) {
                func2.run(str2, Integer.valueOf(i14));
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onProgress(boolean z11, boolean z12, double d10, double d11) {
                func4.run(Boolean.valueOf(z11), Boolean.valueOf(z12), Double.valueOf(d10), Double.valueOf(d11));
            }

            @Override // gadsme.support.video.VideoResource.Listener
            public void onReset() {
            }
        });
    }

    public static void pause(int i10) {
        VideoResource videoResource = (VideoResource) Resource.getInstance(i10);
        if (videoResource != null) {
            videoResource.pause();
        }
    }

    public static void play(int i10) {
        VideoResource videoResource = (VideoResource) Resource.getInstance(i10);
        if (videoResource != null) {
            videoResource.play();
        }
    }

    public static void release(int i10, Support.Func2<Boolean, String, Void> func2) {
        VideoResource videoResource = (VideoResource) Resource.getInstance(i10);
        if (videoResource == null) {
            func2.run(Boolean.FALSE, "No video resource to release associated with resource id #" + i10);
            return;
        }
        try {
            videoResource.destroy();
            func2.run(Boolean.TRUE, null);
        } catch (Throwable th) {
            th.printStackTrace();
            func2.run(Boolean.FALSE, "Failed to release video resource #" + i10 + ": " + th);
        }
    }

    public static void requestBitmapRender(int i10) {
        VideoResource videoResource = (VideoResource) Resource.getInstance(i10);
        if (videoResource != null) {
            videoResource.requestBitmapRender();
        }
    }

    public static void setAudioVolumeAndPan(int i10, double d10, double d11) {
        VideoResource videoResource = (VideoResource) Resource.getInstance(i10);
        if (videoResource != null) {
            videoResource.setAudioVolumeAndPan((float) d10, (float) d11);
        } else {
            VideoResource.setPendingAudioVolumeAndPan(i10, (float) d10, (float) d11);
        }
    }
}
