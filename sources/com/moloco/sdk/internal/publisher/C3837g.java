package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
public final class C3837g {
    @NotNull
    public static final q0 a(@Nullable AdLoad.Listener listener, @NotNull com.moloco.sdk.acm.g acmLoadTimerEvent, @NotNull AdFormatType adFormatType, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(acmLoadTimerEvent, "acmLoadTimerEvent");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        return new c0(listener, com.moloco.sdk.internal.y.b(), acmLoadTimerEvent, adFormatType, metricsRecorder);
    }
}
