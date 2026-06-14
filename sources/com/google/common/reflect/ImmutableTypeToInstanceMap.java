package com.google.common.reflect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.h3;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ImmutableTypeToInstanceMap<B> extends h3 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableMap f28071a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap.b f28072a;

        public ImmutableTypeToInstanceMap<Object> build() {
            return new ImmutableTypeToInstanceMap<>(this.f28072a.buildOrThrow());
        }

        public <T> b put(Class<T> cls, T t10) {
            this.f28072a.put(TypeToken.of((Class) cls), t10);
            return this;
        }

        private b() {
            this.f28072a = ImmutableMap.builder();
        }

        public <T> b put(TypeToken<T> typeToken, T t10) {
            this.f28072a.put(typeToken.rejectTypeVariables(), t10);
            return this;
        }
    }

    private Object a(TypeToken typeToken) {
        return this.f28071a.get(typeToken);
    }

    public static <B> b builder() {
        return new b();
    }

    public static <B> ImmutableTypeToInstanceMap<B> of() {
        return new ImmutableTypeToInstanceMap<>(ImmutableMap.of());
    }

    @Override // com.google.common.reflect.f
    public <T extends B> T getInstance(TypeToken<T> typeToken) {
        return (T) a(typeToken.rejectTypeVariables());
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    @Deprecated
    public void putAll(Map<? extends TypeToken<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.reflect.f
    @Deprecated
    public <T extends B> T putInstance(TypeToken<T> typeToken, T t10) {
        throw new UnsupportedOperationException();
    }

    private ImmutableTypeToInstanceMap(ImmutableMap immutableMap) {
        this.f28071a = immutableMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: delegate */
    public Map d() {
        return this.f28071a;
    }

    @Override // com.google.common.reflect.f
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) a(TypeToken.of((Class) cls));
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    @Deprecated
    public B put(TypeToken<? extends B> typeToken, B b10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.reflect.f
    @Deprecated
    public <T extends B> T putInstance(Class<T> cls, T t10) {
        throw new UnsupportedOperationException();
    }
}
