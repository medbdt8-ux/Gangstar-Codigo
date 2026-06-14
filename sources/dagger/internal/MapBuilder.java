package dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class MapBuilder<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f54360a;

    private MapBuilder(int i10) {
        this.f54360a = DaggerCollections.newLinkedHashMapWithExpectedSize(i10);
    }

    public static <K, V> MapBuilder<K, V> newMapBuilder(int i10) {
        return new MapBuilder<>(i10);
    }

    public Map<K, V> build() {
        return this.f54360a.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f54360a);
    }

    public MapBuilder<K, V> put(K k10, V v10) {
        this.f54360a.put(k10, v10);
        return this;
    }

    public MapBuilder<K, V> putAll(Map<K, V> map) {
        this.f54360a.putAll(map);
        return this;
    }
}
