package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
public final class C3836e {
    @NotNull
    public static final AdLoad a(@NotNull kotlinx.coroutines.s scope, @NotNull oc.l timeout, @NotNull String adUnitId, @NotNull oc.l recreateXenossAdLoader, @NotNull AdFormatType adFormatType, @NotNull com.moloco.sdk.internal.services.o webViewChecker, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(recreateXenossAdLoader, "recreateXenossAdLoader");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(webViewChecker, "webViewChecker");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        return new d(scope, timeout, adUnitId, recreateXenossAdLoader, com.moloco.sdk.internal.ortb.c.a(), q.a(), adFormatType, webViewChecker, metricsRecorder);
    }
}
