package com.moloco.sdk.acm.services;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f47851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f47852b;

    public d(@NotNull f timeProviderService) {
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.f47851a = timeProviderService;
        this.f47852b = new AtomicLong(0L);
    }

    public final long a() {
        return this.f47851a.invoke() - this.f47852b.get();
    }

    @NotNull
    public final AtomicLong b() {
        return this.f47852b;
    }

    public final void c() {
        this.f47852b.set(this.f47851a.invoke());
    }
}
