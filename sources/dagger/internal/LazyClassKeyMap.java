package dagger.internal;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class LazyClassKeyMap<V> implements Map<Class<?>, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f54357a;

    public static class MapFactory<V> implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f54358a;

        private MapFactory(b bVar) {
            this.f54358a = bVar;
        }

        public static <V> MapFactory<V> of(b bVar) {
            return new MapFactory<>(bVar);
        }

        @Override // dagger.internal.b, dagger.internal.c, gc.a
        public Map<Class<?>, V> get() {
            return LazyClassKeyMap.of((Map) this.f54358a.get());
        }
    }

    public static class MapProviderFactory<V> implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f54359a;

        private MapProviderFactory(b bVar) {
            this.f54359a = bVar;
        }

        public static <V> MapProviderFactory<V> of(b bVar) {
            return new MapProviderFactory<>(bVar);
        }

        @Override // dagger.internal.b, dagger.internal.c, gc.a
        public Map<Class<?>, c> get() {
            return LazyClassKeyMap.of((Map) this.f54359a.get());
        }
    }

    private LazyClassKeyMap(Map map) {
        this.f54357a = map;
    }

    public static <V> Map<Class<?>, V> of(Map<String, V> map) {
        return new LazyClassKeyMap(map);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (obj instanceof Class) {
            return this.f54357a.containsKey(((Class) obj).getName());
        }
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f54357a.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<Class<?>, V>> entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public V get(Object obj) {
        if (obj instanceof Class) {
            return (V) this.f54357a.get(((Class) obj).getName());
        }
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f54357a.isEmpty();
    }

    @Override // java.util.Map
    public Set<Class<?>> keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Class<?>, ? extends V> map) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public int size() {
        return this.f54357a.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f54357a.values();
    }

    @Override // java.util.Map
    public V put(Class<?> cls, V v10) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }
}
