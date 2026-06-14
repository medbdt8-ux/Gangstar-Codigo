package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3395a6 implements InterfaceC3552ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final He f36332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f36333b;

    public C3395a6(@NotNull InterfaceC3583l7 applicationLifecycleService, @NotNull He task) {
        Intrinsics.checkNotNullParameter(applicationLifecycleService, "applicationLifecycleService");
        Intrinsics.checkNotNullParameter(task, "task");
        this.f36332a = task;
        applicationLifecycleService.a(this);
        f();
    }

    private final long e() {
        return System.currentTimeMillis() - this.f36333b;
    }

    private final void f() {
        this.f36333b = System.currentTimeMillis();
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void a() {
        this.f36332a.a(Long.valueOf(e()));
        this.f36332a.run();
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void b() {
        f();
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void c() {
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void d() {
    }
}
