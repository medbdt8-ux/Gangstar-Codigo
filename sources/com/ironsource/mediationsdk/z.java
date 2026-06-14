package com.ironsource.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.A5;
import com.ironsource.C3408b1;
import com.ironsource.C3495g3;
import com.ironsource.C3531i5;
import com.ironsource.C3536ia;
import com.ironsource.C3557jf;
import com.ironsource.C3633o4;
import com.ironsource.C3820z5;
import com.ironsource.G9;
import com.ironsource.InterfaceC3642od;
import com.ironsource.InterfaceC3801y3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class z extends A implements BannerSmashListener, C3557jf.a, InterfaceC3801y3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f38426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C3557jf f38427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f38428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC3642od f38429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f38430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f38431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private JSONObject f38432n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38433o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f38434p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C3495g3 f38435q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f38436r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C3531i5 f38437s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f38438t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38439u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private JSONObject f38440v;

    protected enum a {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        LOAD_FAILED,
        DESTROYED
    }

    z(k kVar, InterfaceC3642od interfaceC3642od, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i10, boolean z10) {
        this(kVar, interfaceC3642od, networkSettings, abstractAdapter, i10, "", null, 0, "", z10);
    }

    private void A() {
        IronLog.INTERNAL.verbose();
        a(a.INIT_IN_PROGRESS);
        F();
        try {
            if (this.f37772a != null) {
                if (p()) {
                    this.f37772a.initBannerForBidding(this.f38426h.a(), this.f38426h.i(), this.f37775d, this);
                } else {
                    this.f37772a.initBanners(this.f38426h.a(), this.f38426h.i(), this.f37775d, this);
                }
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error("Exception while trying to init banner from " + this.f37772a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            onBannerInitFailed(new IronSourceError(612, th.getLocalizedMessage()));
            a(A5.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    private boolean B() {
        boolean z10;
        synchronized (this.f38436r) {
            z10 = this.f38428j == a.DESTROYED;
        }
        return z10;
    }

    private boolean C() {
        boolean z10;
        synchronized (this.f38436r) {
            z10 = this.f38428j == a.LOADED;
        }
        return z10;
    }

    private void F() {
        if (this.f37772a == null) {
            return;
        }
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f37772a.setPluginData(pluginType);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error("Exception while trying to set custom params from " + this.f37772a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            a(A5.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_internal)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    private boolean b(A5 a52) {
        return a52 == A5.BN_INSTANCE_LOAD_SUCCESS || a52 == A5.BN_INSTANCE_LOAD || a52 == A5.BN_INSTANCE_RELOAD || a52 == A5.BN_INSTANCE_RELOAD_SUCCESS || a52 == A5.BN_INSTANCE_CLICK || a52 == A5.BN_INSTANCE_DESTROY || a52 == A5.BN_INSTANCE_LOAD_ERROR || a52 == A5.BN_INSTANCE_LOAD_NO_FILL || a52 == A5.BN_INSTANCE_RELOAD_NO_FILL || a52 == A5.BN_INSTANCE_PRESENT_SCREEN || a52 == A5.BN_INSTANCE_DISMISS_SCREEN || a52 == A5.BN_INSTANCE_LEAVE_APP || a52 == A5.BN_INSTANCE_SHOW;
    }

    private void u() {
        IronLog.INTERNAL.verbose("isBidder = " + p() + ", shouldEarlyInit = " + s());
        this.f38439u = true;
        A();
    }

    public void D() {
        this.f37772a.onBannerViewBound(this.f37773b.h().getBannerSettings());
    }

    public void E() {
        this.f37772a.onBannerViewWillBind(this.f37773b.h().getBannerSettings());
    }

    public void a(q qVar, C3495g3 c3495g3, String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        this.f38435q = c3495g3;
        this.f38440v = jSONObject;
        if (!l.c(qVar)) {
            String str2 = qVar == null ? "banner is null" : "banner is destroyed";
            ironLog.verbose(str2);
            this.f38429k.a(new IronSourceError(610, str2), this, false);
            return;
        }
        if (this.f37772a == null) {
            ironLog.verbose("mAdapter is null");
            this.f38429k.a(new IronSourceError(611, "mAdapter is null"), this, false);
            return;
        }
        this.f38430l = qVar;
        this.f38427i.a((C3557jf.a) this);
        try {
            if (p()) {
                a(str, this.f38440v);
            } else {
                A();
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error("exception = " + th.getLocalizedMessage());
            onBannerAdLoadFailed(new IronSourceError(605, th.getLocalizedMessage()));
        }
    }

    @Override // com.ironsource.InterfaceC3801y3
    public void collectBiddingData(AdData adData, @NotNull Context context, @NotNull BiddingDataCallback biddingDataCallback) {
        a(A5.BN_INSTANCE_COLLECT_TOKEN);
        try {
            this.f37772a.collectBannerBiddingData(this.f37775d, adData != null ? C3536ia.a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error("Exception while trying to collectBannerBiddingData from " + this.f37772a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.A
    public IronSource.a d() {
        return IronSource.a.BANNER;
    }

    @Override // com.ironsource.mediationsdk.A
    public String k() {
        return "ProgBannerSmash";
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(f());
        a(A5.BN_INSTANCE_CLICK);
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(f());
        a(A5.BN_INSTANCE_LEAVE_APP);
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose(y() + "error = " + ironSourceError);
        this.f38427i.e();
        if (a(a.LOADING, a.LOAD_FAILED)) {
            a(ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose(f());
        this.f38427i.e();
        if (!a(a.LOADING, a.LOADED)) {
            a(this.f38438t ? A5.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS : A5.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS);
            return;
        }
        a(this.f38438t ? A5.BN_INSTANCE_RELOAD_SUCCESS : A5.BN_INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{"duration", Long.valueOf(C3531i5.a(this.f38437s))}});
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.a(this, view, layoutParams);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(f());
        a(A5.BN_INSTANCE_DISMISS_SCREEN);
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.e(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(f());
        a(A5.BN_INSTANCE_PRESENT_SCREEN);
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (C()) {
            a(A5.BN_INSTANCE_SHOW);
            InterfaceC3642od interfaceC3642od = this.f38429k;
            if (interfaceC3642od != null) {
                interfaceC3642od.a(this);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f38428j);
        a(A5.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1}, new Object[]{"reason", "Wrong State - " + this.f38428j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c()}});
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(y() + "error = " + ironSourceError);
        this.f38427i.e();
        if (a(a.INIT_IN_PROGRESS, a.NONE)) {
            InterfaceC3642od interfaceC3642od = this.f38429k;
            if (interfaceC3642od != null) {
                interfaceC3642od.a(ironSourceError, this, false);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f38428j);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose(f());
        if (a(a.INIT_IN_PROGRESS, a.READY_TO_LOAD)) {
            if (this.f38439u) {
                this.f38439u = false;
            } else {
                if (p()) {
                    return;
                }
                if (l.c(this.f38430l)) {
                    a((String) null, this.f38440v);
                } else {
                    this.f38429k.a(new IronSourceError(605, this.f38430l == null ? "banner is null" : "banner is destroyed"), this, false);
                }
            }
        }
    }

    @Override // com.ironsource.mediationsdk.A
    public void q() {
        this.f38427i.d();
        super.q();
    }

    public void t() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a(A5.BN_INSTANCE_DESTROY);
        a(a.DESTROYED);
        AbstractAdapter abstractAdapter = this.f37772a;
        if (abstractAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            abstractAdapter.destroyBanner(this.f37773b.h().getBannerSettings());
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error("Exception while trying to destroy banner from " + this.f37772a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            a(A5.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_destroy)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    public String v() {
        return !TextUtils.isEmpty(this.f37773b.h().getAdSourceNameForEvents()) ? this.f37773b.h().getAdSourceNameForEvents() : i();
    }

    public AbstractAdapter w() {
        return this.f37772a;
    }

    public String x() {
        return this.f38431m;
    }

    public String y() {
        return String.format("%s - ", f());
    }

    public String z() {
        return this.f37773b.i();
    }

    z(k kVar, InterfaceC3642od interfaceC3642od, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i10, String str, JSONObject jSONObject, int i11, String str2, boolean z10) {
        super(new C3408b1(networkSettings, networkSettings.getBannerSettings(), IronSource.a.BANNER), abstractAdapter);
        this.f38436r = new Object();
        this.f38428j = a.NONE;
        this.f38426h = kVar;
        this.f38427i = new C3557jf(kVar.e());
        this.f38429k = interfaceC3642od;
        this.f37777f = i10;
        this.f38431m = str;
        this.f38433o = i11;
        this.f38434p = str2;
        this.f38432n = jSONObject;
        this.f38438t = z10;
        this.f38440v = null;
        if (r()) {
            u();
        }
    }

    private void a(String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        if (a(a.READY_TO_LOAD, a.LOADING)) {
            this.f38437s = new C3531i5();
            a(this.f38438t ? A5.BN_INSTANCE_RELOAD : A5.BN_INSTANCE_LOAD);
            if (this.f37772a != null) {
                try {
                    if (p()) {
                        this.f37772a.loadBannerForBidding(this.f37775d, this.f38440v, str, this.f38430l.getSize(), this);
                    } else {
                        this.f37772a.loadBanner(this.f37775d, this.f38440v, this.f38430l.getSize(), this);
                    }
                    return;
                } catch (Throwable th) {
                    C3633o4.d().a(th);
                    IronLog.INTERNAL.error("Exception while trying to load banner from " + this.f37772a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
                    onBannerAdLoadFailed(new IronSourceError(605, th.getLocalizedMessage()));
                    a(A5.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadException)}, new Object[]{"reason", th.getLocalizedMessage()}});
                    return;
                }
            }
            return;
        }
        ironLog.error("wrong state - state = " + this.f38428j);
    }

    private boolean a(a aVar, a aVar2) {
        boolean z10;
        synchronized (this.f38436r) {
            try {
                if (this.f38428j == aVar) {
                    IronLog.INTERNAL.verbose(y() + "set state from '" + this.f38428j + "' to '" + aVar2 + "'");
                    this.f38428j = aVar2;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    private void a(a aVar) {
        IronLog.INTERNAL.verbose(y() + "state = " + aVar.name());
        synchronized (this.f38436r) {
            this.f38428j = aVar;
        }
    }

    @Override // com.ironsource.C3557jf.a
    public void a() {
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(f());
        a aVar = a.INIT_IN_PROGRESS;
        a aVar2 = a.LOAD_FAILED;
        if (a(aVar, aVar2)) {
            ironLog.verbose("init timed out");
            ironSourceError = new IronSourceError(607, "Timed out");
        } else if (a(a.LOADING, aVar2)) {
            ironLog.verbose("load timed out");
            ironSourceError = new IronSourceError(608, "Timed out");
        } else {
            ironLog.error("unexpected state - " + this.f38428j);
            return;
        }
        a(ironSourceError);
    }

    private void a(IronSourceError ironSourceError) {
        boolean z10 = ironSourceError.getErrorCode() == 606;
        if (z10) {
            a(this.f38438t ? A5.BN_INSTANCE_RELOAD_NO_FILL : A5.BN_INSTANCE_LOAD_NO_FILL, new Object[][]{new Object[]{"duration", Long.valueOf(C3531i5.a(this.f38437s))}});
        } else {
            a(this.f38438t ? A5.BN_INSTANCE_RELOAD_ERROR : A5.BN_INSTANCE_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(C3531i5.a(this.f38437s))}});
        }
        InterfaceC3642od interfaceC3642od = this.f38429k;
        if (interfaceC3642od != null) {
            interfaceC3642od.a(ironSourceError, this, z10);
        }
    }

    public void a(A5 a52) {
        a(a52, (Object[][]) null);
    }

    public void a(A5 a52, Object[][] objArr) {
        Map<String, Object> mapM = m();
        if (B()) {
            mapM.put("reason", "banner is destroyed");
        } else {
            q qVar = this.f38430l;
            if (qVar != null) {
                l.a(mapM, qVar.getSize());
            }
        }
        if (!TextUtils.isEmpty(this.f38431m)) {
            mapM.put("auctionId", this.f38431m);
        }
        JSONObject jSONObject = this.f38432n;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM.put("genericParams", this.f38432n);
        }
        C3495g3 c3495g3 = this.f38435q;
        if (c3495g3 != null) {
            mapM.put("placement", c3495g3.c());
        }
        if (b(a52)) {
            G9.i().a(mapM, this.f38433o, this.f38434p);
        }
        mapM.put("sessionDepth", Integer.valueOf(this.f37777f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapM.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(c() + " smash: BN sendMediationEvent " + Log.getStackTraceString(e10));
            }
        }
        G9.i().a(new C3820z5(a52, new JSONObject(mapM)));
    }
}
