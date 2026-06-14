package com.ironsource;

import android.graphics.Rect;
import com.ironsource.AbstractC3512h3;
import com.ironsource.InterfaceC3610mf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ia implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f35094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Long f35096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private InterfaceC3610mf.a f35097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f35098e;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3512h3.c f35100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f35101c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3512h3.c cVar, long j10) {
            super(0);
            this.f35100b = cVar;
            this.f35101c = j10;
        }

        public final void a() {
            Ia.this.f35094a.a(Ia.this.f35095b, this.f35100b, Long.valueOf(this.f35101c));
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public Ia(@NotNull Ea strategy, @NotNull K2 currentAdUnit, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        this.f35094a = strategy;
        this.f35095b = currentAdUnit;
        this.f35096c = l10;
        this.f35098e = strategy.p().a();
        strategy.r();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(final Ia this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C3724tb.a(this$0.f35094a.a(), new Runnable() { // from class: com.ironsource.di
            @Override // java.lang.Runnable
            public final void run() {
                Ia.d(this.f36970a);
            }
        }, 0L, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Ia this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!ig.a(this$0.f35094a.k(), new Rect())) {
            this$0.e();
            return;
        }
        long jA = this$0.f35094a.p().a();
        long j10 = jA - this$0.f35098e;
        Long l10 = this$0.f35096c;
        C3724tb.a((C3724tb) this$0.f35094a.a(), AbstractRunnableC3403ae.f36448a.a(this$0.new a(new AbstractC3512h3.c(l10 != null ? jA - l10.longValue() : 0L, new AbstractC3512h3.d.f(j10)), jA)), 0L, 2, (Object) null);
    }

    private final void e() {
        long jQ = this.f35094a.q();
        InterfaceC3610mf interfaceC3610mfO = this.f35094a.o();
        Runnable runnable = new Runnable() { // from class: com.ironsource.ei
            @Override // java.lang.Runnable
            public final void run() {
                Ia.c(this.f37060a);
            }
        };
        Duration.Companion companion = Duration.f78311b;
        this.f35097d = interfaceC3610mfO.a(runnable, DurationKt.toDuration(jQ, DurationUnit.f78320c));
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35094a.a("Received load success while paused not visible");
    }

    @Override // com.ironsource.Oa
    public void b() {
        this.f35094a.a("Loading a loaded ad");
    }

    @Override // com.ironsource.Oa
    public void c() {
        InterfaceC3610mf.a aVar = this.f35097d;
        if (aVar != null) {
            aVar.a();
        }
        this.f35095b.a(true);
        Ea ea2 = this.f35094a;
        ea2.a((Oa) new Ha(ea2));
    }

    @Override // com.ironsource.Oa
    public void f() {
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35094a.a("Received load success while paused not visible");
    }

    @Override // com.ironsource.Oa
    public void d() {
        InterfaceC3610mf.a aVar = this.f35097d;
        if (aVar != null) {
            aVar.a();
        }
        Ea ea2 = this.f35094a;
        ea2.a((Oa) new Ka(ea2, this.f35095b));
    }
}
