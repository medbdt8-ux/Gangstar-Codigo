package com.vungle.ads.internal.downloader;

import androidx.media3.common.C;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.g;
import com.vungle.ads.w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class DownloadRequest {

    @NotNull
    private final AdAsset asset;

    @NotNull
    private final AtomicBoolean cancelled;

    @Nullable
    private w downloadTemplateDuration;

    @Nullable
    private final g logEntry;

    @Nullable
    private w partialDownloadDurationMetric;

    @NotNull
    private final Priority priority;

    public enum Priority {
        CRITICAL(C.RATE_UNSET_INT),
        HIGHEST(0),
        HIGH(1),
        LOWEST(Integer.MAX_VALUE);

        private final int priority;

        Priority(int i10) {
            this.priority = i10;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    public DownloadRequest(@NotNull Priority priority, @NotNull AdAsset asset, @Nullable g gVar) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.priority = priority;
        this.asset = asset;
        this.logEntry = gVar;
        this.cancelled = new AtomicBoolean(false);
    }

    public final void cancel() {
        this.cancelled.set(true);
    }

    @NotNull
    public final AdAsset getAsset() {
        return this.asset;
    }

    @Nullable
    public final g getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    /* JADX INFO: renamed from: getPriority, reason: collision with other method in class */
    public final Priority m7873getPriority() {
        return this.priority;
    }

    public final boolean isCancelled() {
        return this.cancelled.get();
    }

    public final void startPartialDownloadRecord() {
        w wVar = new w(Sdk.SDKMetric.SDKMetricType.ASSET_PARTIAL_DOWNLOAD_DURATION_MS);
        this.partialDownloadDurationMetric = wVar;
        wVar.markStart();
    }

    public final void startTemplateRecord() {
        w wVar = new w(Sdk.SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.downloadTemplateDuration = wVar;
        wVar.markStart();
    }

    public final void stopPartialDownloadRecord() {
        w wVar = this.partialDownloadDurationMetric;
        if (wVar != null) {
            wVar.markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(wVar, this.logEntry, "percentage=" + this.asset.getPercentage() + " url=" + this.asset.getServerPath());
        }
    }

    public final void stopTemplateRecord() {
        w wVar = this.downloadTemplateDuration;
        if (wVar != null) {
            wVar.markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(wVar, this.logEntry, this.asset.getServerPath());
        }
    }

    @NotNull
    public String toString() {
        return "DownloadRequest{, priority=" + this.priority + ", url='" + this.asset.getServerPath() + "', path='" + this.asset.getLocalPath() + "', cancelled=" + this.cancelled + ", logEntry=" + this.logEntry + '}';
    }

    public final int getPriority() {
        return this.priority.getPriority();
    }

    public /* synthetic */ DownloadRequest(Priority priority, AdAsset adAsset, g gVar, int i10, l lVar) {
        this(priority, adAsset, (i10 & 4) != 0 ? null : gVar);
    }
}
