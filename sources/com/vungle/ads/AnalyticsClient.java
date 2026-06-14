package com.vungle.ads;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.ActivityManager;
import com.vungle.ads.internal.util.Logger;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AnalyticsClient {
    private static final int MAX_BATCH_SIZE = 20;
    private static final long REFRESH_TIME_MILLIS = 5000;

    @NotNull
    private static final String TAG = "AnalyticsClient";

    @Nullable
    private static VungleThreadPoolExecutor executor;
    private static boolean metricsEnabled;

    @Nullable
    private static VungleApiClient vungleApiClient;

    @NotNull
    public static final AnalyticsClient INSTANCE = new AnalyticsClient();

    @NotNull
    private static final BlockingQueue<Sdk.SDKError.a> errors = new LinkedBlockingQueue();

    @NotNull
    private static final BlockingQueue<Sdk.SDKMetric.a> metrics = new LinkedBlockingQueue();

    @NotNull
    private static final BlockingQueue<Sdk.SDKError.a> pendingErrors = new LinkedBlockingQueue();

    @NotNull
    private static final BlockingQueue<Sdk.SDKMetric.a> pendingMetrics = new LinkedBlockingQueue();

    @NotNull
    private static LogLevel logLevel = LogLevel.ERROR_LOG_LEVEL_ERROR;
    private static boolean refreshEnabled = true;

    @NotNull
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);

    public enum LogLevel {
        ERROR_LOG_LEVEL_OFF(0),
        ERROR_LOG_LEVEL_ERROR(1),
        ERROR_LOG_LEVEL_DEBUG(2);


        @NotNull
        public static final a Companion = new a(null);
        private final int level;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final LogLevel fromValue(int i10) {
                LogLevel logLevel = LogLevel.ERROR_LOG_LEVEL_DEBUG;
                if (i10 == logLevel.getLevel()) {
                    return logLevel;
                }
                LogLevel logLevel2 = LogLevel.ERROR_LOG_LEVEL_ERROR;
                if (i10 == logLevel2.getLevel()) {
                    return logLevel2;
                }
                LogLevel logLevel3 = LogLevel.ERROR_LOG_LEVEL_OFF;
                return i10 == logLevel3.getLevel() ? logLevel3 : logLevel2;
            }

            private a() {
            }
        }

        LogLevel(int i10) {
            this.level = i10;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    public interface a {
        void onFailure();

        void onSuccess();
    }

    public static final class b implements a {
        final /* synthetic */ BlockingQueue<Sdk.SDKError.a> $currentSendingErrors;

        b(BlockingQueue<Sdk.SDKError.a> blockingQueue) {
            this.$currentSendingErrors = blockingQueue;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            Logger.Companion.d(AnalyticsClient.TAG, "Failed to send " + this.$currentSendingErrors.size() + " errors");
            AnalyticsClient.INSTANCE.getErrors$vungle_ads_release().addAll(this.$currentSendingErrors);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            Logger.Companion.d(AnalyticsClient.TAG, "Sent " + this.$currentSendingErrors.size() + " errors");
        }
    }

    public static final class c implements a {
        final /* synthetic */ BlockingQueue<Sdk.SDKMetric.a> $currentSendingMetrics;

        c(BlockingQueue<Sdk.SDKMetric.a> blockingQueue) {
            this.$currentSendingMetrics = blockingQueue;
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onFailure() {
            Logger.Companion.d(AnalyticsClient.TAG, "Failed to send " + this.$currentSendingMetrics.size() + " metrics");
            AnalyticsClient.INSTANCE.getMetrics$vungle_ads_release().addAll(this.$currentSendingMetrics);
        }

        @Override // com.vungle.ads.AnalyticsClient.a
        public void onSuccess() {
            Logger.Companion.d(AnalyticsClient.TAG, "Sent " + this.$currentSendingMetrics.size() + " metrics");
        }
    }

    private AnalyticsClient() {
    }

    @WorkerThread
    private final void flushErrors() {
        VungleApiClient vungleApiClient2;
        Logger.a aVar = Logger.Companion;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sending ");
        BlockingQueue<Sdk.SDKError.a> blockingQueue = errors;
        sb2.append(blockingQueue.size());
        sb2.append(" errors");
        aVar.d(TAG, sb2.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (linkedBlockingQueue.isEmpty() || (vungleApiClient2 = vungleApiClient) == null) {
            return;
        }
        vungleApiClient2.reportErrors(linkedBlockingQueue, new b(linkedBlockingQueue));
    }

    @WorkerThread
    private final void flushMetrics() {
        VungleApiClient vungleApiClient2;
        Logger.a aVar = Logger.Companion;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sending ");
        BlockingQueue<Sdk.SDKMetric.a> blockingQueue = metrics;
        sb2.append(blockingQueue.size());
        sb2.append(" metrics");
        aVar.d(TAG, sb2.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (linkedBlockingQueue.isEmpty() || (vungleApiClient2 = vungleApiClient) == null) {
            return;
        }
        vungleApiClient2.reportMetrics(linkedBlockingQueue, new c(linkedBlockingQueue));
    }

    private final Sdk.SDKMetric.a genMetric(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.g gVar, String str) {
        String placementRefId$vungle_ads_release;
        String creativeId$vungle_ads_release;
        String eventId$vungle_ads_release;
        String headerUa;
        String adSource$vungle_ads_release;
        Boolean adoEnabled$vungle_ads_release;
        Boolean partialDownloadEnabled$vungle_ads_release;
        String vmVersion$vungle_ads_release;
        Sdk.SDKMetric.a value = Sdk.SDKMetric.newBuilder().setType(sDKMetricType).setValue(j10);
        String str2 = Build.MANUFACTURER;
        Sdk.SDKMetric.a osVersion = value.setMake(str2).setModel(Build.MODEL).setOs(Intrinsics.areEqual("Amazon", str2) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str3 = "";
        if (gVar == null || (placementRefId$vungle_ads_release = gVar.getPlacementRefId$vungle_ads_release()) == null) {
            placementRefId$vungle_ads_release = "";
        }
        Sdk.SDKMetric.a placementReferenceId = osVersion.setPlacementReferenceId(placementRefId$vungle_ads_release);
        if (gVar == null || (creativeId$vungle_ads_release = gVar.getCreativeId$vungle_ads_release()) == null) {
            creativeId$vungle_ads_release = "";
        }
        Sdk.SDKMetric.a creativeId = placementReferenceId.setCreativeId(creativeId$vungle_ads_release);
        if (gVar == null || (eventId$vungle_ads_release = gVar.getEventId$vungle_ads_release()) == null) {
            eventId$vungle_ads_release = "";
        }
        Sdk.SDKMetric.a eventId = creativeId.setEventId(eventId$vungle_ads_release);
        if (str == null) {
            str = "";
        }
        Sdk.SDKMetric.a meta = eventId.setMeta(str);
        if (gVar == null || (headerUa = gVar.getMediationName$vungle_ads_release()) == null) {
            headerUa = com.vungle.ads.internal.network.g.INSTANCE.getHeaderUa();
        }
        Sdk.SDKMetric.a mediationName = meta.setMediationName(headerUa);
        if (gVar == null || (adSource$vungle_ads_release = gVar.getAdSource$vungle_ads_release()) == null) {
            adSource$vungle_ads_release = "";
        }
        Sdk.SDKMetric.a adSource = mediationName.setAdSource(adSource$vungle_ads_release);
        if (gVar != null && (vmVersion$vungle_ads_release = gVar.getVmVersion$vungle_ads_release()) != null) {
            str3 = vmVersion$vungle_ads_release;
        }
        Sdk.SDKMetric.a appState = adSource.setVmVersion(str3).setAppState(ActivityManager.Companion.isForeground() ? 0L : 2L);
        if (gVar != null && (partialDownloadEnabled$vungle_ads_release = gVar.getPartialDownloadEnabled$vungle_ads_release()) != null) {
            appState.setIsPartialDownloadEnabled(partialDownloadEnabled$vungle_ads_release.booleanValue());
        }
        if (gVar != null && (adoEnabled$vungle_ads_release = gVar.getAdoEnabled$vungle_ads_release()) != null) {
            appState.setIsAdoEnabled(adoEnabled$vungle_ads_release.booleanValue());
        }
        Intrinsics.checkNotNullExpressionValue(appState, "newBuilder()\n           …abled(it) }\n            }");
        return appState;
    }

    static /* synthetic */ Sdk.SDKMetric.a genMetric$default(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return analyticsClient.genMetric(sDKMetricType, j10, (i10 & 4) != 0 ? null : gVar, (i10 & 8) != 0 ? null : str);
    }

    private final Sdk.SDKError.a genSDKError(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.g gVar) {
        String placementRefId$vungle_ads_release;
        String creativeId$vungle_ads_release;
        String eventId$vungle_ads_release;
        String adSource$vungle_ads_release;
        String headerUa;
        Boolean adoEnabled$vungle_ads_release;
        Boolean partialDownloadEnabled$vungle_ads_release;
        String vmVersion$vungle_ads_release;
        Sdk.SDKError.a aVarNewBuilder = Sdk.SDKError.newBuilder();
        String str2 = Build.MANUFACTURER;
        Sdk.SDKError.a at = aVarNewBuilder.setOs(Intrinsics.areEqual("Amazon", str2) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str2).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str3 = "";
        if (gVar == null || (placementRefId$vungle_ads_release = gVar.getPlacementRefId$vungle_ads_release()) == null) {
            placementRefId$vungle_ads_release = "";
        }
        Sdk.SDKError.a placementReferenceId = at.setPlacementReferenceId(placementRefId$vungle_ads_release);
        if (gVar == null || (creativeId$vungle_ads_release = gVar.getCreativeId$vungle_ads_release()) == null) {
            creativeId$vungle_ads_release = "";
        }
        Sdk.SDKError.a creativeId = placementReferenceId.setCreativeId(creativeId$vungle_ads_release);
        if (gVar == null || (eventId$vungle_ads_release = gVar.getEventId$vungle_ads_release()) == null) {
            eventId$vungle_ads_release = "";
        }
        Sdk.SDKError.a eventId = creativeId.setEventId(eventId$vungle_ads_release);
        if (gVar == null || (adSource$vungle_ads_release = gVar.getAdSource$vungle_ads_release()) == null) {
            adSource$vungle_ads_release = "";
        }
        Sdk.SDKError.a adSource = eventId.setAdSource(adSource$vungle_ads_release);
        if (gVar != null && (vmVersion$vungle_ads_release = gVar.getVmVersion$vungle_ads_release()) != null) {
            str3 = vmVersion$vungle_ads_release;
        }
        Sdk.SDKError.a vmVersion = adSource.setVmVersion(str3);
        if (gVar == null || (headerUa = gVar.getMediationName$vungle_ads_release()) == null) {
            headerUa = com.vungle.ads.internal.network.g.INSTANCE.getHeaderUa();
        }
        Sdk.SDKError.a appState = vmVersion.setMediationName(headerUa).setAppState(ActivityManager.Companion.isForeground() ? 0L : 2L);
        if (gVar != null && (partialDownloadEnabled$vungle_ads_release = gVar.getPartialDownloadEnabled$vungle_ads_release()) != null) {
            appState.setIsPartialDownloadEnabled(partialDownloadEnabled$vungle_ads_release.booleanValue());
        }
        if (gVar != null && (adoEnabled$vungle_ads_release = gVar.getAdoEnabled$vungle_ads_release()) != null) {
            appState.setIsAdoEnabled(adoEnabled$vungle_ads_release.booleanValue());
        }
        Intrinsics.checkNotNullExpressionValue(appState, "newBuilder()\n           …abled(it) }\n            }");
        return appState;
    }

    static /* synthetic */ Sdk.SDKError.a genSDKError$default(AnalyticsClient analyticsClient, Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.g gVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gVar = null;
        }
        return analyticsClient.genSDKError(reason, str, gVar);
    }

    @VisibleForTesting
    public static /* synthetic */ void getErrors$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getExecutor$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMetrics$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMetricsEnabled$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPendingErrors$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPendingMetrics$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getRefreshEnabled$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initOrUpdate$lambda-1, reason: not valid java name */
    public static final void m7802initOrUpdate$lambda1(VungleThreadPoolExecutor executor2) {
        Intrinsics.checkNotNullParameter(executor2, "$executor");
        executor2.execute(new Runnable() { // from class: com.vungle.ads.b
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticsClient.m7803initOrUpdate$lambda1$lambda0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initOrUpdate$lambda-1$lambda-0, reason: not valid java name */
    public static final void m7803initOrUpdate$lambda1$lambda0() {
        INSTANCE.report();
    }

    @VisibleForTesting
    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: logError$lambda-2, reason: not valid java name */
    public static final void m7804logError$lambda2(Sdk.SDKError.Reason reason, String message, com.vungle.ads.internal.util.g gVar) {
        Intrinsics.checkNotNullParameter(reason, "$reason");
        Intrinsics.checkNotNullParameter(message, "$message");
        INSTANCE.logErrorInSameThread(reason, message, gVar);
    }

    public static /* synthetic */ void logError$vungle_ads_release$default(AnalyticsClient analyticsClient, Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.g gVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gVar = null;
        }
        analyticsClient.logError$vungle_ads_release(reason, str, gVar);
    }

    private final synchronized void logErrorInSameThread(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.g gVar) {
        if (logLevel == LogLevel.ERROR_LOG_LEVEL_OFF) {
            return;
        }
        try {
            Sdk.SDKError.a aVarGenSDKError = genSDKError(reason, str, gVar);
            BlockingQueue<Sdk.SDKError.a> blockingQueue = errors;
            blockingQueue.put(aVarGenSDKError);
            Logger.Companion.w(TAG, "Logging error: " + reason + " with message: " + str + ", mediation: " + aVarGenSDKError.getMediationName());
            if (blockingQueue.size() >= 20) {
                report();
            }
        } catch (Exception e10) {
            Logger.Companion.e(TAG, "Cannot logError", e10);
        }
    }

    static /* synthetic */ void logErrorInSameThread$default(AnalyticsClient analyticsClient, Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.g gVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gVar = null;
        }
        analyticsClient.logErrorInSameThread(reason, str, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: logMetric$lambda-6, reason: not valid java name */
    public static final void m7805logMetric$lambda6(Sdk.SDKMetric.SDKMetricType metricType, long j10, com.vungle.ads.internal.util.g gVar, String str) {
        Intrinsics.checkNotNullParameter(metricType, "$metricType");
        INSTANCE.logMetricInSameThread(metricType, j10, gVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        analyticsClient.logMetric$vungle_ads_release(sDKMetricType, j10, (i10 & 4) != 0 ? null : gVar, (i10 & 8) != 0 ? null : str);
    }

    private final synchronized void logMetricInSameThread(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.g gVar, String str) {
        try {
            if (metricsEnabled) {
                try {
                    Sdk.SDKMetric.a aVarGenMetric = genMetric(sDKMetricType, j10, gVar, str);
                    BlockingQueue<Sdk.SDKMetric.a> blockingQueue = metrics;
                    blockingQueue.put(aVarGenMetric);
                    Logger.a aVar = Logger.Companion;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Logging Metric ");
                    sb2.append(sDKMetricType);
                    sb2.append(" with value ");
                    sb2.append(j10);
                    sb2.append(" for placement ");
                    sb2.append(gVar != null ? gVar.getPlacementRefId$vungle_ads_release() : null);
                    sb2.append(" mediation:");
                    sb2.append(aVarGenMetric.getMediationName());
                    aVar.w(TAG, sb2.toString());
                    if (blockingQueue.size() >= 20) {
                        report();
                    }
                } catch (Exception e10) {
                    Logger.Companion.e(TAG, "Cannot logMetrics", e10);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static /* synthetic */ void logMetricInSameThread$default(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        analyticsClient.logMetricInSameThread(sDKMetricType, j10, (i10 & 4) != 0 ? null : gVar, (i10 & 8) != 0 ? null : str);
    }

    private final synchronized void report() {
        try {
            if (logLevel != LogLevel.ERROR_LOG_LEVEL_OFF && errors.size() > 0) {
                flushErrors();
            }
            if (metricsEnabled && metrics.size() > 0) {
                flushMetrics();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final BlockingQueue<Sdk.SDKError.a> getErrors$vungle_ads_release() {
        return errors;
    }

    @Nullable
    public final VungleThreadPoolExecutor getExecutor$vungle_ads_release() {
        return executor;
    }

    @NotNull
    public final BlockingQueue<Sdk.SDKMetric.a> getMetrics$vungle_ads_release() {
        return metrics;
    }

    public final boolean getMetricsEnabled$vungle_ads_release() {
        return metricsEnabled;
    }

    @NotNull
    public final BlockingQueue<Sdk.SDKError.a> getPendingErrors$vungle_ads_release() {
        return pendingErrors;
    }

    @NotNull
    public final BlockingQueue<Sdk.SDKMetric.a> getPendingMetrics$vungle_ads_release() {
        return pendingMetrics;
    }

    public final boolean getRefreshEnabled$vungle_ads_release() {
        return refreshEnabled;
    }

    @Nullable
    public final VungleApiClient getVungleApiClient$vungle_ads_release() {
        return vungleApiClient;
    }

    public final synchronized void initOrUpdate$vungle_ads_release(@NotNull VungleApiClient vungleApiClient2, @NotNull final VungleThreadPoolExecutor executor2, int i10, boolean z10) {
        try {
            Intrinsics.checkNotNullParameter(vungleApiClient2, "vungleApiClient");
            Intrinsics.checkNotNullParameter(executor2, "executor");
            logLevel = LogLevel.Companion.fromValue(i10);
            metricsEnabled = z10;
            if (i10 == LogLevel.ERROR_LOG_LEVEL_DEBUG.getLevel()) {
                Logger.Companion.enable(true);
            } else if (i10 == LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel() || i10 == LogLevel.ERROR_LOG_LEVEL_OFF.getLevel()) {
                Logger.Companion.enable(false);
            }
            if (isInitialized.getAndSet(true)) {
                Logger.Companion.d(TAG, "AnalyticsClient already initialized");
                return;
            }
            executor = executor2;
            vungleApiClient = vungleApiClient2;
            try {
                BlockingQueue<Sdk.SDKError.a> blockingQueue = pendingErrors;
                if (!blockingQueue.isEmpty()) {
                    blockingQueue.drainTo(errors);
                }
            } catch (Exception e10) {
                Logger.Companion.e(TAG, "Failed to add pendingErrors to errors queue.", e10);
            }
            try {
                BlockingQueue<Sdk.SDKMetric.a> blockingQueue2 = pendingMetrics;
                if (!blockingQueue2.isEmpty()) {
                    blockingQueue2.drainTo(metrics);
                }
            } catch (Exception e11) {
                Logger.Companion.e(TAG, "Failed to add pendingMetrics to metrics queue.", e11);
            }
            if (refreshEnabled) {
                Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new Runnable() { // from class: com.vungle.ads.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.m7802initOrUpdate$lambda1(executor2);
                    }
                }, 5000L, 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final AtomicBoolean isInitialized$vungle_ads_release() {
        return isInitialized;
    }

    public final synchronized void logError$vungle_ads_release(@NotNull final Sdk.SDKError.Reason reason, @NotNull final String message, @Nullable final com.vungle.ads.internal.util.g gVar) {
        VungleThreadPoolExecutor vungleThreadPoolExecutor;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            vungleThreadPoolExecutor = executor;
        } catch (Exception e10) {
            Logger.Companion.e(TAG, "Cannot logError " + reason + ", " + message + ", " + gVar, e10);
        }
        if (vungleThreadPoolExecutor == null) {
            pendingErrors.put(genSDKError(reason, message, gVar));
        } else {
            if (vungleThreadPoolExecutor != null) {
                vungleThreadPoolExecutor.execute(new Runnable() { // from class: com.vungle.ads.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.m7804logError$lambda2(reason, message, gVar);
                    }
                });
            }
        }
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull final Sdk.SDKMetric.SDKMetricType metricType, final long j10, @Nullable final com.vungle.ads.internal.util.g gVar, @Nullable final String str) {
        VungleThreadPoolExecutor vungleThreadPoolExecutor;
        Intrinsics.checkNotNullParameter(metricType, "metricType");
        try {
            vungleThreadPoolExecutor = executor;
        } catch (Exception e10) {
            Logger.Companion.e(TAG, "Cannot logMetric " + metricType + ", " + j10 + ", " + gVar + ", " + str, e10);
        }
        if (vungleThreadPoolExecutor == null) {
            pendingMetrics.put(genMetric(metricType, j10, gVar, str));
        } else {
            if (vungleThreadPoolExecutor != null) {
                vungleThreadPoolExecutor.execute(new Runnable() { // from class: com.vungle.ads.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.m7805logMetric$lambda6(metricType, j10, gVar, str);
                    }
                });
            }
        }
    }

    public final void setExecutor$vungle_ads_release(@Nullable VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        executor = vungleThreadPoolExecutor;
    }

    public final void setMetricsEnabled$vungle_ads_release(boolean z10) {
        metricsEnabled = z10;
    }

    public final void setRefreshEnabled$vungle_ads_release(boolean z10) {
        refreshEnabled = z10;
    }

    public final void setVungleApiClient$vungle_ads_release(@Nullable VungleApiClient vungleApiClient2) {
        vungleApiClient = vungleApiClient2;
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, v vVar, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        if ((i10 & 4) != 0) {
            str = vVar.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(vVar, gVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, r rVar, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        if ((i10 & 4) != 0) {
            str = rVar.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(rVar, gVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, w wVar, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        if ((i10 & 4) != 0) {
            str = wVar.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(wVar, gVar, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(AnalyticsClient analyticsClient, s sVar, com.vungle.ads.internal.util.g gVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        if ((i10 & 4) != 0) {
            str = sVar.getMeta();
        }
        analyticsClient.logMetric$vungle_ads_release(sVar, gVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull v singleValueMetric, @Nullable com.vungle.ads.internal.util.g gVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(singleValueMetric, "singleValueMetric");
        logMetric$vungle_ads_release(singleValueMetric.getMetricType(), singleValueMetric.getValue(), gVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull r oneShotSingleValueMetric, @Nullable com.vungle.ads.internal.util.g gVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(oneShotSingleValueMetric, "oneShotSingleValueMetric");
        if (!oneShotSingleValueMetric.isLogged()) {
            logMetric$vungle_ads_release((v) oneShotSingleValueMetric, gVar, str);
            oneShotSingleValueMetric.markLogged();
        }
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull w timeIntervalMetric, @Nullable com.vungle.ads.internal.util.g gVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(timeIntervalMetric, "timeIntervalMetric");
        logMetric$vungle_ads_release(timeIntervalMetric.getMetricType(), timeIntervalMetric.getValue(), gVar, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull s oneShotTimeIntervalMetric, @Nullable com.vungle.ads.internal.util.g gVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(oneShotTimeIntervalMetric, "oneShotTimeIntervalMetric");
        if (!oneShotTimeIntervalMetric.isLogged()) {
            logMetric$vungle_ads_release((w) oneShotTimeIntervalMetric, gVar, str);
            oneShotTimeIntervalMetric.markLogged();
        }
    }
}
