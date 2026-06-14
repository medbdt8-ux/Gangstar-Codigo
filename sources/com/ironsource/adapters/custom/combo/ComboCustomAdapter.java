package com.ironsource.adapters.custom.combo;

import android.content.Context;
import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public class ComboCustomAdapter extends BaseAdapter {
    static Hashtable<String, InterstitialAdListener> interstitialAdListenerMap = new Hashtable<>();
    static Hashtable<String, RewardedVideoAdListener> rewardedVideoAdListenerMap = new Hashtable<>();

    public static void AdClicked(int i10, String str) {
        try {
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdClicked();
            } else if (i10 != 2) {
            } else {
                rewardedVideoAdListenerMap.get(str).onAdClicked();
            }
        } catch (Exception unused) {
        }
    }

    public static void AdLoadFailed(int i10, String str, int i11) {
        AdapterErrorType adapterErrorType;
        int i12;
        try {
            if (i11 != 2) {
                adapterErrorType = AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL;
                i12 = IronSourceError.ERROR_IS_SHOW_EXCEPTION;
            } else {
                adapterErrorType = AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL;
                i12 = 1158;
            }
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdLoadFailed(adapterErrorType, i12, null);
            } else if (i10 == 2) {
                rewardedVideoAdListenerMap.get(str).onAdLoadFailed(adapterErrorType, i12, null);
            }
        } catch (Exception unused) {
        }
    }

    public static void AdRewarded(int i10, String str) {
        if (i10 == 2) {
            try {
                rewardedVideoAdListenerMap.get(str).onAdRewarded();
            } catch (Exception unused) {
            }
        }
    }

    public static void AdShowFailed(int i10, String str, int i11) {
        try {
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdShowFailed(IronSourceError.ERROR_IS_SHOW_EXCEPTION, null);
            } else if (i10 != 2) {
            } else {
                rewardedVideoAdListenerMap.get(str).onAdShowFailed(IronSourceError.ERROR_IS_SHOW_EXCEPTION, null);
            }
        } catch (Exception unused) {
        }
    }

    public static void AdWasClosed(int i10, String str) {
        try {
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdClosed();
            } else if (i10 != 2) {
            } else {
                rewardedVideoAdListenerMap.get(str).onAdClosed();
            }
        } catch (Exception unused) {
        }
    }

    public static void AdWasLoaded(int i10, String str) {
        try {
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdLoadSuccess();
            } else if (i10 != 2) {
            } else {
                rewardedVideoAdListenerMap.get(str).onAdLoadSuccess();
            }
        } catch (Exception unused) {
        }
    }

    public static void AdWillShow(int i10, String str) {
        try {
            if (i10 == 1) {
                interstitialAdListenerMap.get(str).onAdOpened();
            } else if (i10 != 2) {
            } else {
                rewardedVideoAdListenerMap.get(str).onAdOpened();
            }
        } catch (Exception unused) {
        }
    }

    static void HideAd(int i10) {
        try {
            nativeHideAd(i10);
        } catch (Exception unused) {
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
    }

    static boolean IsAdLoaded(int i10, String str) {
        try {
            return nativeIsAdLoaded(i10, str);
        } catch (Exception unused) {
            return false;
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return false;
        }
    }

    static void LoadAd(int i10, String str) {
        try {
            nativeLoadAd(i10, str);
        } catch (Exception unused) {
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
    }

    static void ShowLoadedAd(int i10, String str) {
        try {
            nativeShowLoadedAd(i10, str);
        } catch (Exception unused) {
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
    }

    static native void nativeHideAd(int i10);

    static native boolean nativeIsAdLoaded(int i10, String str);

    static native void nativeLoadAd(int i10, String str);

    static native void nativeShowLoadedAd(int i10, String str);

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public String getAdapterVersion() {
        return "1.0.1";
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public String getNetworkSDKVersion() {
        return "1.0.1";
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
    public void init(AdData adData, Context context, NetworkInitializationListener networkInitializationListener) {
        networkInitializationListener.onInitSuccess();
    }
}
