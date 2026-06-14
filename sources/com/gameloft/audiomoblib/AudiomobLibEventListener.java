package com.gameloft.audiomoblib;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.audiomob.sdk.data.callbacks.AdPlaybackStatus;
import com.audiomob.sdk.data.callbacks.AudiomobAdData;
import com.audiomob.sdk.data.callbacks.AudiomobAdEcpm;
import com.audiomob.sdk.data.callbacks.AudiomobAdSequence;
import com.audiomob.sdk.data.enums.AdStatus;
import com.audiomob.sdk.data.enums.FailureReason;
import com.audiomob.sdk.data.enums.InitializationStatus;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.interfaces.managers.IAudiomobCallback;

/* JADX INFO: loaded from: classes5.dex */
public class AudiomobLibEventListener implements IAudiomobCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20307a = "AudiomobLibEventListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AudiomobLibEventListener f20308b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20309a;

        static {
            int[] iArr = new int[AdPlaybackStatus.values().length];
            f20309a = iArr;
            try {
                iArr[AdPlaybackStatus.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20309a[AdPlaybackStatus.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20309a[AdPlaybackStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20309a[AdPlaybackStatus.SKIPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20309a[AdPlaybackStatus.FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20309a[AdPlaybackStatus.STOPPED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20309a[AdPlaybackStatus.CANCELED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20309a[AdPlaybackStatus.RESUMED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private AudiomobLibEventListener() {
        f20308b = this;
    }

    public static native void NativeOnShowAd();

    public static native void NativeOnTheAdCompleted(boolean z10);

    public static IAudiomobCallback getInstance() {
        if (f20308b == null) {
            new AudiomobLibEventListener();
        }
        return f20308b;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdClicked(@NonNull String str) {
        Log.d(f20307a, String.format("onAdClicked: %s", str));
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdDataAvailable(@NonNull AudiomobAdData audiomobAdData) {
        Log.i(f20307a, String.format("onAdDataAvailable %s", audiomobAdData.getId()));
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdFailed(@NonNull String str, @NonNull FailureReason failureReason) {
        Log.d(f20307a, String.format("onAdFailed: %s", failureReason));
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdPaid(@NonNull AudiomobAdEcpm audiomobAdEcpm) {
        Log.i(f20307a, String.format("onAdPaid %f", Float.valueOf(audiomobAdEcpm.getEcpm())));
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdPlaybackPaused(@NonNull PauseAdEnum pauseAdEnum) {
        Log.i(f20307a, String.format("onAdPlaybackPaused %s", pauseAdEnum));
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onAdPlaybackStatusChanged(@Nullable AudiomobAdSequence audiomobAdSequence, @NonNull AdPlaybackStatus adPlaybackStatus) {
        switch (a.f20309a[adPlaybackStatus.ordinal()]) {
            case 1:
                Log.d(f20307a, "onAdPlaybackStatusChanged: STARTED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.PLAYING);
                NativeOnShowAd();
                break;
            case 2:
                Log.d(f20307a, "onAdPlaybackStatusChanged: PAUSED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.PAUSED);
                break;
            case 3:
                Log.d(f20307a, "onAdPlaybackStatusChanged: FAILED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.IDLE);
                break;
            case 4:
                Log.d(f20307a, "onAdPlaybackStatusChanged: SKIPPED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.IDLE);
                NativeOnTheAdCompleted(false);
                break;
            case 5:
                Log.d(f20307a, "onAdPlaybackStatusChanged: FINISHED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.IDLE);
                NativeOnTheAdCompleted(true);
                break;
            case 6:
                Log.d(f20307a, "onAdPlaybackStatusChanged: STOPPED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.IDLE);
                NativeOnTheAdCompleted(false);
                break;
            case 7:
                Log.d(f20307a, "onAdPlaybackStatusChanged: CANCELED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.IDLE);
                NativeOnTheAdCompleted(false);
                break;
            case 8:
                Log.d(f20307a, "onAdPlaybackStatusChanged: RESUMED");
                AudiomobLib.GetInstance();
                AudiomobLib.setAdStatus(AdStatus.PLAYING);
                break;
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAudiomobCallback
    public void onSDKInitialized(@NonNull InitializationStatus initializationStatus) {
        Log.d(f20307a, String.format("onSDKInitialized: %s", initializationStatus));
    }
}
