package com.moloco.sdk.acm.eventprocessing;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.acm.services.f f47757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47758b;

    public f(@NotNull com.moloco.sdk.acm.services.f timeProviderService, long j10) {
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.f47757a = timeProviderService;
        this.f47758b = j10;
    }

    public final boolean a(@NotNull com.moloco.sdk.acm.db.b eventEntity) {
        Intrinsics.checkNotNullParameter(eventEntity, "eventEntity");
        return this.f47757a.invoke() - eventEntity.l() >= this.f47758b * ((long) 1000);
    }
}
