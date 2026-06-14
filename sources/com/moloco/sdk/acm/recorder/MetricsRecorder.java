package com.moloco.sdk.acm.recorder;

import com.moloco.sdk.acm.AndroidClientMetrics;
import com.moloco.sdk.acm.c;
import com.moloco.sdk.acm.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface MetricsRecorder {

    @NotNull
    public static final b Companion = b.f47838a;

    public static final class a {
        @NotNull
        public static g a(@NotNull MetricsRecorder metricsRecorder, @NotNull String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return AndroidClientMetrics.f47664a.startTimerEvent$moloco_android_client_metrics_release(eventName);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f47838a = new b();

        private b() {
        }

        @NotNull
        public final MetricsRecorder create(@NotNull String mediation) {
            Intrinsics.checkNotNullParameter(mediation, "mediation");
            return new com.moloco.sdk.acm.recorder.a(mediation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final MetricsRecorder withNoMediation() {
            return new com.moloco.sdk.acm.recorder.a(null, 1, 0 == true ? 1 : 0);
        }
    }

    void recordCountEvent(@NotNull c cVar);

    void recordTimerEvent(@NotNull g gVar);

    @NotNull
    g startTimerEvent(@NotNull String str);
}
