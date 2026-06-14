package com.ironsource;

import com.ironsource.N0;
import com.ironsource.Z2;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final N0 f36230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final H0 f36231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final E2 f36232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f36233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f36234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f36235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f36237h;

    public Z2(@NotNull N0 loadingData, @NotNull H0 interactionData, @NotNull E2 mListener) {
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.f36230a = loadingData;
        this.f36231b = interactionData;
        this.f36232c = mListener;
        this.f36233d = kotlin.g.lazy(new a());
        this.f36234e = kotlin.g.lazy(new b());
        this.f36235f = loadingData.b() > 0;
        this.f36236g = interactionData.b() > 0;
        this.f36237h = loadingData.a() == N0.a.MANUAL_WITH_LOAD_ON_SHOW;
    }

    private final C3741ub c() {
        return (C3741ub) this.f36233d.getValue();
    }

    private final C3741ub d() {
        return (C3741ub) this.f36234e.getValue();
    }

    private final void f() {
        if (this.f36237h) {
            c().b();
        }
    }

    private final void g() {
        if (this.f36237h) {
            d().b();
        }
    }

    public final void b() {
        IronLog.INTERNAL.verbose();
        g();
    }

    public final void e() {
        IronLog.INTERNAL.verbose();
        b(this.f36231b.b());
    }

    public final void h() {
        if (!this.f36235f) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
        } else {
            IronLog.INTERNAL.verbose();
            a(this.f36230a.b());
        }
    }

    public final void a() {
        IronLog.INTERNAL.verbose();
        f();
    }

    private final void b(long j10) {
        if (this.f36237h && this.f36236g) {
            d().a(j10);
        }
    }

    private final void a(long j10) {
        if (this.f36237h && this.f36235f) {
            c().a(j10);
        }
    }

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3741ub invoke() {
            final Z2 z22 = Z2.this;
            return new C3741ub(new Runnable() { // from class: com.ironsource.ej
                @Override // java.lang.Runnable
                public final void run() {
                    Z2.a.a(z22);
                }
            }, com.ironsource.lifecycle.b.d(), new Mf());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(Z2 this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.f36232c.c();
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3741ub invoke() {
            final Z2 z22 = Z2.this;
            return new C3741ub(new Runnable() { // from class: com.ironsource.fj
                @Override // java.lang.Runnable
                public final void run() {
                    Z2.b.a(z22);
                }
            }, com.ironsource.lifecycle.b.d(), new Mf());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(Z2 this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.f36232c.d();
        }
    }
}
