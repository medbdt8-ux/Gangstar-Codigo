package com.moloco.sdk.internal.error.crash;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.error.api.a f48000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MetricsRecorder f48001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48002d;

    public e(@NotNull List<? extends com.moloco.sdk.internal.error.crash.filters.a> exceptionFilters, @NotNull com.moloco.sdk.internal.error.api.a errorReporter, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(exceptionFilters, "exceptionFilters");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f47999a = exceptionFilters;
        this.f48000b = errorReporter;
        this.f48001c = metricsRecorder;
        this.f48002d = "CrashHandlerService";
    }

    @Override // com.moloco.sdk.internal.error.crash.d
    public void a(@NotNull Throwable crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        if (!b(crash)) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f48002d, "App Crashed", null, false, 12, null);
        } else {
            this.f48001c.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.G.c()));
            this.f48000b.a(crash);
        }
    }

    public final boolean b(Throwable th) {
        Iterator it = this.f47999a.iterator();
        while (it.hasNext()) {
            if (((com.moloco.sdk.internal.error.crash.filters.a) it.next()).a(th)) {
                return true;
            }
        }
        return false;
    }
}
