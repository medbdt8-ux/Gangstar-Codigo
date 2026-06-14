package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public class Lazy<T> implements Provider<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f28573c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f28574a = f28573c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Provider f28575b;

    public Lazy(Provider<T> provider) {
        this.f28575b = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        Object obj = (T) this.f28574a;
        Object obj2 = f28573c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f28574a;
                    if (obj == obj2) {
                        obj = (T) this.f28575b.get();
                        this.f28574a = obj;
                        this.f28575b = null;
                    }
                } finally {
                }
            }
        }
        return (T) obj;
    }
}
