package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.AbstractC3649p3;
import com.ironsource.C3818z3;
import com.ironsource.D0;
import com.ironsource.M7;
import com.ironsource.M8;
import com.ironsource.N0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3596m3<Smash extends AbstractC3649p3<?>, Listener extends AdapterAdListener> implements Q0, R1, C0, Db, InterfaceC3827zc, InterfaceC3628o, rg, InterfaceC3784x3, InterfaceC3606md {
    private AdInfo A;
    private C3603ma B;
    final M8 C;
    final M8.a D;
    protected final M7 E;
    private final M7.a F;
    private boolean G;
    private C3813yf H;
    private AtomicBoolean I;

    @Nullable
    private S9 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected qg<Smash> f37679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ConcurrentHashMap<String, h.a> f37680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.ironsource.mediationsdk.e f37681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected com.ironsource.mediationsdk.h f37682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f37683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f37684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected JSONObject f37685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected C3595m2 f37686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected C3454dd f37687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f37688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private NetworkStateReceiver f37689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Ke f37690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected C3531i5 f37691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected C3531i5 f37692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected U f37693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected f f37694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected P0 f37695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected O5 f37696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected D0 f37697s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected K0 f37698t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected r f37699u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected C3417ba f37700v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected UUID f37701w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final Object f37702x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f37703y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Boolean f37704z;

    /* JADX INFO: renamed from: com.ironsource.m3$a */
    class a extends AbstractRunnableC3403ae {
        a() {
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            AbstractC3596m3.this.B();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m3$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NetworkSettings f37706a;

        b(NetworkSettings networkSettings) {
            this.f37706a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3596m3.this.c(this.f37706a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m3$c */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC3596m3.this.D();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m3$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3596m3.this.f37685g = new JSONObject();
            AbstractC3596m3.this.f37697s.f34528h.a((Double) null);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            AbstractC3596m3.this.b(map, arrayList, sb2, arrayList2);
            AbstractC3596m3.this.a(map, arrayList, sb2, arrayList2);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m3$e */
    class e implements C3818z3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f37710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f37711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f37712c;

        e(Map map, StringBuilder sb2, List list) {
            this.f37710a = map;
            this.f37711b = sb2;
            this.f37712c = list;
        }

        @Override // com.ironsource.C3818z3.b
        public void a(@NotNull List<A3> list, long j10, @NotNull List<String> list2) {
            AbstractC3596m3.this.f37697s.f34527g.a(j10);
            for (A3 a32 : list) {
                NetworkSettings networkSettingsA = AbstractC3596m3.this.f37693o.a(a32.c());
                Map<String, Object> mapB = AbstractC3596m3.this.b(networkSettingsA, com.ironsource.mediationsdk.c.b().b(networkSettingsA, AbstractC3596m3.this.f37693o.b(), AbstractC3596m3.this.k()));
                if (a32.a() != null) {
                    this.f37710a.put(a32.c(), a32.a());
                    StringBuilder sb2 = this.f37711b;
                    sb2.append(a32.d());
                    sb2.append(a32.c());
                    sb2.append(",");
                    AbstractC3596m3.this.f37697s.f34527g.a(mapB, a32.e());
                } else {
                    AbstractC3596m3.this.f37697s.f34527g.a(mapB, a32.e(), a32.b());
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                NetworkSettings networkSettingsA2 = AbstractC3596m3.this.f37693o.a(it.next());
                AbstractC3596m3.this.f37697s.f34527g.b(AbstractC3596m3.this.b(networkSettingsA2, com.ironsource.mediationsdk.c.b().b(networkSettingsA2, AbstractC3596m3.this.f37693o.b(), AbstractC3596m3.this.k())), j10);
            }
            AbstractC3596m3.this.a((Map<String, Object>) this.f37710a, (List<String>) this.f37712c, this.f37711b.toString());
        }

        @Override // com.ironsource.C3818z3.b
        public void onFailure(String str) {
            AbstractC3596m3.this.f37697s.f34527g.a(str);
            AbstractC3596m3.this.a((Map<String, Object>) this.f37710a, (List<String>) this.f37712c, this.f37711b.toString());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m3$f */
    protected enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public AbstractC3596m3(U u10, C3603ma c3603ma, C3417ba c3417ba) {
        this(Ib.U(), Ib.O(), u10, c3603ma, c3417ba);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        synchronized (this.f37702x) {
            try {
                if (this.f37693o.h().e() && this.f37690l.a()) {
                    ironLog.verbose(b("all smashes are capped"));
                    a(C3815z0.a(this.f37693o.b()), "all smashes are capped", false);
                    return;
                }
                if (!t() && this.f37694p == f.SHOWING) {
                    IronLog.API.error(b("load cannot be invoked while showing an ad"));
                    a(new IronSourceError(C3815z0.d(this.f37693o.b()), "load cannot be invoked while showing an ad"));
                    return;
                }
                if (this.f37693o.h().a() != N0.a.AUTOMATIC_LOAD_WHILE_SHOW && this.f37693o.h().a() != N0.a.MANUAL_WITH_LOAD_ON_SHOW && (((fVar = this.f37694p) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || com.ironsource.mediationsdk.n.a().b(this.f37693o.b()))) {
                    IronLog.API.error(b("load is already in progress"));
                    return;
                }
                this.f37685g = new JSONObject();
                F();
                if (v()) {
                    this.f37697s.f34526f.a();
                } else {
                    this.f37697s.f34526f.a(q());
                }
                this.f37692n = new C3531i5();
                if (this.f37693o.q()) {
                    if (!this.f37680b.isEmpty()) {
                        this.f37682d.a(this.f37680b);
                        this.f37680b.clear();
                    }
                    K();
                } else {
                    a(f.LOADING);
                }
                if (this.f37693o.q()) {
                    return;
                }
                ironLog.verbose(b("auction disabled"));
                L();
                C();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void C() {
        wg<Smash> wgVarE = E();
        if (wgVarE.c()) {
            a(509, "Mediation No fill", false);
        }
        Iterator<Smash> it = wgVarE.a().iterator();
        while (it.hasNext()) {
            it.next().E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        IronLog.INTERNAL.verbose(i());
        AsyncTask.execute(new d());
    }

    private wg<Smash> E() {
        IronLog.INTERNAL.verbose();
        return new vg(this.f37693o).d(this.f37679a.b());
    }

    private void F() {
        this.f37699u.a(this.f37693o.b(), false);
    }

    private void K() {
        IronLog.INTERNAL.verbose(i());
        synchronized (this.f37702x) {
            try {
                f fVar = this.f37694p;
                f fVar2 = f.AUCTION;
                if (fVar == fVar2) {
                    return;
                }
                a(fVar2);
                this.I.set(false);
                long jK = this.f37693o.d().k() - C3531i5.a(this.f37691m);
                if (jK > 0) {
                    new Timer().schedule(new c(), jK);
                } else {
                    D();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void L() {
        IronLog.INTERNAL.verbose(i());
        a(j(), m());
    }

    private List<C3595m2> j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.f37693o.j()) {
            if (!networkSettings.isBidder(this.f37693o.b()) && d(networkSettings)) {
                Je je = new Je(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f37693o.b()));
                if (!this.f37690l.b(je)) {
                    copyOnWriteArrayList.add(new C3595m2(je.c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private int p() {
        return 1;
    }

    private void r() {
        IronLog.INTERNAL.verbose(i());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f37693o.j()) {
            if (c(networkSettings, com.ironsource.mediationsdk.c.b().b(networkSettings, this.f37693o.b(), k()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.f37693o.k(), this.f37693o.p(), arrayList);
    }

    private void s() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f37693o.j()) {
            arrayList.add(new Je(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f37693o.b())));
        }
        Ke ke = new Ke();
        this.f37690l = ke;
        ke.a(arrayList);
    }

    public void A() {
        if (e()) {
            a(new a());
        } else {
            B();
        }
    }

    protected void G() {
        com.ironsource.mediationsdk.n.a().a(this.f37693o.b(), this.f37693o.f());
    }

    protected boolean H() {
        return true;
    }

    protected boolean I() {
        return true;
    }

    public void J() {
        Iterator<NetworkSettings> it = this.f37693o.j().iterator();
        while (it.hasNext()) {
            com.ironsource.mediationsdk.c.b().b(it.next(), this.f37693o.b(), k());
        }
    }

    protected abstract Smash a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i10, String str, C3595m2 c3595m2);

    protected abstract JSONObject b(NetworkSettings networkSettings);

    protected abstract K0 g();

    protected P0 h() {
        return new P0(this.f37693o.h(), this);
    }

    protected String i() {
        return b((String) null);
    }

    public UUID k() {
        return this.f37701w;
    }

    protected abstract String l();

    protected String m() {
        return "fallback_" + System.currentTimeMillis();
    }

    protected String n() {
        C3454dd c3454dd = this.f37687i;
        return c3454dd == null ? "" : c3454dd.c();
    }

    abstract String o();

    protected boolean q() {
        return false;
    }

    protected boolean t() {
        return false;
    }

    protected boolean u() {
        return false;
    }

    protected abstract boolean v();

    protected boolean w() {
        boolean z10;
        synchronized (this.f37702x) {
            try {
                f fVar = this.f37694p;
                z10 = fVar == f.LOADING || fVar == f.READY_TO_SHOW;
            } finally {
            }
        }
        return z10;
    }

    protected boolean x() {
        boolean z10;
        synchronized (this.f37702x) {
            z10 = this.f37694p == f.READY_TO_SHOW;
        }
        return z10;
    }

    protected boolean y() {
        boolean z10;
        synchronized (this.f37702x) {
            z10 = this.f37694p == f.AUCTION;
        }
        return z10;
    }

    protected boolean z() {
        boolean z10;
        synchronized (this.f37702x) {
            z10 = this.f37694p == f.LOADING;
        }
        return z10;
    }

    private boolean c(boolean z10) {
        Boolean bool = this.f37704z;
        if (bool == null) {
            return false;
        }
        return (z10 && !bool.booleanValue() && u()) || (!z10 && this.f37704z.booleanValue());
    }

    private boolean d(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f37693o.b(), k());
        if (adapterBaseInterfaceB instanceof AdapterSettingsInterface) {
            return this.f37679a.a(this.f37693o.h().a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), a(networkSettings, adapterBaseInterfaceB), adapterBaseInterfaceB, this.f37693o.b());
        }
        return false;
    }

    public void a(Context context, boolean z10) {
        IronLog.INTERNAL.verbose(b("track = " + z10));
        try {
            this.f37688j = z10;
            if (z10) {
                if (this.f37689k == null) {
                    this.f37689k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f37689k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f37689k != null) {
                context.getApplicationContext().unregisterReceiver(this.f37689k);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e10.getMessage());
        }
    }

    protected void b(boolean z10) {
        a(false, z10, (AbstractC3649p3<?>) null);
    }

    @Override // com.ironsource.Q0
    public void e(AbstractC3649p3<?> abstractC3649p3) {
        IronLog.INTERNAL.verbose(b(abstractC3649p3.k()));
        this.f37697s.f34529i.a(n());
        this.f37698t.a(this.f37687i, abstractC3649p3.f());
    }

    protected void g(AbstractC3649p3<?> abstractC3649p3) {
        this.f37698t.d(abstractC3649p3.f());
    }

    protected void h(AbstractC3649p3<?> abstractC3649p3) {
        if (this.f37693o.h().f()) {
            a(abstractC3649p3, abstractC3649p3.f());
        } else {
            a(true, false, abstractC3649p3);
        }
    }

    protected void i(AbstractC3649p3<?> abstractC3649p3) {
        if (this.f37693o.q() && this.I.compareAndSet(false, true)) {
            C3595m2 c3595m2I = abstractC3649p3.i();
            this.f37681c.a(c3595m2I, abstractC3649p3.l(), this.f37686h);
            ArrayList<String> arrayList = new ArrayList<>();
            ConcurrentHashMap<String, C3595m2> concurrentHashMap = new ConcurrentHashMap<>();
            for (Smash smash : this.f37679a.b()) {
                arrayList.add(smash.c());
                concurrentHashMap.put(smash.c(), smash.i());
            }
            this.f37681c.a(arrayList, concurrentHashMap, abstractC3649p3.l(), this.f37686h, c3595m2I);
        }
    }

    public void b() {
        IronLog.INTERNAL.verbose(i());
        A();
    }

    AbstractC3596m3(I7 i72, H7 h72, U u10, C3603ma c3603ma, C3417ba c3417ba) {
        this.f37684f = "";
        this.f37688j = false;
        this.f37702x = new Object();
        this.f37703y = 0L;
        this.I = new AtomicBoolean(false);
        this.f37701w = UUID.randomUUID();
        this.C = i72.s();
        this.D = h72.h();
        this.E = i72.w();
        this.F = h72.x();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + u10.b() + ", loading mode = " + u10.h().a());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(u10.b());
        sb2.append(" initiated object per waterfall mode");
        IronSourceUtils.i(sb2.toString());
        C3531i5 c3531i5 = new C3531i5();
        this.J = a(u10);
        this.f37700v = c3417ba;
        this.f37693o = u10;
        this.f37697s = new D0(u10.b(), D0.b.MEDIATION, this);
        this.f37698t = g();
        this.f37695q = h();
        a(f.NONE);
        this.B = c3603ma;
        this.f37679a = new qg<>(this.f37693o.d().f(), this.f37693o.d().i(), this);
        this.f37697s.f34525e.a(o(), this.f37693o.h().a().toString());
        this.f37680b = new ConcurrentHashMap<>();
        this.f37687i = null;
        G();
        this.f37685g = new JSONObject();
        if (this.f37693o.q()) {
            this.f37681c = new com.ironsource.mediationsdk.e(new com.ironsource.mediationsdk.f(this.f37693o.d(), IronSourceUtils.d()));
        }
        this.f37682d = new com.ironsource.mediationsdk.h(this.f37693o.j(), this.f37693o.d().c());
        s();
        r();
        this.f37691m = new C3531i5();
        a(f.READY_TO_LOAD);
        this.f37696r = new O5(u10.a(), this);
        this.f37699u = new r();
        this.f37697s.f34525e.a(C3531i5.a(c3531i5));
        if (this.f37693o.h().e()) {
            ironLog.verbose("first automatic load");
            A();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        for (NetworkSettings networkSettings : this.f37693o.j()) {
            C3813yf c3813yf = this.H;
            if (c3813yf == null || c3813yf.a(networkSettings, this.f37693o.b())) {
                if (!this.f37690l.b(new Je(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f37693o.b()))) && d(networkSettings)) {
                    AdData adDataA = a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.f37693o.b())) {
                        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f37693o.b(), k());
                        if (adapterBaseInterfaceB instanceof InterfaceC3801y3) {
                            list2.add(new CallableC3767w3(networkSettings.getInstanceType(this.f37693o.b()), networkSettings.getProviderInstanceName(), adDataA, (InterfaceC3801y3) adapterBaseInterfaceB, this, networkSettings));
                        } else {
                            this.f37697s.f34530j.g(adapterBaseInterfaceB == null ? "prepareAuctionCandidates - could not load network adapter " + networkSettings.getProviderName() : "network adapter " + networkSettings.getProviderName() + " does not implementing BiddingDataInterface");
                        }
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb2.append(networkSettings.getInstanceType(this.f37693o.b()));
                        sb2.append(networkSettings.getProviderInstanceName());
                        sb2.append(",");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(b(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
        AdData adDataA = a(networkSettings, this.f37693o.o());
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f37693o.b(), k());
        if (adapterBaseInterfaceB != null) {
            try {
                adapterBaseInterfaceB.init(adDataA, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                this.f37697s.f34530j.g("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e10);
            }
        }
        IronLog.INTERNAL.verbose(b(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
    }

    @Override // com.ironsource.InterfaceC3606md
    public boolean e() {
        S9 s92 = this.J;
        if (s92 == null || s92 == Thread.currentThread()) {
            return false;
        }
        return this.f37693o.l();
    }

    protected void a(f fVar) {
        synchronized (this.f37702x) {
            IronLog.INTERNAL.verbose("set current state to = " + fVar);
            this.f37694p = fVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a2 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:11:0x0096, B:13:0x009c, B:19:0x00af, B:16:0x00a2, B:18:0x00a8), top: B:37:0x0096 }] */
    @Override // com.ironsource.Q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(com.ironsource.AbstractC3649p3<?> r5) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.AbstractC3596m3.d(com.ironsource.p3):void");
    }

    protected boolean a(f fVar, f fVar2) {
        boolean z10;
        synchronized (this.f37702x) {
            try {
                if (this.f37694p == fVar) {
                    IronLog.INTERNAL.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                    this.f37694p = fVar2;
                    z10 = true;
                } else {
                    IronLog.INTERNAL.verbose("wrong state, current state = " + this.f37694p + ", expected state = " + fVar);
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Nullable
    private S9 a(U u10) {
        if (u10.l()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    private boolean c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.f37679a.a(adapterBaseInterface, this.f37693o.b(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f37693o.b());
    }

    protected void a(K0 k02) {
        this.f37698t = k02;
    }

    protected BaseAdAdapter<?, Listener> a(NetworkSettings networkSettings, IronSource.a aVar) {
        BaseAdAdapter<?, Listener> baseAdAdapter = (BaseAdAdapter<?, Listener>) com.ironsource.mediationsdk.c.b().a(networkSettings, aVar, k());
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    protected void a(boolean z10, boolean z11, AbstractC3649p3<?> abstractC3649p3) {
        synchronized (this.f37702x) {
            try {
                Boolean bool = this.f37704z;
                if (bool == null || bool.booleanValue() != z10) {
                    this.f37704z = Boolean.valueOf(z10);
                    long time = 0;
                    if (this.f37703y != 0) {
                        time = new Date().getTime() - this.f37703y;
                    }
                    this.f37703y = new Date().getTime();
                    this.f37697s.f34526f.a(z10, time, z11);
                    AdInfo adInfoF = abstractC3649p3 != null ? abstractC3649p3.f() : this.A;
                    this.A = adInfoF;
                    K0 k02 = this.f37698t;
                    if (!z10) {
                        adInfoF = null;
                    }
                    k02.a(z10, adInfoF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean c(A0 a02) {
        return new ArrayList(Arrays.asList(A0.LOAD_AD_SUCCESS, A0.LOAD_AD_FAILED, A0.LOAD_AD_FAILED_WITH_REASON, A0.AUCTION_SUCCESS, A0.AUCTION_FAILED, A0.AUCTION_FAILED_NO_CANDIDATES, A0.AD_FORMAT_CAPPED, A0.AD_OPENED, A0.SHOW_AD, A0.SHOW_AD_FAILED, A0.AD_CLICKED, A0.RELOAD_AD_FAILED_WITH_REASON, A0.RELOAD_AD_SUCCESS, A0.AD_LEFT_APPLICATION)).contains(a02);
    }

    private boolean b(A0 a02) {
        return !new ArrayList(Arrays.asList(A0.INIT_STARTED, A0.LOAD_AD, A0.AUCTION_REQUEST, A0.AUCTION_REQUEST_WATERFALL, A0.AUCTION_FAILED_NO_CANDIDATES, A0.COLLECT_TOKEN, A0.COLLECT_TOKENS_COMPLETED, A0.COLLECT_TOKENS_FAILED, A0.INSTANCE_COLLECT_TOKEN, A0.INSTANCE_COLLECT_TOKEN_SUCCESS, A0.INSTANCE_COLLECT_TOKEN_FAILED, A0.INSTANCE_COLLECT_TOKEN_TIMED_OUT)).contains(a02);
    }

    protected void b(C3595m2 c3595m2, String str) {
        if (c3595m2 != null) {
            W8 w8A = c3595m2.a(str);
            if (w8A != null) {
                for (ImpressionDataListener impressionDataListener : new HashSet(this.B.a())) {
                    IronLog.CALLBACK.info(b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + w8A));
                    impressionDataListener.onImpressionSuccess(w8A);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.error(b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
        D0 d02 = this.f37697s;
        if (d02 != null) {
            d02.f34530j.g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
        }
    }

    @Override // com.ironsource.InterfaceC3628o
    public void a() {
        if (this.f37693o.h().e()) {
            a(f.READY_TO_LOAD);
            b(true);
            A();
        }
    }

    @Override // com.ironsource.InterfaceC3827zc
    public void a(boolean z10) {
        if (!this.f37688j || this.f37693o.h().f()) {
            return;
        }
        IronLog.INTERNAL.verbose("network availability changed to - " + z10);
        if (c(z10)) {
            a(z10, false, (AbstractC3649p3<?>) null);
        }
    }

    protected LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    private String a(List<C3595m2> list, String str) {
        IronLog.INTERNAL.verbose(b("waterfall.size() = " + list.size()));
        this.f37680b.clear();
        StringBuilder sb2 = new StringBuilder();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3595m2 c3595m2 = list.get(i10);
            AbstractC3649p3 abstractC3649p3A = a(c3595m2, str);
            if (abstractC3649p3A != null) {
                copyOnWriteArrayList.add(abstractC3649p3A);
                sb2.append(a(c3595m2, abstractC3649p3A.l()));
            }
            if (i10 != list.size() - 1) {
                sb2.append(",");
            }
        }
        this.f37679a.a(this.f37693o.h().a(), (CopyOnWriteArrayList<Smash>) copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(b("updateWaterfall() - next waterfall is " + ((Object) sb2)));
        return sb2.toString();
    }

    private void b(JSONObject jSONObject) {
        int i10;
        if (jSONObject == null) {
            this.f37693o.b(false);
            IronLog.INTERNAL.verbose(b("loading configuration from auction response is null, using the following: " + this.f37693o.r()));
            return;
        }
        try {
            try {
                if (jSONObject.has(com.ironsource.mediationsdk.d.f37872x) && (i10 = jSONObject.getInt(com.ironsource.mediationsdk.d.f37872x)) > 0) {
                    this.f37693o.a(i10);
                }
                if (jSONObject.has(com.ironsource.mediationsdk.d.f37873y)) {
                    this.f37693o.a(jSONObject.getBoolean(com.ironsource.mediationsdk.d.f37873y));
                }
                this.f37693o.b(jSONObject.optBoolean(com.ironsource.mediationsdk.d.f37874z, false));
                IronLog.INTERNAL.verbose(b(this.f37693o.r()));
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f37693o.b() + " Error: " + e10.getMessage());
                ironLog.verbose(b(this.f37693o.r()));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(b(this.f37693o.r()));
            throw th;
        }
    }

    @Override // com.ironsource.rg
    public void a(int i10) {
        this.f37697s.f34530j.v("waterfalls hold too many with size = " + i10);
    }

    private Smash a(C3595m2 c3595m2, String str) {
        NetworkSettings networkSettingsA = this.f37693o.a(c3595m2.c());
        if (networkSettingsA != null) {
            com.ironsource.mediationsdk.c.b().b(networkSettingsA, this.f37693o.b(), k());
            BaseAdAdapter<?, Listener> baseAdAdapterA = a(networkSettingsA, this.f37693o.b());
            if (baseAdAdapterA != null) {
                Smash smash = (Smash) a(networkSettingsA, baseAdAdapterA, this.C.a(this.f37693o.b()), str, c3595m2);
                this.f37680b.put(c3595m2.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return smash;
            }
            IronLog.INTERNAL.error(b("addSmashToWaterfall - could not load ad adapter for " + networkSettingsA.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + c3595m2.c() + " state = " + this.f37694p;
            IronLog.INTERNAL.error(b(str2));
            this.f37697s.f34530j.i(str2);
        }
        return null;
    }

    protected String b(String str) {
        String str2 = this.f37693o.b().name() + " state:" + this.f37694p;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap map = new HashMap();
        try {
            map.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            map.put("spId", networkSettings.getSubProviderId());
            map.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.f37693o.b())));
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(p()));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e10);
        }
        return map;
    }

    protected void a(int i10, String str, boolean z10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        a(f.READY_TO_LOAD);
        ironLog.verbose(b("errorCode = " + i10 + ", errorReason = " + str));
        if (this.f37693o.h().f()) {
            if (!z10) {
                this.f37697s.f34526f.a(C3531i5.a(this.f37692n), i10, str, q());
            }
            a(new IronSourceError(i10, str));
        } else {
            if (!z10) {
                this.f37697s.f34530j.b(i10, str);
            }
            b(false);
        }
        this.f37695q.e();
    }

    protected void a(AbstractC3649p3<?> abstractC3649p3, AdInfo adInfo) {
        this.f37698t.c(adInfo);
    }

    protected void a(IronSourceError ironSourceError) {
        com.ironsource.mediationsdk.n.a().b(this.f37693o.b(), ironSourceError);
    }

    protected AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), this.f37693o.b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb2, List<CallableC3767w3> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb2.toString());
            return;
        }
        C3818z3 c3818z3 = new C3818z3();
        e eVar = new e(map, sb2, list);
        this.f37697s.f34527g.a();
        c3818z3.a(list2, eVar, this.f37693o.e(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("auction waterfallString = " + str));
        boolean z10 = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(b("auction failed - no candidates"));
            this.f37697s.f34528h.a(1005, "No candidates available for auctioning");
            a(C3815z0.e(this.f37693o.b()), "no available ad to load", false);
            return;
        }
        this.f37697s.f34528h.b(str);
        if (this.f37681c != null) {
            int iA = this.C.a(this.f37693o.b());
            com.ironsource.mediationsdk.i iVar = new com.ironsource.mediationsdk.i(this.f37693o.b());
            iVar.b(IronSourceUtils.g());
            iVar.a(map);
            iVar.a(list);
            iVar.a(this.f37682d);
            iVar.a(iA);
            iVar.a(this.f37700v);
            iVar.d(this.G);
            C3813yf c3813yf = this.H;
            if (c3813yf != null && c3813yf.b()) {
                z10 = true;
            }
            iVar.e(z10);
            a(ContextProvider.getInstance().getApplicationContext(), iVar, this);
            return;
        }
        ironLog.error(b("mAuctionHandler is null"));
    }

    protected void a(Context context, com.ironsource.mediationsdk.i iVar, R1 r12) {
        com.ironsource.mediationsdk.e eVar = this.f37681c;
        if (eVar != null) {
            eVar.a(context, iVar, r12);
        } else {
            IronLog.INTERNAL.error(b("mAuctionHandler is null"));
        }
    }

    @Override // com.ironsource.R1
    public void a(List<C3595m2> list, String str, C3595m2 c3595m2, JSONObject jSONObject, JSONObject jSONObject2, int i10, long j10, int i11, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (y()) {
            this.f37684f = "";
            this.f37683e = i10;
            this.f37686h = c3595m2;
            this.f37685g = jSONObject;
            if (!TextUtils.isEmpty(str2)) {
                this.f37697s.f34530j.a(i11, str2);
            }
            a(jSONObject2);
            if (this.f37699u.a(this.f37693o.b())) {
                this.f37697s.f34528h.a(str);
                a(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped", true);
                return;
            }
            String strA = a(list, str);
            this.f37697s.f34528h.a(j10, this.f37693o.r() + ";wtf=" + list.size());
            this.f37697s.f34528h.c(strA);
            a(f.LOADING);
            C();
            return;
        }
        ironLog.error(b("unexpected auction success for auctionId - " + str + " state = " + this.f37694p));
        Sf sf = this.f37697s.f34530j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("unexpected auction success, state = ");
        sb2.append(this.f37694p);
        sf.k(sb2.toString());
    }

    @Override // com.ironsource.R1
    public void a(int i10, String str, int i11, String str2, long j10) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (y()) {
            String str3 = "Auction failed (error " + i10 + " - " + str + ")";
            ironLog.verbose(b(str3));
            IronSourceUtils.i(l() + ": " + str3);
            this.f37683e = i11;
            this.f37684f = str2;
            this.f37685g = new JSONObject();
            if (this.f37693o.d().n()) {
                ironLog.verbose(b("Moving to fallback waterfall"));
                L();
            }
            this.f37697s.f34528h.a(j10, i10, str);
            a(f.LOADING);
            C();
            return;
        }
        String str4 = "unexpected auction fail - error = " + i10 + ", " + str + " state = " + this.f37694p;
        ironLog.error(b(str4));
        this.f37697s.f34530j.j(str4);
    }

    @Override // com.ironsource.Q0
    public void a(IronSourceError ironSourceError, AbstractC3649p3<?> abstractC3649p3) {
        wg<Smash> wgVarE;
        AbstractC3649p3<?> abstractC3649p3C;
        synchronized (this.f37702x) {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose(b(abstractC3649p3.k() + " - error = " + ironSourceError));
                if (abstractC3649p3.h().equals(this.f37679a.c()) && this.f37694p != f.AUCTION) {
                    this.f37680b.put(abstractC3649p3.c(), h.a.ISAuctionPerformanceFailedToLoad);
                    if (z() || x()) {
                        wgVarE = E();
                        if (wgVarE.c()) {
                            a(509, "Mediation No fill", false);
                            return;
                        }
                    } else {
                        wgVarE = null;
                    }
                    if (wgVarE == null) {
                        return;
                    }
                    if (this.f37693o.m()) {
                        synchronized (this.f37702x) {
                            try {
                                if (wgVarE.b() && w() && (abstractC3649p3C = new vg(this.f37693o).c(this.f37679a.b())) != null) {
                                    i(abstractC3649p3C);
                                }
                            } finally {
                            }
                        }
                    }
                    Iterator<Smash> it = wgVarE.a().iterator();
                    while (it.hasNext()) {
                        it.next().E();
                    }
                    return;
                }
                ironLog.error(b("onAdLoadFailed was invoked from " + abstractC3649p3.c() + " with state =" + this.f37694p + " auctionId: " + abstractC3649p3.h() + " and the current id is " + this.f37679a.c()));
                Sf sf = this.f37697s.f34530j;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onAdLoadFailed was invoked with state =");
                sb2.append(this.f37694p);
                sf.o(sb2.toString());
            } finally {
            }
        }
    }

    @Override // com.ironsource.Q0
    public void a(AbstractC3649p3<?> abstractC3649p3) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(abstractC3649p3.k()));
        this.f37697s.f34529i.g(n());
        this.f37679a.a(abstractC3649p3);
        this.f37679a.b(abstractC3649p3);
        this.f37690l.a(abstractC3649p3);
        if (this.f37690l.b(abstractC3649p3)) {
            ironLog.verbose(b(abstractC3649p3.c() + " was session capped"));
            abstractC3649p3.N();
            IronSourceUtils.i(abstractC3649p3.c() + " was session capped");
        }
        this.F.a(ContextProvider.getInstance().getApplicationContext(), n(), this.f37693o.b());
        if (this.E.c(ContextProvider.getInstance().getApplicationContext(), this.f37687i, this.f37693o.b())) {
            ironLog.verbose(b("placement " + n() + " is capped"));
            this.f37697s.f34529i.b(n(), null);
        }
        this.D.b(this.f37693o.b());
        if (this.f37693o.q()) {
            C3595m2 c3595m2I = abstractC3649p3.i();
            this.f37681c.a(c3595m2I, abstractC3649p3.l(), this.f37686h, n());
            this.f37680b.put(abstractC3649p3.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (H()) {
                b(c3595m2I, n());
            }
        }
        g(abstractC3649p3);
        if (this.f37693o.h().e()) {
            b(false);
        }
        this.f37695q.h();
    }

    public Map<String, Object> a(A0 a02) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.f37685g;
        if (jSONObject != null && jSONObject.length() > 0) {
            map.put("genericParams", this.f37685g);
        }
        map.put("sessionDepth", Integer.valueOf(this.C.a(this.f37693o.b())));
        if (c(a02)) {
            map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f37683e));
            if (!TextUtils.isEmpty(this.f37684f)) {
                map.put(IronSourceConstants.AUCTION_FALLBACK, this.f37684f);
            }
        }
        if (b(a02) && !TextUtils.isEmpty(this.f37679a.c())) {
            map.put("auctionId", this.f37679a.c());
        }
        return map;
    }

    public void a(C3417ba c3417ba) {
        this.f37700v = c3417ba;
    }

    private void a(JSONObject jSONObject) {
        this.f37699u.a(this.f37693o.b(), jSONObject != null ? jSONObject.optBoolean(com.ironsource.mediationsdk.d.f37854f, false) : false);
        b(jSONObject);
    }

    protected String a(C3595m2 c3595m2, int i10) {
        return String.format("%s%s", Integer.valueOf(i10), c3595m2.c());
    }

    public void a(C3813yf c3813yf) {
        this.H = c3813yf;
        if (c3813yf != null) {
            this.G = true;
        } else {
            this.G = false;
        }
        this.f37704z = null;
    }

    @Override // com.ironsource.InterfaceC3784x3
    public void a(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.f37693o.b(), k());
        if (adapterBaseInterfaceB != null) {
            this.f37697s.f34527g.a(b(networkSettings, adapterBaseInterfaceB));
        }
    }

    @Override // com.ironsource.InterfaceC3784x3
    public void a(String str) {
        this.f37697s.f34530j.g(str);
    }

    @Override // com.ironsource.InterfaceC3606md
    public void a(Runnable runnable) {
        S9 s92 = this.J;
        if (s92 != null) {
            s92.a(runnable);
        }
    }
}
