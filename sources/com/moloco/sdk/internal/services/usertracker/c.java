package com.moloco.sdk.internal.services.usertracker;

import com.moloco.sdk.internal.services.i0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f49459a;

    public c(@NotNull i0 dataStoreService) {
        Intrinsics.checkNotNullParameter(dataStoreService, "dataStoreService");
        this.f49459a = dataStoreService;
    }

    @Override // com.moloco.sdk.internal.services.usertracker.b
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super m> cVar) {
        Object objA = this.f49459a.a("com.moloco.sdk.mref", str, cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : m.f77947a;
    }

    @Override // com.moloco.sdk.internal.services.usertracker.b
    @Nullable
    public Object b(@NotNull jc.c<? super String> cVar) {
        return this.f49459a.d("com.moloco.sdk.mref", cVar);
    }

    @Override // com.moloco.sdk.internal.services.usertracker.b
    @Nullable
    public Object a(@NotNull jc.c<? super m> cVar) {
        Object objA = this.f49459a.a("com.moloco.sdk.mref", cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : m.f77947a;
    }
}
