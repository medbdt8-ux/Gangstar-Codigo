package com.ironsource.mediationsdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.A3;
import com.ironsource.A5;
import com.ironsource.B3;
import com.ironsource.C3417ba;
import com.ironsource.C3495g3;
import com.ironsource.C3531i5;
import com.ironsource.C3595m2;
import com.ironsource.C3633o4;
import com.ironsource.C3715t2;
import com.ironsource.C3741ub;
import com.ironsource.C3818z3;
import com.ironsource.C3820z5;
import com.ironsource.CallableC3767w3;
import com.ironsource.G9;
import com.ironsource.H7;
import com.ironsource.I7;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3642od;
import com.ironsource.M7;
import com.ironsource.M8;
import com.ironsource.Mf;
import com.ironsource.R1;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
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
public class y extends m implements InterfaceC3642od, R1 {
    private ConcurrentHashMap<String, h.a> A;
    private long B;
    private final Object C;
    private C3531i5 D;
    private boolean E;
    private final long F;
    private final Runnable G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M8 f38379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final M8.a f38380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final M7 f38381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final M7.a f38382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k f38383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f38384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C3741ub f38385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f38386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C3495g3 f38387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private z f38389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ConcurrentHashMap<String, z> f38391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CopyOnWriteArrayList<z> f38392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f38393s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private JSONObject f38394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f38395u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f38396v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.ironsource.mediationsdk.e f38397w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C3595m2 f38398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.ironsource.mediationsdk.h f38399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ConcurrentHashMap<String, C3595m2> f38400z;

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                y yVar = y.this;
                if (yVar.f38386l == null) {
                    IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                    y.this.a(A5.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL)}});
                } else {
                    if (yVar.o()) {
                        y.this.v();
                        return;
                    }
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    y.this.a(A5.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 613}});
                    y.this.f38385k.a(TimeUnit.SECONDS.toMillis(r0.f38383i.f()));
                }
            } catch (Throwable th) {
                C3633o4.d().a(th);
                y.this.a(A5.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, new Object[][]{new Object[]{"reason", th.getMessage()}});
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.w();
            if (y.this.y()) {
                return;
            }
            y.this.a(A5.BN_AUCTION_REQUEST);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            y.this.b(map, arrayList, sb2, arrayList2);
            y.this.a(map, arrayList, sb2, arrayList2);
        }
    }

    class e implements C3818z3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f38408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f38409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f38410c;

        e(Map map, StringBuilder sb2, List list) {
            this.f38408a = map;
            this.f38409b = sb2;
            this.f38410c = list;
        }

        @Override // com.ironsource.C3818z3.b
        public void a(@NotNull List<A3> list, long j10, @NotNull List<String> list2) {
            y.this.a(A5.BN_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{"duration", Long.valueOf(j10)}});
            for (A3 a32 : list) {
                if (a32.a() != null) {
                    this.f38408a.put(a32.c(), a32.a());
                    StringBuilder sb2 = this.f38409b;
                    sb2.append(a32.d());
                    sb2.append(a32.c());
                    sb2.append(",");
                    ((z) y.this.f38391q.get(a32.c())).a(A5.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{"duration", Long.valueOf(a32.e())}});
                } else {
                    ((z) y.this.f38391q.get(a32.c())).a(A5.BN_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{"duration", Long.valueOf(a32.e())}, new Object[]{"reason", a32.b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                ((z) y.this.f38391q.get(it.next())).a(A5.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{"duration", Long.valueOf(j10)}});
            }
            y.this.a((Map<String, Object>) this.f38408a, (List<String>) this.f38410c, this.f38409b);
        }

        @Override // com.ironsource.C3818z3.b
        public void onFailure(String str) {
            y.this.a(A5.BN_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{"duration", str}});
            y.this.a((Map<String, Object>) this.f38408a, (List<String>) this.f38410c, this.f38409b);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NetworkSettings f38412a;

        f(NetworkSettings networkSettings) {
            this.f38412a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.a(this.f38412a);
        }
    }

    class g implements B3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f38414a;

        g(z zVar) {
            this.f38414a = zVar;
        }

        @Override // com.ironsource.B3
        public void a() {
            this.f38414a.D();
        }
    }

    class h extends TimerTask {
        h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            y.this.u();
        }
    }

    enum i {
        NONE,
        READY_TO_LOAD,
        STARTED_LOADING,
        FIRST_AUCTION,
        AUCTION,
        LOADING,
        RELOADING,
        LOADED
    }

    public y(List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, C3417ba c3417ba) {
        this(Ib.U(), Ib.O(), list, kVar, hashSet, c3417ba);
    }

    private boolean a(i iVar, i iVar2) {
        boolean z10;
        synchronized (this.C) {
            try {
                if (this.f38384j == iVar) {
                    IronLog.INTERNAL.verbose("set state from '" + this.f38384j + "' to '" + iVar2 + "'");
                    this.f38384j = iVar2;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("current state = " + this.f38384j);
        if (!a(i.STARTED_LOADING, this.f38383i.j() ? z10 ? i.AUCTION : i.FIRST_AUCTION : z10 ? i.RELOADING : i.LOADING)) {
            ironLog.error("wrong state - " + this.f38384j);
            return;
        }
        this.D = new C3531i5();
        this.f38393s = "";
        this.f38394t = null;
        this.f38388n = 0;
        this.f38390p = this.f38379e.a(IronSource.a.BANNER);
        if (z10) {
            a(A5.BN_RELOAD);
        } else {
            a(A5.BN_LOAD);
        }
        if (this.f38383i.j()) {
            u();
        } else {
            x();
            t();
        }
    }

    private void f(z zVar) {
        String strK;
        q qVar = this.f38386l;
        if (qVar == null || qVar.b()) {
            return;
        }
        q qVarC = null;
        if (zVar.p()) {
            strK = this.f38400z.get(zVar.c()).k();
            zVar.c(strK);
        } else {
            strK = null;
        }
        JSONObject jSONObjectA = this.f38400z.get(zVar.c()).a();
        try {
            qVarC = this.f38386l.c();
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.verbose("Failed to make copy of banner layout: " + e10.getMessage());
        }
        zVar.a(qVarC, this.f38387m, strK, jSONObjectA);
    }

    @Override // com.ironsource.InterfaceC3642od
    public void c(z zVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(zVar.f());
        if (g()) {
            C3715t2.a().f(this.f38134d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(A5.BN_CALLBACK_PRESENT_SCREEN, objArr, zVar.n());
    }

    @Override // com.ironsource.InterfaceC3642od
    public void e(z zVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(zVar.f());
        if (g()) {
            C3715t2.a().e(this.f38134d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(A5.BN_CALLBACK_DISMISS_SCREEN, objArr, zVar.n());
    }

    private boolean g() {
        q qVar = this.f38386l;
        return (qVar == null || qVar.b()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f38389o != null) {
            IronLog.INTERNAL.verbose("mActiveSmash = " + this.f38389o.f());
            this.f38389o.t();
            this.f38389o = null;
        }
    }

    private List<C3595m2> i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (z zVar : this.f38391q.values()) {
            if (!zVar.p() && !this.f38381g.c(ContextProvider.getInstance().getApplicationContext(), this.f38387m, IronSource.a.BANNER)) {
                copyOnWriteArrayList.add(new C3595m2(zVar.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private ISBannerSize j() {
        q qVar = this.f38386l;
        if (qVar == null || qVar.getSize() == null) {
            return null;
        }
        return this.f38386l.getSize().isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? ISBannerSize.f37779f : ISBannerSize.BANNER : this.f38386l.getSize();
    }

    private ISBannerSize k() {
        q qVar = this.f38386l;
        if (qVar != null) {
            return qVar.getSize();
        }
        return null;
    }

    private String l() {
        C3495g3 c3495g3 = this.f38387m;
        return c3495g3 != null ? c3495g3.c() : "";
    }

    private void m() {
        String str = this.f38392r.isEmpty() ? "Empty waterfall" : "Mediation No fill";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("errorReason = " + str);
        g((z) null);
        i iVar = i.LOADING;
        i iVar2 = i.READY_TO_LOAD;
        if (a(iVar, iVar2)) {
            a(A5.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 606}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(C3531i5.a(this.D))}});
            n.a().b(IronSource.a.BANNER, new IronSourceError(606, str));
        } else if (a(i.RELOADING, i.LOADED)) {
            a(A5.BN_CALLBACK_RELOAD_ERROR, new Object[][]{new Object[]{"duration", Long.valueOf(C3531i5.a(this.D))}});
            n.a().b(IronSource.a.BANNER, new IronSourceError(606, str));
            this.f38385k.a(TimeUnit.SECONDS.toMillis(this.f38383i.f()));
        } else {
            a(iVar2);
            ironLog.error("wrong state = " + this.f38384j);
        }
    }

    private void n() {
        String strL = l();
        M7.a aVar = this.f38382h;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSource.a aVar2 = IronSource.a.BANNER;
        aVar.a(applicationContext, strL, aVar2);
        if (this.f38381g.c(ContextProvider.getInstance().getApplicationContext(), this.f38387m, aVar2)) {
            a(A5.BN_PLACEMENT_CAPPED);
        }
    }

    private boolean p() {
        i iVar = this.f38384j;
        return iVar == i.RELOADING || iVar == i.AUCTION;
    }

    private boolean q() {
        boolean z10;
        synchronized (this.C) {
            z10 = this.f38384j == i.LOADED;
        }
        return z10;
    }

    private boolean r() {
        boolean z10;
        synchronized (this.C) {
            try {
                i iVar = this.f38384j;
                z10 = iVar == i.FIRST_AUCTION || iVar == i.AUCTION;
            } finally {
            }
        }
        return z10;
    }

    private boolean s() {
        boolean z10;
        synchronized (this.C) {
            try {
                i iVar = this.f38384j;
                z10 = iVar == i.LOADING || iVar == i.RELOADING;
            } finally {
            }
        }
        return z10;
    }

    private void t() {
        try {
            for (int i10 = this.f38388n; i10 < this.f38392r.size(); i10++) {
                z zVar = this.f38392r.get(i10);
                if (zVar.h()) {
                    IronLog.INTERNAL.verbose("loading smash - " + zVar.f());
                    this.f38388n = i10 + 1;
                    f(zVar);
                    return;
                }
            }
            m();
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            a(A5.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, "loadNextSmash"}, new Object[]{"reason", Log.getStackTraceString(e10)}});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("");
        if (a(i.LOADED, i.STARTED_LOADING)) {
            b(true);
            return;
        }
        ironLog.error("wrong state = " + this.f38384j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (this.A.isEmpty()) {
            return;
        }
        this.f38399y.a(this.A);
        this.A.clear();
    }

    private void x() {
        List<C3595m2> listI = i();
        this.f38393s = e();
        a(listI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y() {
        long jA = l.a(this.B, this.f38383i.h());
        if (jA <= 0) {
            return false;
        }
        IronLog.INTERNAL.verbose("waiting before auction - timeToWaitBeforeAuction = " + jA);
        new Timer().schedule(new h(), jA);
        return true;
    }

    @Override // com.ironsource.InterfaceC3642od
    public void d(z zVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(zVar.f());
        if (g()) {
            C3715t2.a().b(this.f38134d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(A5.BN_CALLBACK_CLICK, objArr, zVar.n());
    }

    public boolean o() {
        if (!this.f38386l.isShown()) {
            IronLog.INTERNAL.verbose("banner or one of its parents are INVISIBLE or GONE");
            return false;
        }
        if (!this.f38386l.hasWindowFocus()) {
            IronLog.INTERNAL.verbose("banner has no window focus");
            return false;
        }
        boolean globalVisibleRect = this.f38386l.getGlobalVisibleRect(new Rect());
        IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
        return globalVisibleRect;
    }

    public void g(z zVar) {
        for (z zVar2 : this.f38392r) {
            if (!zVar2.equals(zVar)) {
                zVar2.q();
            }
        }
    }

    y(I7 i72, H7 h72, List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, C3417ba c3417ba) {
        super(hashSet, c3417ba);
        this.f38384j = i.NONE;
        this.f38395u = "";
        this.C = new Object();
        this.E = false;
        c cVar = new c();
        this.G = cVar;
        M8 m8S = i72.s();
        this.f38379e = m8S;
        this.f38380f = h72.h();
        this.f38381g = i72.w();
        this.f38382h = h72.x();
        long time = new Date().getTime();
        a(A5.BN_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_BN_MANAGER_NAME}});
        IronLog.INTERNAL.verbose("isAuctionEnabled = " + kVar.j());
        this.f38383i = kVar;
        this.f38391q = new ConcurrentHashMap<>();
        this.f38392r = new CopyOnWriteArrayList<>();
        this.f38400z = new ConcurrentHashMap<>();
        this.A = new ConcurrentHashMap<>();
        IronSource.a aVar = IronSource.a.BANNER;
        this.f38390p = m8S.a(aVar);
        n.a().a(aVar, this.f38383i.d());
        if (this.f38383i.j()) {
            this.f38397w = new com.ironsource.mediationsdk.e(aVar, this.f38383i.b(), this);
        }
        this.f38399y = new com.ironsource.mediationsdk.h(list, this.f38383i.b().c());
        a(list, kVar);
        this.B = new Date().getTime();
        a(i.READY_TO_LOAD);
        this.F = kVar.g();
        this.f38385k = new C3741ub(cVar, com.ironsource.lifecycle.b.d(), new Mf());
        a(A5.BN_MANAGER_INIT_ENDED, new Object[][]{new Object[]{"duration", Long.valueOf(new Date().getTime() - time)}});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i iVar) {
        IronLog.INTERNAL.verbose("from '" + this.f38384j + "' to '" + iVar + "'");
        synchronized (this.C) {
            this.f38384j = iVar;
        }
    }

    class b implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f38404a;

        b(q qVar) {
            this.f38404a = qVar;
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a() {
            IronLog.INTERNAL.verbose("destroying banner");
            y.this.f38385k.b();
            y yVar = y.this;
            z zVar = yVar.f38389o;
            y.this.a(A5.BN_DESTROY, (Object[][]) null, zVar != null ? zVar.n() : yVar.f38390p);
            y.this.h();
            this.f38404a.a();
            y yVar2 = y.this;
            yVar2.f38386l = null;
            yVar2.f38387m = null;
            yVar2.a(i.READY_TO_LOAD);
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a(String str) {
            IronLog.API.error("destroy banner failed - errorMessage = " + str);
        }
    }

    public void a(q qVar, C3495g3 c3495g3) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        IronSource.a aVar = IronSource.a.BANNER;
        a(aVar);
        f();
        if (a(i.READY_TO_LOAD, i.STARTED_LOADING)) {
            if (!n.a().b(aVar)) {
                l.a(qVar, c3495g3, new a(c3495g3, qVar));
                return;
            } else {
                ironLog.verbose("can't load banner - already has pending invocation");
                return;
            }
        }
        IronLog.API.error("can't load banner - loadBanner already called and still in progress");
    }

    class a implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3495g3 f38401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f38402b;

        a(C3495g3 c3495g3, q qVar) {
            this.f38401a = c3495g3;
            this.f38402b = qVar;
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("placement = " + this.f38401a.c());
            l.b(this.f38402b);
            y yVar = y.this;
            yVar.f38386l = this.f38402b;
            yVar.f38387m = this.f38401a;
            M7 m72 = yVar.f38381g;
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            C3495g3 c3495g3 = this.f38401a;
            IronSource.a aVar = IronSource.a.BANNER;
            if (!m72.c(applicationContext, c3495g3, aVar)) {
                y.this.b(false);
                return;
            }
            ironLog.verbose("placement is capped");
            n.a().b(aVar, new IronSourceError(604, "placement " + this.f38401a.c() + " is capped"));
            y.this.a(A5.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 604}});
            y.this.a(i.READY_TO_LOAD);
        }

        @Override // com.ironsource.mediationsdk.l.b
        public void a(String str) {
            IronLog.API.error("can't load banner - errorMessage = " + str);
        }
    }

    @Override // com.ironsource.InterfaceC3642od
    public void b(z zVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(zVar.f());
        if (g()) {
            C3715t2.a().c(this.f38134d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(A5.BN_CALLBACK_LEAVE_APP, objArr, zVar.n());
    }

    public void a(q qVar) {
        IronLog.INTERNAL.verbose();
        l.a(qVar, new b(qVar));
    }

    @Override // com.ironsource.R1
    public void a(List<C3595m2> list, String str, C3595m2 c3595m2, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        i iVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auctionId = " + str);
        if (r()) {
            this.f38395u = "";
            this.f38393s = str;
            this.f38396v = i10;
            this.f38398x = c3595m2;
            this.f38394t = jSONObject;
            if (!TextUtils.isEmpty(str2)) {
                a(A5.TROUBLESHOOTING_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i11)}, new Object[]{"reason", str2}});
            }
            IronSource.a aVar = IronSource.a.BANNER;
            a(jSONObject2, aVar);
            if (this.f38132b.a(aVar)) {
                a(A5.BN_AD_UNIT_CAPPED, new Object[][]{new Object[]{"auctionId", str}});
                i iVar2 = this.f38384j;
                a(i.READY_TO_LOAD);
                if (iVar2 == i.FIRST_AUCTION) {
                    n.a().b(aVar, new IronSourceError(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped"));
                    return;
                }
                return;
            }
            a(A5.BN_AUCTION_SUCCESS, new Object[][]{new Object[]{"duration", Long.valueOf(j10)}});
            if (this.f38384j == i.FIRST_AUCTION) {
                iVar = i.LOADING;
            } else {
                iVar = i.RELOADING;
            }
            a(iVar);
            a(A5.BN_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, a(list)}});
            t();
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f38384j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        if (this.f38381g.c(ContextProvider.getInstance().getApplicationContext(), this.f38387m, IronSource.a.BANNER)) {
            return;
        }
        for (z zVar : this.f38391q.values()) {
            AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(zVar.f37775d, IronSource.a.BANNER, null, this.f38386l);
            if (zVar.p()) {
                list2.add(new CallableC3767w3(zVar.g(), zVar.c(), adDataCreateAdDataForNetworkAdapter, zVar, null, null));
            } else if (!zVar.p()) {
                list.add(zVar.c());
                sb2.append(zVar.g() + zVar.c() + ",");
            }
        }
    }

    private void b(z zVar, View view, FrameLayout.LayoutParams layoutParams) {
        if (this.f38386l != null) {
            zVar.E();
            l.a(this.f38386l, view, layoutParams, new g(zVar));
        }
    }

    private String b(C3595m2 c3595m2) {
        z zVar = this.f38391q.get(c3595m2.c());
        String str = "1";
        if (zVar == null ? !TextUtils.isEmpty(c3595m2.k()) : zVar.p()) {
            str = "2";
        }
        return str + c3595m2.c();
    }

    private boolean b(A5 a52) {
        return a52 == A5.BN_CALLBACK_RELOAD_ERROR || a52 == A5.BN_CALLBACK_LOAD_SUCCESS || a52 == A5.BN_CALLBACK_LOAD_ERROR || a52 == A5.BN_CALLBACK_RELOAD_SUCCESS || a52 == A5.BN_CALLBACK_SHOW || a52 == A5.BN_CALLBACK_CLICK || a52 == A5.BN_CALLBACK_LEAVE_APP || a52 == A5.BN_AUCTION_FAILED || a52 == A5.BN_AUCTION_SUCCESS || a52 == A5.BN_AD_UNIT_CAPPED;
    }

    @Override // com.ironsource.R1
    public void a(int i10, String str, int i11, String str2, long j10) {
        i iVar;
        String str3 = "Auction failed (error " + i10 + " - " + str + ")";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(str3);
        IronSourceUtils.i("BN: " + str3);
        if (r()) {
            this.f38395u = str2;
            this.f38396v = i11;
            this.f38394t = null;
            if (this.f38383i.b().n()) {
                ironLog.verbose("Moving to fallback waterfall");
                x();
            }
            a(A5.BN_AUCTION_FAILED, new Object[][]{new Object[]{"duration", Long.valueOf(j10)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i10)}, new Object[]{"reason", str}});
            if (this.f38384j == i.FIRST_AUCTION) {
                iVar = i.LOADING;
            } else {
                iVar = i.RELOADING;
            }
            a(iVar);
            t();
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f38384j);
    }

    @Override // com.ironsource.InterfaceC3642od
    public void a(z zVar, View view, FrameLayout.LayoutParams layoutParams) {
        Object[][] objArr;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + zVar.f());
        if (zVar.x() != this.f38393s) {
            ironLog.error("invoked with auctionId: " + zVar.x() + " and the current id is " + this.f38393s);
            zVar.a(A5.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 2}, new Object[]{"reason", "Wrong auction id " + zVar.x() + " State - " + this.f38384j}, new Object[]{IronSourceConstants.EVENTS_EXT1, zVar.c()}});
            return;
        }
        if (s()) {
            z zVar2 = this.f38389o;
            if (zVar2 != null) {
                zVar2.q();
            }
            g(zVar);
            this.f38389o = zVar;
            b(zVar, view, layoutParams);
            this.A.put(zVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (this.f38383i.j()) {
                C3595m2 c3595m2 = this.f38400z.get(zVar.c());
                if (c3595m2 != null) {
                    a(c3595m2.a(l()), c3595m2.d());
                    this.f38397w.a(c3595m2, zVar.g(), this.f38398x);
                    this.f38397w.a(this.f38392r, this.f38400z, zVar.g(), this.f38398x, c3595m2);
                    if (!this.f38383i.b().r()) {
                        a(zVar, c3595m2);
                    }
                } else {
                    String strC = zVar.c();
                    ironLog.error("onLoadSuccess winner instance " + strC + " missing from waterfall. auctionId = " + this.f38393s);
                    a(A5.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, strC}});
                }
            }
            if (this.f38384j == i.LOADING) {
                if (g()) {
                    C3715t2.a().d(this.f38134d);
                    objArr = new Object[][]{new Object[]{"duration", Long.valueOf(C3531i5.a(this.D))}};
                } else {
                    objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}, new Object[]{"duration", Long.valueOf(C3531i5.a(this.D))}};
                }
                a(A5.BN_CALLBACK_LOAD_SUCCESS, objArr);
            } else {
                if (g()) {
                    C3715t2.a().d(this.f38134d);
                }
                IronSourceUtils.i("bannerReloadSucceeded");
                a(A5.BN_CALLBACK_RELOAD_SUCCESS, new Object[][]{new Object[]{"duration", Long.valueOf(C3531i5.a(this.D))}});
            }
            n();
            this.f38380f.b(IronSource.a.BANNER);
            a(i.LOADED);
            this.f38385k.a(TimeUnit.SECONDS.toMillis(this.f38383i.f()));
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f38384j);
    }

    @Override // com.ironsource.InterfaceC3642od
    public void a(IronSourceError ironSourceError, z zVar, boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError);
        if (zVar.x() != this.f38393s) {
            ironLog.error("invoked with auctionId: " + zVar.x() + " and the current id is " + this.f38393s);
            zVar.a(A5.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 3}, new Object[]{"reason", "Wrong auction " + zVar.x() + " State - " + this.f38384j}, new Object[]{IronSourceConstants.EVENTS_EXT1, zVar.c()}});
            return;
        }
        if (s()) {
            this.A.put(zVar.c(), h.a.ISAuctionPerformanceFailedToLoad);
            t();
        } else {
            ironLog.warning("wrong state - mCurrentState = " + this.f38384j);
        }
    }

    @Override // com.ironsource.InterfaceC3642od
    public void a(z zVar) {
        C3595m2 c3595m2;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(zVar.f());
        if (q()) {
            if (this.f38383i.j() && this.f38383i.b().r() && (c3595m2 = this.f38400z.get(zVar.c())) != null) {
                a(zVar, c3595m2);
            }
            a(A5.BN_CALLBACK_SHOW);
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f38384j);
        String strC = zVar.c();
        a(A5.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1}, new Object[]{"reason", "Wrong State - " + this.f38384j}, new Object[]{IronSourceConstants.EVENTS_EXT1, strC}});
    }

    private void a(z zVar, C3595m2 c3595m2) {
        this.f38397w.a(c3595m2, zVar.g(), this.f38398x, l());
        a(this.f38400z.get(zVar.c()), l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2);
            return;
        }
        C3818z3 c3818z3 = new C3818z3();
        e eVar = new e(map, sb2, list);
        a(A5.BN_COLLECT_TOKENS);
        c3818z3.a(list2, eVar, this.F, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auction waterfallString = " + ((Object) sb2));
        if (map.size() == 0 && list.size() == 0) {
            a(A5.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{"duration", 0}});
            if (a(i.AUCTION, i.LOADED)) {
                this.f38385k.a(TimeUnit.SECONDS.toMillis(this.f38383i.f()));
                return;
            }
            n.a().b(IronSource.a.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
            a(A5.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}});
            a(i.READY_TO_LOAD);
            return;
        }
        a(A5.BN_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}});
        com.ironsource.mediationsdk.e eVar = this.f38397w;
        if (eVar != null) {
            eVar.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f38399y, this.f38390p, this.f38133c, j());
        } else {
            ironLog.error("mAuctionHandler is null");
        }
    }

    private void a(List<NetworkSettings> list, k kVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f(it.next()));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(kVar.c().l(), kVar.c().n(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(networkSettings, networkSettings.getBannerSettings(), false);
        if (abstractAdapterA != null) {
            z zVar = new z(this.f38383i, this, networkSettings, abstractAdapterA, this.f38390p, p());
            this.f38391q.put(zVar.c(), zVar);
        } else {
            ironLog.verbose(networkSettings.getProviderInstanceName() + " can't load adapter");
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    private String a(List<C3595m2> list) {
        IronLog.INTERNAL.verbose("waterfall.size() = " + list.size());
        this.f38392r.clear();
        this.f38400z.clear();
        this.A.clear();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3595m2 c3595m2 = list.get(i10);
            a(c3595m2);
            sb2.append(b(c3595m2));
            if (i10 != list.size() - 1) {
                sb2.append(",");
            }
        }
        IronLog.INTERNAL.verbose("updateWaterfall() - next waterfall is " + sb2.toString());
        return sb2.toString();
    }

    private void a(C3595m2 c3595m2) {
        z zVar = this.f38391q.get(c3595m2.c());
        if (zVar != null) {
            AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(zVar.f37773b.h());
            if (abstractAdapterA != null) {
                z zVar2 = new z(this.f38383i, this, zVar.f37773b.h(), abstractAdapterA, this.f38390p, this.f38393s, this.f38394t, this.f38396v, this.f38395u, p());
                zVar2.a(true);
                this.f38392r.add(zVar2);
                this.f38400z.put(zVar2.c(), c3595m2);
                this.A.put(c3595m2.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return;
            }
            return;
        }
        IronLog.INTERNAL.error("could not find matching smash for auction response item - item = " + c3595m2.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(A5 a52) {
        a(a52, (Object[][]) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(A5 a52, Object[][] objArr) {
        a(a52, objArr, this.f38390p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(A5 a52, Object[][] objArr, int i10) {
        JSONObject jSONObjectA = IronSourceUtils.a(false, true, 1);
        try {
            ISBannerSize iSBannerSizeK = k();
            if (iSBannerSizeK != null) {
                a(jSONObjectA, iSBannerSizeK);
            }
            if (this.f38387m != null) {
                jSONObjectA.put("placement", l());
            }
            jSONObjectA.put("sessionDepth", i10);
            if (!TextUtils.isEmpty(this.f38393s)) {
                jSONObjectA.put("auctionId", this.f38393s);
            }
            JSONObject jSONObject = this.f38394t;
            if (jSONObject != null && jSONObject.length() > 0) {
                jSONObjectA.put("genericParams", this.f38394t);
            }
            if (b(a52)) {
                jSONObjectA.put(IronSourceConstants.AUCTION_TRIALS, this.f38396v);
                if (!TextUtils.isEmpty(this.f38395u)) {
                    jSONObjectA.put(IronSourceConstants.AUCTION_FALLBACK, this.f38395u);
                }
            }
            if (objArr != null) {
                for (Object[] objArr2 : objArr) {
                    jSONObjectA.put(objArr2[0].toString(), objArr2[1]);
                }
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(Log.getStackTraceString(e10));
        }
        G9.i().a(new C3820z5(a52, jSONObjectA));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(org.json.JSONObject r7, com.ironsource.mediationsdk.ISBannerSize r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.y.a(org.json.JSONObject, com.ironsource.mediationsdk.ISBannerSize):void");
    }
}
