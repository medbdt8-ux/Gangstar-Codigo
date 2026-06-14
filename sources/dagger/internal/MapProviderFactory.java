package dagger.internal;

import dagger.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class MapProviderFactory<K, V> extends dagger.internal.a implements n6.a {

    public static final class b extends a.AbstractC0766a {

        class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ gc.a f54362a;

            a(gc.a aVar) {
                this.f54362a = aVar;
            }

            @Override // dagger.internal.c, gc.a
            public Map<Object, c> get() {
                Map map = (Map) this.f54362a.get();
                if (map.isEmpty()) {
                    return Collections.emptyMap();
                }
                LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(map.size());
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey(), Providers.asDaggerProvider((gc.a) entry.getValue()));
                }
                return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
            }
        }

        public MapProviderFactory<Object, Object> build() {
            return new MapProviderFactory<>(this.f54378a);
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
            return putAll((c) new a(aVar));
        }
    }

    public static <K, V> b builder(int i10) {
        return new b(i10);
    }

    private MapProviderFactory(Map map) {
        super(map);
    }

    @Override // dagger.internal.a, dagger.internal.b, dagger.internal.c, gc.a
    public Map<K, c> get() {
        return b();
    }
}
