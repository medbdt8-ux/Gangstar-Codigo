package com.applovin.impl.mediation.debugger.ui.testmode;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.e3;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.impl.n3;
import com.applovin.impl.n7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w;
import com.applovin.impl.x;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.ironsource.Df;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends n3 implements MaxRewardedAdListener, MaxAdViewAdListener, AdControlButton.a, MaxAdRevenueListener, w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e3 f8142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f8143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaxAdView f8144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaxAdView f8145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MaxInterstitialAd f8146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MaxAppOpenAd f8147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MaxRewardedAd f8148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MaxAd f8149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MaxNativeAdLoader f8150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f8151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AdControlButton f8153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AdControlButton f8154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AdControlButton f8155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AdControlButton f8156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdControlButton f8157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AdControlButton f8158q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f8159r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f8160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FrameLayout f8161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private FrameLayout f8162u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Switch f8163v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Switch f8164w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map f8165x;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a$a, reason: collision with other inner class name */
    class C0142a extends MaxNativeAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaxNativeAdView f8166a;

        C0142a(MaxNativeAdView maxNativeAdView) {
            this.f8166a = maxNativeAdView;
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            a.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            a.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (a.this.f8149h != null) {
                a.this.f8150i.destroy(a.this.f8149h);
            }
            a.this.f8149h = maxAd;
            a.this.f8150i.render(this.f8166a, maxAd);
            a.this.f8162u.removeAllViews();
            a.this.f8162u.addView(this.f8166a);
            a.this.onAdLoaded(maxAd);
        }
    }

    private void e() {
        List listR = this.f8142a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.REWARDED;
        if (!listR.contains(maxAdFormat)) {
            findViewById(R.id.rewarded_control_view).setVisibility(8);
            return;
        }
        String str = "test_mode_rewarded_" + this.f8142a.m();
        this.f8152k = str;
        MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.f8143b.y0(), this);
        this.f8148g = maxRewardedAd;
        maxRewardedAd.setExtraParameter("disable_auto_retries", "true");
        this.f8148g.setListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(R.id.rewarded_control_button);
        this.f8157p = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f8157p.setFormat(maxAdFormat);
    }

    @Override // com.applovin.impl.n3
    protected k getSdk() {
        return this.f8143b;
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        return (this.f8142a.x() == null || !this.f8142a.x().containsKey(maxAdFormat)) ? this.f8142a.m() : (String) this.f8142a.x().get(maxAdFormat);
    }

    public void initialize(e3 e3Var) {
        this.f8142a = e3Var;
        this.f8143b = e3Var.o();
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(@NonNull MaxAd maxAd) {
        n7.a(Df.f34659f, maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(@NonNull MaxAd maxAd) {
        n7.a("onAdCollapsed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
        a(maxAd.getAdUnitId()).setControlState(AdControlButton.b.LOAD);
        n7.a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(@NonNull MaxAd maxAd) {
        n7.a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(@NonNull MaxAd maxAd) {
        n7.a("onAdExpanded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(@NonNull MaxAd maxAd) {
        n7.a("onAdHidden", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(@NonNull String str, @NonNull MaxError maxError) {
        AdControlButton adControlButtonA = a(str);
        adControlButtonA.setControlState(AdControlButton.b.LOAD);
        n7.a(maxError, adControlButtonA.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(@NonNull MaxAd maxAd) {
        AdControlButton adControlButtonA = a(maxAd.getAdUnitId());
        if (maxAd.getFormat().isAdViewAd() || maxAd.getFormat().equals(MaxAdFormat.NATIVE)) {
            adControlButtonA.setControlState(AdControlButton.b.LOAD);
        } else {
            adControlButtonA.setControlState(AdControlButton.b.SHOW);
        }
    }

    @Override // com.applovin.impl.w.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f8144c.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.f8145d.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f8146e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f8147f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f8148g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f8150i.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(@NonNull MaxAd maxAd) {
        n7.a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton.a
    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat format = adControlButton.getFormat();
        AdControlButton.b bVar = AdControlButton.b.LOAD;
        if (bVar != adControlButton.getControlState()) {
            if (AdControlButton.b.SHOW == adControlButton.getControlState()) {
                adControlButton.setControlState(bVar);
                b(format);
                return;
            }
            return;
        }
        adControlButton.setControlState(AdControlButton.b.LOADING);
        Map map = this.f8165x;
        if (map == null || map.get(format) == null) {
            a(format);
        } else {
            ((w) this.f8165x.get(format)).a();
        }
    }

    @Override // com.applovin.impl.n3, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f8142a == null) {
            o.h("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        setContentView(R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.f8142a.g() + " Test Ads");
        this.f8151j = this.f8143b.s0().b();
        a();
        c();
        b();
        e();
        d();
        findViewById(R.id.app_open_ad_control_view).setVisibility(8);
        this.f8159r = (Button) findViewById(R.id.show_mrec_button);
        this.f8160s = (Button) findViewById(R.id.show_native_button);
        if (this.f8142a.I() && this.f8142a.r().contains(MaxAdFormat.MREC)) {
            this.f8162u.setVisibility(8);
            this.f8159r.setBackgroundColor(-1);
            this.f8160s.setBackgroundColor(-3355444);
            this.f8159r.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8168a.a(view);
                }
            });
            this.f8160s.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8169a.b(view);
                }
            });
        } else {
            this.f8159r.setVisibility(8);
            this.f8160s.setVisibility(8);
        }
        this.f8163v = (Switch) findViewById(R.id.native_banner_switch);
        this.f8164w = (Switch) findViewById(R.id.native_mrec_switch);
        if (this.f8142a.J()) {
            this.f8163v.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8170a.c(view);
                }
            });
            this.f8164w.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8171a.d(view);
                }
            });
        } else {
            this.f8163v.setVisibility(8);
            this.f8164w.setVisibility(8);
        }
        if (!StringUtils.isValidString(this.f8142a.e()) || this.f8142a.d() == null || this.f8142a.d().size() <= 0) {
            return;
        }
        AdRegistration.getInstance(this.f8142a.e(), this);
        AdRegistration.enableTesting(true);
        AdRegistration.enableLogging(true);
        HashMap map = new HashMap(this.f8142a.d().size());
        for (MaxAdFormat maxAdFormat : this.f8142a.d().keySet()) {
            map.put(maxAdFormat, new w((x) this.f8142a.d().get(maxAdFormat), maxAdFormat, getApplicationContext(), this));
        }
        this.f8165x = map;
    }

    @Override // com.applovin.impl.n3, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f8143b.s0().a(this.f8151j);
        MaxAdView maxAdView = this.f8144c;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxAdView maxAdView2 = this.f8145d;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f8146e;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f8148g;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f8150i;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f8149h;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f8150i.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(@NonNull MaxAd maxAd, @NonNull MaxReward maxReward) {
        n7.a("onUserRewarded", maxAd, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        this.f8145d.removeAllViews();
        this.f8154m.setControlState(AdControlButton.b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.f8162u.setVisibility(0);
        this.f8161t.setVisibility(8);
        this.f8160s.setBackgroundColor(-1);
        this.f8159r.setBackgroundColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        this.f8144c.removeAllViews();
        this.f8153l.setControlState(AdControlButton.b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f8161t.setVisibility(0);
        this.f8162u.setVisibility(8);
        this.f8159r.setBackgroundColor(-1);
        this.f8160s.setBackgroundColor(-3355444);
    }

    private void d() {
        this.f8162u = (FrameLayout) findViewById(R.id.native_ad_view_container);
        if (this.f8142a.I()) {
            MaxNativeAdView maxNativeAdView = new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(R.layout.max_native_ad_template_1).setTitleTextViewId(R.id.applovin_native_title_text_view).setAdvertiserTextViewId(R.id.applovin_native_advertiser_text_view).setBodyTextViewId(R.id.applovin_native_body_text_view).setCallToActionButtonId(R.id.applovin_native_cta_button).setIconImageViewId(R.id.applovin_native_icon_image_view).setOptionsContentViewGroupId(R.id.applovin_native_options_view).setStarRatingContentViewGroupId(R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(R.id.applovin_native_media_content_view).build(), this);
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native");
            this.f8150i = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.f8150i.setNativeAdListener(new C0142a(maxNativeAdView));
            this.f8150i.setRevenueListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.native_control_button);
            this.f8158q = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f8158q.setFormat(MaxAdFormat.NATIVE);
            return;
        }
        findViewById(R.id.native_control_view).setVisibility(8);
        this.f8162u.setVisibility(8);
    }

    @Override // com.applovin.impl.w.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.f8145d.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.f8146e.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f8147f.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.f8148g.setLocalExtraParameter("amazon_ad_error", adError);
            } else if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.f8150i.setLocalExtraParameter("amazon_ad_error", adError);
            }
        } else {
            this.f8144c.setLocalExtraParameter("amazon_ad_error", adError);
        }
        a(maxAdFormat);
    }

    private void c() {
        this.f8161t = (FrameLayout) findViewById(R.id.mrec_ad_view_container);
        List listR = this.f8142a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        if (listR.contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView("test_mode_mrec", maxAdFormat, this.f8143b.y0(), this);
            this.f8145d = maxAdView;
            maxAdView.setExtraParameter("disable_auto_retries", "true");
            this.f8145d.setExtraParameter("disable_precache", "true");
            this.f8145d.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f8145d.stopAutoRefresh();
            this.f8145d.setListener(this);
            this.f8161t.addView(this.f8145d, new FrameLayout.LayoutParams(-1, -1));
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.mrec_control_button);
            this.f8154m = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f8154m.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.mrec_control_view).setVisibility(8);
        this.f8161t.setVisibility(8);
    }

    private void b() {
        List listR = this.f8142a.r();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (listR.contains(maxAdFormat)) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.f8143b.y0(), this);
            this.f8146e = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f8146e.setListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.interstitial_control_button);
            this.f8155n = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f8155n.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.interstitial_control_view).setVisibility(8);
    }

    private void a() {
        MaxAdFormat maxAdFormat;
        String str;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.banner_ad_view_container);
        if (zIsTablet) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView) findViewById(R.id.banner_label)).setText("Leader");
            str = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            str = "test_mode_banner";
        }
        if (this.f8142a.r().contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView(str, maxAdFormat, this.f8143b.y0(), this);
            this.f8144c = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", TJAdUnitConstants.String.FALSE);
            this.f8144c.setExtraParameter("disable_auto_retries", "true");
            this.f8144c.setExtraParameter("disable_precache", "true");
            this.f8144c.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.f8144c.stopAutoRefresh();
            this.f8144c.setListener(this);
            frameLayout.addView(this.f8144c, new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getWidth()), AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getHeight())));
            AdControlButton adControlButton = (AdControlButton) findViewById(R.id.banner_control_button);
            this.f8153l = adControlButton;
            adControlButton.setOnClickListener(this);
            this.f8153l.setFormat(maxAdFormat);
            return;
        }
        findViewById(R.id.banner_control_view).setVisibility(8);
        frameLayout.setVisibility(8);
    }

    private void b(MaxAdFormat maxAdFormat) {
        o.g("MaxDebuggerMultiAdActivity", "Showing test " + maxAdFormat.getDisplayName() + " Ad from " + this.f8142a.g());
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f8146e.showAd();
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f8147f.showAd();
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f8148g.showAd();
        }
    }

    private void a(MaxAdFormat maxAdFormat) {
        o.g("MaxDebuggerMultiAdActivity", "Loading test " + maxAdFormat.getDisplayName() + " Ad from " + this.f8142a.g());
        MaxAdFormat maxAdFormat2 = MaxAdFormat.BANNER;
        boolean z10 = false;
        boolean z11 = (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) && this.f8163v.isChecked();
        MaxAdFormat maxAdFormat3 = MaxAdFormat.MREC;
        if (maxAdFormat3 == maxAdFormat && this.f8164w.isChecked()) {
            z10 = true;
        }
        if (!z11 && !z10) {
            this.f8143b.s0().a(getTestModeNetwork(maxAdFormat));
        } else {
            this.f8143b.s0().a(this.f8142a.w());
        }
        if (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f8144c.loadAd();
            return;
        }
        if (maxAdFormat3 == maxAdFormat) {
            this.f8145d.loadAd();
            this.f8159r.callOnClick();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f8146e.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f8147f.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f8148g.loadAd();
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f8150i.loadAd();
            this.f8160s.callOnClick();
        }
    }

    private AdControlButton a(String str) {
        if (!str.equals("test_mode_banner") && !str.equals("test_mode_leader")) {
            if (str.equals("test_mode_mrec")) {
                return this.f8154m;
            }
            if (str.equals("test_mode_interstitial")) {
                return this.f8155n;
            }
            if (str.equals("test_mode_app_open")) {
                return this.f8156o;
            }
            if (str.equals(this.f8152k)) {
                return this.f8157p;
            }
            if (str.equals("test_mode_native")) {
                return this.f8158q;
            }
            throw new IllegalArgumentException("Invalid test mode ad unit identifier provided " + str);
        }
        return this.f8153l;
    }
}
