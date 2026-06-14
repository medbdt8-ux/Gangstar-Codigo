package com.moloco.sdk.internal.client_metrics_data;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0590a f47901c = new C0590a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47902d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MetricsRecorder f47903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicBoolean f47904b;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.client_metrics_data.a$a, reason: collision with other inner class name */
    public static final class C0590a {
        public /* synthetic */ C0590a(l lVar) {
            this();
        }

        public C0590a() {
        }
    }

    public a(@NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f47903a = metricsRecorder;
        this.f47904b = new AtomicBoolean(false);
    }

    public final void a() {
        this.f47904b.set(false);
    }

    public final void a(@NotNull AdFormatType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (this.f47904b.compareAndSet(false, true)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AcmClickDeduper", "Deduped click logged", null, false, 12, null);
            MetricsRecorder metricsRecorder = this.f47903a;
            com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(b.F.c());
            String strC = d.f47935c.c();
            String lowerCase = adType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            metricsRecorder.recordCountEvent(cVar.withTag(strC, lowerCase));
        }
        this.f47904b.set(true);
    }
}
