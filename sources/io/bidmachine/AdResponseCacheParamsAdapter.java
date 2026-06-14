package io.bidmachine;

import android.util.Pair;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdResponseCacheParamsAdapter implements io.bidmachine.cache.b {

    @NotNull
    private final io.bidmachine.cache.a cacheParamsAccessor;

    public AdResponseCacheParamsAdapter(@NotNull io.bidmachine.cache.a cacheParamsAccessor) {
        Intrinsics.checkNotNullParameter(cacheParamsAccessor, "cacheParamsAccessor");
        this.cacheParamsAccessor = cacheParamsAccessor;
    }

    @Override // io.bidmachine.cache.b
    public /* bridge */ /* synthetic */ Object getCacheParams(Object obj, jc.c cVar) {
        return getCacheParams((t) obj, (jc.c<? super Map<String, ? extends Object>>) cVar);
    }

    @Nullable
    public Object getCacheParams(@NotNull t tVar, @NotNull jc.c<? super Map<String, ? extends Object>> cVar) {
        try {
            io.bidmachine.cache.a aVar = this.cacheParamsAccessor;
            AdRequestParameters adRequestParameters = tVar.getAdRequestParameters();
            Intrinsics.checkNotNullExpressionValue(adRequestParameters, "adRequestParameters");
            List<Pair<Double, String>> cacheParams = aVar.getCacheParams(adRequestParameters);
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(cacheParams, 10));
            Iterator<T> it = cacheParams.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(kotlin.collections.o0.mapOf(TuplesKt.to("price", pair.first), TuplesKt.to(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, pair.second)));
            }
            Map mapCreateMapBuilder = kotlin.collections.o0.createMapBuilder();
            String responseId = tVar.f64749o;
            Intrinsics.checkNotNullExpressionValue(responseId, "responseId");
            mapCreateMapBuilder.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, responseId);
            mapCreateMapBuilder.put("is_bid_cached", Boxing.boxBoolean(tVar.isCached()));
            mapCreateMapBuilder.put("price", Boxing.boxDouble(tVar.getPrice()));
            if (!arrayList.isEmpty()) {
                mapCreateMapBuilder.put("cache", arrayList);
            }
            return kotlin.collections.o0.mapOf(TuplesKt.to("ad_response_cache", kotlin.collections.o0.build(mapCreateMapBuilder)));
        } catch (Exception unused) {
            return kotlin.collections.o0.emptyMap();
        }
    }
}
