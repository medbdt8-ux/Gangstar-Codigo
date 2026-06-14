package com.moloco.sdk.xenoss.sdkdevkit.android.core;

import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final void a(@NotNull io.ktor.client.request.a aVar, final long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        HttpTimeoutKt.timeout(aVar, new l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.core.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a(j10, (HttpTimeoutConfig) obj);
            }
        });
    }

    public static final m a(long j10, HttpTimeoutConfig timeout) {
        Intrinsics.checkNotNullParameter(timeout, "$this$timeout");
        timeout.setRequestTimeoutMillis(Long.valueOf(j10));
        return m.f77947a;
    }
}
