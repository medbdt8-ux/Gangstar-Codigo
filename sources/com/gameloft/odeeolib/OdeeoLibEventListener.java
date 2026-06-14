package com.gameloft.odeeolib;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.odeeo.sdk.AdListener;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.callbackData.AdData;
import io.odeeo.sdk.callbackData.ImpressionData;

/* JADX INFO: loaded from: classes5.dex */
public class OdeeoLibEventListener {

    class a implements AdListener {
        a() {
        }

        @Override // io.odeeo.sdk.AdListener
        public void onAvailabilityChanged(boolean z10, @NonNull AdData adData) {
            Log.i("OdeeoLibEventListener", String.format("ON AVAILABILITY CHANGED IS AVAILABLE: %s", Boolean.valueOf(z10)));
            if (z10) {
                return;
            }
            try {
                OdeeoSDK.onResume();
            } catch (Exception unused) {
            }
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onClick() {
            Log.i("OdeeoLibEventListener", "ON Click");
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onClose(@NonNull AdUnit.CloseReason closeReason) {
            Log.i("OdeeoLibEventListener", String.format("ON CLOSE REASON: %s", closeReason));
            try {
                OdeeoLibEventListener.NativeOnCloseAd();
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onImpression(@NonNull ImpressionData impressionData) {
            Log.i("OdeeoLibEventListener", String.format("onImpression %s", impressionData));
            if (impressionData != null) {
                try {
                    AdUnit.PlacementType placementType = impressionData.getPlacementType();
                    int i10 = 0;
                    if (placementType != AdUnit.PlacementType.AudioIconAd && placementType != AdUnit.PlacementType.RewardedAudioIconAd && (placementType == AdUnit.PlacementType.AudioBannerAd || placementType == AdUnit.PlacementType.RewardedAudioBannerAd)) {
                        i10 = 1;
                    }
                    OdeeoLibEventListener.NativeOnAdImpression(i10, impressionData.getPlacementID(), impressionData.getPayableAmount());
                } catch (Exception | UnsatisfiedLinkError unused) {
                }
            }
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onMute(boolean z10) {
            Log.i("OdeeoLibEventListener", "onMute");
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onPause(@NonNull AdUnit.StateChangeReason stateChangeReason) {
            Log.i("OdeeoLibEventListener", String.format("onPause %s", stateChangeReason));
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onResume(@NonNull AdUnit.StateChangeReason stateChangeReason) {
            Log.i("OdeeoLibEventListener", String.format("onResume %s", stateChangeReason));
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onReward(float f10) {
            Log.i("OdeeoLibEventListener", String.format("onReward %s", Float.valueOf(f10)));
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onRewardedPopupAppear() {
            Log.i("OdeeoLibEventListener", "onRewardedPopupAppear");
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onRewardedPopupClosed(@NonNull AdUnit.CloseReason closeReason) {
            Log.i("OdeeoLibEventListener", String.format("onRewardedPopupClosed %s", closeReason));
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onShow() {
            Log.i("OdeeoLibEventListener", "ON SHOW");
            try {
                OdeeoLibEventListener.NativeOnShowAd();
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }

        @Override // io.odeeo.sdk.AdListener, io.odeeo.sdk.n
        public void onShowFailed(@NonNull String str, @NonNull AdUnit.ErrorShowReason errorShowReason, @Nullable String str2) {
            Log.i("OdeeoLibEventListener", String.format("ON SHOW FAILED REASON: %s - %s", errorShowReason, str2));
        }
    }

    public static native void NativeOnAdImpression(int i10, String str, double d10);

    public static native void NativeOnCloseAd();

    public static native void NativeOnInitializationFailed();

    public static native void NativeOnInitializationSuccess();

    public static native void NativeOnShowAd();

    public static AdListener createAdListener() {
        return new a();
    }
}
