package com.moloco.sdk.acm.recorder;

import com.moloco.sdk.acm.AndroidClientMetrics;
import com.moloco.sdk.acm.c;
import com.moloco.sdk.acm.g;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements MetricsRecorder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47839a;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.moloco.sdk.acm.recorder.MetricsRecorder
    public void recordCountEvent(@NotNull c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.f47839a;
        if (str == null || str.length() == 0) {
            AndroidClientMetrics.f47664a.recordCountEvent$moloco_android_client_metrics_release(event);
        } else {
            AndroidClientMetrics.f47664a.recordCountEvent$moloco_android_client_metrics_release(event.withTag("mediator", this.f47839a));
        }
    }

    @Override // com.moloco.sdk.acm.recorder.MetricsRecorder
    public void recordTimerEvent(@NotNull g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.f47839a;
        if (str == null || str.length() == 0) {
            AndroidClientMetrics.f47664a.recordTimerEvent$moloco_android_client_metrics_release(event);
        } else {
            AndroidClientMetrics.f47664a.recordTimerEvent$moloco_android_client_metrics_release(event.withTag("mediator", this.f47839a));
        }
    }

    @Override // com.moloco.sdk.acm.recorder.MetricsRecorder
    @NotNull
    public g startTimerEvent(@NotNull String str) {
        return MetricsRecorder.a.a(this, str);
    }

    public a(@Nullable String str) {
        this.f47839a = str;
    }

    public /* synthetic */ a(String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str);
    }
}
