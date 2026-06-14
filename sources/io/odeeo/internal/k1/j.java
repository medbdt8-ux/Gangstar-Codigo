package io.odeeo.internal.k1;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import io.odeeo.internal.c1.g;
import io.odeeo.internal.d1.b;
import io.odeeo.internal.d1.e;
import io.odeeo.internal.d1.g;
import io.odeeo.internal.d1.i;
import io.odeeo.internal.k1.a;
import io.odeeo.internal.l1.b;
import io.odeeo.internal.l1.b0;
import io.odeeo.internal.l1.c0;
import io.odeeo.internal.l1.e;
import io.odeeo.internal.l1.n;
import io.odeeo.internal.l1.v;
import io.odeeo.internal.l1.w;
import io.odeeo.internal.l1.y;
import io.odeeo.internal.m1.a;
import io.odeeo.internal.o1.a;
import io.odeeo.internal.t1.f;
import io.odeeo.internal.x1.f;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.C4089r;
import io.odeeo.sdk.advertisement.AdLoader;
import io.odeeo.sdk.z;
import java.util.concurrent.Executor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    public static final class b implements io.odeeo.internal.k1.a {
        public io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> A;
        public io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> B;
        public io.odeeo.internal.n2.a<io.odeeo.internal.g2.a> C;
        public io.odeeo.internal.n2.a<io.odeeo.internal.g2.c> D;
        public io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> E;
        public io.odeeo.internal.n2.a<io.odeeo.internal.a2.e> F;
        public io.odeeo.internal.n2.a<io.odeeo.internal.h1.h> G;
        public io.odeeo.internal.n2.a<SharedPreferences> H;
        public io.odeeo.internal.n2.a<io.odeeo.internal.x1.l> I;
        public io.odeeo.internal.n2.a<a.C0989a> J;
        public io.odeeo.internal.n2.a<v.a> K;
        public io.odeeo.internal.n2.a<b0.a> L;
        public io.odeeo.internal.n2.a<b.a> M;
        public io.odeeo.internal.n2.a<io.odeeo.internal.a2.b> N;
        public io.odeeo.internal.n2.a<io.odeeo.internal.f2.b> O;
        public io.odeeo.internal.n2.a<io.odeeo.internal.f2.e> P;
        public io.odeeo.internal.n2.a<g.a> Q;
        public io.odeeo.internal.n2.a<y.a> R;
        public io.odeeo.internal.n2.a<e.a> S;
        public io.odeeo.internal.n2.a<n.a> T;
        public io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> U;
        public io.odeeo.internal.n2.a<io.odeeo.internal.k2.g> V;
        public io.odeeo.internal.n2.a<g.a> W;
        public io.odeeo.internal.n2.a<e.a> X;
        public io.odeeo.internal.n2.a<i.a> Y;
        public io.odeeo.internal.n2.a<b.a> Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f72792a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<f.a> f72793a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f72794b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<f.a> f72795b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f72796c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.l1.j> f72797c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f72798d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.l1.r> f72799d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.x1.d> f72800e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.l1.h> f72801e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.x1.a> f72802f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<a.C0994a> f72803f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public io.odeeo.internal.n2.a<OkHttpClient> f72804g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.l1.t> f72805g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.q2.s> f72806h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.x1.k> f72807i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> f72808j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public io.odeeo.internal.n2.a<Context> f72809k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f72810l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public io.odeeo.internal.n2.a<kotlinx.coroutines.s> f72811m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public io.odeeo.internal.n2.a<AudioManager> f72812n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> f72813o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public io.odeeo.internal.n2.a<String> f72814p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.e2.a> f72815q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.h2.a> f72816r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public io.odeeo.internal.n2.a<ConnectivityManager> f72817s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f72818t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> f72819u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.sdk.y> f72820v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public io.odeeo.internal.n2.a<C4089r> f72821w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.i2.a> f72822x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.i2.c> f72823y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public io.odeeo.internal.n2.a<io.odeeo.internal.i2.e> f72824z;

        public final AdLoader a() {
            return a(io.odeeo.internal.c1.d.newInstance(this.f72808j.get(), f(), this.f72818t.get(), this.f72794b, g.provideIoCoroutineScope(this.f72792a), this.Q.get()));
        }

        public final io.odeeo.sdk.b b() {
            return new io.odeeo.sdk.b(c(), this.G.get(), this.f72794b);
        }

        public final io.odeeo.internal.c2.e c() {
            return a(io.odeeo.internal.c2.f.newInstance(this.f72811m, this.f72794b, this.f72818t.get(), g(), h(), i()));
        }

        public final io.odeeo.internal.f2.a d() {
            return new io.odeeo.internal.f2.a(this.f72810l.get(), this.N.get(), this.B.get());
        }

        public final Executor e() {
            return h.provideMainThreadExecutor(this.f72792a, this.f72794b);
        }

        public final io.odeeo.internal.f2.d f() {
            return new io.odeeo.internal.f2.d(this.f72808j.get(), this.f72813o.get(), this.f72796c);
        }

        public final io.odeeo.internal.i2.a g() {
            return new io.odeeo.internal.i2.a(this.f72807i.get());
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.k1.b getAppKeyHolder() {
            return this.f72813o.get();
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.y1.a getAvailabilityCallback() {
            return this.f72818t.get();
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.a2.b getClientMetadata() {
            return this.N.get();
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.l1.t getDisplayBannerFactory() {
            return this.f72805g0.get();
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.h1.h getOdeeoSDKParameters() {
            return this.G.get();
        }

        @Override // io.odeeo.internal.k1.a
        public io.odeeo.internal.x1.l getPopUpImageController() {
            return this.I.get();
        }

        public final io.odeeo.internal.i2.c h() {
            return new io.odeeo.internal.i2.c(this.f72807i.get());
        }

        public final io.odeeo.internal.i2.e i() {
            return new io.odeeo.internal.i2.e(this.f72807i.get());
        }

        @Override // io.odeeo.internal.k1.a
        public void inject(io.odeeo.internal.l1.l lVar) {
        }

        public b(d dVar, q qVar, k kVar, o oVar, Context context, String str) {
            this.f72798d = this;
            this.f72792a = dVar;
            this.f72794b = context;
            this.f72796c = str;
            a(dVar, qVar, kVar, oVar, context, str);
        }

        public final void a(d dVar, q qVar, k kVar, o oVar, Context context, String str) {
            this.f72800e = io.odeeo.internal.a1.b.provider(io.odeeo.internal.x1.e.create());
            io.odeeo.internal.n2.a<io.odeeo.internal.x1.a> aVarProvider = io.odeeo.internal.a1.b.provider(io.odeeo.internal.x1.b.create());
            this.f72802f = aVarProvider;
            io.odeeo.internal.n2.a<OkHttpClient> aVarProvider2 = io.odeeo.internal.a1.b.provider(t.create(qVar, this.f72800e, aVarProvider));
            this.f72804g = aVarProvider2;
            io.odeeo.internal.n2.a<io.odeeo.internal.q2.s> aVarProvider3 = io.odeeo.internal.a1.b.provider(v.create(qVar, aVarProvider2));
            this.f72806h = aVarProvider3;
            io.odeeo.internal.n2.a<io.odeeo.internal.x1.k> aVarProvider4 = io.odeeo.internal.a1.b.provider(u.create(qVar, aVarProvider3));
            this.f72807i = aVarProvider4;
            this.f72808j = io.odeeo.internal.a1.b.provider(io.odeeo.internal.x1.i.create(aVarProvider4, this.f72806h));
            this.f72809k = io.odeeo.internal.a1.d.create(context);
            this.f72810l = new io.odeeo.internal.a1.a();
            this.f72811m = g.create(dVar);
            this.f72812n = io.odeeo.internal.a1.b.provider(e.create(dVar, this.f72809k));
            this.f72813o = io.odeeo.internal.a1.b.provider(io.odeeo.internal.k1.c.create());
            io.odeeo.internal.a1.c cVarCreate = io.odeeo.internal.a1.d.create(str);
            this.f72814p = cVarCreate;
            this.f72815q = io.odeeo.internal.e2.b.create(this.f72808j, this.f72812n, this.f72810l, this.f72813o, cVarCreate);
            this.f72816r = io.odeeo.internal.h2.b.create(this.f72808j, this.f72812n, this.f72813o, this.f72814p);
            io.odeeo.internal.n2.a<ConnectivityManager> aVarProvider5 = io.odeeo.internal.a1.b.provider(s.create(qVar, this.f72809k));
            this.f72817s = aVarProvider5;
            io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVarProvider6 = io.odeeo.internal.a1.b.provider(r.create(qVar, this.f72809k, aVarProvider5));
            this.f72818t = aVarProvider6;
            this.f72819u = io.odeeo.internal.a1.b.provider(io.odeeo.internal.h1.b.create(this.f72808j, this.f72810l, this.f72811m, this.f72815q, this.f72816r, aVarProvider6, this.f72809k, io.odeeo.internal.x1.o.create()));
            io.odeeo.internal.n2.a<io.odeeo.sdk.y> aVarProvider7 = io.odeeo.internal.a1.b.provider(z.create(this.f72809k));
            this.f72820v = aVarProvider7;
            this.f72821w = io.odeeo.internal.a1.b.provider(io.odeeo.sdk.s.create(this.f72812n, aVarProvider7));
            this.f72822x = io.odeeo.internal.i2.b.create(this.f72807i);
            this.f72823y = io.odeeo.internal.i2.d.create(this.f72807i);
            io.odeeo.internal.i2.f fVarCreate = io.odeeo.internal.i2.f.create(this.f72807i);
            this.f72824z = fVarCreate;
            io.odeeo.internal.c2.f fVarCreate2 = io.odeeo.internal.c2.f.create(this.f72811m, this.f72809k, this.f72818t, this.f72822x, this.f72823y, fVarCreate, io.odeeo.internal.x1.o.create());
            this.A = fVarCreate2;
            io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVarProvider8 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.e1.e.create(this.f72810l, this.f72819u, this.f72812n, this.f72821w, fVarCreate2, this.f72809k));
            this.B = aVarProvider8;
            this.C = io.odeeo.internal.g2.b.create(this.f72809k, this.f72810l, aVarProvider8);
            io.odeeo.internal.g2.d dVarCreate = io.odeeo.internal.g2.d.create(this.f72808j, this.f72819u, this.f72813o, this.f72814p);
            this.D = dVarCreate;
            this.E = io.odeeo.internal.a1.b.provider(io.odeeo.internal.j1.b.create(this.f72809k, this.C, dVarCreate, io.odeeo.internal.x1.o.create(), this.f72818t, this.f72808j));
            io.odeeo.internal.n2.a<io.odeeo.internal.a2.e> aVarProvider9 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.a2.f.create(this.f72809k));
            this.F = aVarProvider9;
            io.odeeo.internal.a1.a.setDelegate(this.f72810l, io.odeeo.internal.a1.b.provider(io.odeeo.internal.j2.b.create(this.f72809k, this.E, aVarProvider9)));
            this.G = io.odeeo.internal.a1.b.provider(io.odeeo.internal.h1.i.create(this.f72808j, this.f72810l, this.B, this.f72819u, this.f72809k, this.f72820v));
            i iVarCreate = i.create(dVar, this.f72809k);
            this.H = iVarCreate;
            this.I = io.odeeo.internal.a1.b.provider(io.odeeo.internal.x1.m.create(this.f72807i, this.f72811m, iVarCreate));
            io.odeeo.internal.n2.a<a.C0989a> aVarProvider10 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.m1.b.create(this.f72819u));
            this.J = aVarProvider10;
            this.K = io.odeeo.internal.a1.b.provider(w.create(aVarProvider10));
            this.L = io.odeeo.internal.a1.b.provider(c0.create());
            this.M = io.odeeo.internal.a1.b.provider(io.odeeo.internal.l1.c.create());
            io.odeeo.internal.n2.a<io.odeeo.internal.a2.b> aVarProvider11 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.a2.c.create(this.f72809k, this.f72810l));
            this.N = aVarProvider11;
            this.O = io.odeeo.internal.f2.c.create(this.f72810l, aVarProvider11, this.B);
            this.P = io.odeeo.internal.f2.f.create(this.f72808j, this.f72813o, this.f72814p);
            this.Q = io.odeeo.internal.a1.b.provider(io.odeeo.internal.c1.h.create());
            io.odeeo.internal.n2.a<y.a> aVarProvider12 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.l1.z.create());
            this.R = aVarProvider12;
            this.S = io.odeeo.internal.a1.b.provider(io.odeeo.internal.l1.f.create(this.O, this.P, this.Q, this.J, aVarProvider12));
            this.T = io.odeeo.internal.a1.b.provider(io.odeeo.internal.l1.o.create());
            this.U = io.odeeo.internal.a1.b.provider(p.create(oVar));
            this.V = f.create(dVar);
            io.odeeo.internal.d1.h hVarCreate = io.odeeo.internal.d1.h.create(this.f72809k);
            this.W = hVarCreate;
            this.X = io.odeeo.internal.d1.f.create(hVarCreate, this.U);
            io.odeeo.internal.d1.j jVarCreate = io.odeeo.internal.d1.j.create(this.U);
            this.Y = jVarCreate;
            this.Z = io.odeeo.internal.d1.c.create(this.U, this.V, this.W, this.X, jVarCreate);
            this.f72793a0 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.x1.g.create(this.f72809k));
            this.f72795b0 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.t1.g.create());
            io.odeeo.internal.n2.a<io.odeeo.internal.l1.j> aVarProvider13 = io.odeeo.internal.a1.b.provider(m.create(kVar));
            this.f72797c0 = aVarProvider13;
            this.f72799d0 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.l1.s.create(this.A, this.f72819u, aVarProvider13));
            this.f72801e0 = io.odeeo.internal.a1.b.provider(l.create(kVar, this.B));
            io.odeeo.internal.n2.a<a.C0994a> aVarProvider14 = io.odeeo.internal.a1.b.provider(io.odeeo.internal.o1.b.create(this.B, this.f72810l));
            this.f72803f0 = aVarProvider14;
            this.f72805g0 = io.odeeo.internal.a1.b.provider(n.create(kVar, this.J, this.K, this.L, this.M, this.S, this.T, this.Z, this.U, this.f72793a0, this.f72795b0, this.f72799d0, this.f72801e0, aVarProvider14, this.f72819u, this.B, this.f72810l));
        }

        @Override // io.odeeo.internal.k1.a
        public void inject(AdUnit adUnit) {
            a(adUnit);
        }

        public final io.odeeo.internal.c2.e a(io.odeeo.internal.c2.e eVar) {
            io.odeeo.internal.c2.g.injectRetryManagerProvider(eVar, io.odeeo.internal.x1.o.create());
            return eVar;
        }

        public final AdLoader a(AdLoader adLoader) {
            io.odeeo.internal.c1.e.injectRetryManagerProvider(adLoader, io.odeeo.internal.x1.o.create());
            return adLoader;
        }

        public final AdUnit a(AdUnit adUnit) {
            io.odeeo.sdk.d.injectMainThreadExecutor(adUnit, e());
            io.odeeo.sdk.d.injectConnectivityManager(adUnit, this.f72817s.get());
            io.odeeo.sdk.d.injectEventTrackingManager(adUnit, c());
            io.odeeo.sdk.d.injectAdLoader(adUnit, a());
            io.odeeo.sdk.d.injectImageController(adUnit, this.I.get());
            io.odeeo.sdk.d.injectOdeeoAudioManager(adUnit, this.f72821w.get());
            io.odeeo.sdk.d.injectAvailabilityCallback(adUnit, this.f72818t.get());
            io.odeeo.sdk.d.injectGenerateBidRequestDataUseCase(adUnit, d());
            io.odeeo.sdk.d.injectOdeeoSDKParameters(adUnit, this.G.get());
            io.odeeo.sdk.d.injectAdUnitBaseFactory(adUnit, b());
            return adUnit;
        }
    }

    public static final class c implements a.InterfaceC0981a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f72825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f72826b;

        public c() {
        }

        @Override // io.odeeo.internal.k1.a.InterfaceC0981a
        public io.odeeo.internal.k1.a build() {
            io.odeeo.internal.a1.e.checkBuilderRequirement(this.f72825a, Context.class);
            io.odeeo.internal.a1.e.checkBuilderRequirement(this.f72826b, String.class);
            return new b(new d(), new q(), new k(), new o(), this.f72825a, this.f72826b);
        }

        @Override // io.odeeo.internal.k1.a.InterfaceC0981a
        public c bundleId(String str) {
            this.f72826b = (String) io.odeeo.internal.a1.e.checkNotNull(str);
            return this;
        }

        @Override // io.odeeo.internal.k1.a.InterfaceC0981a
        public c context(Context context) {
            this.f72825a = (Context) io.odeeo.internal.a1.e.checkNotNull(context);
            return this;
        }
    }

    public static a.InterfaceC0981a builder() {
        return new c();
    }
}
