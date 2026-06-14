package com.ironsource;

import com.ironsource.D0;
import com.ironsource.InterfaceC3526i0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3629o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f38525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final T6 f38526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final V0 f38527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private L0 f38528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private InterfaceC3781x0 f38529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kg f38530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final WeakReference<J0> f38531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private C3531i5 f38532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final B5 f38533i;

    /* JADX INFO: renamed from: com.ironsource.o0$b */
    public static final class b implements sg {
        b() {
        }

        @Override // com.ironsource.sg
        public void a(int i10, @NotNull String errorReason) {
            Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            AbstractC3629o0.this.a(i10, errorReason);
        }

        @Override // com.ironsource.sg
        public void b(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            AbstractC3629o0.this.f38533i.e().a(C3531i5.a(AbstractC3629o0.this.f38532h), AbstractC3629o0.this.e().u());
            L0 l0J = AbstractC3629o0.this.j();
            if (l0J != null) {
                l0J.a(new C3696s0(AbstractC3629o0.this, instance.e()));
            }
        }

        @Override // com.ironsource.sg
        public void a(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            AbstractC3629o0.this.f().e().a().e(AbstractC3629o0.this.h());
            L0 l0J = AbstractC3629o0.this.j();
            if (l0J != null) {
                l0J.b(new C3696s0(AbstractC3629o0.this, instance.e()));
            }
        }
    }

    public AbstractC3629o0(@NotNull C3612n0 adTools, @NotNull AbstractC3747v0 adUnitData, @NotNull J0 listener, @NotNull T6 taskScheduler) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        this.f38525a = adUnitData;
        this.f38526b = taskScheduler;
        V0 v02 = new V0(adTools, adUnitData, D0.b.MEDIATION);
        this.f38527c = v02;
        this.f38530f = new kg(v02, adUnitData, c());
        this.f38531g = new WeakReference<>(listener);
        this.f38533i = v02.e();
        IronLog.INTERNAL.verbose("adFormat = " + adUnitData.b().a() + ", adUnitId = " + adUnitData.b().c());
    }

    @NotNull
    protected abstract C a();

    @NotNull
    public InterfaceC3526i0 d() {
        return this.f38530f.d() ? InterfaceC3526i0.b.f37339a : new InterfaceC3526i0.a(null, 1, null);
    }

    @NotNull
    protected final AbstractC3747v0 e() {
        return this.f38525a;
    }

    @NotNull
    protected final V0 f() {
        return this.f38527c;
    }

    @Nullable
    protected final C3454dd g() {
        return this.f38525a.b().f();
    }

    @NotNull
    protected final String h() {
        return this.f38525a.l();
    }

    @Nullable
    protected final InterfaceC3781x0 i() {
        return this.f38529e;
    }

    @Nullable
    protected final L0 j() {
        return this.f38528d;
    }

    @NotNull
    protected final kg k() {
        return this.f38530f;
    }

    private final b c() {
        return new b();
    }

    protected final void a(@Nullable InterfaceC3781x0 interfaceC3781x0) {
        this.f38529e = interfaceC3781x0;
    }

    protected final void b(@Nullable L0 l02) {
        this.f38528d = l02;
    }

    public void a(@NotNull L0 loadListener) {
        Intrinsics.checkNotNullParameter(loadListener, "loadListener");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38527c, (String) null, (String) null, 3, (Object) null));
        this.f38527c.a(b());
        this.f38528d = loadListener;
        this.f38533i.a(this.f38525a.u());
        this.f38532h = new C3531i5();
        this.f38530f.a(a());
    }

    @NotNull
    public C3663q0 b() {
        return new C3663q0(this.f38525a.b());
    }

    /* JADX INFO: renamed from: com.ironsource.o0$a */
    protected class a implements D {
        public a() {
        }

        @Override // com.ironsource.D
        public void a(@NotNull AbstractC3814z instance, @NotNull IronSourceError error) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(error, "error");
            IronLog.INTERNAL.verbose(AbstractC3629o0.this.a(instance.q()));
            AbstractC3629o0.this.f38533i.a().a(AbstractC3629o0.this.h(), error.getErrorCode(), error.getErrorMessage(), "");
            InterfaceC3781x0 interfaceC3781x0I = AbstractC3629o0.this.i();
            if (interfaceC3781x0I != null) {
                interfaceC3781x0I.c(error);
            }
        }

        @Override // com.ironsource.D
        public void b(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            IronLog.INTERNAL.verbose(AbstractC3629o0.this.a(instance.q()));
            AbstractC3629o0.this.k().b(instance);
            AbstractC3629o0.this.f38533i.a().g(AbstractC3629o0.this.h());
            AbstractC3629o0.this.f().l().b(AbstractC3629o0.this.e().b().a());
        }

        @Override // com.ironsource.D
        public void a(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            AbstractC3629o0.this.f38533i.a().a(AbstractC3629o0.this.h());
            J0 j02 = (J0) AbstractC3629o0.this.f38531g.get();
            if (j02 != null) {
                j02.e();
            }
        }
    }

    public final void a(@NotNull I adInstancePresenter, @NotNull InterfaceC3781x0 displayListener) {
        Intrinsics.checkNotNullParameter(adInstancePresenter, "adInstancePresenter");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.f38529e = displayListener;
        this.f38530f.a(adInstancePresenter);
    }

    public /* synthetic */ AbstractC3629o0(C3612n0 c3612n0, AbstractC3747v0 abstractC3747v0, J0 j02, T6 t62, int i10, kotlin.jvm.internal.l lVar) {
        this(c3612n0, abstractC3747v0, j02, (i10 & 8) != 0 ? new T6(U6.a(c3612n0.a())) : t62);
    }

    public final void a(boolean z10) {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38527c, (String) null, (String) null, 3, (Object) null));
        this.f38530f.a();
        if (z10) {
            this.f38527c.e().e().a(this.f38527c.f());
        }
    }

    protected final void a(int i10, @NotNull String errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        IronLog.INTERNAL.verbose(a("errorCode = " + i10 + ", errorReason = " + errorReason));
        this.f38533i.e().a(C3531i5.a(this.f38532h), i10, errorReason, this.f38525a.u());
        L0 l02 = this.f38528d;
        if (l02 != null) {
            l02.a(new IronSourceError(i10, errorReason));
        }
    }

    @NotNull
    protected final String a(@Nullable String str) {
        return C3612n0.a(this.f38527c, str, (String) null, 2, (Object) null);
    }
}
