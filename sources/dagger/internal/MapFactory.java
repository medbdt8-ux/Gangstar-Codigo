package dagger.internal;

import dagger.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class MapFactory<K, V> extends dagger.internal.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f54361b = InstanceFactory.create(Collections.emptyMap());

    public static final class b extends a.AbstractC0766a {
        public MapFactory<Object, Object> build() {
            return new MapFactory<>(this.f54378a);
        }

        private b(int i10) {
            super(i10);
        }

        @Override // dagger.internal.a.AbstractC0766a
        public b put(Object obj, c cVar) {
            super.put(obj, cVar);
            return this;
        }

        @Override // dagger.internal.a.AbstractC0766a
        public b putAll(c cVar) {
            super.putAll(cVar);
            return this;
        }

        @Deprecated
        public b put(Object obj, gc.a aVar) {
            return put(obj, Providers.asDaggerProvider(aVar));
        }

        @Deprecated
        public b putAll(gc.a aVar) {
            return putAll(Providers.asDaggerProvider(aVar));
        }
    }

    public static <K, V> b builder(int i10) {
        return new b(i10);
    }

    public static <K, V> c emptyMapProvider() {
        return f54361b;
    }

    private MapFactory(Map map) {
        super(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.internal.a, dagger.internal.b, dagger.internal.c, gc.a
    public Map<K, V> get() {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(b().size());
        for (Map.Entry<K, V> entry : b().entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey(), ((c) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }
}
