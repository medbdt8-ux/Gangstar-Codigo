package com.kpadplayer.sdk.ads.internal.uniqueplacement;

import android.text.TextUtils;
import com.kpadplayer.general.EventMessage;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import rd.c;

/* JADX INFO: loaded from: classes7.dex */
public class UniquePlacementHelper {
    private UniqueInterstitialListener mUniqueInterstitialListener;
    private final List<FullScreenAdManager.IOnInterstitialEventListener> interstitialListeners = new ArrayList();
    private final List<FullScreenAdManager.IOnInterstitialRewardedEventListener> rewardedListeners = new ArrayList();
    private UniquePlacementId mUniquePlacementId = new UniquePlacementId();

    /* JADX INFO: renamed from: com.kpadplayer.sdk.ads.internal.uniqueplacement.UniquePlacementHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$general$EventMessage$MessageType;

        static {
            int[] iArr = new int[EventMessage.MessageType.values().length];
            $SwitchMap$com$kpadplayer$general$EventMessage$MessageType = iArr;
            try {
                iArr[EventMessage.MessageType.INTERSTITIAL_AD_CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.LOAD_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.NO_OFFERS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.ERROR_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.ON_AD_SHOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.ON_AD_FAILED_TO_SHOW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.ON_AD_IMPRESSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.CLOSED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$EventMessage$MessageType[EventMessage.MessageType.REWARDED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public UniquePlacementHelper() {
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    public void destroy() {
        EventBus.getDefault().unregister(this);
        this.rewardedListeners.clear();
        this.interstitialListeners.clear();
        this.mUniqueInterstitialListener = null;
    }

    public String getUniqueId() {
        return this.mUniquePlacementId.getId();
    }

    @c
    public void onHandleEvent(EventMessage eventMessage) {
        String additionalParam = eventMessage.getAdditionalParam();
        if (TextUtils.isEmpty(additionalParam) || !additionalParam.equals(this.mUniquePlacementId.getId())) {
            return;
        }
        if (this.mUniqueInterstitialListener != null && AnonymousClass1.$SwitchMap$com$kpadplayer$general$EventMessage$MessageType[eventMessage.getMessageType().ordinal()] == 1) {
            this.mUniqueInterstitialListener.onInterstitialClose();
        }
        for (FullScreenAdManager.IOnInterstitialEventListener iOnInterstitialEventListener : this.interstitialListeners) {
            switch (AnonymousClass1.$SwitchMap$com$kpadplayer$general$EventMessage$MessageType[eventMessage.getMessageType().ordinal()]) {
                case 2:
                    iOnInterstitialEventListener.onAdLoaded();
                    break;
                case 3:
                    iOnInterstitialEventListener.onFailedToLoad(eventMessage.getError());
                    break;
                case 4:
                    iOnInterstitialEventListener.onFailedToLoad(new KPError(KPError.Type.noOffer));
                    break;
                case 5:
                    iOnInterstitialEventListener.onErrorReceived(eventMessage.getError());
                    break;
                case 6:
                    iOnInterstitialEventListener.onAdShown();
                    break;
                case 7:
                    iOnInterstitialEventListener.onAdFailedToShow(eventMessage.getError());
                    break;
                case 8:
                    iOnInterstitialEventListener.onAdImpression();
                    break;
                case 9:
                    iOnInterstitialEventListener.onClosed();
                    break;
            }
        }
        for (FullScreenAdManager.IOnInterstitialRewardedEventListener iOnInterstitialRewardedEventListener : this.rewardedListeners) {
            if (AnonymousClass1.$SwitchMap$com$kpadplayer$general$EventMessage$MessageType[eventMessage.getMessageType().ordinal()] == 10) {
                iOnInterstitialRewardedEventListener.onRewardReceived();
            }
        }
    }

    public List<FullScreenAdManager.IOnInterstitialEventListener> setExternalInterstitialListener(FullScreenAdManager.IOnInterstitialEventListener iOnInterstitialEventListener, boolean z10) {
        ArrayList arrayList = new ArrayList(this.interstitialListeners);
        if (iOnInterstitialEventListener != null && !this.interstitialListeners.contains(iOnInterstitialEventListener)) {
            if (z10) {
                this.interstitialListeners.clear();
            }
            this.interstitialListeners.add(iOnInterstitialEventListener);
        }
        return arrayList;
    }

    public void setExternalRewardedListener(FullScreenAdManager.IOnInterstitialRewardedEventListener iOnInterstitialRewardedEventListener) {
        if (iOnInterstitialRewardedEventListener == null || this.rewardedListeners.contains(iOnInterstitialRewardedEventListener)) {
            return;
        }
        this.rewardedListeners.add(iOnInterstitialRewardedEventListener);
    }

    public void setInternalInterstitialListener(UniqueInterstitialListener uniqueInterstitialListener) {
        this.mUniqueInterstitialListener = uniqueInterstitialListener;
    }
}
