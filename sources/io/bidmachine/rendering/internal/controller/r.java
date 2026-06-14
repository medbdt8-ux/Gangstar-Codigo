package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import io.bidmachine.util.cache.MediaFileCacheManager;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import t9.k;

/* JADX INFO: loaded from: classes9.dex */
public class r implements io.bidmachine.rendering.internal.controller.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w9.d f63882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f63883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v9.a f63884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f63885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.animation.b f63886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.state.a f63887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Queue f63888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f63889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f63890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f63891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f63892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    t9.k f63893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile u f63894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    volatile u f63895n;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63896a;

        static {
            int[] iArr = new int[CacheType.values().length];
            f63896a = iArr;
            try {
                iArr[CacheType.FullLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63896a[CacheType.PartialLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63896a[CacheType.StreamLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class c implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f63898a;

        public c(s sVar) {
            this.f63898a = sVar;
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a(PrivacySheetParams privacySheetParams) {
            this.f63898a.a(privacySheetParams);
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void b() {
            r.this.D();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void c() {
            r.this.Q();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void d() {
            this.f63898a.d();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void e() {
            if (!r.this.I()) {
                b();
            } else {
                r.this.U();
                r.this.V();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void f() {
            this.f63898a.f();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void g() {
            this.f63898a.onAdClicked();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            r.this.n(brokenCreativeEvent);
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a() {
            r.this.P();
        }
    }

    private class d implements k.d {
        private d() {
        }

        @Override // t9.k.d
        public void a() {
            r.this.O();
        }

        @Override // t9.k.d
        public void onLoaded() {
            r.this.S();
        }

        /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        @Override // t9.k.d
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            r.this.n(brokenCreativeEvent);
        }
    }

    public r(Context context, v9.a aVar, s sVar, io.bidmachine.rendering.internal.animation.b bVar) {
        w9.d dVar = new w9.d("AdController");
        this.f63882a = dVar;
        this.f63887f = new io.bidmachine.rendering.internal.state.d(dVar.toString());
        this.f63883b = context.getApplicationContext();
        this.f63884c = aVar;
        this.f63885d = sVar;
        this.f63886e = bVar;
        this.f63888g = new ConcurrentLinkedQueue();
        this.f63889h = new AtomicBoolean(false);
        this.f63890i = new AtomicBoolean(false);
        this.f63891j = new AtomicBoolean(false);
        this.f63892k = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(u uVar) {
        k(uVar, this.f63895n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(u uVar) {
        uVar.d();
        uVar.onShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        final s sVar = this.f63885d;
        Objects.requireNonNull(sVar);
        io.bidmachine.rendering.internal.t tVar = new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.n
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                sVar.b();
            }
        };
        u uVar = this.f63894m;
        if (uVar == null) {
            tVar.run();
        } else {
            uVar.a(true);
            this.f63886e.a(uVar.f(), AnimationEventType.Disappear, false, (Runnable) null, (Runnable) tVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        Utils.ifNotNull(this.f63894m, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.b
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63707a.B((u) obj);
            }
        });
    }

    private void k(final u uVar, u uVar2) {
        Utils.ifNotNull(uVar2, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.d
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63711a.w((u) obj);
            }
        });
        this.f63886e.a(uVar.f(), AnimationEventType.Appear, false, (Runnable) null, (Runnable) new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.e
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                r.C(uVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(u uVar, Error error) {
        this.f63885d.a(uVar, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(AdPhaseParams adPhaseParams) {
        if (this.f63893l != null) {
            return;
        }
        t9.k kVar = new t9.k(this.f63883b, adPhaseParams, this.f63886e);
        this.f63893l = kVar;
        kVar.setListener(new d(this, null));
        this.f63893l.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(oc.a aVar) {
        ((MediaFileCacheManager) aVar.invoke()).unholdMediaFiles(this.f63882a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(final u uVar) {
        io.bidmachine.rendering.internal.t tVar = new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.g
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                this.f63713a.y(uVar);
            }
        };
        uVar.a(true);
        this.f63886e.a(uVar.f(), AnimationEventType.Disappear, false, (Runnable) null, (Runnable) tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(u uVar) {
        if (this.f63887f.i()) {
            V();
            this.f63885d.c(this);
        }
    }

    boolean E(u uVar) {
        return this.f63888g.remove(uVar);
    }

    CacheType F() {
        return this.f63884c.getCacheType();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void y(u uVar) {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "removeAndDestroyAdPhaseController (%s)", uVar);
        Utils.ifNotNull(uVar, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.j
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63876a.E((u) obj);
            }
        });
        t(uVar);
    }

    u H() {
        return (u) this.f63888g.peek();
    }

    boolean I() {
        return H() != null;
    }

    boolean J() {
        Iterator it = this.f63888g.iterator();
        while (it.hasNext()) {
            if (!((u) it.next()).b()) {
                return false;
            }
        }
        return true;
    }

    void K() {
        if (this.f63889h.compareAndSet(false, true)) {
            for (u uVar : this.f63888g) {
                io.bidmachine.rendering.internal.n.b(this.f63882a, "loadAdPhase (%s)", uVar);
                uVar.c();
            }
        }
    }

    void L() {
        final AdPhaseParams placeholderParams = this.f63884c.getPlaceholderParams();
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.t() { // from class: io.bidmachine.rendering.internal.controller.c
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                this.f63709a.m(placeholderParams);
            }
        });
    }

    void M() {
        if (this.f63887f.k()) {
            this.f63885d.a(this);
        }
    }

    boolean N() {
        if (!this.f63887f.a(true)) {
            return false;
        }
        this.f63885d.b(this);
        return true;
    }

    void O() {
        this.f63885d.h();
    }

    void P() {
        if (this.f63892k.compareAndSet(true, false)) {
            this.f63885d.a();
        }
    }

    void Q() {
        if (this.f63892k.compareAndSet(false, true)) {
            this.f63885d.c();
        }
    }

    void R() {
        t9.k kVar = this.f63893l;
        if (kVar != null && this.f63891j.compareAndSet(true, false)) {
            kVar.i();
            this.f63885d.b(kVar);
        }
    }

    void S() {
        N();
    }

    void T() {
        t9.k kVar = this.f63893l;
        if (kVar != null && this.f63891j.compareAndSet(false, true)) {
            this.f63885d.a(kVar);
            kVar.j();
        }
    }

    void U() {
        if (this.f63890i.compareAndSet(false, true)) {
            this.f63885d.g();
            this.f63895n = this.f63894m;
            u uVarH = H();
            if (uVarH == null) {
                u(this.f63895n, this.f63895n == null ? new Error("No ad phase to show") : null);
            } else {
                if (this.f63895n != uVarH) {
                    E(uVarH);
                    uVarH.a(new c(this.f63885d));
                    this.f63894m = uVarH;
                    this.f63886e.a(uVarH.f(), AnimationEventType.Appear);
                }
                this.f63885d.a(uVarH);
                R();
            }
            this.f63890i.set(false);
        }
    }

    public boolean n() {
        return this.f63887f.b();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void onShown() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "onShown", new Object[0]);
        Utils.ifNotNull(this.f63894m, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.p
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63879a.z((u) obj);
            }
        });
    }

    boolean p(u uVar) {
        return this.f63888g.add(uVar);
    }

    boolean q(Error error) {
        if (!this.f63887f.a(false)) {
            return false;
        }
        this.f63885d.a(this, error);
        return true;
    }

    void s() {
        this.f63888g.clear();
    }

    void t(u uVar) {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "destroyAdPhaseController (%s)", uVar);
        Utils.ifNotNull(uVar, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.f
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                ((u) obj).a();
            }
        });
        if (this.f63894m == uVar) {
            this.f63894m = null;
        }
        if (this.f63895n == uVar) {
            this.f63895n = null;
        }
    }

    public String toString() {
        return this.f63882a.toString();
    }

    void u(final u uVar, Error error) {
        Utils.ifNotNull(error, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.q
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63880a.l(uVar, (Error) obj);
            }
        });
        D();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void a() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "destroy", new Object[0]);
        this.f63886e.a();
        t(this.f63894m);
        Iterator it = this.f63888g.iterator();
        while (it.hasNext()) {
            t((u) it.next());
        }
        s();
        Utils.ifNotNull(this.f63893l, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.k
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                ((t9.k) obj).b();
            }
        });
        this.f63893l = null;
        Utils.ifNotNull(Rendering.getMediaFileCacheManagerProvider(), new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.l
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f63877a.o((oc.a) obj);
            }
        });
        this.f63887f.a();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void c() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "load (cacheType - %s)", F());
        Queue<AdPhaseParams> adPhaseParamsQueue = this.f63884c.getAdPhaseParamsQueue();
        if (adPhaseParamsQueue.isEmpty()) {
            this.f63885d.a(this, new Error("Ad phase queue is empty"));
            return;
        }
        if (n()) {
            this.f63885d.b(this);
            return;
        }
        if (this.f63887f.c()) {
            for (AdPhaseParams adPhaseParams : adPhaseParamsQueue) {
                w9.d dVar = new w9.d("AdPhaseController");
                p(new h(this.f63883b, adPhaseParams, this.f63882a, dVar, new io.bidmachine.rendering.internal.state.c(dVar.toString(), io.bidmachine.rendering.internal.g.f()), new b(), this.f63886e));
            }
            int i10 = a.f63896a[F().ordinal()];
            if (i10 == 1) {
                K();
                return;
            }
            if (i10 == 2) {
                L();
                K();
            } else {
                if (i10 != 3) {
                    return;
                }
                L();
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public boolean d() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "performShow", new Object[0]);
        this.f63887f.l();
        u uVar = this.f63894m;
        if (uVar == null) {
            T();
            K();
            return false;
        }
        if (!this.f63887f.m()) {
            return true;
        }
        uVar.d();
        return true;
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void e() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "onCollapsed", new Object[0]);
        Utils.ifNotNull(this.f63894m, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.i
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                ((u) obj).e();
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void f() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "performHide", new Object[0]);
        Utils.ifNotNull(this.f63894m, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.m
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                ((u) obj).a(false);
            }
        });
        R();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void g() {
        io.bidmachine.rendering.internal.n.b(this.f63882a, "onExpanded", new Object[0]);
        Utils.ifNotNull(this.f63894m, new io.bidmachine.util.f() { // from class: io.bidmachine.rendering.internal.controller.o
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                ((u) obj).g();
            }
        });
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public Orientation h() {
        return this.f63884c.getOrientation();
    }

    void n(BrokenCreativeEvent brokenCreativeEvent) {
        if (this.f63887f.h()) {
            return;
        }
        this.f63885d.a(brokenCreativeEvent);
    }

    class b implements v {
        b() {
        }

        @Override // io.bidmachine.rendering.internal.controller.v
        public void a(u uVar) {
            io.bidmachine.rendering.internal.n.b(r.this.f63882a, "onAdPhaseLoaded (%s)", uVar);
            if (r.this.J()) {
                r.this.U();
                r.this.N();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.v
        public void a(u uVar, Error error) {
            io.bidmachine.rendering.internal.n.a(r.this.f63882a, "onAdPhaseFailToLoad (%s) - %s", uVar, error);
            r.this.y(uVar);
            if (r.this.n()) {
                if (r.this.f63887f.d()) {
                    r.this.u(uVar, new Error("Fail to load after show (CacheType - " + r.this.F() + ") - " + error));
                    return;
                }
                r.this.M();
                return;
            }
            r.this.q(error);
        }
    }
}
