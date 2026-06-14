package io.bidmachine;

import android.content.Context;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.protobuf.sdk.AssetCache;
import io.bidmachine.util.cache.MediaFileCacheManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BidMachineAssetCacheInitializer {
    private final MediaFileCacheManager.c getMediaFileCacheManagerConfiguration(InitResponse initResponse) {
        MediaFileCacheManager.c cVar = null;
        try {
            if (!initResponse.hasAssetCacheConfiguration()) {
                return null;
            }
            AssetCache.Configuration assetCacheConfiguration = initResponse.getAssetCacheConfiguration();
            AssetCache.CleanConfiguration cleanConfiguration = assetCacheConfiguration.getCleanConfiguration();
            MediaFileCacheManager.a aVar = new MediaFileCacheManager.a(cleanConfiguration.getTriggerOnStartup(), cleanConfiguration.getTriggerOnCaching(), cleanConfiguration.getTriggerOnDiskIssue());
            AssetCache.ConnectionConfiguration connectionConfiguration = assetCacheConfiguration.getConnectionConfiguration();
            Duration.Companion companion = Duration.f78311b;
            long headRequestTimeoutMs = connectionConfiguration.getHeadRequestTimeoutMs();
            DurationUnit durationUnit = DurationUnit.f78320c;
            MediaFileCacheManager.d dVar = new MediaFileCacheManager.d(DurationKt.toDuration(headRequestTimeoutMs, durationUnit), DurationKt.toDuration(connectionConfiguration.getDownloadRequestTimeoutMs(), durationUnit), null);
            AssetCache.PolicyConfiguration policyConfiguration = assetCacheConfiguration.getPolicyConfiguration();
            AssetCache.PolicyLimit maxPingTimeMs = policyConfiguration.getDownloadPolicy().getMaxPingTimeMs();
            Intrinsics.checkNotNullExpressionValue(maxPingTimeMs, "protobufPolicyConfig.downloadPolicy.maxPingTimeMs");
            MediaFileCacheManager.h policyLimit = toPolicyLimit(maxPingTimeMs);
            AssetCache.PolicyLimit maxFileSizeBytes = policyConfiguration.getDownloadPolicy().getMaxFileSizeBytes();
            Intrinsics.checkNotNullExpressionValue(maxFileSizeBytes, "protobufPolicyConfig.dow…adPolicy.maxFileSizeBytes");
            MediaFileCacheManager.e eVar = new MediaFileCacheManager.e(policyLimit, toPolicyLimit(maxFileSizeBytes));
            List<AssetCache.EvictionPolicy> evictionPoliciesList = policyConfiguration.getEvictionPoliciesList();
            Intrinsics.checkNotNullExpressionValue(evictionPoliciesList, "protobufPolicyConfig.evictionPoliciesList");
            List<AssetCache.EvictionPolicy> list = evictionPoliciesList;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AssetCache.EvictionPolicy evictionPolicy = (AssetCache.EvictionPolicy) it.next();
                double score = evictionPolicy.getScore();
                double minDiskAppliedPercent = evictionPolicy.getMinDiskAppliedPercent();
                double maxDiskAppliedPercent = evictionPolicy.getMaxDiskAppliedPercent();
                Duration.Companion companion2 = Duration.f78311b;
                Iterator it2 = it;
                try {
                    MediaFileCacheManager.h hVar = new MediaFileCacheManager.h(Duration.m8709getInWholeMillisecondsimpl(DurationKt.toDuration(evictionPolicy.getMaxTtlSeconds().getThreshold(), DurationUnit.f78321e)), evictionPolicy.getMaxTtlSeconds().getWeight());
                    AssetCache.PolicyLimit minFrequency = evictionPolicy.getMinFrequency();
                    Intrinsics.checkNotNullExpressionValue(minFrequency, "it.minFrequency");
                    MediaFileCacheManager.h policyLimit2 = toPolicyLimit(minFrequency);
                    AssetCache.PolicyLimit maxImageSizeBytes = evictionPolicy.getMaxImageSizeBytes();
                    Intrinsics.checkNotNullExpressionValue(maxImageSizeBytes, "it.maxImageSizeBytes");
                    MediaFileCacheManager.h policyLimit3 = toPolicyLimit(maxImageSizeBytes);
                    AssetCache.PolicyLimit maxVideoSizeBytes = evictionPolicy.getMaxVideoSizeBytes();
                    Intrinsics.checkNotNullExpressionValue(maxVideoSizeBytes, "it.maxVideoSizeBytes");
                    arrayList.add(new MediaFileCacheManager.f(score, minDiskAppliedPercent, maxDiskAppliedPercent, hVar, policyLimit2, policyLimit3, toPolicyLimit(maxVideoSizeBytes)));
                    it = it2;
                    cVar = null;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return new MediaFileCacheManager.c(aVar, dVar, new MediaFileCacheManager.g(eVar, arrayList));
        } catch (Throwable unused2) {
            return cVar;
        }
    }

    private final MediaFileCacheManager.h toPolicyLimit(AssetCache.PolicyLimit policyLimit) {
        return new MediaFileCacheManager.h(policyLimit.getThreshold(), policyLimit.getWeight());
    }

    public final void configure(@NotNull Context context, @NotNull InitResponse initResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initResponse, "initResponse");
        io.bidmachine.internal.BidMachineAssetCacheInitializer bidMachineAssetCacheInitializer = io.bidmachine.internal.BidMachineAssetCacheInitializer.f57073a;
        bidMachineAssetCacheInitializer.initialize(context);
        MediaFileCacheManager.c mediaFileCacheManagerConfiguration = getMediaFileCacheManagerConfiguration(initResponse);
        if (mediaFileCacheManagerConfiguration != null) {
            bidMachineAssetCacheInitializer.configure(context, mediaFileCacheManagerConfiguration);
        }
        bidMachineAssetCacheInitializer.onSessionStarted(context);
    }
}
