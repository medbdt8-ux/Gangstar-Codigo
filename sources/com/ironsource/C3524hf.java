package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.hf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3524hf extends ug {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Sc f37321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final pg f37322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final F f37323f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3524hf(@NotNull V0 adTools, @NotNull Sc outcomeReporter, @NotNull pg waterfallInstances, @NotNull F adInstanceLoadStrategy) {
        super(adTools, outcomeReporter);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(outcomeReporter, "outcomeReporter");
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
        Intrinsics.checkNotNullParameter(adInstanceLoadStrategy, "adInstanceLoadStrategy");
        this.f37321d = outcomeReporter;
        this.f37322e = waterfallInstances;
        this.f37323f = adInstanceLoadStrategy;
    }

    @Override // com.ironsource.ug
    public void a(@NotNull AbstractC3814z instance) {
        AbstractC3814z abstractC3814zA;
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (this.f37323f.a(instance)) {
            this.f37321d.a(this.f37322e.b(), instance);
        } else {
            if (!this.f37323f.a() || (abstractC3814zA = this.f37323f.c().a()) == null) {
                return;
            }
            this.f37321d.a(this.f37322e.b(), abstractC3814zA);
        }
    }

    @Override // com.ironsource.ug
    public void b(@NotNull AbstractC3814z instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.ironsource.ug
    public void c(@NotNull AbstractC3814z instanceToShow) {
        Intrinsics.checkNotNullParameter(instanceToShow, "instanceToShow");
        this.f37321d.a(this.f37322e.b(), instanceToShow);
    }

    @Override // com.ironsource.ug
    public void a() {
        AbstractC3814z abstractC3814zA = this.f37323f.c().a();
        if (abstractC3814zA != null) {
            this.f37321d.a(this.f37322e.b(), abstractC3814zA);
        }
    }
}
