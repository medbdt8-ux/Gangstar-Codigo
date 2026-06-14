package com.google.android.datatransport.runtime.dagger.internal;

import gc.a;

/* JADX INFO: loaded from: classes5.dex */
public final class DoubleCheck<T> implements a, a2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f20834c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile a f20835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f20836b = f20834c;

    private DoubleCheck(a aVar) {
        this.f20835a = aVar;
    }

    private static Object a(Object obj, Object obj2) {
        if (obj == f20834c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <P extends a, T> a2.a lazy(P p10) {
        return p10 instanceof a2.a ? (a2.a) p10 : new DoubleCheck((a) Preconditions.checkNotNull(p10));
    }

    public static <P extends a, T> a provider(P p10) {
        Preconditions.checkNotNull(p10);
        return p10 instanceof DoubleCheck ? p10 : new DoubleCheck(p10);
    }

    @Override // gc.a
    public T get() {
        Object obj = (T) this.f20836b;
        Object obj2 = f20834c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f20836b;
                    if (obj == obj2) {
                        obj = (T) this.f20835a.get();
                        this.f20836b = a(this.f20836b, obj);
                        this.f20835a = null;
                    }
                } finally {
                }
            }
        }
        return (T) obj;
    }
}
