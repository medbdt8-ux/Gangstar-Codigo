package com.ironsource.adapters.applovin;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AppLovinAdHolder<V> {

    @NotNull
    private final Map<AppLovinAdapter, V> appLovinAds;

    public AppLovinAdHolder() {
        Map<AppLovinAdapter, V> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(WeakHashMap())");
        this.appLovinAds = mapSynchronizedMap;
    }

    @NotNull
    public final Set<AppLovinAdapter> getAdapters() {
        return this.appLovinAds.keySet();
    }

    public final void removeAd(@NotNull AppLovinAdapter key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.appLovinAds.remove(key);
    }

    @Nullable
    public final V retrieveAd(@NotNull AppLovinAdapter key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.appLovinAds.get(key);
    }

    public final void storeAd(@NotNull AppLovinAdapter key, V v10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.appLovinAds.put(key, v10);
    }
}
