package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdRequest;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.c4;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.mraid.MraidUtils;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.internal.KotlinEngine;
import io.bidmachine.protobuf.AdCachePlacementControl;
import io.bidmachine.protobuf.AdNetwork;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.utils.BluetoothUtils;
import io.bidmachine.utils.ProtoUtils;
import io.bidmachine.utils.ProtoUtilsKt;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
final class g2 {
    private static final AtomicBoolean D = new AtomicBoolean(false);
    private static volatile g2 E;
    long A;
    c4 B;
    private final c4.d C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f56471a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f56472b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f56473c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z9.e f56474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z9.f f56475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y5 f56476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PriceFloorParams f56477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppParams f56478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t3 f56479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r5 f56480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v3 f56481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f56482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f56483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x0 f56484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final t1 f56485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final BidMachineAssetCacheInitializer f56486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InstallInfoProvider f56487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Context f56488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f56489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TargetingParams f56490t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CustomParams f56491u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Publisher f56492v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f56493w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f56494x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f56495y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    String f56496z;

    class a extends ha.a {
        a(String str) {
            super(str);
        }

        @Override // ha.a
        protected String a(Object obj, String str, ga.b bVar, Throwable th) {
            String strA = super.a(obj, str, bVar, th);
            if (!g2.e().D()) {
                return strA;
            }
            return "(TEST MODE) " + strA;
        }
    }

    private class b implements c4.d {
        private b() {
        }

        @Override // io.bidmachine.c4.d
        public void onLoadFromRemoteFailed(@NonNull c4.b bVar) {
            g2 g2Var = g2.this;
            Context context = g2Var.f56488r;
            if (context == null) {
                return;
            }
            g2Var.y(context, bVar.getResponse().getAdNetworksList());
        }

        @Override // io.bidmachine.c4.d
        public void onLoadFromRemoteSuccess(@NonNull c4.b bVar) {
            InitResponse response = bVar.getResponse();
            g2.this.w(SessionManager.get().getSessionId(), response, bVar.getSessionId());
            if (g2.this.f56488r == null) {
                return;
            }
            ExtraParamsManager.get().setExtras(g2.this.f56488r, response.getExtras());
            g2 g2Var = g2.this;
            g2Var.y(g2Var.f56488r, response.getAdNetworksList());
        }

        @Override // io.bidmachine.c4.d
        public void onLoadFromStoreSuccess(@NonNull c4.b bVar) {
            g2.this.w(SessionManager.get().getSessionId(), bVar.getResponse(), bVar.getSessionId());
        }

        /* synthetic */ b(g2 g2Var, a aVar) {
            this();
        }
    }

    static class c implements w9.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f56498a;

        public c(@NonNull Context context) {
            this.f56498a = context.getApplicationContext();
        }

