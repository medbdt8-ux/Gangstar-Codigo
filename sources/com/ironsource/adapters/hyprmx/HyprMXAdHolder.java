package com.ironsource.adapters.hyprmx;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class HyprMXAdHolder<V> {
    private final Map<HyprMXAdapter, V> hyprMXAds = Collections.synchronizedMap(new WeakHashMap());

    public Set<HyprMXAdapter> getAdapters() {
        return this.hyprMXAds.keySet();
    }

    public void removeAd(HyprMXAdapter hyprMXAdapter) {
        this.hyprMXAds.remove(hyprMXAdapter);
    }

    public V retrieveAd(HyprMXAdapter hyprMXAdapter) {
        return this.hyprMXAds.get(hyprMXAdapter);
    }

    public void storeAd(HyprMXAdapter hyprMXAdapter, V v10) {
        this.hyprMXAds.put(hyprMXAdapter, v10);
    }
}
