package com.ironsource;

import com.ironsource.AbstractC3512h3;
import com.ironsource.InterfaceC3604mb;
import com.ironsource.InterfaceC3610mf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class La implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f35292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final K2 f35294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private InterfaceC3604mb<LevelPlayAdInfo> f35296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private InterfaceC3610mf.a f35297f;

    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35298a = new a();

        a() {
            super(1);
        }

        public final void a(@NotNull La weak) {
            Intrinsics.checkNotNullParameter(weak, "$this$weak");
            weak.e();
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((La) obj);
            return kotlin.m.f77947a;
        }
    }

    public La(@NotNull Ea strategy, @NotNull K2 currentAdUnit, @NotNull K2 reloadingAdUnit, long j10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadingAdUnit, "reloadingAdUnit");
        this.f35292a = strategy;
        this.f35293b = currentAdUnit;
        this.f35294c = reloadingAdUnit;
        this.f35295d = j10;
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        InterfaceC3604mb<LevelPlayAdInfo> interfaceC3604mb = this.f35296e;
        if (interfaceC3604mb == null) {
            Ea ea2 = this.f35292a;
            ea2.a((Oa) new Na(ea2, this.f35293b, this.f35294c, this.f35295d));
        } else if (interfaceC3604mb instanceof InterfaceC3604mb.b) {
            a((LevelPlayAdInfo) ((InterfaceC3604mb.b) interfaceC3604mb).b());
        } else if (interfaceC3604mb instanceof InterfaceC3604mb.a) {
            b(((InterfaceC3604mb.a) interfaceC3604mb).b());
        }
    }

    private final void g() {
        InterfaceC3610mf interfaceC3610mfO = this.f35292a.o();
        InterfaceC3610mf.b bVarA = U6.a(this, a.f35298a);
        Duration.Companion companion = Duration.f78311b;
        this.f35297f = interfaceC3610mfO.a(bVarA, DurationKt.toDuration(this.f35292a.l(), DurationUnit.f78320c));
    }

    @Override // com.ironsource.Oa
    public void b() {
        this.f35292a.a("Loading an ad while reloading");
    }

    @Override // com.ironsource.Oa
    public void c() {
        InterfaceC3610mf.a aVar = this.f35297f;
        if (aVar != null) {
            aVar.a();
        }
        this.f35293b.a(true);
        this.f35294c.a(true);
        Ea ea2 = this.f35292a;
        ea2.a((Oa) new Ha(ea2));
    }

    @Override // com.ironsource.Oa
    public void d() {
        InterfaceC3610mf.a aVar = this.f35297f;
        if (aVar != null) {
            aVar.a();
        }
        Ea ea2 = this.f35292a;
        ea2.a((Oa) new Ka(ea2, this.f35293b));
    }

    @Override // com.ironsource.Oa
    public void f() {
        Ea ea2 = this.f35292a;
        ea2.a((Oa) new La(ea2, this.f35293b, this.f35294c, ea2.p().a()));
    }

    private final void b(IronSourceError ironSourceError) {
        this.f35292a.a(ironSourceError, this.f35293b, (AbstractC3512h3) new AbstractC3512h3.c(this.f35292a.p().a() - this.f35295d, AbstractC3512h3.d.g.f37265a), true, false, Long.valueOf(this.f35295d));
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoC = adUnitCallback.c();
        if (levelPlayAdInfoC != null) {
            a(new InterfaceC3604mb.b(levelPlayAdInfoC));
        } else {
            a(new InterfaceC3604mb.a(new IronSourceError(0, "Missing ad info")));
        }
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        if (ironSourceError == null) {
            ironSourceError = new IronSourceError(0, "Unknown error");
        }
        a(new InterfaceC3604mb.a(ironSourceError));
    }

    private final void a(LevelPlayAdInfo levelPlayAdInfo) {
        long jA = this.f35292a.p().a() - this.f35295d;
        this.f35292a.a(new C3696s0(this.f35294c, levelPlayAdInfo), this.f35294c, this.f35293b, (AbstractC3512h3) new AbstractC3512h3.c(jA, AbstractC3512h3.d.h.f37266a), false, Long.valueOf(this.f35295d));
    }

    private final void a(InterfaceC3604mb<LevelPlayAdInfo> interfaceC3604mb) {
        if (this.f35296e != null) {
            this.f35292a.a("Received excessive load " + Ma.b(interfaceC3604mb) + " while reloading");
            return;
        }
        this.f35296e = interfaceC3604mb;
    }
}
