package com.google.android.datatransport.runtime.dagger.internal;

import b2.a;

/* JADX INFO: loaded from: classes5.dex */
public final class InstanceFactory<T> implements a, a2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f20837b = new InstanceFactory(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20838a;

    private InstanceFactory(Object obj) {
        this.f20838a = obj;
    }

    private static InstanceFactory a() {
        return f20837b;
    }

    public static <T> a create(T t10) {
        return new InstanceFactory(Preconditions.checkNotNull(t10, "instance cannot be null"));
    }

    public static <T> a createNullable(T t10) {
        return t10 == null ? a() : new InstanceFactory(t10);
    }

    @Override // b2.a, gc.a
    public T get() {
        return (T) this.f20838a;
    }
}
