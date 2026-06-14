package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.math.IntMath;
import com.google.common.util.concurrent.Striped;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Striped<L> {

    /* JADX INFO: Access modifiers changed from: private */
    static class PaddedLock extends ReentrantLock {
        long unused1;
        long unused2;
        long unused3;

        PaddedLock() {
            super(false);
        }
    }

    private static class PaddedSemaphore extends Semaphore {
        long unused1;
        long unused2;
        long unused3;

        PaddedSemaphore(int i10) {
            super(i10, false);
        }
    }

    private static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f28344b;

        @Override // com.google.common.util.concurrent.Striped
        public Object getAt(int i10) {
            return this.f28344b[i10];
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.f28344b.length;
        }

        private b(int i10, com.google.common.base.k kVar) {
            super(i10);
            int i11 = 0;
            Preconditions.checkArgument(i10 <= 1073741824, "Stripes must be <= 2^30)");
            this.f28344b = new Object[this.f28348a + 1];
            while (true) {
                Object[] objArr = this.f28344b;
                if (i11 >= objArr.length) {
                    return;
                }
                objArr[i11] = kVar.get();
                i11++;
            }
        }
    }

    static class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ConcurrentMap f28345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.k f28346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f28347d;

        c(int i10, com.google.common.base.k kVar) {
            super(i10);
            int i11 = this.f28348a;
            this.f28347d = i11 == -1 ? Integer.MAX_VALUE : i11 + 1;
            this.f28346c = kVar;
            this.f28345b = new MapMaker().weakValues().makeMap();
        }

        @Override // com.google.common.util.concurrent.Striped
        public Object getAt(int i10) {
            if (this.f28347d != Integer.MAX_VALUE) {
                Preconditions.checkElementIndex(i10, size());
            }
            Object obj = this.f28345b.get(Integer.valueOf(i10));
            if (obj != null) {
                return obj;
            }
            Object obj2 = this.f28346c.get();
            return MoreObjects.firstNonNull(this.f28345b.putIfAbsent(Integer.valueOf(i10), obj2), obj2);
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.f28347d;
        }
    }

    private static abstract class d extends Striped {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f28348a;

        d(int i10) {
            super();
            Preconditions.checkArgument(i10 > 0, "Stripes must be positive");
            this.f28348a = i10 > 1073741824 ? -1 : Striped.f(i10) - 1;
        }

        @Override // com.google.common.util.concurrent.Striped
        public final Object get(Object obj) {
            return getAt(h(obj));
        }

        @Override // com.google.common.util.concurrent.Striped
        final int h(Object obj) {
            return Striped.m(obj.hashCode()) & this.f28348a;
        }
    }

    static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceArray f28349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.k f28350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f28351d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final ReferenceQueue f28352e;

        private static final class a extends WeakReference {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final int f28353a;

            a(Object obj, int i10, ReferenceQueue referenceQueue) {
                super(obj, referenceQueue);
                this.f28353a = i10;
            }
        }

        e(int i10, com.google.common.base.k kVar) {
            super(i10);
            this.f28352e = new ReferenceQueue();
            int i11 = this.f28348a;
            int i12 = i11 == -1 ? Integer.MAX_VALUE : i11 + 1;
            this.f28351d = i12;
            this.f28349b = new AtomicReferenceArray(i12);
            this.f28350c = kVar;
        }

        private void n() {
            while (true) {
                Reference referencePoll = this.f28352e.poll();
                if (referencePoll == null) {
                    return;
                }
                a aVar = (a) referencePoll;
                a1.a(this.f28349b, aVar.f28353a, aVar, null);
            }
        }

        @Override // com.google.common.util.concurrent.Striped
        public Object getAt(int i10) {
            if (this.f28351d != Integer.MAX_VALUE) {
                Preconditions.checkElementIndex(i10, size());
            }
            a aVar = (a) this.f28349b.get(i10);
            Object obj = aVar == null ? null : aVar.get();
            if (obj != null) {
                return obj;
            }
            Object obj2 = this.f28350c.get();
            a aVar2 = new a(obj2, i10, this.f28352e);
            while (!a1.a(this.f28349b, i10, aVar, aVar2)) {
                aVar = (a) this.f28349b.get(i10);
                Object obj3 = aVar == null ? null : aVar.get();
                if (obj3 != null) {
                    return obj3;
                }
            }
            n();
            return obj2;
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.f28351d;
        }
    }

    private static final class f extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Condition f28354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f28355b;

        f(Condition condition, h hVar) {
            this.f28354a = condition;
            this.f28355b = hVar;
        }

        @Override // com.google.common.util.concurrent.u
        Condition a() {
            return this.f28354a;
        }
    }

    private static final class g extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lock f28356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f28357b;

        g(Lock lock, h hVar) {
            this.f28356a = lock;
            this.f28357b = hVar;
        }

        @Override // com.google.common.util.concurrent.y
        Lock a() {
            return this.f28356a;
        }

        @Override // com.google.common.util.concurrent.y, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new f(this.f28356a.newCondition(), this.f28357b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class h implements ReadWriteLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReadWriteLock f28358a = new ReentrantReadWriteLock();

        h() {
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new g(this.f28358a.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new g(this.f28358a.writeLock(), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i10) {
        return 1 << IntMath.log2(i10, RoundingMode.CEILING);
    }

    static Striped g(int i10, com.google.common.base.k kVar) {
        return new b(i10, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Lock i() {
        return new ReentrantLock(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Semaphore j(int i10) {
        return new Semaphore(i10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Semaphore k(int i10) {
        return new PaddedSemaphore(i10);
    }

    static Striped l(int i10, com.google.common.base.k kVar) {
        return i10 < 1024 ? new e(i10, kVar) : new c(i10, kVar);
    }

    public static Striped<Lock> lazyWeakLock(int i10) {
        return l(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.y0
            @Override // com.google.common.base.k
            public final Object get() {
                return Striped.i();
            }
        });
    }

    public static Striped<ReadWriteLock> lazyWeakReadWriteLock(int i10) {
        return l(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.u0
            @Override // com.google.common.base.k
            public final Object get() {
                return new Striped.h();
            }
        });
    }

    public static Striped<Semaphore> lazyWeakSemaphore(int i10, final int i11) {
        return l(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.x0
            @Override // com.google.common.base.k
            public final Object get() {
                return Striped.j(i11);
            }
        });
    }

    public static Striped<Lock> lock(int i10) {
        return g(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.v0
            @Override // com.google.common.base.k
            public final Object get() {
                return new Striped.PaddedLock();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i10) {
        int i11 = i10 ^ ((i10 >>> 20) ^ (i10 >>> 12));
        return (i11 >>> 4) ^ ((i11 >>> 7) ^ i11);
    }

    public static Striped<ReadWriteLock> readWriteLock(int i10) {
        return g(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.z0
            @Override // com.google.common.base.k
            public final Object get() {
                return new ReentrantReadWriteLock();
            }
        });
    }

    public static Striped<Semaphore> semaphore(int i10, final int i11) {
        return g(i10, new com.google.common.base.k() { // from class: com.google.common.util.concurrent.w0
            @Override // com.google.common.base.k
            public final Object get() {
                return Striped.k(i11);
            }
        });
    }

    public Iterable<L> bulkGet(Iterable<? extends Object> iterable) {
        ArrayList arrayListNewArrayList = Lists.newArrayList(iterable);
        if (arrayListNewArrayList.isEmpty()) {
            return ImmutableList.of();
        }
        int[] iArr = new int[arrayListNewArrayList.size()];
        for (int i10 = 0; i10 < arrayListNewArrayList.size(); i10++) {
            iArr[i10] = h(arrayListNewArrayList.get(i10));
        }
        Arrays.sort(iArr);
        int i11 = iArr[0];
        arrayListNewArrayList.set(0, getAt(i11));
        for (int i12 = 1; i12 < arrayListNewArrayList.size(); i12++) {
            int i13 = iArr[i12];
            if (i13 == i11) {
                arrayListNewArrayList.set(i12, arrayListNewArrayList.get(i12 - 1));
            } else {
                arrayListNewArrayList.set(i12, getAt(i13));
                i11 = i13;
            }
        }
        return Collections.unmodifiableList(arrayListNewArrayList);
    }

    public abstract L get(Object obj);

    public abstract L getAt(int i10);

    abstract int h(Object obj);

    public abstract int size();

    private Striped() {
    }
}
