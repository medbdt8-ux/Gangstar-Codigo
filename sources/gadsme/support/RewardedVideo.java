package gadsme.support;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import gadsme.bind.Support;
import gadsme.support.resource.Resource;
import gadsme.support.rewardedvideo.RewardedVideoResource;

/* JADX INFO: loaded from: classes8.dex */
public class RewardedVideo {
    private static Bitmap sCloseIconBitmap;

    public static void close(int i10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.close();
        }
    }

    public static void destroy(int i10, Support.Func2<Boolean, String, Void> func2) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource == null) {
            func2.run(Boolean.FALSE, "No rewarded video resource to release associated with resource id #" + i10);
            return;
        }
        try {
            rewardedVideoResource.destroy();
            func2.run(Boolean.TRUE, null);
        } catch (Throwable th) {
            th.printStackTrace();
            func2.run(Boolean.FALSE, "Failed to release rewarded video resource #" + i10 + ": " + th);
        }
    }

    public static void load(int i10, String str, boolean z10, int i11, double d10, String str2, String str3, int i12, int i13, boolean z11, final Support.Func4<Boolean, Boolean, Double, Double, Void> func4, final Support.Func0<Void> func0, final Support.Func1<Boolean, Void> func1, final Support.Func1<String, Void> func12, final Support.Func2<String, Integer, Void> func2, final Support.Func1<String, Void> func13) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        (rewardedVideoResource != null ? rewardedVideoResource : rewardedVideoResource == null ? new RewardedVideoResource(i10, (Activity) Support.getContext()) : null).loadVideo(str, z10, sCloseIconBitmap, i11, d10, str2, str3, i12, i13, z11, new RewardedVideoResource.Listener() { // from class: gadsme.support.RewardedVideo.1
            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onClose(boolean z12) {
                func1.run(Boolean.valueOf(z12));
            }

            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onCompanionClick(String str4) {
                func13.run(str4);
            }

            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onError(String str4, int i14) {
                func2.run(str4, Integer.valueOf(i14));
            }

            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onProgress(boolean z12, boolean z13, double d11, double d12) {
                func4.run(Boolean.valueOf(z12), Boolean.valueOf(z13), Double.valueOf(d11), Double.valueOf(d12));
            }

            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onReady() {
                func0.run();
            }

            @Override // gadsme.support.rewardedvideo.RewardedVideoResource.Listener
            public void onWarning(String str4) {
                func12.run(str4);
            }
        });
    }

    public static void pause(int i10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.pause();
        }
    }

    public static void play(int i10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.play();
        }
    }

    public static void setAudioVolume(int i10, double d10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.setAudioVolume(d10);
        } else {
            RewardedVideoResource.setPendingAudioVolume(i10, d10);
        }
    }

    public static void setupCloseIcon(String str, Support.Func1<Boolean, Void> func1) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            sCloseIconBitmap = bitmapDecodeByteArray;
            func1.run(Boolean.valueOf(bitmapDecodeByteArray != null));
        } catch (Exception e10) {
            e10.printStackTrace();
            func1.run(Boolean.FALSE);
        }
    }

    public static void show(int i10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.show();
        }
    }

    public static void showCloseButton(int i10) {
        RewardedVideoResource rewardedVideoResource = (RewardedVideoResource) Resource.getInstance(i10);
        if (rewardedVideoResource != null) {
            rewardedVideoResource.showCloseButton();
        }
    }
}
