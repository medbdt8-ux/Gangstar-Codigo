package com.moloco.sdk.internal.services.init;

import androidx.annotation.VisibleForTesting;
import com.moloco.sdk.Init;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.publisher.MediationInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface j {
    @Nullable
    Init.SDKInitResponse a();

    @Nullable
    Object a(@NotNull String str, @NotNull MediationInfo mediationInfo, @NotNull jc.c<? super l0> cVar);

    @VisibleForTesting(otherwise = 5)
    @Nullable
    Object a(@NotNull jc.c<? super kotlin.m> cVar);
}
