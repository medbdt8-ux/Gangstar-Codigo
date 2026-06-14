package com.gameloft.adsmanager;

import androidx.annotation.NonNull;
import com.gameloft.adsmanager.Banner.BaseBannerObject;
import com.gameloft.adsmanager.JavaUtils;
import com.google.android.gms.ads.AdView;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;

/* JADX INFO: loaded from: classes5.dex */
public class IronSourceBanner extends BaseBannerObject {
    private LevelPlayBannerAdView bannerAd;
    private AdView isBannerLayout;
    private IronSource parent;
    public String sdkLocation;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19094a;

        /* JADX INFO: renamed from: com.gameloft.adsmanager.IronSourceBanner$a$a, reason: collision with other inner class name */
        class C0276a implements LevelPlayBannerAdViewListener {
            C0276a() {
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdClicked(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner click ", "");
                a aVar = a.this;
                IronSourceBanner.this.OnClick(aVar.f19094a);
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdCollapsed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner collapse ", "");
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdDisplayFailed(@NonNull LevelPlayAdInfo levelPlayAdInfo, @NonNull LevelPlayAdError levelPlayAdError) {
                JavaUtils.AdsManagerLogError("IronSourceBanner.java", "Banner display error", "");
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner display ", "");
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdExpanded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner expand ", "");
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdLeftApplication(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner left application ", "");
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
                int errorCode;
                JavaUtils.AdsManagerLogError("IronSourceBanner.java", "Banner load error", "");
                if (levelPlayAdError != null) {
                    errorCode = levelPlayAdError.getErrorCode();
                    JavaUtils.AdsManagerLogError("IronSourceBanner.java", "Banner failed to load with errorCode= (" + errorCode + ") and message= (" + levelPlayAdError.getErrorMessage() + ")", "");
                } else {
                    errorCode = 0;
                }
                IronSourceBanner.this.parent.OnBannerLoadError(errorCode, a.this.f19094a);
                IronSourceBanner.this.parent.bannerObject = null;
            }

            @Override // com.unity3d.mediation.banner.LevelPlayBannerAdViewListener
            public void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                JavaUtils.AdsManagerLogInfo("IronSourceBanner.java", "Banner loaded", "");
                IronSourceBanner.this.parent.OnBannerAvailable(IronSourceBanner.this);
            }
        }

        a(String str) {
            this.f19094a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceBanner.this.isBannerLayout = new AdView(AdsManager.mainActivity);
            LevelPlayBannerAdView.Config configBuild = new LevelPlayBannerAdView.Config.Builder().setAdSize(LevelPlayAdSize.BANNER).build();
            if (configBuild == null) {
                JavaUtils.AdsManagerLogError("IronSourceBanner.java", "Failed to create banner ad", "");
                return;
            }
            IronSourceBanner.this.bannerAd = new LevelPlayBannerAdView(AdsManager.mainActivity, this.f19094a, configBuild);
            IronSourceBanner.this.bannerAd.setBannerListener(new C0276a());
            IronSourceBanner.this.isBannerLayout.addView(IronSourceBanner.this.bannerAd, 0, JavaUtils.bannerLayoutParams);
            IronSourceBanner.this.bannerAd.loadAd();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19097a;

        b(String str) {
            this.f19097a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceBanner.this.parent.OnBannerLoadError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, this.f19097a);
            IronSourceBanner.this.parent.bannerObject = null;
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19101c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IronSourceBanner.this.isBannerLayout != null) {
                        IronSourceBanner.this.isBannerLayout.requestLayout();
                    }
                } catch (Exception unused) {
                }
            }
        }

        c(int i10, int i11, int i12) {
            this.f19099a = i10;
            this.f19100b = i11;
            this.f19101c = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (IronSourceBanner.this.isBannerLayout == null) {
                JavaUtils.AdsManagerLogError("IronSourceBanner.java", "BannerLayout is null", "");
                IronSourceBanner ironSourceBanner = IronSourceBanner.this;
                ironSourceBanner.OnShowError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, ironSourceBanner.sdkLocation);
                return;
            }
            JavaUtils.SetBannerPositionAndAnchor(this.f19099a, this.f19100b, this.f19101c);
            JavaUtils.ApplyCorrection(IronSourceBanner.this.isBannerLayout);
            IronSourceBanner.this.isBannerLayout.setLayoutParams(JavaUtils.bannerLayoutParams);
            AdsManager.relativeLayout.addView(IronSourceBanner.this.isBannerLayout);
            IronSourceBanner.this.isBannerLayout.setVisibility(0);
            IronSourceBanner ironSourceBanner2 = IronSourceBanner.this;
            ironSourceBanner2.OnDisplay(ironSourceBanner2.sdkLocation);
            IronSourceBanner.this.isBannerLayout.postDelayed(new a(), 1000L);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronSourceBanner ironSourceBanner = IronSourceBanner.this;
            ironSourceBanner.OnShowError(JavaUtils.Errors.ERROR_EXCEPTION_RAISED, ironSourceBanner.sdkLocation);
            IronSourceBanner.this.parent.bannerObject = null;
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19107c;

        e(int i10, int i11, int i12) {
            this.f19105a = i10;
            this.f19106b = i11;
            this.f19107c = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (IronSourceBanner.this.isBannerLayout == null) {
                return;
            }
            JavaUtils.SetBannerPositionAndAnchor(this.f19105a, this.f19106b, this.f19107c);
            JavaUtils.ApplyCorrection(IronSourceBanner.this.isBannerLayout);
            IronSourceBanner.this.isBannerLayout.setLayoutParams(JavaUtils.bannerLayoutParams);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (IronSourceBanner.this.isBannerLayout == null) {
                return;
            }
            AdsManager.relativeLayout.removeView(IronSourceBanner.this.isBannerLayout);
            IronSourceBanner.this.isBannerLayout = null;
            IronSourceBanner ironSourceBanner = IronSourceBanner.this;
            ironSourceBanner.OnClosed(ironSourceBanner.sdkLocation);
            IronSourceBanner.this.parent.bannerObject = null;
        }
    }

    public IronSourceBanner(IronSource ironSource, String str) {
        super(ironSource);
        this.sdkLocation = str;
        this.parent = ironSource;
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new a(str), new b(str));
    }

    @Override // com.gameloft.adsmanager.Banner.BaseBannerObject, com.gameloft.adsmanager.Banner.BannerObjectInterface
    public void Close() {
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new f());
    }

    @Override // com.gameloft.adsmanager.Banner.BaseBannerObject, com.gameloft.adsmanager.Banner.BannerObjectInterface
    public void Destroy() {
    }

    @Override // com.gameloft.adsmanager.Banner.BaseBannerObject, com.gameloft.adsmanager.Banner.BannerObjectInterface
    public boolean IsValid() {
        return true;
    }

    @Override // com.gameloft.adsmanager.Banner.BaseBannerObject, com.gameloft.adsmanager.Banner.BannerObjectInterface
    public void Move(int i10, int i11, int i12) {
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new e(i10, i11, i12));
    }

    @Override // com.gameloft.adsmanager.Banner.BaseBannerObject, com.gameloft.adsmanager.Banner.BannerObjectInterface
    public void Show(int i10, int i11, int i12, String str, String str2) {
        JavaUtils.PostAndLogException(AdsManager.parentViewGroup, new c(i10, i11, i12), new d());
    }
}
