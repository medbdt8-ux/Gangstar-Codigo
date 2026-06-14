package com.ironsource;

import android.text.TextUtils;
import com.ironsource.C3557jf;
import com.ironsource.D0;
import com.ironsource.L8;
import com.ironsource.Q0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3649p3<Listener extends Q0> implements NetworkInitializationListener, C3557jf.a, C0, AdapterAdListener, L8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected C3576l0 f38626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Listener f38627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected BaseAdAdapter<?, AdapterAdListener> f38628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected D0 f38629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected h f38630e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected C3454dd f38632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected C3408b1 f38633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected JSONObject f38634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f38635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected AdData f38636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Long f38637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected C3531i5 f38638m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C3595m2 f38640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final InterfaceC3606md f38641p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f38631f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C3557jf f38639n = new C3557jf(TimeUnit.SECONDS.toMillis(s()));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Object f38642q = new Object();

    /* JADX INFO: renamed from: com.ironsource.p3$a */
    class a extends AbstractRunnableC3403ae {
        a() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.L();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$b */
    class b extends AbstractRunnableC3403ae {
        b() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.K();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$c */
    class c extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f38645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38646c;

        c(int i10, String str) {
            this.f38645b = i10;
            this.f38646c = str;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.a(this.f38645b, this.f38646c);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$d */
    class d extends AbstractRunnableC3403ae {
        d() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.I();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$e */
    class e extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdapterErrorType f38649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f38650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f38651d;

        e(AdapterErrorType adapterErrorType, int i10, String str) {
            this.f38649b = adapterErrorType;
            this.f38650c = i10;
            this.f38651d = str;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.a(this.f38649b, this.f38650c, this.f38651d);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$f */
    class f extends AbstractRunnableC3403ae {
        f() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.J();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$g */
    class g extends AbstractRunnableC3403ae {
        g() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3649p3.this.H();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.p3$h */
    protected enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3649p3(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, ?> baseAdAdapter, C3408b1 c3408b1, C3595m2 c3595m2, Listener listener) {
        this.f38626a = c3576l0;
        this.f38627b = listener;
        this.f38629d = new D0(c3576l0.a(), D0.b.PROVIDER, this);
        this.f38633h = c3408b1;
        this.f38634i = c3408b1.c();
        this.f38628c = baseAdAdapter;
        this.f38640o = c3595m2;
        this.f38641p = interfaceC3606md;
        a(h.NONE);
    }

    private boolean D() {
        return this.f38630e == h.INIT_IN_PROGRESS;
    }

    private void F() {
        IronLog.INTERNAL.verbose(d());
        a(h.LOADING);
        a(false);
        try {
            this.f38639n.a((C3557jf.a) this);
            G();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.f38630e;
            IronLog.INTERNAL.error(a(str));
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34530j.g(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        IronLog.INTERNAL.verbose(d());
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.a(j());
        }
        this.f38627b.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        boolean zO;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        C3557jf c3557jf = this.f38639n;
        if (c3557jf != null) {
            c3557jf.e();
        }
        synchronized (this.f38642q) {
            try {
                h hVar = this.f38630e;
                zO = false;
                if (hVar == h.LOADING) {
                    long jA = C3531i5.a(this.f38638m);
                    ironLog.verbose(a("Load duration = " + jA));
                    if (this.f38629d != null) {
                        if (v()) {
                            this.f38629d.f34526f.a(jA);
                        } else {
                            this.f38629d.f34526f.a(jA, false);
                        }
                    }
                    a(h.LOADED);
                    zO = O();
                } else if (hVar != h.FAILED) {
                    ironLog.error(a(String.format("unexpected load success for %s, state - %s", k(), this.f38630e)));
                    String str = String.format("unexpected load success, state - %s", this.f38630e);
                    if (this.f38629d != null) {
                        if (v()) {
                            this.f38629d.f34530j.s(str);
                        } else {
                            this.f38629d.f34530j.p(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zO) {
            this.f38627b.d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog.INTERNAL.verbose(d());
        a(h.SHOWING);
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.g(j());
        }
        this.f38627b.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (D()) {
            C3557jf c3557jf = this.f38639n;
            if (c3557jf != null) {
                c3557jf.e();
            }
            a(h.READY_TO_LOAD);
            F();
            return;
        }
        if (this.f38630e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init success for %s, state - %s", k(), this.f38630e)));
        if (this.f38629d != null) {
            this.f38629d.f34530j.n(String.format("unexpected init success, state - %s", this.f38630e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        long jA = C3531i5.a(this.f38638m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + jA + ", state = " + this.f38630e + ", isBidder = " + w()));
        synchronized (this.f38642q) {
            try {
                if (!z()) {
                    ironLog.error(a(String.format("unexpected timeout for %s, state - %s, error - %s", k(), this.f38630e, 1025)));
                    if (this.f38629d != null) {
                        this.f38629d.f34530j.u(String.format("unexpected timeout, state - %s, error - %s", this.f38630e, 1025));
                    }
                    return;
                }
                a(h.FAILED);
                D0 d02 = this.f38629d;
                if (d02 != null) {
                    d02.f34526f.a(jA, 1025, false);
                    this.f38629d.f34526f.a(jA, 1025, "time out", false);
                }
                this.f38627b.a(ErrorBuilder.buildLoadFailedError("time out"), this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int o() {
        return 1;
    }

    private int s() {
        C3595m2 c3595m2 = this.f38640o;
        if (c3595m2 == null) {
            return this.f38626a.f();
        }
        Integer numF = c3595m2.f();
        int iF = (numF == null || numF.intValue() <= 0) ? this.f38626a.f() : numF.intValue();
        IronLog.INTERNAL.verbose(a("Load timeout for " + this.f38640o.c() + " - " + iF + " seconds"));
        return iF;
    }

    public AtomicBoolean A() {
        return this.f38631f;
    }

    public boolean B() {
        return y();
    }

    public boolean C() {
        return this.f38630e == h.SHOWING;
    }

    public void E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        C3595m2 c3595m2I = i();
        String strK = c3595m2I.k();
        Map<String, Object> mapA = C3536ia.a(c3595m2I.a());
        mapA.put("adUnit", this.f38626a.a());
        b(strK);
        try {
            boolean z10 = false;
            if (v()) {
                this.f38629d.f34526f.a();
            } else {
                this.f38629d.f34526f.a(false);
            }
            this.f38637l = null;
            this.f38638m = new C3531i5();
            this.f38636k = a(strK, mapA);
            synchronized (this.f38642q) {
                if (this.f38630e != h.NONE) {
                    z10 = true;
                } else {
                    a(h.INIT_IN_PROGRESS);
                }
            }
            if (z10) {
                String str = "loadAd - incorrect state while loading, state = " + this.f38630e;
                ironLog.error(a(str));
                this.f38629d.f34530j.g(str);
                onInitFailed(C3815z0.c(this.f38626a.a()), str);
                return;
            }
            this.f38639n.a((C3557jf.a) this);
            AdapterBaseInterface networkAdapter = this.f38628c.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.f38636k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + k();
            ironLog.error(a(str2));
            onInitFailed(C3815z0.c(this.f38626a.a()), str2);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str3));
            D0 d02 = this.f38629d;
            if (d02 != null) {
                d02.f34530j.g(str3);
            }
            onInitFailed(C3815z0.c(this.f38626a.a()), str3);
        }
    }

    protected void G() {
        Object obj = this.f38628c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.f38636k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058 A[Catch: all -> 0x0009, TryCatch #1 {, blocks: (B:3:0x0001, B:6:0x0006, B:14:0x0054, B:16:0x0058, B:17:0x005d, B:19:0x0061, B:20:0x0066, B:11:0x000c, B:13:0x004d), top: B:26:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[Catch: all -> 0x0009, TryCatch #1 {, blocks: (B:3:0x0001, B:6:0x0006, B:14:0x0054, B:16:0x0058, B:17:0x005d, B:19:0x0061, B:20:0x0066, B:11:0x000c, B:13:0x004d), top: B:26:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter<?, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener> r0 = r4.f38628c     // Catch: java.lang.Throwable -> L9
            r1 = 0
            if (r0 == 0) goto L54
            r4.f38628c = r1     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> Lb
            goto L54
        L9:
            r0 = move-exception
            goto L68
        Lb:
            r0 = move-exception
            com.ironsource.o4 r2 = com.ironsource.C3633o4.d()     // Catch: java.lang.Throwable -> L9
            r2.a(r0)     // Catch: java.lang.Throwable -> L9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9
            r2.<init>()     // Catch: java.lang.Throwable -> L9
            java.lang.String r3 = "Exception while calling adapter.releaseMemory() from "
            r2.append(r3)     // Catch: java.lang.Throwable -> L9
            com.ironsource.b1 r3 = r4.f38633h     // Catch: java.lang.Throwable -> L9
            java.lang.String r3 = r3.f()     // Catch: java.lang.Throwable -> L9
            r2.append(r3)     // Catch: java.lang.Throwable -> L9
            java.lang.String r3 = " - "
            r2.append(r3)     // Catch: java.lang.Throwable -> L9
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L9
            r2.append(r0)     // Catch: java.lang.Throwable -> L9
            java.lang.String r0 = " - state = "
            r2.append(r0)     // Catch: java.lang.Throwable -> L9
            com.ironsource.p3$h r0 = r4.f38630e     // Catch: java.lang.Throwable -> L9
            r2.append(r0)     // Catch: java.lang.Throwable -> L9
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L9
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L9
            java.lang.String r3 = r4.a(r0)     // Catch: java.lang.Throwable -> L9
            r2.error(r3)     // Catch: java.lang.Throwable -> L9
            com.ironsource.D0 r2 = r4.f38629d     // Catch: java.lang.Throwable -> L9
            if (r2 == 0) goto L54
            com.ironsource.D0 r2 = r4.f38629d     // Catch: java.lang.Throwable -> L9
            com.ironsource.Sf r2 = r2.f34530j     // Catch: java.lang.Throwable -> L9
            r2.g(r0)     // Catch: java.lang.Throwable -> L9
        L54:
            com.ironsource.D0 r0 = r4.f38629d     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto L5d
            r0.f()     // Catch: java.lang.Throwable -> L9
            r4.f38629d = r1     // Catch: java.lang.Throwable -> L9
        L5d:
            com.ironsource.jf r0 = r4.f38639n     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto L66
            r0.d()     // Catch: java.lang.Throwable -> L9
            r4.f38639n = r1     // Catch: java.lang.Throwable -> L9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9
            return
        L68:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.AbstractC3649p3.M():void");
    }

    public void N() {
        IronLog.INTERNAL.verbose(d());
        D0 d02 = this.f38629d;
        if (d02 != null) {
            d02.f34529i.a();
        }
    }

    protected boolean O() {
        return true;
    }

    public String h() {
        return this.f38626a.c();
    }

    public C3595m2 i() {
        return this.f38640o;
    }

    protected String j() {
        C3454dd c3454dd = this.f38632g;
        return c3454dd == null ? "" : c3454dd.c();
    }

    public String k() {
        return String.format("%s %s", c(), Integer.valueOf(hashCode()));
    }

    public int l() {
        return this.f38633h.d();
    }

    public String m() {
        return this.f38633h.h().isMultipleInstances() ? this.f38633h.h().getProviderTypeForReflection() : this.f38633h.f();
    }

    public String n() {
        return this.f38633h.g();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (this.f38641p.e()) {
            this.f38641p.a(new g());
        } else {
            H();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(@NotNull AdapterErrorType adapterErrorType, int i10, String str) {
        if (this.f38641p.e()) {
            this.f38641p.a(new e(adapterErrorType, i10, str));
        } else {
            a(adapterErrorType, i10, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (this.f38641p.e()) {
            this.f38641p.a(new d());
        } else {
            I();
        }
    }

    public void onAdOpened() {
        if (this.f38641p.e()) {
            this.f38641p.a(new f());
        } else {
            J();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i10, String str) {
        if (this.f38641p.e()) {
            this.f38641p.a(new c(i10, str));
        } else {
            a(i10, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (this.f38641p.e()) {
            this.f38641p.a(new b());
        } else {
            K();
        }
    }

    public NetworkSettings p() {
        return this.f38626a.g();
    }

    protected Map<String, Object> q() {
        HashMap map = new HashMap();
        map.putAll(C3536ia.a(this.f38634i));
        return map;
    }

    public Integer r() {
        C3576l0 c3576l0 = this.f38626a;
        if (c3576l0 != null) {
            return Integer.valueOf(c3576l0.h());
        }
        return null;
    }

    public h t() {
        return this.f38630e;
    }

    protected InterfaceC3606md u() {
        return this.f38641p;
    }

    protected boolean v() {
        return false;
    }

    public boolean w() {
        return this.f38633h.j();
    }

    public boolean x() {
        return this.f38630e == h.FAILED;
    }

    public boolean y() {
        return this.f38630e == h.LOADED;
    }

    public boolean z() {
        h hVar = this.f38630e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }

    public Map<String, Object> a(A0 a02) {
        HashMap map = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f38628c;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f38628c;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(a("could not get adapter version for event data" + k()));
        }
        map.put("spId", this.f38633h.i());
        map.put(IronSourceConstants.EVENTS_PROVIDER, this.f38633h.a());
        map.put("instanceType", Integer.valueOf(l()));
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(o()));
        if (!TextUtils.isEmpty(this.f38635j)) {
            map.put("dynamicDemandSource", this.f38635j);
        }
        map.put("sessionDepth", r());
        if (this.f38626a.e() != null && this.f38626a.e().length() > 0) {
            map.put("genericParams", this.f38626a.e());
        }
        if (!TextUtils.isEmpty(this.f38626a.c())) {
            map.put("auctionId", this.f38626a.c());
        }
        if (b(a02)) {
            map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f38626a.d()));
            if (!TextUtils.isEmpty(this.f38626a.b())) {
                map.put(IronSourceConstants.AUCTION_FALLBACK, this.f38626a.b());
            }
        }
        if (!TextUtils.isEmpty(this.f38626a.g().getCustomNetwork())) {
            map.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f38626a.g().getCustomNetwork());
        }
        return map;
    }

    public void b(String str) {
        this.f38635j = com.ironsource.mediationsdk.d.b().c(str);
    }

    @Override // com.ironsource.L8.b
    public String c() {
        return this.f38633h.f();
    }

    protected String d() {
        return a((String) null);
    }

    public Long e() {
        return this.f38637l;
    }

    public AdInfo f() {
        return new AdInfo(this.f38640o.a(j()), this.f38640o.d());
    }

    public IronSource.a g() {
        return this.f38626a.a();
    }

    @Override // com.ironsource.L8.b
    public int b() {
        return this.f38633h.e();
    }

    private boolean b(A0 a02) {
        return new ArrayList(Arrays.asList(A0.LOAD_AD, A0.LOAD_AD_SUCCESS, A0.LOAD_AD_FAILED, A0.LOAD_AD_FAILED_WITH_REASON, A0.LOAD_AD_NO_FILL, A0.RELOAD_AD, A0.RELOAD_AD_SUCCESS, A0.RELOAD_AD_FAILED_WITH_REASON, A0.RELOAD_AD_NO_FILL, A0.DESTROY_AD, A0.AD_PRESENT_SCREEN, A0.AD_DISMISS_SCREEN, A0.AD_LEFT_APPLICATION, A0.AD_OPENED, A0.AD_CLOSED, A0.SHOW_AD, A0.SHOW_AD_FAILED, A0.AD_CLICKED, A0.AD_REWARDED)).contains(a02);
    }

    protected void a(h hVar) {
        IronLog.INTERNAL.verbose(d());
        this.f38630e = hVar;
    }

    public void a(boolean z10) {
        this.f38631f.set(z10);
    }

    protected Map<String, Object> a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f38626a.i());
        return map;
    }

    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    protected String a(String str) {
        String str2 = this.f38626a.a().name() + " - " + k() + " - state = " + this.f38630e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    @Override // com.ironsource.C3557jf.a
    public void a() {
        if (!this.f38641p.e()) {
            L();
        } else {
            this.f38641p.a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        if (D()) {
            C3557jf c3557jf = this.f38639n;
            if (c3557jf != null) {
                c3557jf.e();
            }
            a(h.FAILED);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i10, str, C3531i5.a(this.f38638m));
            this.f38627b.a(new IronSourceError(i10, str), this);
            return;
        }
        if (this.f38630e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", k(), this.f38630e, Integer.valueOf(i10), str)));
        if (this.f38629d != null) {
            this.f38629d.f34530j.m(String.format("unexpected init failed, state - %s, error - %s, %s", this.f38630e, Integer.valueOf(i10), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NotNull AdapterErrorType adapterErrorType, int i10, String str) {
        long jA = C3531i5.a(this.f38638m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + jA + ", error = " + i10 + ", " + str));
        C3557jf c3557jf = this.f38639n;
        if (c3557jf != null) {
            c3557jf.e();
        }
        synchronized (this.f38642q) {
            h hVar = this.f38630e;
            if (hVar == h.LOADING) {
                a(adapterErrorType, i10, str, jA);
                a(h.FAILED);
                this.f38627b.a(new IronSourceError(i10, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                a(adapterErrorType, i10, str, jA);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f38637l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(a(String.format("ad expired for %s, state = %s", this.f38633h.f(), this.f38630e)));
                D0 d02 = this.f38629d;
                if (d02 != null) {
                    d02.f34530j.a(String.format("ad expired, state = %s", this.f38630e));
                }
                return;
            }
            ironLog.error(a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", k(), this.f38630e, Integer.valueOf(i10), str)));
            String str2 = String.format("unexpected load failed, state - %s, error - %s, %s", this.f38630e, Integer.valueOf(i10), str);
            if (this.f38629d != null) {
                if (v()) {
                    this.f38629d.f34530j.r(str2);
                } else if (this.f38626a.a() != IronSource.a.REWARDED_VIDEO || this.f38630e != h.SHOWING) {
                    this.f38629d.f34530j.o(str2);
                }
            }
        }
    }

    private void a(AdapterErrorType adapterErrorType, int i10, String str, long j10) {
        if (this.f38629d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (v()) {
                    this.f38629d.f34526f.b(j10, i10);
                    return;
                } else {
                    this.f38629d.f34526f.a(j10, i10);
                    return;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                if (v()) {
                    this.f38629d.f34526f.a(j10, i10, str);
                    return;
                } else {
                    this.f38629d.f34526f.a(j10, i10, str, false);
                    return;
                }
            }
            this.f38629d.f34526f.a(j10, i10, false);
        }
    }
}
