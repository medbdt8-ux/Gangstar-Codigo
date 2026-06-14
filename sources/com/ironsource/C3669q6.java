package com.ironsource;

import android.app.Activity;
import com.ironsource.D0;
import com.ironsource.InterfaceC3604mb;
import com.ironsource.InterfaceC3610mf;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.q6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3669q6 implements InterfaceC3548j6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ib f38708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final V0 f38709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f38710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private InterfaceC3719t6 f38711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final oc.q f38712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final InterfaceC3610mf f38713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f38714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private b f38715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private a f38716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kg f38717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private InterfaceC3610mf.a f38718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Long f38719l;

    /* JADX INFO: renamed from: com.ironsource.q6$a */
    public interface a {
        void a(@NotNull C3669q6 c3669q6, @Nullable IronSourceError ironSourceError);

        void a(@NotNull C3669q6 c3669q6, @NotNull LevelPlayAdInfo levelPlayAdInfo);
    }

    /* JADX INFO: renamed from: com.ironsource.q6$b */
    public interface b {
        void a(@NotNull C3669q6 c3669q6);

        void b(@NotNull C3669q6 c3669q6, @Nullable IronSourceError ironSourceError);

        void b(@NotNull C3669q6 c3669q6, @NotNull LevelPlayAdInfo levelPlayAdInfo);

        void c(@NotNull C3669q6 c3669q6, @NotNull LevelPlayAdInfo levelPlayAdInfo);
    }

    /* JADX INFO: renamed from: com.ironsource.q6$d */
    /* synthetic */ class d extends FunctionReferenceImpl implements oc.q {
        d(Object obj) {
            super(3, obj, C3669q6.class, "createAdInstance", "createAdInstance(Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstanceData;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstancePayload;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/listeners/FullscreenAdInstanceListener;)Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/FullscreenAdInstance;", 0);
        }

        @Override // oc.q
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3532i6 invoke(@NotNull A p02, @NotNull G p12, @NotNull InterfaceC3548j6 p22) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p22, "p2");
            return ((C3669q6) this.receiver).a(p02, p12, p22);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.q6$e */
    static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f38721a = new e();

        e() {
            super(1);
        }

        public final void a(@NotNull C3669q6 weak) {
            Intrinsics.checkNotNullParameter(weak, "$this$weak");
            b bVar = weak.f38715h;
            if (bVar != null) {
                bVar.a(weak);
            }
            weak.f38717j.b();
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C3669q6) obj);
            return kotlin.m.f77947a;
        }
    }

    public C3669q6(@NotNull Ib mediationServices, @NotNull V0 adUnitTools, @NotNull AbstractC3747v0 adUnitData, @NotNull InterfaceC3719t6 fullscreenListener, @Nullable mg mgVar, @Nullable oc.q qVar, @NotNull InterfaceC3610mf taskScheduler, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(mediationServices, "mediationServices");
        Intrinsics.checkNotNullParameter(adUnitTools, "adUnitTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(fullscreenListener, "fullscreenListener");
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f38708a = mediationServices;
        this.f38709b = adUnitTools;
        this.f38710c = adUnitData;
        this.f38711d = fullscreenListener;
        this.f38712e = qVar;
        this.f38713f = taskScheduler;
        this.f38714g = currentTimeProvider;
        this.f38717j = a(mgVar);
    }

    protected final void finalize() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38709b, "finalizing ad unit", (String) null, 2, (Object) null));
        InterfaceC3610mf.a aVar = this.f38718k;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() {
        return this.f38710c.l();
    }

    private final InterfaceC3604mb<kotlin.m> f() {
        if (!this.f38717j.d()) {
            return new InterfaceC3604mb.a(new IronSourceError(509, "show called while ad unit is not ready to show"));
        }
        if (this.f38708a.p().a(c(), b()).d()) {
            return new InterfaceC3604mb.a(new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, "placement " + c() + " is capped"));
        }
        if (!this.f38708a.f().a(this.f38710c.b().c()).d()) {
            return new InterfaceC3604mb.b(kotlin.m.f77947a);
        }
        return new InterfaceC3604mb.a(new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "adUnitId " + this.f38710c.b().c() + " is capped"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        InterfaceC3610mf.a aVar = this.f38718k;
        if (aVar != null) {
            aVar.a();
        }
        long jB = this.f38709b.b(b());
        InterfaceC3610mf interfaceC3610mf = this.f38713f;
        InterfaceC3610mf.b bVarA = U6.a(this, e.f38721a);
        Duration.Companion companion = Duration.f78311b;
        this.f38718k = interfaceC3610mf.a(bVarA, DurationKt.toDuration(jB, DurationUnit.f78320c));
    }

    private final void h() {
        String strC = c();
        if (strC.length() > 0) {
            this.f38708a.a().b(strC, b());
            L3 l3A = this.f38708a.p().a(strC, b());
            if (l3A.d()) {
                this.f38709b.e().a().b(strC, l3A.e());
            }
        }
    }

    @NotNull
    public final InterfaceC3719t6 d() {
        return this.f38711d;
    }

    @Nullable
    public final LevelPlayAdInfo e() {
        AbstractC3814z abstractC3814zC = this.f38717j.c();
        if (abstractC3814zC != null) {
            return abstractC3814zC.e();
        }
        return null;
    }

    public final void a(@NotNull InterfaceC3719t6 interfaceC3719t6) {
        Intrinsics.checkNotNullParameter(interfaceC3719t6, "<set-?>");
        this.f38711d = interfaceC3719t6;
    }

    @Override // com.ironsource.D
    public void b(@NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.f38717j.b(instance);
        this.f38709b.e().a().g(c());
        this.f38708a.h().b(com.unity3d.mediation.a.a(b()));
    }

    public final void a(@NotNull b loadListener) {
        Intrinsics.checkNotNullParameter(loadListener, "loadListener");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38709b, (String) null, (String) null, 3, (Object) null));
        this.f38715h = loadListener;
        this.f38719l = Long.valueOf(this.f38714g.a());
        this.f38709b.a(new C3663q0(this.f38710c.b()));
        C c10 = new C() { // from class: com.ironsource.cl
            @Override // com.ironsource.C
            public final AbstractC3814z a(A a10, G g10) {
                return C3669q6.a(this.f36884a, a10, g10);
            }
        };
        this.f38709b.e().e().a(this.f38710c.u());
        this.f38717j.a(c10);
    }

    /* JADX INFO: renamed from: com.ironsource.q6$c */
    public static final class c implements sg {
        c() {
        }

        @Override // com.ironsource.sg
        public void a(int i10, @NotNull String errorReason) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            Long l10 = C3669q6.this.f38719l;
            if (l10 != null) {
                lValueOf = Long.valueOf(C3669q6.this.f38714g.a() - l10.longValue());
            } else {
                lValueOf = null;
            }
            C3669q6.this.f38709b.e().e().a(lValueOf != null ? lValueOf.longValue() : 0L, i10, errorReason, C3669q6.this.f38710c.u());
            b bVar = C3669q6.this.f38715h;
            if (bVar != null) {
                bVar.b(C3669q6.this, new IronSourceError(i10, errorReason));
            }
        }

        @Override // com.ironsource.sg
        public void b(@NotNull AbstractC3814z instance) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(instance, "instance");
            Long l10 = C3669q6.this.f38719l;
            if (l10 != null) {
                lValueOf = Long.valueOf(C3669q6.this.f38714g.a() - l10.longValue());
            } else {
                lValueOf = null;
            }
            C3669q6.this.f38709b.e().e().a(lValueOf != null ? lValueOf.longValue() : 0L, C3669q6.this.f38710c.u());
            C3669q6.this.g();
            b bVar = C3669q6.this.f38715h;
            if (bVar != null) {
                bVar.b(C3669q6.this, instance.e());
            }
        }

        @Override // com.ironsource.sg
        public void a(@NotNull AbstractC3814z instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            C3669q6.this.f38709b.e().a().e(C3669q6.this.c());
            C3669q6.this.g();
            b bVar = C3669q6.this.f38715h;
            if (bVar != null) {
                bVar.c(C3669q6.this, instance.e());
            }
        }
    }

    @Override // com.ironsource.InterfaceC3548j6
    public void b(@NotNull C3532i6 fullscreenInstance) {
        Intrinsics.checkNotNullParameter(fullscreenInstance, "fullscreenInstance");
        this.f38709b.e().a().b(c());
        this.f38711d.onClosed();
    }

    private final LevelPlay.AdFormat b() {
        return this.f38710c.b().e();
    }

    public /* synthetic */ C3669q6(Ib ib2, V0 v02, AbstractC3747v0 abstractC3747v0, InterfaceC3719t6 interfaceC3719t6, mg mgVar, oc.q qVar, InterfaceC3610mf interfaceC3610mf, InterfaceC3667q4 interfaceC3667q4, int i10, kotlin.jvm.internal.l lVar) {
        this(ib2, v02, abstractC3747v0, interfaceC3719t6, (i10 & 16) != 0 ? null : mgVar, (i10 & 32) != 0 ? null : qVar, (i10 & 64) != 0 ? new T6(U6.a(v02.a())) : interfaceC3610mf, (i10 & 128) != 0 ? new InterfaceC3667q4.a() : interfaceC3667q4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3814z a(C3669q6 this$0, A instanceData, G adInstancePayload) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        oc.q dVar = this$0.f38712e;
        if (dVar == null) {
            dVar = new d(this$0);
        }
        return (AbstractC3814z) dVar.invoke(instanceData, adInstancePayload, this$0);
    }

    public final void a(@NotNull Activity activity, @NotNull a displayListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(C3612n0.a(this.f38709b, (String) null, (String) null, 3, (Object) null));
        this.f38716i = displayListener;
        this.f38709b.e().a().a(activity, c());
        InterfaceC3604mb<kotlin.m> interfaceC3604mbF = f();
        if (interfaceC3604mbF instanceof InterfaceC3604mb.a) {
            IronSourceError ironSourceErrorB = ((InterfaceC3604mb.a) interfaceC3604mbF).b();
            ironLog.verbose(C3612n0.a(this.f38709b, ironSourceErrorB.getErrorMessage(), (String) null, 2, (Object) null));
            this.f38709b.e().a().a(c(), ironSourceErrorB.getErrorCode(), ironSourceErrorB.getErrorMessage(), "");
            displayListener.a(this, ironSourceErrorB);
            return;
        }
        InterfaceC3610mf.a aVar = this.f38718k;
        if (aVar != null) {
            aVar.a();
        }
        this.f38717j.a(new C3565k6(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3532i6 a(A a10, G g10, InterfaceC3548j6 interfaceC3548j6) {
        return new C3532i6(new V0(this.f38709b, D0.b.PROVIDER), a10, g10, interfaceC3548j6);
    }

    private final kg a(mg mgVar) {
        sg sgVarA = a();
        if (mgVar != null) {
            return mgVar.a(sgVarA);
        }
        return new kg(this.f38709b, this.f38710c, sgVarA);
    }

    private final sg a() {
        return new c();
    }

    @Override // com.ironsource.InterfaceC3548j6
    public void a(@NotNull C3532i6 fullscreenInstance) {
        Intrinsics.checkNotNullParameter(fullscreenInstance, "fullscreenInstance");
        a aVar = this.f38716i;
        if (aVar != null) {
            aVar.a(this, fullscreenInstance.e());
        }
        h();
        this.f38708a.l().b(this.f38710c.b().c());
    }

    @Override // com.ironsource.D
    public void a(@NotNull AbstractC3814z instance, @NotNull IronSourceError error) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(error, "error");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38709b, error.toString(), (String) null, 2, (Object) null));
        this.f38709b.e().a().a(c(), error.getErrorCode(), error.getErrorMessage(), "");
        a aVar = this.f38716i;
        if (aVar != null) {
            aVar.a(this, error);
        }
    }

    @Override // com.ironsource.InterfaceC3548j6
    public void a(@NotNull C3532i6 fullscreenInstance, @NotNull LevelPlayReward reward) {
        Intrinsics.checkNotNullParameter(fullscreenInstance, "fullscreenInstance");
        Intrinsics.checkNotNullParameter(reward, "reward");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38709b, fullscreenInstance.q(), (String) null, 2, (Object) null));
        this.f38711d.a(reward);
    }

    @Override // com.ironsource.D
    public void a(@NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.f38709b.e().a().a(c());
        this.f38711d.e();
    }
}
