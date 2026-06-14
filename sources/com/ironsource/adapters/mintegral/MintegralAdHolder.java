package com.ironsource.adapters.mintegral;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MintegralAdHolder<V> {

    @NotNull
    private final Map<MintegralAdapter, V> mintegralAds;

    public MintegralAdHolder() {
        Map<MintegralAdapter, V> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(WeakHashMap())");
        this.mintegralAds = mapSynchronizedMap;
    }

    @NotNull
    public final Set<MintegralAdapter> getAdapters() {
        return this.mintegralAds.keySet();
    }

    public final void removeAd(@NotNull MintegralAdapter key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mintegralAds.remove(key);
    }

    @Nullable
    public final V retrieveAd(@NotNull MintegralAdapter key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mintegralAds.get(key);
    }

    public final void storeAd(@NotNull MintegralAdapter key, V v10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mintegralAds.put(key, v10);
    }
}
