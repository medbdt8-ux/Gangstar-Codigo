package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.A3;
import com.ironsource.A5;
import com.ironsource.C3417ba;
import com.ironsource.C3454dd;
import com.ironsource.C3586la;
import com.ironsource.C3595m2;
import com.ironsource.C3631o2;
import com.ironsource.C3633o4;
import com.ironsource.C3774wa;
import com.ironsource.C3777wd;
import com.ironsource.C3818z3;
import com.ironsource.C3820z5;
import com.ironsource.CallableC3767w3;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3628o;
import com.ironsource.InterfaceC3757va;
import com.ironsource.InterfaceC3827zc;
import com.ironsource.Ke;
import com.ironsource.M7;
import com.ironsource.O5;
import com.ironsource.O7;
import com.ironsource.R1;
import com.ironsource.Rd;
import com.ironsource.Td;
import com.ironsource.Vd;
import com.ironsource.Wd;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class s extends m implements InterfaceC3757va, Wd, R1, O7, InterfaceC3827zc, InterfaceC3628o {
    private e A;
    private long B;
    private Boolean C;
    private final Object D;
    private O5 E;
    private final long F;
    private final M7.a G;
    private final M7 H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3774wa f38230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ConcurrentHashMap<String, C3595m2> f38231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, h.a> f38232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C3595m2 f38233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f38234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.ironsource.mediationsdk.e f38235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JSONObject f38236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Vd f38237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f38239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f38241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NetworkStateReceiver f38243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f38244s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ConcurrentHashMap<String, t> f38245t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Ke f38246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f38247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f38248w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f38249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f38250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f38251z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NetworkSettings f38252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Rd f38253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f38255d;

        a(NetworkSettings networkSettings, Rd rd2, String str, String str2) {
            this.f38252a = networkSettings;
            this.f38253b = rd2;
            this.f38254c = str;
            this.f38255d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.a(this.f38252a, this.f38253b, this.f38254c, this.f38255d);
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            s.this.j();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.d("makeAuction()");
            s.this.f38240o = new Date().getTime();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            s.this.b(map, arrayList, sb2, arrayList2);
            s.this.a(map, arrayList, sb2, arrayList2);
        }
    }

    class d implements C3818z3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f38259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f38260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f38261c;

        d(Map map, StringBuilder sb2, List list) {
            this.f38259a = map;
            this.f38260b = sb2;
            this.f38261c = list;
        }

        @Override // com.ironsource.C3818z3.b
        public void a(@NotNull List<A3> list, long j10, @NotNull List<String> list2) {
            s.this.c(A5.RV_COLLECT_TOKENS_COMPLETED, C3586la.a(new Object[][]{new Object[]{"duration", Long.valueOf(j10)}}));
            for (A3 a32 : list) {
                t tVar = (t) s.this.f38245t.get(a32.c());
                if (a32.a() != null) {
                    this.f38259a.put(a32.c(), a32.a());
                    StringBuilder sb2 = this.f38260b;
                    sb2.append(a32.d());
                    sb2.append(a32.c());
                    sb2.append(",");
                    if (tVar != null) {
                        tVar.a(A5.RV_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{"duration", Long.valueOf(a32.e())}});
                    }
                } else if (tVar != null) {
                    tVar.a(A5.RV_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{"duration", Long.valueOf(a32.e())}, new Object[]{"reason", a32.b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                t tVar2 = (t) s.this.f38245t.get(it.next());
                if (tVar2 != null) {
                    tVar2.a(A5.RV_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{"duration", Long.valueOf(j10)}});
                }
            }
            s.this.a((Map<String, Object>) this.f38259a, (List<String>) this.f38261c, this.f38260b.toString());
        }

        @Override // com.ironsource.C3818z3.b
        public void onFailure(String str) {
            s.this.c(A5.RV_COLLECT_TOKENS_FAILED, C3586la.a(new Object[][]{new Object[]{"reason", str}}));
            s.this.a((Map<String, Object>) this.f38259a, (List<String>) this.f38261c, this.f38260b.toString());
        }
    }

    private enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public s(List<NetworkSettings> list, Rd rd2, String str, String str2, HashSet<ImpressionDataListener> hashSet, C3417ba c3417ba) {
        super(hashSet, c3417ba);
        this.f38241p = "";
        this.f38244s = false;
        this.f38247v = 1;
        this.D = new Object();
        this.G = Ib.O().x();
        this.H = Ib.U().w();
        long time = new Date().getTime();
        c(A5.RV_MANAGER_INIT_STARTED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.LWS_RV_MANAGER_NAME}}));
        a(e.RV_STATE_INITIATING);
        this.C = null;
        this.f38249x = rd2.g();
        this.f38250y = rd2.j();
        this.f38248w = "";
        this.f38236k = null;
        C3631o2 c3631o2K = rd2.k();
        this.f38251z = false;
        this.f38230e = new C3774wa(rd2.k().f(), rd2.k().i());
        this.f38231f = new ConcurrentHashMap<>();
        this.f38232g = new ConcurrentHashMap<>();
        this.B = new Date().getTime();
        this.f38238m = c3631o2K.g() > 0;
        this.f38239n = c3631o2K.n();
        if (this.f38238m) {
            this.f38235j = new com.ironsource.mediationsdk.e(IronSource.a.REWARDED_VIDEO, c3631o2K, this);
        }
        this.f38237l = new Vd(c3631o2K, this);
        ConcurrentHashMap<String, t> concurrentHashMap = new ConcurrentHashMap<>();
        this.f38245t = concurrentHashMap;
        a(list, rd2, str, str2);
        this.f38234i = new h(list, c3631o2K.c());
        Ke ke = new Ke();
        this.f38246u = ke;
        ke.a(new ArrayList(concurrentHashMap.values()));
        this.E = new O5(rd2.c(), this);
        this.F = rd2.l();
        c(A5.RV_MANAGER_INIT_ENDED, C3586la.a(new Object[][]{new Object[]{"duration", Long.valueOf(new Date().getTime() - time)}}));
        a(c3631o2K.k());
    }

    private void a(List<NetworkSettings> list, Rd rd2, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next(), rd2, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(rd2.f(), rd2.o(), arrayList);
    }

    @Override // com.ironsource.InterfaceC3757va
    public void b(t tVar) {
        a(tVar, "onRewardedVideoAdStarted");
        C3777wd.a().c();
    }

    @Override // com.ironsource.InterfaceC3757va
    public void c(t tVar) {
        a(tVar, "onRewardedVideoAdClosed, mediation state: " + this.A.name());
        C3777wd.a().b(this.f38230e.a(tVar.u()));
        this.f38251z = false;
        boolean z10 = this.A == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            for (t tVar2 : this.f38230e.c()) {
                if (tVar2.y()) {
                    sb2.append(tVar2.c() + ";");
                }
            }
        }
        A5 a52 = A5.RV_INSTANCE_CLOSED;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("otherRVAvailable = ");
        sb3.append(sb2.length() > 0 ? "true|" + ((Object) sb2) : TJAdUnitConstants.String.FALSE);
        tVar.b(a52, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb3.toString()}});
        if (tVar.equals(this.f38230e.f())) {
            this.f38230e.a((t) null);
            if (this.A != e.RV_STATE_READY_TO_SHOW) {
                b(false);
            }
        }
    }

    @Override // com.ironsource.InterfaceC3757va
    public void e(t tVar) {
        a(tVar, "onRewardedVideoAdEnded");
        C3777wd.a().b();
    }

    @Override // com.ironsource.InterfaceC3757va
    public void f(t tVar) {
        this.f38230e.a(tVar);
        this.f38247v++;
        a(tVar, "onRewardedVideoAdOpened");
        if (this.f38238m) {
            C3595m2 c3595m2 = this.f38231f.get(tVar.c());
            if (c3595m2 != null) {
                C3774wa c3774wa = this.f38230e;
                c3774wa.a(c3774wa.d(), c3595m2.a(this.f38248w), c3595m2.d());
                this.f38235j.a(c3595m2, tVar.g(), this.f38233h, this.f38248w);
                this.f38232g.put(tVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
                a(c3595m2, this.f38248w);
            } else {
                String strC = tVar.c();
                c("onRewardedVideoAdOpened showing instance " + strC + " missing from waterfall");
                a(A5.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1011}, new Object[]{"reason", "Showing missing " + this.A}, new Object[]{IronSourceConstants.EVENTS_EXT1, strC}}));
            }
        }
        C3777wd.a().c(this.f38230e.a(tVar.u()));
        b(false);
        this.f38237l.c();
    }

    private List<C3595m2> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (t tVar : this.f38245t.values()) {
            if (!tVar.p() && !this.f38246u.b(tVar) && this.f38230e.b(tVar)) {
                copyOnWriteArrayList.add(new C3595m2(tVar.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private void h() {
        a(e.RV_STATE_NOT_LOADED);
        if (!this.f38251z) {
            b(false);
        }
        this.f38237l.a();
    }

    private void i() {
        if (this.f38230e.c().isEmpty()) {
            d("loadSmashes -  waterfall is empty");
            a(A5.TROUBLESHOOTING_RV_LOAD_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}}));
            h();
            return;
        }
        a(e.RV_STATE_LOADING_SMASHES);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f38230e.c().size() && i10 < this.f38249x; i11++) {
            t tVar = this.f38230e.c().get(i11);
            if (tVar.h()) {
                if (this.f38250y && tVar.p()) {
                    if (i10 != 0) {
                        String str = "Advanced Loading: Won't start loading bidder " + tVar.c() + " as a non bidder is being loaded";
                        d(str);
                        IronSourceUtils.i(str);
                        return;
                    }
                    String str2 = "Advanced Loading: Starting to load bidder " + tVar.c() + ". No other instances will be loaded at the same time.";
                    d(str2);
                    IronSourceUtils.i(str2);
                    g(tVar);
                    return;
                }
                g(tVar);
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        synchronized (this.D) {
            try {
                e eVar = this.A;
                e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
                if (eVar != eVar2) {
                    a(eVar2);
                    AsyncTask.execute(new c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() {
        a(g(), "fallback_" + System.currentTimeMillis(), this.f38236k);
    }

    @Override // com.ironsource.O7
    public boolean d() {
        if ((!this.f38244s || IronSourceUtils.g(ContextProvider.getInstance().getApplicationContext())) && this.A == e.RV_STATE_READY_TO_SHOW && !this.f38251z) {
            Iterator<t> it = this.f38230e.c().iterator();
            while (it.hasNext()) {
                if (it.next().A()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3757va
    public void b(t tVar, C3454dd c3454dd) {
        a(tVar, "onRewardedVideoAdClicked");
        C3777wd.a().a(c3454dd, this.f38230e.a(tVar.u()));
    }

    @Override // com.ironsource.Wd
    public void b() {
        d("onLoadTriggered: RV load was triggered in " + this.A + " state");
        a(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkSettings networkSettings, Rd rd2, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (abstractAdapterA != null) {
            t tVar = new t(str, str2, networkSettings, this, rd2.h(), abstractAdapterA, this.f38247v);
            this.f38245t.put(tVar.c(), tVar);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        for (t tVar : this.f38245t.values()) {
            if (!this.f38246u.b(tVar) && this.f38230e.b(tVar)) {
                if (tVar.p()) {
                    list2.add(new CallableC3767w3(tVar.g(), tVar.c(), null, tVar, null, null));
                } else {
                    list.add(tVar.c());
                    sb2.append(tVar.g() + tVar.c() + ",");
                }
            }
        }
    }

    private void g(t tVar) {
        String strK = this.f38231f.get(tVar.c()).k();
        JSONObject jSONObjectA = this.f38231f.get(tVar.c()).a();
        tVar.c(strK);
        tVar.a(strK, jSONObjectA);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0059 A[SYNTHETIC] */
    @Override // com.ironsource.InterfaceC3757va
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(com.ironsource.mediationsdk.t r11) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.s.d(com.ironsource.mediationsdk.t):void");
    }

    private void b(boolean z10) {
        a(z10, (Map<String, Object>) null);
    }

    private void b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    private void c(t tVar, C3454dd c3454dd) {
        d("showVideo()");
        this.f38246u.a(tVar);
        if (this.f38246u.b(tVar)) {
            tVar.B();
            IronSourceUtils.i(tVar.c() + " rewarded video is now session capped");
        }
        M7.a aVar = this.G;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String strC = c3454dd.c();
        IronSource.a aVar2 = IronSource.a.REWARDED_VIDEO;
        aVar.a(applicationContext, strC, aVar2);
        if (this.H.c(ContextProvider.getInstance().getApplicationContext(), c3454dd, aVar2)) {
            a(A5.RV_CAP_PLACEMENT);
        }
        this.E.a();
        tVar.a(c3454dd);
    }

    private void b(A5 a52) {
        a(a52, (Map<String, Object>) null, false, false);
    }

    private void b(A5 a52, Map<String, Object> map) {
        a(a52, map, true, true);
    }

    @Override // com.ironsource.O7
    public void a(Activity activity, C3454dd c3454dd) {
        synchronized (this.D) {
            try {
                if (c3454dd == null) {
                    a("showRewardedVideo error: empty default placement");
                    IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement");
                    C3777wd c3777wdA = C3777wd.a();
                    C3774wa c3774wa = this.f38230e;
                    c3777wdA.a(ironSourceError, c3774wa.a(c3774wa.d()));
                    a(A5.RV_CALLBACK_SHOW_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1021}, new Object[]{"reason", "showRewardedVideo error: empty default placement"}}), false, true);
                    return;
                }
                this.f38248w = c3454dd.c();
                b("showRewardedVideo(" + c3454dd + ")");
                t tVar = null;
                b(A5.RV_API_SHOW_CALLED, activity != null ? C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}}) : null);
                if (this.f38251z) {
                    a("showRewardedVideo error: can't show ad while an ad is already showing");
                    IronSourceError ironSourceError2 = new IronSourceError(1022, "showRewardedVideo error: can't show ad while an ad is already showing");
                    C3777wd c3777wdA2 = C3777wd.a();
                    C3774wa c3774wa2 = this.f38230e;
                    c3777wdA2.a(ironSourceError2, c3774wa2.a(c3774wa2.d()));
                    b(A5.RV_CALLBACK_SHOW_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1022}, new Object[]{"reason", "showRewardedVideo error: can't show ad while an ad is already showing"}}));
                    return;
                }
                if (this.A != e.RV_STATE_READY_TO_SHOW) {
                    a("showRewardedVideo error: show called while no ads are available");
                    IronSourceError ironSourceError3 = new IronSourceError(1023, "showRewardedVideo error: show called while no ads are available");
                    C3777wd c3777wdA3 = C3777wd.a();
                    C3774wa c3774wa3 = this.f38230e;
                    c3777wdA3.a(ironSourceError3, c3774wa3.a(c3774wa3.d()));
                    b(A5.RV_CALLBACK_SHOW_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1023}, new Object[]{"reason", "showRewardedVideo error: show called while no ads are available"}}));
                    return;
                }
                if (this.H.c(ContextProvider.getInstance().getApplicationContext(), c3454dd, IronSource.a.REWARDED_VIDEO)) {
                    String str = "showRewardedVideo error: placement " + this.f38248w + " is capped";
                    a(str);
                    IronSourceError ironSourceError4 = new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, str);
                    C3777wd c3777wdA4 = C3777wd.a();
                    C3774wa c3774wa4 = this.f38230e;
                    c3777wdA4.a(ironSourceError4, c3774wa4.a(c3774wa4.d()));
                    b(A5.RV_CALLBACK_SHOW_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_PLACEMENT_CAPPED)}, new Object[]{"reason", str}}));
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                Iterator<t> it = this.f38230e.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    t next = it.next();
                    if (next.A()) {
                        this.f38251z = true;
                        next.b(true);
                        a(e.RV_STATE_NOT_LOADED);
                        tVar = next;
                        break;
                    }
                    if (next.e() != null) {
                        stringBuffer.append(next.c() + CertificateUtil.DELIMITER + next.e() + ",");
                    }
                    next.b(false);
                }
                if (tVar == null) {
                    d("showRewardedVideo(): No ads to show");
                    C3777wd c3777wdA5 = C3777wd.a();
                    IronSourceError ironSourceErrorBuildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                    C3774wa c3774wa5 = this.f38230e;
                    c3777wdA5.a(ironSourceErrorBuildNoAdsToShowError, c3774wa5.a(c3774wa5.d()));
                    HashMap map = new HashMap();
                    map.put(IronSourceConstants.EVENTS_ERROR_CODE, 509);
                    map.put("reason", "showRewardedVideo(): No ads to show");
                    if (stringBuffer.length() != 0) {
                        map.put(IronSourceConstants.EVENTS_EXT1, stringBuffer.toString());
                    }
                    b(A5.RV_CALLBACK_SHOW_FAILED, map);
                    this.f38237l.b();
                    return;
                }
                c(tVar, c3454dd);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean c(A5 a52) {
        return a52 == A5.RV_BUSINESS_MEDIATION_LOAD_SUCCESS || a52 == A5.RV_AUCTION_SUCCESS || a52 == A5.RV_AUCTION_FAILED || a52 == A5.RV_AD_UNIT_CAPPED;
    }

    private void c(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(A5 a52, Map<String, Object> map) {
        a(a52, map, false, false);
    }

    private boolean c(boolean z10) {
        Boolean bool = this.C;
        if (bool == null) {
            return false;
        }
        return (z10 && !bool.booleanValue() && d()) || (!z10 && this.C.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 0);
    }

    @Override // com.ironsource.InterfaceC3757va
    public void a(t tVar) {
        synchronized (this.D) {
            try {
                a(tVar, "onLoadSuccess mState=" + this.A);
                if (tVar.u() == this.f38230e.d() && this.A != e.RV_STATE_AUCTION_IN_PROGRESS) {
                    this.f38232g.put(tVar.c(), h.a.ISAuctionPerformanceLoadedSuccessfully);
                    e eVar = this.A;
                    e eVar2 = e.RV_STATE_LOADING_SMASHES;
                    if (eVar == eVar2) {
                        a(e.RV_STATE_READY_TO_SHOW);
                        a(A5.RV_BUSINESS_MEDIATION_LOAD_SUCCESS, C3586la.a(new Object[][]{new Object[]{"duration", Long.valueOf(new Date().getTime() - this.f38240o)}}));
                        this.E.a(0L);
                        if (this.f38238m) {
                            C3595m2 c3595m2 = this.f38231f.get(tVar.c());
                            if (c3595m2 != null) {
                                C3774wa c3774wa = this.f38230e;
                                c3774wa.a(c3774wa.d(), c3595m2.a(""), c3595m2.d());
                                this.f38235j.a(c3595m2, tVar.g(), this.f38233h);
                                this.f38235j.a(this.f38230e.c(), this.f38231f, tVar.g(), this.f38233h, c3595m2);
                            } else {
                                String strC = tVar.c();
                                c("onLoadSuccess winner instance " + strC + " missing from waterfall. auctionId: " + tVar.u() + " and the current id is " + this.f38230e.d());
                                A5 a52 = A5.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR;
                                Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 1010};
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Loaded missing ");
                                sb2.append(eVar2);
                                a(a52, C3586la.a(new Object[][]{objArr, new Object[]{"reason", sb2.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, strC}}));
                            }
                        }
                        b(true);
                    }
                    return;
                }
                d("onLoadSuccess was invoked with auctionId: " + tVar.u() + " and the current id is " + this.f38230e.d());
                tVar.a(A5.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 2}, new Object[]{"reason", "onLoadSuccess wrong auction ID " + this.A}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.InterfaceC3757va
    public void a(IronSourceError ironSourceError, t tVar) {
        C3595m2 c3595m2;
        if (this.f38238m && (c3595m2 = this.f38231f.get(tVar.c())) != null) {
            C3774wa c3774wa = this.f38230e;
            c3774wa.a(c3774wa.d(), c3595m2.a(this.f38248w), c3595m2.d());
        }
        a(tVar, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.f38251z = false;
        b(A5.RV_CALLBACK_SHOW_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}}));
        C3777wd.a().a(ironSourceError, this.f38230e.a(tVar.u()));
        this.f38232g.put(tVar.c(), h.a.ISAuctionPerformanceFailedToShow);
        if (this.A != e.RV_STATE_READY_TO_SHOW) {
            b(false);
        }
        this.f38237l.b();
    }

    @Override // com.ironsource.InterfaceC3757va
    public void a(t tVar, C3454dd c3454dd) {
        a(tVar, "onRewardedVideoAdRewarded");
        C3777wd.a().b(c3454dd, this.f38230e.a(tVar.u()));
    }

    @Override // com.ironsource.R1
    public void a(List<C3595m2> list, String str, C3595m2 c3595m2, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        d("makeAuction(): success");
        this.f38233h = c3595m2;
        this.f38242q = i10;
        this.f38236k = jSONObject;
        this.f38241p = "";
        if (!TextUtils.isEmpty(str2)) {
            a(A5.TROUBLESHOOTING_AUCTION_SUCCESSFUL_RECOVERY_ERROR, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i11)}, new Object[]{"reason", str2}}));
        }
        IronSource.a aVar = IronSource.a.REWARDED_VIDEO;
        a(jSONObject2, aVar);
        if (this.f38132b.a(aVar)) {
            a(A5.RV_AD_UNIT_CAPPED, C3586la.a(new Object[][]{new Object[]{"auctionId", str}}));
            h();
        } else {
            a(list, str, this.f38236k);
            a(A5.RV_AUCTION_SUCCESS, C3586la.a(new Object[][]{new Object[]{"duration", Long.valueOf(j10)}}));
            i();
        }
    }

    @Override // com.ironsource.R1
    public void a(int i10, String str, int i11, String str2, long j10) {
        String str3 = "Auction failed (error " + i10 + " - " + str + ")";
        d(str3);
        IronSourceUtils.i("RV: " + str3);
        this.f38242q = i11;
        this.f38241p = str2;
        this.f38236k = null;
        if (this.f38239n) {
            d("Moving to fallback waterfall");
            k();
        }
        if (TextUtils.isEmpty(str)) {
            a(A5.RV_AUCTION_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i10)}, new Object[]{"duration", Long.valueOf(j10)}}));
        } else {
            a(A5.RV_AUCTION_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i10)}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(j10)}}));
        }
        i();
    }

    private void a(long j10) {
        if (this.f38246u.a()) {
            d("all smashes are capped");
            a(A5.TROUBLESHOOTING_RV_LOAD_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80001}, new Object[]{"reason", "all smashes are capped"}}));
            h();
            return;
        }
        a(IronSource.a.REWARDED_VIDEO);
        if (this.f38238m) {
            if (!this.f38232g.isEmpty()) {
                this.f38234i.a(this.f38232g);
                this.f38232g.clear();
            }
            new Timer().schedule(new b(), j10);
            return;
        }
        d("auction fallback flow starting");
        k();
        if (this.f38230e.c().isEmpty()) {
            d("loadSmashes -  waterfall is empty");
            a(A5.TROUBLESHOOTING_RV_LOAD_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}}));
            h();
        } else {
            b(A5.RV_BUSINESS_MEDIATION_LOAD);
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2.toString());
            return;
        }
        C3818z3 c3818z3 = new C3818z3();
        d dVar = new d(map, sb2, list);
        b(A5.RV_COLLECT_TOKENS);
        c3818z3.a(list2, dVar, this.F, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            c(A5.RV_AUCTION_FAILED, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{"duration", 0}}));
            d("makeAuction() failed - No candidates available for auctioning");
            h();
            return;
        }
        d("makeAuction() - request waterfall is: " + str);
        b(A5.RV_BUSINESS_MEDIATION_LOAD);
        b(A5.RV_AUCTION_REQUEST);
        c(A5.RV_AUCTION_REQUEST_WATERFALL, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str.toString()}}));
        this.f38235j.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f38234i, this.f38247v, this.f38133c);
    }

    private void a(List<C3595m2> list, String str, JSONObject jSONObject) {
        this.f38231f.clear();
        this.f38232g.clear();
        CopyOnWriteArrayList<t> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        for (C3595m2 c3595m2 : list) {
            sb2.append(a(c3595m2) + ",");
            t tVar = this.f38245t.get(c3595m2.c());
            if (tVar != null) {
                AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(tVar.f37773b.h());
                if (abstractAdapterA != null) {
                    t tVar2 = new t(tVar, this, abstractAdapterA, this.f38247v, str, jSONObject, this.f38242q, this.f38241p);
                    tVar2.a(true);
                    copyOnWriteArrayList.add(tVar2);
                    this.f38231f.put(tVar2.c(), c3595m2);
                    this.f38232g.put(c3595m2.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                }
            } else {
                d("updateWaterfall() - could not find matching smash for auction response item " + c3595m2.c());
            }
        }
        this.f38230e.a(copyOnWriteArrayList, str);
        if (this.f38230e.a()) {
            a(A5.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, C3586la.a(new Object[][]{new Object[]{"reason", "waterfalls hold too many with size=" + this.f38230e.e()}}));
        }
        d("updateWaterfall() - next waterfall is " + sb2.toString());
        if (sb2.length() == 0) {
            d("Updated waterfall is empty");
        }
        a(A5.RV_AUCTION_RESPONSE_WATERFALL, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}}));
    }

    private String a(C3595m2 c3595m2) {
        String string;
        t tVar = this.f38245t.get(c3595m2.c());
        if (tVar != null) {
            string = Integer.toString(tVar.g());
        } else {
            string = TextUtils.isEmpty(c3595m2.k()) ? "1" : "2";
        }
        return string + c3595m2.c();
    }

    private void a(e eVar) {
        d("current state=" + this.A + ", new state=" + eVar);
        this.A = eVar;
    }

    private void a(boolean z10, Map<String, Object> map) {
        A5 a52;
        synchronized (this.D) {
            try {
                Boolean bool = this.C;
                if (bool == null || bool.booleanValue() != z10) {
                    this.C = Boolean.valueOf(z10);
                    long time = new Date().getTime() - this.B;
                    this.B = new Date().getTime();
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    map.put("duration", Long.valueOf(time));
                    if (z10) {
                        a52 = A5.RV_CALLBACK_AVAILABILITY_TRUE;
                    } else {
                        a52 = A5.RV_CALLBACK_AVAILABILITY_FALSE;
                    }
                    a(a52, map);
                    C3777wd c3777wdA = C3777wd.a();
                    C3774wa c3774wa = this.f38230e;
                    c3777wdA.a(z10, c3774wa.a(c3774wa.d()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(t tVar, String str) {
        String str2 = tVar.c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    private void a(A5 a52, Map<String, Object> map) {
        a(a52, map, false, true);
    }

    private void a(A5 a52) {
        a(a52, (Map<String, Object>) null, true, true);
    }

    private void a(A5 a52, Map<String, Object> map, boolean z10, boolean z11) {
        HashMap map2 = new HashMap();
        map2.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        map2.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 2);
        if (z11 && !TextUtils.isEmpty(this.f38230e.d())) {
            map2.put("auctionId", this.f38230e.d());
        }
        JSONObject jSONObject = this.f38236k;
        if (jSONObject != null && jSONObject.length() > 0) {
            map2.put("genericParams", this.f38236k);
        }
        if (z10 && !TextUtils.isEmpty(this.f38248w)) {
            map2.put("placement", this.f38248w);
        }
        if (c(a52)) {
            Td.i().a(map2, this.f38242q, this.f38241p);
        }
        map2.put("sessionDepth", Integer.valueOf(this.f38247v));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    map2.putAll(map);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e10), 3);
            }
        }
        Td.i().a(new C3820z5(a52, new JSONObject(map2)));
    }

    @Override // com.ironsource.InterfaceC3628o
    public void a() {
        a(e.RV_STATE_NOT_LOADED);
        a(false, C3586la.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS)}, new Object[]{"reason", "loaded ads are expired"}}));
        a(0L);
    }

    @Override // com.ironsource.InterfaceC3827zc
    public void a(boolean z10) {
        if (this.f38244s) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Network Availability Changed To: " + z10, 0);
            if (c(z10)) {
                b(z10);
            }
        }
    }

    @Override // com.ironsource.O7
    public void a(Context context, boolean z10) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager Should Track Network State: " + z10, 0);
        try {
            this.f38244s = z10;
            if (z10) {
                if (this.f38243r == null) {
                    this.f38243r = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f38243r, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f38243r != null) {
                context.getApplicationContext().unregisterReceiver(this.f38243r);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e10.getMessage());
        }
    }
}
