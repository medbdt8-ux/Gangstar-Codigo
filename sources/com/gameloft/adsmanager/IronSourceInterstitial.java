package com.gameloft.adsmanager;

import androidx.annotation.NonNull;
import com.gameloft.adsmanager.Interstitial.BaseInterstitialObject;
import com.gameloft.adsmanager.JavaUtils;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;

/* JADX INFO: loaded from: classes5.dex */
public class IronSourceInterstitial extends BaseInterstitialObject {
    private LevelPlayInterstitialAd interstitialAd;
    private IronSource parent;
    public String sdkLocation;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19117a;

        /* JADX INFO: renamed from: com.gameloft.adsmanager.IronSourceInterstitial$a$a, reason: collision with other inner class name */
        class C0278a implements LevelPlayInterstitialAdListener {
            C0278a() {
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdClicked(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceInterstitial.java", "Interstitial onClick", "");
                a aVar = a.this;
                IronSourceInterstitial.this.OnClick(aVar.f19117a);
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdClosed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceInterstitial.java", "Interstitial ad closed", "");
                a aVar = a.this;
                IronSourceInterstitial.this.OnClose(aVar.f19117a);
                synchronized (IronSourceInterstitial.this.parent) {
                    IronSourceInterstitial.this.parent.OnResumeGameAudio();
                    IronSourceInterstitial.this.parent.interstitialObjectCreated = false;
                }
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdDisplayFailed(@NonNull LevelPlayAdError levelPlayAdError, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
                int errorCode;
                JavaUtils.AdsManagerLogError("IronSourceInterstitial.java", "Interstitial ad display failed", "");
                if (levelPlayAdError != null) {
                    String errorMessage = levelPlayAdError.getErrorMessage();
                    errorCode = levelPlayAdError.getErrorCode();
                    JavaUtils.AdsManagerLogError("IronSourceInterstitial.java", "Interstitial failed to show with ", "errorCode = (" + errorCode + ") and errorMessage = (" + errorMessage + ")");
                } else {
                    errorCode = 0;
                }
                a aVar = a.this;
                IronSourceInterstitial.this.OnShowError(errorCode, aVar.f19117a);
                synchronized (IronSourceInterstitial.this.parent) {
                    IronSourceInterstitial.this.parent.OnResumeGameAudio();
                    IronSourceInterstitial.this.parent.interstitialObjectCreated = false;
                    IronSourceInterstitial.this.parent.onScreenInterstitial = null;
                }
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceInterstitial.java", "Interstitial ad displayed", "");
                a aVar = a.this;
                IronSourceInterstitial.this.OnDisplay(aVar.f19117a);
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdInfoChanged(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceInterstitial.java", "Interstitial info changed ", "");
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
                int errorCode;
                JavaUtils.AdsManagerLogError("IronSourceInterstitial.java", "Interstitial load error", "");
                if (levelPlayAdError != null) {
                    String errorMessage = levelPlayAdError.getErrorMessage();
                    errorCode = levelPlayAdError.getErrorCode();
                    JavaUtils.AdsManagerLogError("IronSourceInterstitial.java", "Interstitial failed to load with errorCode = (" + errorCode + ") and errorMessage = (" + errorMessage + ")", "");
                } else {
                    errorCode = 0;
                }
                synchronized (IronSourceInterstitial.this.parent) {
                    IronSourceInterstitial.this.parent.interstitialLoading = false;
                    IronSourceInterstitial.this.parent.OnInterstitialLoadError(errorCode, a.this.f19117a);
                }
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                synchronized (IronSourceInterstitial.this.parent) {
                    try {
                        JavaUtils.AdsManagerLogInfo("IronSourceInterstitial.java", "Interstitial loaded", "");
                        IronSourceInterstitial.this.parent.interstitialLoading = false;
                        if (!IronSourceInterstitial.this.parent.interstitialObjectCreated) {
                            IronSourceInterstitial.this.parent.interstitialObjectCreated = true;
                            IronSourceInterstitial.this.parent.OnInterstitialAvailable(IronSourceInterstitial.this);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        a(String str) {
            this.f19117a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceInterstitial.this.interstitialAd = new LevelPlayInterstitialAd(this.f19117a);
            IronSourceInterstitial.this.interstitialAd.setListener(new C0278a());
            IronSourceInterstitial.this.interstitialAd.loadAd();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19120a;

        b(String str) {
            this.f19120a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceInterstitial.this.parent.OnInterstitialLoadError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, this.f19120a);
            IronSourceInterstitial.this.parent.onScreenInterstitial = null;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceInterstitial.this.parent.OnPauseGameAudio();
            IronSourceInterstitial.this.interstitialAd.showAd(AdsManager.mainActivity);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceInterstitial ironSourceInterstitial = IronSourceInterstitial.this;
            ironSourceInterstitial.OnShowError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, ironSourceInterstitial.sdkLocation);
            IronSourceInterstitial.this.parent.ResetInterstitial();
        }
    }

    public IronSourceInterstitial(IronSource ironSource, String str) {
        super(ironSource);
        this.sdkLocation = str;
        this.parent = ironSource;
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new a(str), new b(str));
    }

    @Override // com.gameloft.adsmanager.Interstitial.BaseInterstitialObject, com.gameloft.adsmanager.Interstitial.InterstitialObjectInterface
    public void Close() {
    }

    @Override // com.gameloft.adsmanager.Interstitial.BaseInterstitialObject, com.gameloft.adsmanager.Interstitial.InterstitialObjectInterface
    public void Destroy() {
    }

    @Override // com.gameloft.adsmanager.Interstitial.BaseInterstitialObject, com.gameloft.adsmanager.Interstitial.InterstitialObjectInterface
    public boolean IsValid() {
        return true;
    }

    @Override // com.gameloft.adsmanager.Interstitial.BaseInterstitialObject, com.gameloft.adsmanager.Interstitial.InterstitialObjectInterface
    public void Show(String str, String str2) {
        this.parent.onScreenInterstitial = this;
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new c(), new d());
    }
}
