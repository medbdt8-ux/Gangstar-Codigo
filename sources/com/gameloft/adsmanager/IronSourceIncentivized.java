package com.gameloft.adsmanager;

import androidx.annotation.NonNull;
import com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject;
import com.gameloft.adsmanager.JavaUtils;
import com.ironsource.C3411b4;
import com.ironsource.Df;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;

/* JADX INFO: loaded from: classes5.dex */
public class IronSourceIncentivized extends BaseIncentivizedObject {
    private static final int MAXIMUM_IRONSOURCE_SID_LENGTH = 128;
    public String UUID;
    private IronSource parent;
    LevelPlayRewardedAd rewardAd;
    public String sdkLocation;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19110a;

        /* JADX INFO: renamed from: com.gameloft.adsmanager.IronSourceIncentivized$a$a, reason: collision with other inner class name */
        class C0277a implements LevelPlayRewardedAdListener {
            C0277a() {
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", Df.f34659f, "");
                a aVar = a.this;
                IronSourceIncentivized.this.OnClick(aVar.f19110a);
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdClosed(LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", Df.f34660g, "Incentivized ad closed");
                a aVar = a.this;
                IronSourceIncentivized.this.OnClose(aVar.f19110a);
                synchronized (IronSourceIncentivized.this.parent) {
                    IronSourceIncentivized.this.parent.OnResumeGameAudio();
                    IronSourceIncentivized.this.parent.incentivizedObjectCreated = false;
                }
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdDisplayFailed(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
                int errorCode;
                JavaUtils.AdsManagerLogError("IronSourceIncentivized.java", "onAdDisplayFailed", "Incentivized show error");
                if (levelPlayAdError != null) {
                    errorCode = levelPlayAdError.getErrorCode();
                    JavaUtils.AdsManagerLogError("IronSourceIncentivized.java", "onAdDisplayFailed", "Incentivized failed to show with errorCode = (" + errorCode + ") and errorMessage = (" + levelPlayAdError.getErrorMessage() + ")");
                } else {
                    errorCode = 0;
                }
                a aVar = a.this;
                IronSourceIncentivized.this.OnShowError(errorCode, aVar.f19110a);
                synchronized (IronSourceIncentivized.this.parent) {
                    IronSourceIncentivized.this.parent.OnResumeGameAudio();
                    IronSourceIncentivized.this.parent.incentivizedObjectCreated = false;
                    IronSourceIncentivized.this.parent.onScreenIncentivized = null;
                }
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdDisplayed(LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "onAdDisplayed", "Incentivized ad opened");
                a aVar = a.this;
                IronSourceIncentivized.this.OnDisplay(aVar.f19110a);
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "onAdInfoChanged", "");
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdLoadFailed(LevelPlayAdError levelPlayAdError) {
                int errorCode;
                JavaUtils.AdsManagerLogError("IronSourceIncentivized.java", Df.f34655b, "Incentivized availabillity changed to false");
                if (levelPlayAdError != null) {
                    String errorMessage = levelPlayAdError.getErrorMessage();
                    errorCode = levelPlayAdError.getErrorCode();
                    JavaUtils.AdsManagerLogError("IronSourceIncentivized.java", "Incentivized failed to load with errorCode = (" + errorCode + ") and errorMessage = (" + errorMessage + ")", "");
                } else {
                    errorCode = 0;
                }
                synchronized (IronSourceIncentivized.this.parent) {
                    IronSourceIncentivized.this.parent.incentivizedLoading = false;
                    IronSourceIncentivized.this.parent.OnIncentivizedLoadError(errorCode, a.this.f19110a);
                }
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdLoaded(LevelPlayAdInfo levelPlayAdInfo) {
                synchronized (IronSourceIncentivized.this.parent) {
                    try {
                        JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "Incentivized loaded", "");
                        IronSourceIncentivized.this.parent.incentivizedLoading = false;
                        if (!IronSourceIncentivized.this.parent.incentivizedObjectCreated) {
                            IronSourceIncentivized.this.parent.incentivizedObjectCreated = true;
                            IronSourceIncentivized.this.parent.OnIncentivizedAvailable(IronSourceIncentivized.this);
                            JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", Df.f34663j, "Incentivized availabillity changed to true");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
            public void onAdRewarded(@NonNull LevelPlayReward levelPlayReward, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", Df.f34662i, "Incentivized ad rewarded");
                a aVar = a.this;
                IronSourceIncentivized ironSourceIncentivized = IronSourceIncentivized.this;
                ironSourceIncentivized.OnReward(ironSourceIncentivized.UUID, true, aVar.f19110a);
            }
        }

        a(String str) {
            this.f19110a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "IronSourceIncentivized", C3411b4.a.f36529f);
            IronSourceIncentivized.this.rewardAd = new LevelPlayRewardedAd(this.f19110a);
            IronSourceIncentivized.this.rewardAd.setListener(new C0277a());
            IronSourceIncentivized.this.rewardAd.loadAd();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19113a;

        b(String str) {
            this.f19113a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "ERROR_EXCEPTION_RAISED", "");
            IronSourceIncentivized.this.parent.OnIncentivizedLoadError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, this.f19113a);
            IronSourceIncentivized.this.parent.onScreenIncentivized = null;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceIncentivized.this.parent.OnPauseGameAudio();
            IronSourceIncentivized.this.rewardAd.showAd(AdsManager.mainActivity);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceIncentivized ironSourceIncentivized = IronSourceIncentivized.this;
            ironSourceIncentivized.OnShowError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, ironSourceIncentivized.sdkLocation);
            IronSourceIncentivized.this.parent.ResetIncentivized();
        }
    }

    public IronSourceIncentivized(IronSource ironSource, String str) {
        super(ironSource);
        this.parent = ironSource;
        this.sdkLocation = str;
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new a(str), new b(str));
    }

    @Override // com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject, com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public void Close() {
    }

    @Override // com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject, com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public void Destroy() {
    }

    @Override // com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject, com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public boolean IsValid() {
        return true;
    }

    @Override // com.gameloft.adsmanager.Incentivized.BaseIncentivizedObject, com.gameloft.adsmanager.Incentivized.IncentivizedObjectInterface
    public void Show(String str, String str2, String str3) {
        this.UUID = str3;
        this.parent.onScreenIncentivized = this;
        String str4 = str2 + "|" + str + "|" + str3 + "||pmc|1";
        JavaUtils.AdsManagerLogInfo("IronSourceIncentivized.java", "Show", "sid = (" + str4 + ")");
        if (str4.length() > 128) {
            JavaUtils.AdsManagerLogError("IronSourceIncentivized.java", "Show", "The sid has a length of more then 128 characters, IronSource may not send it as part of the server to server payload");
        }
        LevelPlay.setDynamicUserId(str4);
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new c(), new d());
    }
}
