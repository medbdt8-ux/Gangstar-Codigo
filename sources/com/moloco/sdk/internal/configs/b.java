package com.moloco.sdk.internal.configs;

import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47969a = "https://sdkopmetrics-us.dsp-api.moloco.com/v1/sdk/send/metrics/operational";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f47970b = new a("https://sdkopmetrics-us.dsp-api.moloco.com/v1/sdk/send/metrics/operational", 600);

    @NotNull
    public static final String a() {
        return f47969a;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void b() {
    }

    @NotNull
    public static final a c() {
        return f47970b;
    }
}
