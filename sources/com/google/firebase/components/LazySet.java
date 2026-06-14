package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
class LazySet<T> implements Provider<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set f28577b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f28576a = Collections.newSetFromMap(new ConcurrentHashMap());

    LazySet(Collection collection) {
        this.f28576a.addAll(collection);
    }

    static LazySet b(Collection collection) {
        return new LazySet((Set) collection);
    }

    private synchronized void c() {
        try {
            Iterator it = this.f28576a.iterator();
            while (it.hasNext()) {
                this.f28577b.add(((Provider) it.next()).get());
            }
            this.f28576a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(Provider provider) {
        try {
            if (this.f28577b == null) {
                this.f28576a.add(provider);
            } else {
                this.f28577b.add(provider.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.firebase.inject.Provider
    public Set<T> get() {
        if (this.f28577b == null) {
            synchronized (this) {
                try {
                    if (this.f28577b == null) {
                        this.f28577b = Collections.newSetFromMap(new ConcurrentHashMap());
                        c();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f28577b);
    }
}