        @Override // w9.f
        @Nullable
        public String getUserAgent() {
            return UserAgentManager.getUserAgent(this.f56498a);
        }
    }

    static {
        Logger.setEnabledInstance(new a("BidMachineLog"));
    }

    g2() {
        z9.e eVar = new z9.e();
        this.f56474d = eVar;
        this.f56475e = new h2(eVar);
        this.f56476f = new y5();
        this.f56477g = new PriceFloorParams().addPriceFloor(UUID.randomUUID().toString(), 0.01d);
        this.f56478h = new AppParams(new y0());
        this.f56479i = new t3(new u2());
        this.f56480j = new r5();
        this.f56481k = new w3();
        this.f56482l = new EnumMap(TrackEventType.class);
        this.f56483m = new CopyOnWriteArrayList();
        this.f56484n = new x0();
        this.f56485o = new t1();
        this.f56486p = new BidMachineAssetCacheInitializer();
        this.f56487q = new InstallInfoProvider();
        this.f56490t = new TargetingParams();
        this.f56491u = new CustomParams();
        this.f56494x = 0;
        this.f56495y = 0;
        this.A = 0L;
        this.C = new b(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(String str, InitResponse initResponse, String str2, Context context) {
        this.f56485o.a(context, str, initResponse, str2);
        this.f56486p.configure(context, initResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Context context) {
        try {
            Debugger.setup(context);
            this.f56481k.initialize(context);
            this.f56484n.updateIfv(context);
            this.B.f();
            K(context);
            this.f56487q.initialize(context);
            z(context, null);
            I();
            this.B.e();
            KotlinEngine.init();
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    static void L(final Context context) {
        if (D.compareAndSet(false, true)) {
            Utils.runCatching(new ea.c() { // from class: io.bidmachine.c2
                @Override // ea.c
                public final void run() {
                    k1.b(context);
                }
            });
            Utils.runCatching(new ea.c() { // from class: io.bidmachine.d2
                @Override // ea.c
                public final void run() {
                    t1.b(context);
                }
            });
        }
    }

    private static void N(final InitializationCallback initializationCallback) {
        if (initializationCallback == null) {
            return;
        }
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.f2
            @Override // java.lang.Runnable
            public final void run() {
                initializationCallback.onInitialized();
            }
        });
    }

    static g2 e() {
        g2 g2Var = E;
        if (g2Var == null) {
            synchronized (g2.class) {
                try {
                    g2Var = E;
                    if (g2Var == null) {
                        g2Var = new g2();
                        E = g2Var;
                    }
                } finally {
                }
            }
        }
        return g2Var;
    }

    boolean A() {
        return C() || B();
    }

    boolean B() {
        return this.f56473c.get();
    }

    boolean C() {
        return this.f56472b.get();
    }

    boolean D() {
        return this.f56493w;
    }

    void I() {
        Logger.d("Notify initialization finished");
        this.f56473c.set(true);
        this.f56472b.set(false);
        Iterator it = this.f56471a.iterator();
        while (it.hasNext()) {
            N((InitializationCallback) it.next());
        }
        this.f56471a.clear();
    }

    String J(Context context) {
        if (!this.f56476f.canSendBmIfv()) {
            return "00000000-0000-0000-0000-000000000000";
        }
        if (!TextUtils.isEmpty(this.f56496z)) {
            return this.f56496z;
        }
        String strC = k2.C(context);
        this.f56496z = strC;
        return strC;
    }

    long K(Context context) {
        long j10 = this.A;
        if (j10 != 0) {
            return j10;
        }
        long jD = k2.D(context);
        this.A = jD;
        return jD;
    }

    void M(AdRequest.AdRequestListener adRequestListener) {
        if (adRequestListener == null) {
            return;
        }
        this.f56483m.add(adRequestListener);
    }

    void O(Publisher publisher) {
        this.f56492v = publisher;
    }

    void P(TargetingParams targetingParams) {
        if (targetingParams == null) {
            targetingParams = new TargetingParams();
        }
        this.f56490t = targetingParams;
    }

    void Q(boolean z10) {
        this.f56493w = z10;
    }

    void R(AdRequest.AdRequestListener adRequestListener) {
        if (adRequestListener == null) {
            return;
        }
        this.f56483m.remove(adRequestListener);
    }

    List f() {
        return this.f56483m;
    }

    Context g() {
        return this.f56488r;
    }

    @NonNull
    public r5 getSessionParams() {
        return this.f56480j;
    }

    AppParams h() {
        return this.f56478h;
    }

    t3 i() {
        return this.f56479i;
    }

    String j() {
        return this.f56484n.getIfv();
    }

    v3 k() {
        return this.f56481k;
    }

    InstallInfoProvider l() {
        return this.f56487q;
    }

    int m() {
        return this.f56495y;
    }

    PriceFloorParams n() {
        return this.f56477g;
    }

    Publisher o() {
        return this.f56492v;
    }

    int p() {
        return this.f56494x;
    }

    long q(Context context) {
        return k2.s(context);
    }

    String r() {
        return this.f56489s;
    }

    z9.f s() {
        return this.f56475e;
    }

    TargetingParams t() {
        return this.f56490t;
    }

    List u(TrackEventType trackEventType) {
        return (List) this.f56482l.get(trackEventType);
    }

    y5 v() {
        return this.f56476f;
    }

    void w(final String str, final InitResponse initResponse, final String str2) {
        UrlProvider.setAuctionUrlFromInit(initResponse.getEndpoint());
        this.f56482l.clear();
        ProtoUtils.prepareEvents(this.f56482l, initResponse.getEventList());
        this.f56474d.setDefaultEventConfiguration(initResponse.getEventConfiguration());
        SessionManager.get().setSessionResetAfter(initResponse.getSessionResetAfter());
        this.f56494x = initResponse.getAdRequestTmax();
        this.f56495y = initResponse.getAdNetworksLoadingTimeout();
        i2.b(initResponse.getShowWithoutInternet());
        r2.y(initResponse.getTokenConfigurationsList());
        Map<String, AdCachePlacementControl> adCachePlacementControlMap = initResponse.getAdCachePlacementControlMap();
        if (adCachePlacementControlMap != null) {
            AdResponseManager.n(adCachePlacementControlMap);
            AdCachePlacementControl adCachePlacementControl = adCachePlacementControlMap.get(AdsType.Interstitial.getName());
            int maxCacheSize = adCachePlacementControl != null ? adCachePlacementControl.getMaxCacheSize() : 0;
            AdCachePlacementControl adCachePlacementControl2 = adCachePlacementControlMap.get(AdsType.Rewarded.getName());
            if (adCachePlacementControl2 != null) {
                maxCacheSize += adCachePlacementControl2.getMaxCacheSize();
            }
            if (maxCacheSize > 5) {
                VastRequest.setCacheSize(maxCacheSize);
            }
        }
        MraidUtils.f56561e = ProtoUtilsKt.getString(initResponse.getExtras().getInternal(), "mraid_js");
        Utils.ifNotNull(this.f56488r, new Executable() { // from class: io.bidmachine.b2
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                this.f56381a.E(str, initResponse, str2, (Context) obj);
            }
        });
    }

    void x(Context context, String str, InitializationCallback initializationCallback) {
        L(context);
        if (B()) {
            N(initializationCallback);
            return;
        }
        if (context == null) {
            Logger.d("Initialization fail: Context is not provided");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.d("Initialization fail: Source id is not provided");
            return;
        }
        if (initializationCallback != null) {
            this.f56471a.add(initializationCallback);
        }
        if (this.f56472b.compareAndSet(false, true)) {
            final Context applicationContext = context.getApplicationContext();
            SessionManager sessionManager = SessionManager.get();
            sessionManager.attachContext(applicationContext);
            this.f56488r = applicationContext;
            this.f56489s = str;
            sessionManager.resume();
            BluetoothUtils.register(applicationContext);
            UserAgentManager.initialize(context);
            Rendering.setUserAgentProvider(new c(applicationContext));
            this.B = new c4(applicationContext, str, this.C);
            Utils.onBackgroundThread(new Runnable() { // from class: io.bidmachine.e2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56457a.F(applicationContext);
                }
            });
        }
    }

    void y(Context context, List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NetworkRegistry.registerInitNetwork(context, (AdNetwork) it.next());
        }
    }

    void z(Context context, NetworkRegistry.c cVar) {
        NetworkRegistry.registerCoreNetworks();
        NetworkRegistry.initializeNetworksAsync(context, cVar);
    }
}
