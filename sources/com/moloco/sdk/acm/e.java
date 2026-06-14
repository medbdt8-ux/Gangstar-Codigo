package com.moloco.sdk.acm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    @NotNull
    public static final a a(@NotNull InitConfig initConfig) {
        Intrinsics.checkNotNullParameter(initConfig, "<this>");
        return new a(initConfig.getAppId(), initConfig.getPostAnalyticsUrl(), initConfig.getRequestPeriodSeconds(), initConfig.getClientOptions());
    }
}
