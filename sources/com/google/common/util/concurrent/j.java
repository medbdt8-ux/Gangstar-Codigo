package com.google.common.util.concurrent;

import com.google.common.collect.Sets;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
abstract class j extends AbstractFuture.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final b f28396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final j0 f28397l = new j0(j.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Set f28398i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile int f28399j;

    private static abstract class b {
        private b() {
        }

        abstract void a(j jVar, Set set, Set set2);

        abstract int b(j jVar);
    }

    private static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicIntegerFieldUpdater f28401b;

        c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f28400a = atomicReferenceFieldUpdater;
            this.f28401b = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.j.b
        void a(j jVar, Set set, Set set2) {
            androidx.concurrent.futures.a.a(this.f28400a, jVar, set, set2);
        }

        @Override // com.google.common.util.concurrent.j.b
        int b(j jVar) {
            return this.f28401b.decrementAndGet(jVar);
        }
    }

    private static final class d extends b {
        private d() {
            super();
        }

        @Override // com.google.common.util.concurrent.j.b
        void a(j jVar, Set set, Set set2) {
            synchronized (jVar) {
                try {
                    if (jVar.f28398i == set) {
                        jVar.f28398i = set2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.j.b
        int b(j jVar) {
            int iE;
            synchronized (jVar) {
                iE = j.E(jVar);
            }
            return iE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(j.class, Set.class, "i"), AtomicIntegerFieldUpdater.newUpdater(j.class, "j"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        f28396k = dVar;
        if (th != null) {
            f28397l.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    j(int i10) {
        this.f28399j = i10;
    }

    static /* synthetic */ int E(j jVar) {
        int i10 = jVar.f28399j - 1;
        jVar.f28399j = i10;
        return i10;
    }

    abstract void F(Set set);

    final void G() {
        this.f28398i = null;
    }

    final int H() {
        return f28396k.b(this);
    }

    final Set I() {
        Set set = this.f28398i;
        if (set != null) {
            return set;
        }
        Set setNewConcurrentHashSet = Sets.newConcurrentHashSet();
        F(setNewConcurrentHashSet);
        f28396k.a(this, null, setNewConcurrentHashSet);
        Set set2 = this.f28398i;
        Objects.requireNonNull(set2);
        return set2;
    }
}
