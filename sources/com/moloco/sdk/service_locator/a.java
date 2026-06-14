package com.moloco.sdk.service_locator;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.common.C;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.B;
import com.moloco.sdk.internal.C3833b;
import com.moloco.sdk.internal.services.D;
import com.moloco.sdk.internal.services.SingleObserverBackgroundThenForegroundAnalyticsListener;
import com.moloco.sdk.internal.services.i0;
import com.moloco.sdk.internal.services.init.g;
import com.moloco.sdk.internal.services.j0;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3855o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.k0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m0;
import io.ktor.client.HttpClient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49575a = new a();

    /* JADX INFO: renamed from: com.moloco.sdk.service_locator.a$a, reason: collision with other inner class name */
    @StabilityInferred(parameters = 0)
    public static final class C0624a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0624a f49576a = new C0624a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49577b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.b
            @Override // oc.a
            public final Object invoke() {
                return a.C0624a.c();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f49578c = 8;

        public static final com.moloco.sdk.internal.services.o c() {
            return new com.moloco.sdk.internal.services.o(a.f49575a.a());
        }

        @NotNull
        public final k0 a() {
            return C3855o.a(g.f49607a.a(), b.f49579a.f());
        }

        @NotNull
        public final com.moloco.sdk.internal.services.o b() {
            return (com.moloco.sdk.internal.services.o) f49577b.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f49579a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49580b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.c
            @Override // oc.a
            public final Object invoke() {
                return a.b.a();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49581c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.d
            @Override // oc.a
            public final Object invoke() {
                return a.b.j();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49582d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.e
            @Override // oc.a
            public final Object invoke() {
                return a.b.b();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final kotlin.f f49583e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.f
            @Override // oc.a
            public final Object invoke() {
                return a.b.c();
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final kotlin.f f49584f = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.g
            @Override // oc.a
            public final Object invoke() {
                return a.b.i();
            }
        });

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f49585g = 8;

        public static final com.moloco.sdk.internal.services.analytics.b a() {
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVarC = i.f49618a.c();
            k kVar = k.f49627a;
            return new com.moloco.sdk.internal.services.analytics.b(mVarC, kVar.b(), kVar.c());
        }

        public static final com.moloco.sdk.internal.services.g b() {
            return new com.moloco.sdk.internal.services.g(ProcessLifecycleOwner.Companion.get().getLifecycle(), f49579a.h());
        }

        public static final com.moloco.sdk.internal.error.c c() {
            return new com.moloco.sdk.internal.error.c(c.f49586a.b(), new com.moloco.sdk.internal.error.api.b(h.f49611a.h(), com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a()));
        }

        public static final com.moloco.sdk.internal.ilrd.h i() {
            return new com.moloco.sdk.internal.ilrd.h(a.f49575a.a());
        }

        public static final SingleObserverBackgroundThenForegroundAnalyticsListener j() {
            return new SingleObserverBackgroundThenForegroundAnalyticsListener(f49579a.d(), h.f49611a.h());
        }

        @NotNull
        public final com.moloco.sdk.internal.services.analytics.a d() {
            return (com.moloco.sdk.internal.services.analytics.a) f49580b.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.w e() {
            return (com.moloco.sdk.internal.services.w) f49582d.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.error.b f() {
            return (com.moloco.sdk.internal.error.b) f49583e.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.ilrd.h g() {
            return (com.moloco.sdk.internal.ilrd.h) f49584f.getValue();
        }

        @NotNull
        public final SingleObserverBackgroundThenForegroundAnalyticsListener h() {
            return (SingleObserverBackgroundThenForegroundAnalyticsListener) f49581c.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f49586a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49587b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.h
            @Override // oc.a
            public final Object invoke() {
                return a.c.a();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f49588c = 8;

        public static final com.moloco.sdk.internal.services.config.b a() {
            return new com.moloco.sdk.internal.services.config.b();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.config.a b() {
            return (com.moloco.sdk.internal.services.config.a) f49587b.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f49589a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49590b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.i
            @Override // oc.a
            public final Object invoke() {
                return a.d.a();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f49591c = 8;

        public static final com.moloco.sdk.internal.error.crash.b a() {
            return new com.moloco.sdk.internal.error.crash.b(new com.moloco.sdk.internal.error.crash.e(kotlin.collections.b0.listOf(new com.moloco.sdk.internal.error.crash.filters.b()), new com.moloco.sdk.internal.error.api.b(h.f49611a.h(), com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a()), MetricsRecorder.Companion.withNoMediation()));
        }

        @NotNull
        public final com.moloco.sdk.internal.error.crash.a b() {
            return (com.moloco.sdk.internal.error.crash.a) f49590b.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f49592a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49593b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.j
            @Override // oc.a
            public final Object invoke() {
                return a.e.b();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49594c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.k
            @Override // oc.a
            public final Object invoke() {
                return a.e.f();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49595d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.l
            @Override // oc.a
            public final Object invoke() {
                return a.e.c();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final kotlin.f f49596e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.m
            @Override // oc.a
            public final Object invoke() {
                return a.e.n();
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final kotlin.f f49597f = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.n
            @Override // oc.a
            public final Object invoke() {
                return a.e.e();
            }
        });

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final kotlin.f f49598g = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.o
            @Override // oc.a
            public final Object invoke() {
                return a.e.d();
            }
        });

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final kotlin.f f49599h = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.p
            @Override // oc.a
            public final Object invoke() {
                return a.e.a();
            }
        });

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f49600i = 8;

        public static final com.moloco.sdk.internal.services.q a() {
            return new com.moloco.sdk.internal.services.q(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.c0 b() {
            return new com.moloco.sdk.internal.services.c0(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.e0 c() {
            return new com.moloco.sdk.internal.services.e0(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.g0 d() {
            return new com.moloco.sdk.internal.services.g0(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.v e() {
            return new com.moloco.sdk.internal.services.v(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.i f() {
            return new com.moloco.sdk.internal.services.i(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.k n() {
            return new com.moloco.sdk.internal.services.k(a.f49575a.a());
        }

        @NotNull
        public final com.moloco.sdk.internal.services.p g() {
            return (com.moloco.sdk.internal.services.p) f49599h.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.b0 h() {
            return (com.moloco.sdk.internal.services.b0) f49593b.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.d0 i() {
            return (com.moloco.sdk.internal.services.d0) f49595d.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.f0 j() {
            return (com.moloco.sdk.internal.services.f0) f49598g.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.h0 k() {
            return (com.moloco.sdk.internal.services.h0) f49597f.getValue();
        }

        @NotNull
        public final j0 l() {
            return (j0) f49594c.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.j m() {
            return (com.moloco.sdk.internal.services.j) f49596e.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f49607a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49608b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.t
            @Override // oc.a
            public final Object invoke() {
                return a.g.d();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49609c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.u
            @Override // oc.a
            public final Object invoke() {
                return a.g.c();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f49610d = 8;

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j c() {
            g gVar = f49607a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l lVarB = gVar.b();
            e eVar = e.f49592a;
            com.moloco.sdk.internal.services.h0 h0VarK = eVar.k();
            b bVar = b.f49579a;
            com.moloco.sdk.internal.error.b bVarF = bVar.f();
            i iVar = i.f49618a;
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j(gVar.b(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d(eVar.k(), bVar.f(), iVar.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b(lVarB, h0VarK, bVarF, iVar.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.s(a.f49575a.a(), "com.moloco.sdk.xenoss.sdkdevkit.android.cache"));
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l d() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l) c.f49586a.b().a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l.class, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.m.a());
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t a() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t) f49609c.getValue();
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l b() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l) f49608b.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f49611a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49612b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.v
            @Override // oc.a
            public final Object invoke() {
                return a.h.l();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49613c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.w
            @Override // oc.a
            public final Object invoke() {
                return a.h.k();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49614d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.x
            @Override // oc.a
            public final Object invoke() {
                return a.h.b();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final kotlin.f f49615e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.y
            @Override // oc.a
            public final Object invoke() {
                return a.h.m();
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final kotlin.f f49616f = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.z
            @Override // oc.a
            public final Object invoke() {
                return a.h.a();
            }
        });

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f49617g = 8;

        public static final ActivityManager a() {
            Object systemService = a.f49575a.a().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return (ActivityManager) systemService;
        }

        public static final com.moloco.sdk.internal.services.u b() {
            return new com.moloco.sdk.internal.services.u(a.f49575a.a());
        }

        public static final com.moloco.sdk.internal.services.proto.b k() {
            return new com.moloco.sdk.internal.services.proto.b();
        }

        public static final com.moloco.sdk.internal.services.n l() {
            return new com.moloco.sdk.internal.services.n();
        }

        public static final B m() {
            return new B();
        }

        @NotNull
        public final ActivityManager c() {
            return (ActivityManager) f49616f.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.r d() {
            return (com.moloco.sdk.internal.services.r) f49614d.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.s e() {
            return new com.moloco.sdk.internal.services.t(f(), k.f49627a.b());
        }

        @NotNull
        public final l0 f() {
            return new m0(a.f49575a.a());
        }

        @NotNull
        public final com.moloco.sdk.internal.services.proto.a g() {
            return (com.moloco.sdk.internal.services.proto.a) f49613c.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.l h() {
            return (com.moloco.sdk.internal.services.l) f49612b.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.a i() {
            return (com.moloco.sdk.internal.a) f49615e.getValue();
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 j() {
            return new Q();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f49618a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49619b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.a0
            @Override // oc.a
            public final Object invoke() {
                return a.i.e();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49620c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.b0
            @Override // oc.a
            public final Object invoke() {
                return a.i.f();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49621d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.c0
            @Override // oc.a
            public final Object invoke() {
                return a.i.h();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final kotlin.f f49622e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.d0
            @Override // oc.a
            public final Object invoke() {
                return a.i.g();
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f49623f = 8;

        public static final HttpClient e() {
            e eVar = e.f49592a;
            return com.moloco.sdk.internal.http.a.a(eVar.h().invoke(), eVar.l().invoke());
        }

        public static final com.moloco.sdk.internal.services.f f() {
            return new com.moloco.sdk.internal.services.f(a.f49575a.a(), e.f49592a.l());
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m g() {
            return com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m.f52776a.a(f49618a.d());
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.p h() {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.p(a.f49575a.a());
        }

        @NotNull
        public final HttpClient a() {
            return (HttpClient) f49619b.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.b b() {
            return (com.moloco.sdk.internal.services.b) f49620c.getValue();
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m c() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m) f49622e.getValue();
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.o d() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.o) f49621d.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f49624a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49625b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.e0
            @Override // oc.a
            public final Object invoke() {
                return a.j.a();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f49626c = 8;

        public static final D a() {
            SharedPreferences sharedPreferences = a.f49575a.a().getSharedPreferences("moloco_sdk_preferences", 0);
            Intrinsics.checkNotNull(sharedPreferences);
            return new D(sharedPreferences);
        }

        @NotNull
        public final i0 b() {
            return (i0) f49625b.getValue();
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f49627a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final kotlin.f f49628b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.f0
            @Override // oc.a
            public final Object invoke() {
                return a.k.g();
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49629c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.g0
            @Override // oc.a
            public final Object invoke() {
                return a.k.h();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49630d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.h0
            @Override // oc.a
            public final Object invoke() {
                return a.k.a();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f49631e = 8;

        public static final com.moloco.sdk.internal.services.events.c a() {
            return new com.moloco.sdk.internal.services.events.c();
        }

        public static final com.moloco.sdk.internal.services.usertracker.c g() {
            return new com.moloco.sdk.internal.services.usertracker.c(j.f49624a.b());
        }

        public static final com.moloco.sdk.internal.services.usertracker.g h() {
            k kVar = f49627a;
            return new com.moloco.sdk.internal.services.usertracker.g(kVar.e(), kVar.d());
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a b() {
            e eVar = e.f49592a;
            com.moloco.sdk.internal.services.b0 b0VarH = eVar.h();
            com.moloco.sdk.internal.services.b bVarB = i.f49618a.b();
            j0 j0VarL = eVar.l();
            com.moloco.sdk.internal.services.j jVarM = eVar.m();
            com.moloco.sdk.internal.services.usertracker.e eVarF = f();
            h hVar = h.f49611a;
            return new com.moloco.sdk.internal.services.events.a(b0VarH, bVarB, j0VarL, jVarM, eVarF, hVar.d(), hVar.g(), c(), BuildConfig.SDK_VERSION_NAME);
        }

        @NotNull
        public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b c() {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b) f49630d.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.usertracker.b d() {
            return (com.moloco.sdk.internal.services.usertracker.b) f49628b.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.usertracker.d e() {
            return new com.moloco.sdk.internal.services.usertracker.a();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.usertracker.e f() {
            return (com.moloco.sdk.internal.services.usertracker.e) f49629c.getValue();
        }
    }

    @NotNull
    public final Context a() {
        return com.moloco.sdk.internal.android_context.b.a(null, 1, null);
    }

    @StabilityInferred(parameters = 0)
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static volatile com.moloco.sdk.internal.g f49602b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f49601a = new f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final kotlin.f f49603c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.q
            @Override // oc.a
            public final Object invoke() {
                return a.f.f();
            }
        });

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final kotlin.f f49604d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.r
            @Override // oc.a
            public final Object invoke() {
                return a.f.d();
            }
        });

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final kotlin.f f49605e = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.service_locator.s
            @Override // oc.a
            public final Object invoke() {
                return a.f.e();
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f49606f = 8;

        public static final com.moloco.sdk.internal.services.init.e d() {
            e eVar = e.f49592a;
            return new com.moloco.sdk.internal.services.init.e(eVar.l(), eVar.h(), k.f49627a.f(), BuildConfig.SDK_VERSION_NAME, BuildConfig.MOLOCO_ENDPOINT_INIT_CONFIG, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, i.f49618a.a());
        }

        public static final com.moloco.sdk.internal.services.init.l e() {
            com.moloco.sdk.internal.services.init.d dVarA = f49601a.a();
            g.a aVar = com.moloco.sdk.internal.services.init.g.f49385a;
            SharedPreferences sharedPreferences = a.f49575a.a().getSharedPreferences("moloco_sdk_init_cache", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new com.moloco.sdk.internal.services.init.l(dVarA, aVar.a(sharedPreferences), CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))));
        }

        public static final com.moloco.sdk.internal.services.init.n f() {
            return new com.moloco.sdk.internal.services.init.n(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c.a());
        }

        @NotNull
        public final com.moloco.sdk.internal.g a(@NotNull Init.SDKInitResponse initResponse) {
            Intrinsics.checkNotNullParameter(initResponse, "initResponse");
            com.moloco.sdk.internal.g c3833b = f49602b;
            if (c3833b == null) {
                synchronized (this) {
                    c3833b = f49602b;
                    if (c3833b == null) {
                        c3833b = new C3833b(initResponse, k.f49627a.b(), h.f49611a.e());
                        f49602b = c3833b;
                    }
                }
            }
            return c3833b;
        }

        @NotNull
        public final com.moloco.sdk.internal.services.init.j b() {
            return (com.moloco.sdk.internal.services.init.j) f49605e.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.init.k c() {
            return (com.moloco.sdk.internal.services.init.k) f49603c.getValue();
        }

        @NotNull
        public final com.moloco.sdk.internal.services.init.d a() {
            return (com.moloco.sdk.internal.services.init.d) f49604d.getValue();
        }
    }
}
