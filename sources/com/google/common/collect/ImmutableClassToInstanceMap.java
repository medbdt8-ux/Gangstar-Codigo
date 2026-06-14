package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableClassToInstanceMap<B> extends h3 implements l, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ImmutableClassToInstanceMap f26582a = new ImmutableClassToInstanceMap(ImmutableMap.of());
    private final ImmutableMap<Class<? extends B>, B> delegate;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap.b f26583a = ImmutableMap.builder();

        private static Object a(Class cls, Object obj) {
            return Primitives.wrap(cls).cast(obj);
        }

        public ImmutableClassToInstanceMap<Object> build() {
            ImmutableMap<Object, Object> immutableMapBuildOrThrow = this.f26583a.buildOrThrow();
            return immutableMapBuildOrThrow.isEmpty() ? ImmutableClassToInstanceMap.of() : new ImmutableClassToInstanceMap<>(immutableMapBuildOrThrow);
        }

        public <T> b put(Class<T> cls, T t10) {
            this.f26583a.put(cls, t10);
            return this;
        }

        public <T> b putAll(Map<? extends Class<? extends T>, ? extends T> map) {
            for (Map.Entry<? extends Class<? extends T>, ? extends T> entry : map.entrySet()) {
                Class<? extends T> key = entry.getKey();
                this.f26583a.put(key, a(key, entry.getValue()));
            }
            return this;
        }
    }

    public static <B> b builder() {
        return new b();
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        return map instanceof ImmutableClassToInstanceMap ? (ImmutableClassToInstanceMap) map : (ImmutableClassToInstanceMap<B>) new b().putAll(map).build();
    }

    public static <B> ImmutableClassToInstanceMap<B> of() {
        return f26582a;
    }

    @Override // com.google.common.collect.l
    public <T extends B> T getInstance(Class<T> cls) {
        return this.delegate.get(Preconditions.checkNotNull(cls));
    }

    @Override // com.google.common.collect.l
    @Deprecated
    public <T extends B> T putInstance(Class<T> cls, T t10) {
        throw new UnsupportedOperationException();
    }

    Object readResolve() {
        return isEmpty() ? of() : this;
    }

    private ImmutableClassToInstanceMap(ImmutableMap immutableMap) {
        this.delegate = immutableMap;
    }

    public static <B, T extends B> ImmutableClassToInstanceMap<B> of(Class<T> cls, T t10) {
        return new ImmutableClassToInstanceMap<>(ImmutableMap.of(cls, t10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: delegate */
    public Map d() {
        return this.delegate;
    }
}
