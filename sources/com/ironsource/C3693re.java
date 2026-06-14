package com.ironsource;

import android.content.Context;
import com.ironsource.C3402ad;
import com.ironsource.C3693re;
import com.ironsource.Ib;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3693re {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Ie f38859b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private static C3455de f38865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static C3489fe f38866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f38867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f38868k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3693re f38858a = new C3693re();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final kotlin.f f38860c = kotlin.g.lazy(a.f38869a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f38861d = C3693re.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final C3761ve f38862e = new C3761ve();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final Ce f38863f = new Ce();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final List<InterfaceC3556je> f38864g = new ArrayList();

    /* JADX INFO: renamed from: com.ironsource.re$a */
    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38869a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3583l7 invoke() {
            return Ib.f35102s.d().k();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.re$b */
    public static final class b implements InterfaceC3556je {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f38870a;

        b(Context context) {
            this.f38870a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(C3489fe error) {
            Intrinsics.checkNotNullParameter(error, "$error");
            C3693re.f38858a.a(error);
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3455de sdkConfig) {
            Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
            C3761ve c3761ve = C3693re.f38862e;
            final Context context = this.f38870a;
            c3761ve.a(new Runnable() { // from class: com.ironsource.ml
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C3693re.b.a(context, sdkConfig);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(Context applicationContext, C3455de sdkConfig) throws JSONException {
            Intrinsics.checkNotNullParameter(sdkConfig, "$sdkConfig");
            C3693re c3693re = C3693re.f38858a;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            c3693re.a(applicationContext, sdkConfig);
        }

        @Override // com.ironsource.InterfaceC3556je
        public void a(@NotNull final C3489fe error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C3693re.f38862e.a(new Runnable() { // from class: com.ironsource.nl
                @Override // java.lang.Runnable
                public final void run() {
                    C3693re.b.b(error);
                }
            });
        }
    }

    private C3693re() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3607me serverResponse) {
        Intrinsics.checkNotNullParameter(serverResponse, "$serverResponse");
        C3455de c3455de = new C3455de(serverResponse);
        C3693re c3693re = f38858a;
        c3693re.b(c3455de);
        c3693re.a(c3455de);
    }

    private final InterfaceC3583l7 c() {
        return (InterfaceC3583l7) f38860c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        f38858a.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C3489fe error) {
        Intrinsics.checkNotNullParameter(error, "$error");
        f38858a.a(error);
    }

    private final void d() {
        if (Ib.f35102s.d().g().f()) {
            Td.i().a(new C3820z5(A5.EP_CONFIG_RECEIVED, (JSONObject) null));
        }
    }

    public final void e() {
        f38862e.c(new Runnable() { // from class: com.ironsource.il
            @Override // java.lang.Runnable
            public final void run() {
                C3693re.f();
            }
        });
    }

    private final void a(Context context, U9 u92, Ee ee) {
        u92.i(ee.g().h());
        u92.c(ee.g().d());
        C3816z1 c3816z1B = ee.c().b();
        Intrinsics.checkNotNull(c3816z1B);
        u92.a(c3816z1B.a());
        u92.d(c3816z1B.c().b());
        u92.b(c3816z1B.k().b());
        u92.a(Boolean.valueOf(IronSourceUtils.c(context)));
        C3816z1 c3816z1B2 = ee.c().b();
        Intrinsics.checkNotNull(c3816z1B2);
        u92.b(c3816z1B2.f().b());
    }

    public final void b(@NotNull final C3489fe error) {
        Intrinsics.checkNotNullParameter(error, "error");
        f38862e.c(new Runnable() { // from class: com.ironsource.ll
            @Override // java.lang.Runnable
            public final void run() {
                C3693re.c(error);
            }
        });
    }

    private final void b(C3455de c3455de) {
        f38865h = c3455de;
        a(false);
    }

    private final EnumC3727te b() {
        if (f38865h != null) {
            return EnumC3727te.INITIATED;
        }
        if (f38866i != null) {
            return EnumC3727te.INIT_FAILED;
        }
        if (f38867j) {
            return EnumC3727te.INIT_IN_PROGRESS;
        }
        return EnumC3727te.NOT_INIT;
    }

    public final void a(@NotNull final Context context, @NotNull final C3590le initRequest, @NotNull final InterfaceC3556je listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final Context applicationContext = context.getApplicationContext();
        f38862e.c(new Runnable() { // from class: com.ironsource.jl
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C3693re.a(listener, context, initRequest, applicationContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(InterfaceC3556je listener, C3455de sdkConfig) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(sdkConfig, "$sdkConfig");
        listener.a(sdkConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(InterfaceC3556je listener, Context context, C3590le initRequest, Context context2) throws Throwable {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(initRequest, "$initRequest");
        C3455de c3455de = f38865h;
        if (c3455de != null) {
            f38858a.a(listener, c3455de);
            return;
        }
        f38864g.add(listener);
        if (f38867j) {
            return;
        }
        f38866i = null;
        f38858a.a(true);
        f38868k = new Date().getTime();
        f38863f.a(context, initRequest, f38862e, new b(context2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(InterfaceC3556je listener, C3489fe error) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(error, "$error");
        listener.a(error);
    }

    private final void b(Context context, C3455de c3455de) {
        G1 g1B;
        Nb nbE;
        G1 g1G;
        T2 t2C;
        G1 g1G2;
        E9 e9D;
        G1 g1I;
        Rd rdF;
        G1 g1M;
        G1 g1B2;
        Ee eeD = c3455de.d();
        C3816z1 c3816z1B = eeD.c().b();
        boolean zL = (c3816z1B == null || (g1B2 = c3816z1B.b()) == null) ? false : g1B2.l();
        S3 s3C = eeD.c();
        boolean zL2 = (s3C == null || (rdF = s3C.f()) == null || (g1M = rdF.m()) == null) ? false : g1M.l();
        S3 s3C2 = eeD.c();
        boolean zL3 = (s3C2 == null || (e9D = s3C2.d()) == null || (g1I = e9D.i()) == null) ? false : g1I.l();
        S3 s3C3 = eeD.c();
        boolean zL4 = (s3C3 == null || (t2C = s3C3.c()) == null || (g1G2 = t2C.g()) == null) ? false : g1G2.l();
        S3 s3C4 = eeD.c();
        boolean zL5 = (s3C4 == null || (nbE = s3C4.e()) == null || (g1G = nbE.g()) == null) ? false : g1G.l();
        if (zL) {
            C3816z1 c3816z1B2 = eeD.c().b();
            if (c3816z1B2 != null && (g1B = c3816z1B2.b()) != null) {
                a(f38858a, Ib.f35102s.d().q(), g1B, context, eeD, false, 16, null);
            }
        } else {
            Ib.f35102s.d().q().a(false);
        }
        if (zL2) {
            S3 s3C5 = eeD.c();
            Rd rdF2 = s3C5 != null ? s3C5.f() : null;
            Intrinsics.checkNotNull(rdF2);
            G1 rewardedVideoConfig = rdF2.m();
            Td tdI = Td.i();
            Intrinsics.checkNotNullExpressionValue(tdI, "getInstance()");
            Intrinsics.checkNotNullExpressionValue(rewardedVideoConfig, "rewardedVideoConfig");
            a(this, tdI, rewardedVideoConfig, context, eeD, false, 16, null);
        } else {
            Td.i().a(false);
        }
        if (zL3) {
            S3 s3C6 = eeD.c();
            E9 e9D2 = s3C6 != null ? s3C6.d() : null;
            Intrinsics.checkNotNull(e9D2);
            G1 interstitialConfig = e9D2.i();
            G9 g9I = G9.i();
            Intrinsics.checkNotNullExpressionValue(g9I, "getInstance()");
            Intrinsics.checkNotNullExpressionValue(interstitialConfig, "interstitialConfig");
            a(this, g9I, interstitialConfig, context, eeD, false, 16, null);
        } else if (zL4) {
            S3 s3C7 = eeD.c();
            T2 t2C2 = s3C7 != null ? s3C7.c() : null;
            Intrinsics.checkNotNull(t2C2);
            G1 bannerConfig = t2C2.g();
            G9 g9I2 = G9.i();
            Intrinsics.checkNotNullExpressionValue(g9I2, "getInstance()");
            Intrinsics.checkNotNullExpressionValue(bannerConfig, "bannerConfig");
            a(this, g9I2, bannerConfig, context, eeD, false, 16, null);
        } else if (zL5) {
            S3 s3C8 = eeD.c();
            Nb nbE2 = s3C8 != null ? s3C8.e() : null;
            Intrinsics.checkNotNull(nbE2);
            G1 g1G3 = nbE2.g();
            G9 g9I3 = G9.i();
            Intrinsics.checkNotNullExpressionValue(g9I3, "getInstance()");
            a(this, g9I3, g1G3, context, eeD, false, 16, null);
        } else {
            G9.i().a(false);
        }
        S3 s3C9 = eeD.c();
        C3816z1 c3816z1B3 = s3C9 != null ? s3C9.b() : null;
        Intrinsics.checkNotNull(c3816z1B3);
        C3420bd c3420bdI = c3816z1B3.i();
        boolean zA = c3420bdI.a();
        String strB = c3420bdI.b();
        boolean zC = c3420bdI.c();
        int iD = c3420bdI.d();
        int[] iArrE = c3420bdI.e();
        int[] iArrF = c3420bdI.f();
        C3402ad c3402ad = C3402ad.P;
        c3402ad.a(zA);
        if (zA) {
            c3402ad.b(strB, context);
            c3402ad.b(iArrE, context);
            c3402ad.c(iArrF, context);
            c3402ad.b(zC);
            c3402ad.c(iD);
        }
    }

    public final void a(@NotNull final C3607me serverResponse) {
        Intrinsics.checkNotNullParameter(serverResponse, "serverResponse");
        f38862e.c(new Runnable() { // from class: com.ironsource.hl
            @Override // java.lang.Runnable
            public final void run() {
                C3693re.b(serverResponse);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(C3489fe c3489fe) {
        f38866i = c3489fe;
        a(false);
        Iterator<InterfaceC3556je> it = f38864g.iterator();
        while (it.hasNext()) {
            a(it.next(), c3489fe);
        }
        f38864g.clear();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: " + c3489fe, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, C3455de c3455de) throws JSONException {
        b(c3455de);
        J1 j1A = c3455de.a();
        X4 x42 = X4.f36040a;
        x42.c(j1A.g());
        Ib.b bVar = Ib.f35102s;
        bVar.a().o().a(j1A.c());
        x42.a(j1A.f());
        x42.a(j1A.j());
        IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(j1A.h());
        c().a(j1A);
        C3761ve c3761ve = f38862e;
        a(context, c3761ve.c(), c3455de.d());
        c3761ve.a(new Date().getTime() - f38868k, c3455de.f());
        Ie ie = new Ie();
        f38859b = ie;
        ie.a(c());
        IronSourceUtils.e(context, c3455de.d().toString());
        bVar.d().q().c(true);
        G9.i().c(true);
        Td.i().c(true);
        C3402ad.P.c(true);
        b(context, c3455de);
        IronSourceLoggerManager.getLogger(0).setDebugLevel(c3455de.e().b());
        C1 c1B = c3455de.b();
        if (c1B.f()) {
            c3761ve.a(c1B);
        }
        a(c3455de);
        new C3402ad.a().a();
        d();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("parameters for init url: " + Ge.a());
        ironLog.verbose("parameters for init POST data: " + Ge.b());
    }

    private final void a(C3455de c3455de) {
        Iterator<InterfaceC3556je> it = f38864g.iterator();
        while (it.hasNext()) {
            a(it.next(), c3455de);
        }
        f38864g.clear();
    }

    private final void a(boolean z10) {
        f38867j = z10;
        f38862e.a(b());
    }

    private final void a(final InterfaceC3556je interfaceC3556je, final C3455de c3455de) {
        f38862e.e(new Runnable() { // from class: com.ironsource.gl
            @Override // java.lang.Runnable
            public final void run() {
                C3693re.b(interfaceC3556je, c3455de);
            }
        });
    }

    private final void a(final InterfaceC3556je interfaceC3556je, final C3489fe c3489fe) {
        f38862e.e(new Runnable() { // from class: com.ironsource.kl
            @Override // java.lang.Runnable
            public final void run() {
                C3693re.b(interfaceC3556je, c3489fe);
            }
        });
    }

    static /* synthetic */ void a(C3693re c3693re, AbstractC3682r3 abstractC3682r3, G1 g12, Context context, Ee ee, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        c3693re.a(abstractC3682r3, g12, context, ee, z10);
    }

    private final void a(AbstractC3682r3 abstractC3682r3, G1 g12, Context context, Ee ee, boolean z10) {
        abstractC3682r3.a(z10);
        abstractC3682r3.a(g12.c(), context);
        abstractC3682r3.b(g12.d(), context);
        abstractC3682r3.a(g12.f());
        abstractC3682r3.d(g12.e());
        abstractC3682r3.b(g12.a());
        abstractC3682r3.b(g12.i(), context);
        abstractC3682r3.c(g12.h(), context);
        abstractC3682r3.a(g12.j(), context);
        abstractC3682r3.d(g12.g(), context);
        C3816z1 c3816z1B = ee.c().b();
        Intrinsics.checkNotNull(c3816z1B);
        abstractC3682r3.a(c3816z1B.j());
        abstractC3682r3.b(g12.k());
        abstractC3682r3.c(g12.b());
    }
}
