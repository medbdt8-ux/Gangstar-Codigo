package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import com.google.common.util.concurrent.k0;
import com.ironsource.C3411b4;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
class LocalCache extends AbstractMap implements ConcurrentMap {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final Logger f26198x = Logger.getLogger(LocalCache.class.getName());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final s f26199y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final Queue f26200z = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f26202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Segment[] f26203c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f26204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Equivalence f26205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Equivalence f26206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Strength f26207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Strength f26208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f26209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.google.common.cache.o f26210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f26211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final long f26212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final long f26213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Queue f26214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.google.common.cache.l f26215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Ticker f26216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final EntryFactory f26217r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final com.google.common.cache.b f26218s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final CacheLoader f26219t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Set f26220u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Collection f26221v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Set f26222w;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
      (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
      (r0v0 com.google.common.cache.LocalCache$EntryFactory)
      (r1v1 com.google.common.cache.LocalCache$EntryFactory)
      (r3v1 com.google.common.cache.LocalCache$EntryFactory)
      (r5v1 com.google.common.cache.LocalCache$EntryFactory)
      (r7v1 com.google.common.cache.LocalCache$EntryFactory)
      (r9v1 com.google.common.cache.LocalCache$EntryFactory)
      (r11v1 com.google.common.cache.LocalCache$EntryFactory)
      (r13v1 com.google.common.cache.LocalCache$EntryFactory)
     A[WRAPPED] (LINE:89) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new o(obj, i10, kVar);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new m(obj, i10, kVar);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new q(obj, i10, kVar);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new n(obj, i10, kVar);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new w(segment.keyReferenceQueue, obj, i10, kVar);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new u(segment.keyReferenceQueue, obj, i10, kVar);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new y(segment.keyReferenceQueue, obj, i10, kVar);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new v(segment.keyReferenceQueue, obj, i10, kVar);
            }
        };


        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final EntryFactory[] f26231j = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new o(obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new m(obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new q(obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new n(obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new w(segment.keyReferenceQueue, obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new u(segment.keyReferenceQueue, obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new y(segment.keyReferenceQueue, obj, i10, kVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
                com.google.common.cache.k kVarF = super.f(segment, kVar, kVar2, obj);
                e(kVar, kVarF);
                g(kVar, kVarF);
                return kVarF;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar) {
                return new v(segment.keyReferenceQueue, obj, i10, kVar);
            }
        }};

        static {
        }

        private EntryFactory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static EntryFactory h(Strength strength, boolean z10, boolean z11) {
            return f26231j[(strength == Strength.WEAK ? (char) 4 : (char) 0) | (z10 ? 1 : 0) | (z11 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) f26232k.clone();
        }

        void e(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
            kVar2.setAccessTime(kVar.getAccessTime());
            LocalCache.a(kVar.getPreviousInAccessQueue(), kVar2);
            LocalCache.a(kVar2, kVar.getNextInAccessQueue());
            LocalCache.u(kVar);
        }

        com.google.common.cache.k f(Segment segment, com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj) {
            return i(segment, obj, kVar.getHash(), kVar2);
        }

        void g(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
            kVar2.setWriteTime(kVar.getWriteTime());
            LocalCache.b(kVar.getPreviousInWriteQueue(), kVar2);
            LocalCache.b(kVar2, kVar.getNextInWriteQueue());
            LocalCache.v(kVar);
        }

        abstract com.google.common.cache.k i(Segment segment, Object obj, int i10, com.google.common.cache.k kVar);

        /* synthetic */ EntryFactory(a aVar) {
            this(str, i);
        }
    }

    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements com.google.common.cache.g, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient com.google.common.cache.g f26233b;

        LoadingSerializationProxy(LocalCache localCache) {
            super(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f26233b = g().build(this.loader);
        }

        private Object readResolve() {
            return this.f26233b;
        }

        @Override // com.google.common.cache.g, com.google.common.base.d
        public V apply(K k10) {
            return (V) this.f26233b.apply(k10);
        }

        @Override // com.google.common.cache.g
        public V get(K k10) throws ExecutionException {
            return (V) this.f26233b.get(k10);
        }

        @Override // com.google.common.cache.g
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return (ImmutableMap<K, V>) this.f26233b.getAll(iterable);
        }

        @Override // com.google.common.cache.g
        public V getUnchecked(K k10) {
            return (V) this.f26233b.getUnchecked(k10);
        }

        @Override // com.google.common.cache.g
        public void refresh(K k10) {
            this.f26233b.refresh(k10);
        }
    }

    static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements com.google.common.cache.g {
        private static final long serialVersionUID = 1;

        LocalLoadingCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
            super(new LocalCache(cacheBuilder, (CacheLoader) Preconditions.checkNotNull(cacheLoader)), null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // com.google.common.cache.g, com.google.common.base.d
        public final V apply(K k10) {
            return getUnchecked(k10);
        }

        @Override // com.google.common.cache.g
        public V get(K k10) throws ExecutionException {
            return (V) this.localCache.m(k10);
        }

        @Override // com.google.common.cache.g
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.localCache.j(iterable);
        }

        @Override // com.google.common.cache.g
        public V getUnchecked(K k10) {
            try {
                return get(k10);
            } catch (ExecutionException e10) {
                throw new UncheckedExecutionException(e10.getCause());
            }
        }

        @Override // com.google.common.cache.g
        public void refresh(K k10) {
            this.localCache.C(k10);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    static class LocalManualCache<K, V> implements com.google.common.cache.c, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache localCache;

        class a extends CacheLoader {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callable f26234a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ LocalManualCache f26235b;

            a(LocalManualCache localManualCache, Callable callable) {
                this.f26234a = callable;
                this.f26235b = localManualCache;
            }

            @Override // com.google.common.cache.CacheLoader
            public V load(Object obj) throws Exception {
                return (V) this.f26234a.call();
            }
        }

        /* synthetic */ LocalManualCache(LocalCache localCache, a aVar) {
            this(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // com.google.common.cache.c
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.c
        public void cleanUp() {
            this.localCache.cleanUp();
        }

        @Override // com.google.common.cache.c
        public V get(K k10, Callable<? extends V> callable) throws ExecutionException {
            Preconditions.checkNotNull(callable);
            return (V) this.localCache.i(k10, new a(this, callable));
        }

        @Override // com.google.common.cache.c
        public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
            return this.localCache.k(iterable);
        }

        @Override // com.google.common.cache.c
        public V getIfPresent(Object obj) {
            return (V) this.localCache.getIfPresent(obj);
        }

        @Override // com.google.common.cache.c
        public void invalidate(Object obj) {
            Preconditions.checkNotNull(obj);
            this.localCache.remove(obj);
        }

        @Override // com.google.common.cache.c
        public void invalidateAll(Iterable<?> iterable) {
            this.localCache.o(iterable);
        }

        @Override // com.google.common.cache.c
        public void put(K k10, V v10) {
            this.localCache.put(k10, v10);
        }

        @Override // com.google.common.cache.c
        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        @Override // com.google.common.cache.c
        public long size() {
            return this.localCache.r();
        }

        @Override // com.google.common.cache.c
        public com.google.common.cache.e stats() {
            com.google.common.cache.a aVar = new com.google.common.cache.a();
            aVar.incrementBy(this.localCache.f26218s);
            for (Segment segment : this.localCache.f26203c) {
                aVar.incrementBy(segment.statsCounter);
            }
            return aVar.snapshot();
        }

        Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        LocalManualCache(CacheBuilder cacheBuilder) {
            this(new LocalCache(cacheBuilder, null));
        }

        @Override // com.google.common.cache.c
        public void invalidateAll() {
            this.localCache.clear();
        }

        private LocalManualCache(LocalCache localCache) {
            this.localCache = localCache;
        }
    }

    static class ManualSerializationProxy<K, V> extends com.google.common.cache.f implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient com.google.common.cache.c f26236a;
        final int concurrencyLevel;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final CacheLoader<? super K, V> loader;
        final long maxWeight;
        final com.google.common.cache.l removalListener;
        final Ticker ticker;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;
        final com.google.common.cache.o weigher;

        ManualSerializationProxy(LocalCache localCache) {
            this(localCache.f26207h, localCache.f26208i, localCache.f26205f, localCache.f26206g, localCache.f26212m, localCache.f26211l, localCache.f26209j, localCache.f26210k, localCache.f26204e, localCache.f26215p, localCache.f26216q, localCache.f26219t);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f26236a = g().build();
        }

        private Object readResolve() {
            return this.f26236a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public com.google.common.cache.c d() {
            return this.f26236a;
        }

        CacheBuilder g() {
            CacheBuilder<K1, V1> cacheBuilderRemovalListener = CacheBuilder.newBuilder().s(this.keyStrength).t(this.valueStrength).q(this.keyEquivalence).v(this.valueEquivalence).concurrencyLevel(this.concurrencyLevel).removalListener(this.removalListener);
            cacheBuilderRemovalListener.f26155a = false;
            long j10 = this.expireAfterWriteNanos;
            if (j10 > 0) {
                cacheBuilderRemovalListener.expireAfterWrite(j10, TimeUnit.NANOSECONDS);
            }
            long j11 = this.expireAfterAccessNanos;
            if (j11 > 0) {
                cacheBuilderRemovalListener.expireAfterAccess(j11, TimeUnit.NANOSECONDS);
            }
            com.google.common.cache.o oVar = this.weigher;
            if (oVar != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilderRemovalListener.weigher(oVar);
                long j12 = this.maxWeight;
                if (j12 != -1) {
                    cacheBuilderRemovalListener.maximumWeight(j12);
                }
            } else {
                long j13 = this.maxWeight;
                if (j13 != -1) {
                    cacheBuilderRemovalListener.maximumSize(j13);
                }
            }
            Ticker ticker = this.ticker;
            if (ticker != null) {
                cacheBuilderRemovalListener.ticker(ticker);
            }
            return cacheBuilderRemovalListener;
        }

        private ManualSerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, long j10, long j11, long j12, com.google.common.cache.o oVar, int i10, com.google.common.cache.l lVar, Ticker ticker, CacheLoader cacheLoader) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j10;
            this.expireAfterAccessNanos = j11;
            this.maxWeight = j12;
            this.weigher = oVar;
            this.concurrencyLevel = i10;
            this.removalListener = lVar;
            this.ticker = (ticker == Ticker.systemTicker() || ticker == CacheBuilder.f26154t) ? null : ticker;
            this.loader = cacheLoader;
        }
    }

    private enum NullEntry implements com.google.common.cache.k {
        INSTANCE;

        @Override // com.google.common.cache.k
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.k
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNext() {
            return null;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.k
        public s getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.k
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.k
        public void setAccessTime(long j10) {
        }

        @Override // com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
        }

        @Override // com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
        }

        @Override // com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
        }

        @Override // com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s sVar) {
        }

        @Override // com.google.common.cache.k
        public void setWriteTime(long j10) {
        }
    }

    static class Segment<K, V> extends ReentrantLock {
        final Queue<com.google.common.cache.k> accessQueue;
        volatile int count;
        final ReferenceQueue<K> keyReferenceQueue;
        final LocalCache map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<com.google.common.cache.k> recencyQueue;
        final com.google.common.cache.b statsCounter;
        volatile AtomicReferenceArray<com.google.common.cache.k> table;
        int threshold;
        long totalWeight;
        final ReferenceQueue<V> valueReferenceQueue;
        final Queue<com.google.common.cache.k> writeQueue;

        Segment(LocalCache localCache, int i10, long j10, com.google.common.cache.b bVar) {
            this.map = localCache;
            this.maxSegmentWeight = j10;
            this.statsCounter = (com.google.common.cache.b) Preconditions.checkNotNull(bVar);
            C(J(i10));
            this.keyReferenceQueue = localCache.J() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = localCache.K() ? new ReferenceQueue<>() : null;
            this.recencyQueue = localCache.I() ? new ConcurrentLinkedQueue<>() : LocalCache.e();
            this.writeQueue = localCache.M() ? new c0() : LocalCache.e();
            this.accessQueue = localCache.I() ? new e() : LocalCache.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void E(Object obj, int i10, k kVar, k0 k0Var) {
            try {
                w(obj, i10, kVar, k0Var);
            } catch (Throwable th) {
                LocalCache.f26198x.log(Level.WARNING, "Exception thrown during refresh", th);
                kVar.setException(th);
            }
        }

        Object A(com.google.common.cache.k kVar, long j10) {
            if (kVar.getKey() == null) {
                i0();
                return null;
            }
            Object obj = kVar.getValueReference().get();
            if (obj == null) {
                i0();
                return null;
            }
            if (!this.map.p(kVar, j10)) {
                return obj;
            }
            j0(j10);
            return null;
        }

        com.google.common.cache.k B() {
            for (com.google.common.cache.k kVar : this.accessQueue) {
                if (kVar.getValueReference().getWeight() > 0) {
                    return kVar;
                }
            }
            throw new AssertionError();
        }

        void C(AtomicReferenceArray atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            if (!this.map.d()) {
                int i10 = this.threshold;
                if (i10 == this.maxSegmentWeight) {
                    this.threshold = i10 + 1;
                }
            }
            this.table = atomicReferenceArray;
        }

        /* JADX WARN: Finally extract failed */
        k D(Object obj, int i10, boolean z10) {
            lock();
            try {
                long j10 = this.map.f26216q.read();
                M(j10);
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                com.google.common.cache.k kVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.k next = kVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.f26205f.equivalent(obj, key)) {
                        s valueReference = next.getValueReference();
                        if (!valueReference.isLoading() && (!z10 || j10 - next.getWriteTime() >= this.map.f26213n)) {
                            this.modCount++;
                            k kVar2 = new k(valueReference);
                            next.setValueReference(kVar2);
                            unlock();
                            L();
                            return kVar2;
                        }
                        unlock();
                        L();
                        return null;
                    }
                }
                this.modCount++;
                k kVar3 = new k();
                com.google.common.cache.k kVarI = I(obj, i10, kVar);
                kVarI.setValueReference(kVar3);
                atomicReferenceArray.set(length, kVarI);
                unlock();
                L();
                return kVar3;
            } catch (Throwable th) {
                unlock();
                L();
                throw th;
            }
        }

        k0 F(final Object obj, final int i10, final k kVar, CacheLoader cacheLoader) {
            final k0 k0VarLoadFuture = kVar.loadFuture(obj, cacheLoader);
            k0VarLoadFuture.addListener(new Runnable() { // from class: com.google.common.cache.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26346a.E(obj, i10, kVar, k0VarLoadFuture);
                }
            }, MoreExecutors.directExecutor());
            return k0VarLoadFuture;
        }

        Object G(Object obj, int i10, k kVar, CacheLoader cacheLoader) {
            return w(obj, i10, kVar, kVar.loadFuture(obj, cacheLoader));
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
        
            if (r1 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
        
            r15 = new com.google.common.cache.LocalCache.k();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
        
            if (r14 != null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ac, code lost:
        
            r14 = I(r18, r19, r13);
            r14.setValueReference(r15);
            r11.set(r12, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
        
            r14.setValueReference(r15);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00ba, code lost:
        
            unlock();
            L();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
        
            if (r1 == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
        
            monitor-enter(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
        
            r0 = G(r18, r19, r15, r20);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
        
            monitor-exit(r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cf, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d3, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d4, code lost:
        
            r17.statsCounter.recordMisses(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00de, code lost:
        
            return k0(r14, r18, r2);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object H(java.lang.Object r18, int r19, com.google.common.cache.CacheLoader r20) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.H(java.lang.Object, int, com.google.common.cache.CacheLoader):java.lang.Object");
        }

        com.google.common.cache.k I(Object obj, int i10, com.google.common.cache.k kVar) {
            return this.map.f26217r.i(this, Preconditions.checkNotNull(obj), i10, kVar);
        }

        AtomicReferenceArray J(int i10) {
            return new AtomicReferenceArray(i10);
        }

        void K() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                d();
            }
        }

        void L() {
            e0();
        }

        void M(long j10) {
            d0(j10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
        
            unlock();
            L();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object N(java.lang.Object r15, int r16, java.lang.Object r17, boolean r18) {
            /*
                Method dump skipped, instruction units count: 238
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.N(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        boolean O(com.google.common.cache.k kVar, int i10) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                com.google.common.cache.k kVar2 = atomicReferenceArray.get(length);
                for (com.google.common.cache.k next = kVar2; next != null; next = next.getNext()) {
                    if (next == kVar) {
                        this.modCount++;
                        com.google.common.cache.k kVarA0 = a0(kVar2, next, next.getKey(), i10, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, kVarA0);
                        this.count = i11;
                        return true;
                    }
                }
                unlock();
                L();
                return false;
            } finally {
                unlock();
                L();
            }
        }

        boolean P(Object obj, int i10, s sVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                com.google.common.cache.k kVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.k next = kVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.f26205f.equivalent(obj, key)) {
                        if (next.getValueReference() != sVar) {
                            unlock();
                            if (!isHeldByCurrentThread()) {
                                L();
                            }
                            return false;
                        }
                        this.modCount++;
                        com.google.common.cache.k kVarA0 = a0(kVar, next, key, i10, sVar.get(), sVar, RemovalCause.COLLECTED);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, kVarA0);
                        this.count = i11;
                        return true;
                    }
                }
                unlock();
                if (!isHeldByCurrentThread()) {
                    L();
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    L();
                }
            }
        }

        void Q(com.google.common.cache.k kVar, long j10) {
            if (this.map.z()) {
                kVar.setAccessTime(j10);
            }
            this.accessQueue.add(kVar);
        }

        void R(com.google.common.cache.k kVar, long j10) {
            if (this.map.z()) {
                kVar.setAccessTime(j10);
            }
            this.recencyQueue.add(kVar);
        }

        void S(com.google.common.cache.k kVar, int i10, long j10) {
            n();
            this.totalWeight += (long) i10;
            if (this.map.z()) {
                kVar.setAccessTime(j10);
            }
            if (this.map.B()) {
                kVar.setWriteTime(j10);
            }
            this.accessQueue.add(kVar);
            this.writeQueue.add(kVar);
        }

        Object T(Object obj, int i10, CacheLoader cacheLoader, boolean z10) {
            k kVarD = D(obj, i10, z10);
            if (kVarD == null) {
                return null;
            }
            k0 k0VarF = F(obj, i10, kVarD, cacheLoader);
            if (k0VarF.isDone()) {
                try {
                    return Uninterruptibles.getUninterruptibly(k0VarF);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.getValueReference();
            r12 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r12 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r2 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        
            if (r9.isActive() == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            r2 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            r11.modCount++;
            r13 = a0(r4, r5, r6, r13, r12, r9, r10);
            r2 = r11.count - 1;
            r0.set(r1, r13);
            r11.count = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            unlock();
            L();
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
        
            return r12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object U(java.lang.Object r12, int r13) {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.LocalCache r0 = r11.map     // Catch: java.lang.Throwable -> L46
                com.google.common.base.Ticker r0 = r0.f26216q     // Catch: java.lang.Throwable -> L46
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L46
                r11.M(r0)     // Catch: java.lang.Throwable -> L46
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k> r0 = r11.table     // Catch: java.lang.Throwable -> L46
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L46
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L46
                r4 = r2
                com.google.common.cache.k r4 = (com.google.common.cache.k) r4     // Catch: java.lang.Throwable -> L46
                r5 = r4
            L1f:
                r2 = 0
                if (r5 == 0) goto L6e
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L46
                int r3 = r5.getHash()     // Catch: java.lang.Throwable -> L46
                if (r3 != r13) goto L75
                if (r6 == 0) goto L75
                com.google.common.cache.LocalCache r3 = r11.map     // Catch: java.lang.Throwable -> L46
                com.google.common.base.Equivalence r3 = r3.f26205f     // Catch: java.lang.Throwable -> L46
                boolean r3 = r3.equivalent(r12, r6)     // Catch: java.lang.Throwable -> L46
                if (r3 == 0) goto L75
                com.google.common.cache.LocalCache$s r9 = r5.getValueReference()     // Catch: java.lang.Throwable -> L46
                java.lang.Object r12 = r9.get()     // Catch: java.lang.Throwable -> L46
                if (r12 == 0) goto L48
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L46
            L44:
                r10 = r2
                goto L51
            L46:
                r12 = move-exception
                goto L7a
            L48:
                boolean r3 = r9.isActive()     // Catch: java.lang.Throwable -> L46
                if (r3 == 0) goto L6e
                com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L46
                goto L44
            L51:
                int r2 = r11.modCount     // Catch: java.lang.Throwable -> L46
                int r2 = r2 + 1
                r11.modCount = r2     // Catch: java.lang.Throwable -> L46
                r3 = r11
                r7 = r13
                r8 = r12
                com.google.common.cache.k r13 = r3.a0(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L46
                int r2 = r11.count     // Catch: java.lang.Throwable -> L46
                int r2 = r2 + (-1)
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L46
                r11.count = r2     // Catch: java.lang.Throwable -> L46
                r11.unlock()
                r11.L()
                return r12
            L6e:
                r11.unlock()
                r11.L()
                return r2
            L75:
                com.google.common.cache.k r5 = r5.getNext()     // Catch: java.lang.Throwable -> L46
                goto L1f
            L7a:
                r11.unlock()
                r11.L()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.U(java.lang.Object, int):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.map.f26206g.equivalent(r15, r9) == false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            if (r9 != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        
            if (r10.isActive() == false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            r12.modCount++;
            r14 = a0(r5, r6, r7, r14, r9, r10, r13);
            r15 = r12.count - 1;
            r0.set(r1, r14);
            r12.count = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
        
            if (r13 != com.google.common.cache.RemovalCause.EXPLICIT) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
        
            unlock();
            L();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean V(java.lang.Object r13, int r14, java.lang.Object r15) {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.LocalCache r0 = r12.map     // Catch: java.lang.Throwable -> L4d
                com.google.common.base.Ticker r0 = r0.f26216q     // Catch: java.lang.Throwable -> L4d
                long r0 = r0.read()     // Catch: java.lang.Throwable -> L4d
                r12.M(r0)     // Catch: java.lang.Throwable -> L4d
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k> r0 = r12.table     // Catch: java.lang.Throwable -> L4d
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L4d
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L4d
                r5 = r3
                com.google.common.cache.k r5 = (com.google.common.cache.k) r5     // Catch: java.lang.Throwable -> L4d
                r6 = r5
            L1f:
                r3 = 0
                if (r6 == 0) goto L7a
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L4d
                int r4 = r6.getHash()     // Catch: java.lang.Throwable -> L4d
                if (r4 != r14) goto L81
                if (r7 == 0) goto L81
                com.google.common.cache.LocalCache r4 = r12.map     // Catch: java.lang.Throwable -> L4d
                com.google.common.base.Equivalence r4 = r4.f26205f     // Catch: java.lang.Throwable -> L4d
                boolean r4 = r4.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L4d
                if (r4 == 0) goto L81
                com.google.common.cache.LocalCache$s r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L4d
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L4d
                com.google.common.cache.LocalCache r13 = r12.map     // Catch: java.lang.Throwable -> L4d
                com.google.common.base.Equivalence r13 = r13.f26206g     // Catch: java.lang.Throwable -> L4d
                boolean r13 = r13.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L4d
                if (r13 == 0) goto L4f
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L4d
                goto L59
            L4d:
                r13 = move-exception
                goto L86
            L4f:
                if (r9 != 0) goto L7a
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L4d
                if (r13 == 0) goto L7a
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L4d
            L59:
                int r15 = r12.modCount     // Catch: java.lang.Throwable -> L4d
                int r15 = r15 + r2
                r12.modCount = r15     // Catch: java.lang.Throwable -> L4d
                r4 = r12
                r8 = r14
                r11 = r13
                com.google.common.cache.k r14 = r4.a0(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L4d
                int r15 = r12.count     // Catch: java.lang.Throwable -> L4d
                int r15 = r15 - r2
                r0.set(r1, r14)     // Catch: java.lang.Throwable -> L4d
                r12.count = r15     // Catch: java.lang.Throwable -> L4d
                com.google.common.cache.RemovalCause r14 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L4d
                if (r13 != r14) goto L72
                goto L73
            L72:
                r2 = r3
            L73:
                r12.unlock()
                r12.L()
                return r2
            L7a:
                r12.unlock()
                r12.L()
                return r3
            L81:
                com.google.common.cache.k r6 = r6.getNext()     // Catch: java.lang.Throwable -> L4d
                goto L1f
            L86:
                r12.unlock()
                r12.L()
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.V(java.lang.Object, int, java.lang.Object):boolean");
        }

        void W(com.google.common.cache.k kVar) {
            q(kVar.getKey(), kVar.getHash(), kVar.getValueReference().get(), kVar.getValueReference().getWeight(), RemovalCause.COLLECTED);
            this.writeQueue.remove(kVar);
            this.accessQueue.remove(kVar);
        }

        boolean X(com.google.common.cache.k kVar, int i10, RemovalCause removalCause) {
            AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i10;
            com.google.common.cache.k kVar2 = atomicReferenceArray.get(length);
            for (com.google.common.cache.k next = kVar2; next != null; next = next.getNext()) {
                if (next == kVar) {
                    this.modCount++;
                    com.google.common.cache.k kVarA0 = a0(kVar2, next, next.getKey(), i10, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i11 = this.count - 1;
                    atomicReferenceArray.set(length, kVarA0);
                    this.count = i11;
                    return true;
                }
            }
            return false;
        }

        com.google.common.cache.k Y(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
            int i10 = this.count;
            com.google.common.cache.k next = kVar2.getNext();
            while (kVar != kVar2) {
                com.google.common.cache.k kVarL = l(kVar, next);
                if (kVarL != null) {
                    next = kVarL;
                } else {
                    W(kVar);
                    i10--;
                }
                kVar = kVar.getNext();
            }
            this.count = i10;
            return next;
        }

        boolean Z(Object obj, int i10, k kVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                com.google.common.cache.k kVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.k next = kVar2;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    Object key = next.getKey();
                    if (next.getHash() != i10 || key == null || !this.map.f26205f.equivalent(obj, key)) {
                        next = next.getNext();
                    } else if (next.getValueReference() == kVar) {
                        if (kVar.isActive()) {
                            next.setValueReference(kVar.getOldValue());
                        } else {
                            atomicReferenceArray.set(length, Y(kVar2, next));
                        }
                        unlock();
                        L();
                        return true;
                    }
                }
                unlock();
                L();
                return false;
            } catch (Throwable th) {
                unlock();
                L();
                throw th;
            }
        }

        com.google.common.cache.k a0(com.google.common.cache.k kVar, com.google.common.cache.k kVar2, Object obj, int i10, Object obj2, s sVar, RemovalCause removalCause) {
            q(obj, i10, obj2, sVar.getWeight(), removalCause);
            this.writeQueue.remove(kVar2);
            this.accessQueue.remove(kVar2);
            if (!sVar.isLoading()) {
                return Y(kVar, kVar2);
            }
            sVar.notifyNewValue(null);
            return kVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object b0(java.lang.Object r18, int r19, java.lang.Object r20) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache r1 = r9.map     // Catch: java.lang.Throwable -> L6d
                com.google.common.base.Ticker r1 = r1.f26216q     // Catch: java.lang.Throwable -> L6d
                long r7 = r1.read()     // Catch: java.lang.Throwable -> L6d
                r9.M(r7)     // Catch: java.lang.Throwable -> L6d
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k> r10 = r9.table     // Catch: java.lang.Throwable -> L6d
                int r1 = r10.length()     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + (-1)
                r11 = r0 & r1
                java.lang.Object r1 = r10.get(r11)     // Catch: java.lang.Throwable -> L6d
                r2 = r1
                com.google.common.cache.k r2 = (com.google.common.cache.k) r2     // Catch: java.lang.Throwable -> L6d
                r12 = r2
            L24:
                r13 = 0
                if (r12 == 0) goto L6f
                java.lang.Object r4 = r12.getKey()     // Catch: java.lang.Throwable -> L6d
                int r1 = r12.getHash()     // Catch: java.lang.Throwable -> L6d
                if (r1 != r0) goto La2
                if (r4 == 0) goto La2
                com.google.common.cache.LocalCache r1 = r9.map     // Catch: java.lang.Throwable -> L6d
                com.google.common.base.Equivalence r1 = r1.f26205f     // Catch: java.lang.Throwable -> L6d
                r14 = r18
                boolean r1 = r1.equivalent(r14, r4)     // Catch: java.lang.Throwable -> L6d
                if (r1 == 0) goto La4
                com.google.common.cache.LocalCache$s r15 = r12.getValueReference()     // Catch: java.lang.Throwable -> L6d
                java.lang.Object r16 = r15.get()     // Catch: java.lang.Throwable -> L6d
                if (r16 != 0) goto L76
                boolean r1 = r15.isActive()     // Catch: java.lang.Throwable -> L6d
                if (r1 == 0) goto L6f
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> L6d
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r3 = r12
                r5 = r19
                r6 = r16
                r7 = r15
                com.google.common.cache.k r0 = r1.a0(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6d
                int r1 = r9.count     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + (-1)
                r10.set(r11, r0)     // Catch: java.lang.Throwable -> L6d
                r9.count = r1     // Catch: java.lang.Throwable -> L6d
                goto L6f
            L6d:
                r0 = move-exception
                goto Laa
            L6f:
                r17.unlock()
                r17.L()
                return r13
            L76:
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> L6d
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> L6d
                int r5 = r15.getWeight()     // Catch: java.lang.Throwable -> L6d
                com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r16
                r1.q(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6d
                r1 = r17
                r2 = r12
                r3 = r18
                r4 = r20
                r5 = r7
                r1.g0(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L6d
                r9.r(r12)     // Catch: java.lang.Throwable -> L6d
                r17.unlock()
                r17.L()
                return r16
            La2:
                r14 = r18
            La4:
                com.google.common.cache.k r12 = r12.getNext()     // Catch: java.lang.Throwable -> L6d
                goto L24
            Laa:
                r17.unlock()
                r17.L()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.b0(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean c0(java.lang.Object r18, int r19, java.lang.Object r20, java.lang.Object r21) {
            /*
                r17 = this;
                r9 = r17
                r0 = r19
                r17.lock()
                com.google.common.cache.LocalCache r1 = r9.map     // Catch: java.lang.Throwable -> L6a
                com.google.common.base.Ticker r1 = r1.f26216q     // Catch: java.lang.Throwable -> L6a
                long r7 = r1.read()     // Catch: java.lang.Throwable -> L6a
                r9.M(r7)     // Catch: java.lang.Throwable -> L6a
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.k> r10 = r9.table     // Catch: java.lang.Throwable -> L6a
                int r1 = r10.length()     // Catch: java.lang.Throwable -> L6a
                r11 = 1
                int r1 = r1 - r11
                r12 = r0 & r1
                java.lang.Object r1 = r10.get(r12)     // Catch: java.lang.Throwable -> L6a
                r2 = r1
                com.google.common.cache.k r2 = (com.google.common.cache.k) r2     // Catch: java.lang.Throwable -> L6a
                r13 = r2
            L24:
                r14 = 0
                if (r13 == 0) goto L6c
                java.lang.Object r4 = r13.getKey()     // Catch: java.lang.Throwable -> L6a
                int r1 = r13.getHash()     // Catch: java.lang.Throwable -> L6a
                if (r1 != r0) goto Lb1
                if (r4 == 0) goto Lb1
                com.google.common.cache.LocalCache r1 = r9.map     // Catch: java.lang.Throwable -> L6a
                com.google.common.base.Equivalence r1 = r1.f26205f     // Catch: java.lang.Throwable -> L6a
                r15 = r18
                boolean r1 = r1.equivalent(r15, r4)     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto Lae
                com.google.common.cache.LocalCache$s r16 = r13.getValueReference()     // Catch: java.lang.Throwable -> L6a
                java.lang.Object r6 = r16.get()     // Catch: java.lang.Throwable -> L6a
                if (r6 != 0) goto L73
                boolean r1 = r16.isActive()     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto L6c
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> L6a
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r3 = r13
                r5 = r19
                r7 = r16
                com.google.common.cache.k r0 = r1.a0(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6a
                int r1 = r9.count     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 - r11
                r10.set(r12, r0)     // Catch: java.lang.Throwable -> L6a
                r9.count = r1     // Catch: java.lang.Throwable -> L6a
                goto L6c
            L6a:
                r0 = move-exception
                goto Lba
            L6c:
                r17.unlock()
                r17.L()
                return r14
            L73:
                com.google.common.cache.LocalCache r1 = r9.map     // Catch: java.lang.Throwable -> L6a
                com.google.common.base.Equivalence r1 = r1.f26206g     // Catch: java.lang.Throwable -> L6a
                r3 = r20
                boolean r1 = r1.equivalent(r3, r6)     // Catch: java.lang.Throwable -> L6a
                if (r1 == 0) goto Laa
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> L6a
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> L6a
                int r5 = r16.getWeight()     // Catch: java.lang.Throwable -> L6a
                com.google.common.cache.RemovalCause r10 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r6
                r6 = r10
                r1.q(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6a
                r1 = r17
                r2 = r13
                r3 = r18
                r4 = r21
                r5 = r7
                r1.g0(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L6a
                r9.r(r13)     // Catch: java.lang.Throwable -> L6a
                r17.unlock()
                r17.L()
                return r11
            Laa:
                r9.Q(r13, r7)     // Catch: java.lang.Throwable -> L6a
                goto L6c
            Lae:
                r3 = r20
                goto Lb4
            Lb1:
                r15 = r18
                goto Lae
            Lb4:
                com.google.common.cache.k r13 = r13.getNext()     // Catch: java.lang.Throwable -> L6a
                goto L24
            Lba:
                r17.unlock()
                r17.L()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.c0(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        void d() {
            d0(this.map.f26216q.read());
            e0();
        }

        void d0(long j10) {
            if (tryLock()) {
                try {
                    o();
                    t(j10);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void e0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.map.w();
        }

        Object f0(com.google.common.cache.k kVar, Object obj, int i10, Object obj2, long j10, CacheLoader cacheLoader) {
            Object objT;
            return (!this.map.D() || j10 - kVar.getWriteTime() <= this.map.f26213n || kVar.getValueReference().isLoading() || (objT = T(obj, i10, cacheLoader, true)) == null) ? obj2 : objT;
        }

        void g() {
            if (this.count != 0) {
                lock();
                try {
                    M(this.map.f26216q.read());
                    AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        for (com.google.common.cache.k next = atomicReferenceArray.get(i10); next != null; next = next.getNext()) {
                            if (next.getValueReference().isActive()) {
                                Object key = next.getKey();
                                Object obj = next.getValueReference().get();
                                q(key, next.getHash(), obj, next.getValueReference().getWeight(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            }
                        }
                    }
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        atomicReferenceArray.set(i11, null);
                    }
                    i();
                    this.writeQueue.clear();
                    this.accessQueue.clear();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                    unlock();
                    L();
                } catch (Throwable th) {
                    unlock();
                    L();
                    throw th;
                }
            }
        }

        void g0(com.google.common.cache.k kVar, Object obj, Object obj2, long j10) {
            s valueReference = kVar.getValueReference();
            int iWeigh = this.map.f26210k.weigh(obj, obj2);
            Preconditions.checkState(iWeigh >= 0, "Weights must be non-negative");
            kVar.setValueReference(this.map.f26208i.h(this, kVar, obj2, iWeigh));
            S(kVar, iWeigh, j10);
            valueReference.notifyNewValue(obj2);
        }

        void h() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        boolean h0(Object obj, int i10, k kVar, Object obj2) {
            lock();
            try {
                long j10 = this.map.f26216q.read();
                M(j10);
                int i11 = this.count + 1;
                if (i11 > this.threshold) {
                    s();
                    i11 = this.count + 1;
                }
                int i12 = i11;
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
                int length = i10 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.k kVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.k next = kVar2;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        com.google.common.cache.k kVarI = I(obj, i10, kVar2);
                        g0(kVarI, obj, obj2, j10);
                        atomicReferenceArray.set(length, kVarI);
                        this.count = i12;
                        r(kVarI);
                        break;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.f26205f.equivalent(obj, key)) {
                        s valueReference = next.getValueReference();
                        Object obj3 = valueReference.get();
                        if (kVar != valueReference && (obj3 != null || valueReference == LocalCache.f26199y)) {
                            q(obj, i10, obj2, 0, RemovalCause.REPLACED);
                            unlock();
                            L();
                            return false;
                        }
                        this.modCount++;
                        if (kVar.isActive()) {
                            q(obj, i10, obj3, kVar.getWeight(), obj3 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i12--;
                        }
                        g0(next, obj, obj2, j10);
                        this.count = i12;
                        r(next);
                    } else {
                        next = next.getNext();
                    }
                }
                unlock();
                L();
                return true;
            } catch (Throwable th) {
                unlock();
                L();
                throw th;
            }
        }

        void i() {
            if (this.map.J()) {
                h();
            }
            if (this.map.K()) {
                j();
            }
        }

        void i0() {
            if (tryLock()) {
                try {
                    o();
                } finally {
                    unlock();
                }
            }
        }

        void j() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        void j0(long j10) {
            if (tryLock()) {
                try {
                    t(j10);
                } finally {
                    unlock();
                }
            }
        }

        boolean k(Object obj, int i10) {
            try {
                if (this.count == 0) {
                    return false;
                }
                com.google.common.cache.k kVarZ = z(obj, i10, this.map.f26216q.read());
                if (kVarZ == null) {
                    return false;
                }
                return kVarZ.getValueReference().get() != null;
            } finally {
                K();
            }
        }

        Object k0(com.google.common.cache.k kVar, Object obj, s sVar) {
            if (!sVar.isLoading()) {
                throw new AssertionError();
            }
            Preconditions.checkState(!Thread.holdsLock(kVar), "Recursive load of: %s", obj);
            try {
                Object objWaitForValue = sVar.waitForValue();
                if (objWaitForValue != null) {
                    R(kVar, this.map.f26216q.read());
                    return objWaitForValue;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
            } finally {
                this.statsCounter.recordMisses(1);
            }
        }

        com.google.common.cache.k l(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
            Object key = kVar.getKey();
            if (key == null) {
                return null;
            }
            s valueReference = kVar.getValueReference();
            Object obj = valueReference.get();
            if (obj == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.k kVarF = this.map.f26217r.f(this, kVar, kVar2, key);
            kVarF.setValueReference(valueReference.copyFor(this.valueReferenceQueue, obj, kVarF));
            return kVarF;
        }

        void m() {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.x((com.google.common.cache.k) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        void n() {
            while (true) {
                com.google.common.cache.k kVarPoll = this.recencyQueue.poll();
                if (kVarPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(kVarPoll)) {
                    this.accessQueue.add(kVarPoll);
                }
            }
        }

        void o() {
            if (this.map.J()) {
                m();
            }
            if (this.map.K()) {
                p();
            }
        }

        void p() {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.y((s) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        void q(Object obj, int i10, Object obj2, int i11, RemovalCause removalCause) {
            this.totalWeight -= (long) i11;
            if (removalCause.g()) {
                this.statsCounter.recordEviction();
            }
            if (this.map.f26214o != LocalCache.f26200z) {
                this.map.f26214o.offer(RemovalNotification.create(obj, obj2, removalCause));
            }
        }

        void r(com.google.common.cache.k kVar) {
            if (this.map.f()) {
                n();
                if (kVar.getValueReference().getWeight() > this.maxSegmentWeight && !X(kVar, kVar.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    com.google.common.cache.k kVarB = B();
                    if (!X(kVarB, kVarB.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        void s() {
            AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.count;
            AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArrayJ = J(length << 1);
            this.threshold = (atomicReferenceArrayJ.length() * 3) / 4;
            int length2 = atomicReferenceArrayJ.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                com.google.common.cache.k next = atomicReferenceArray.get(i11);
                if (next != null) {
                    com.google.common.cache.k next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayJ.set(hash, next);
                    } else {
                        com.google.common.cache.k kVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                kVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayJ.set(hash, kVar);
                        while (next != kVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.k kVarL = l(next, atomicReferenceArrayJ.get(hash3));
                            if (kVarL != null) {
                                atomicReferenceArrayJ.set(hash3, kVarL);
                            } else {
                                W(next);
                                i10--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayJ;
            this.count = i10;
        }

        void t(long j10) {
            com.google.common.cache.k kVarPeek;
            com.google.common.cache.k kVarPeek2;
            n();
            do {
                kVarPeek = this.writeQueue.peek();
                if (kVarPeek == null || !this.map.p(kVarPeek, j10)) {
                    do {
                        kVarPeek2 = this.accessQueue.peek();
                        if (kVarPeek2 == null || !this.map.p(kVarPeek2, j10)) {
                            return;
                        }
                    } while (X(kVarPeek2, kVarPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (X(kVarPeek, kVarPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        Object u(Object obj, int i10) {
            try {
                if (this.count != 0) {
                    long j10 = this.map.f26216q.read();
                    com.google.common.cache.k kVarZ = z(obj, i10, j10);
                    if (kVarZ == null) {
                        return null;
                    }
                    Object obj2 = kVarZ.getValueReference().get();
                    if (obj2 != null) {
                        R(kVarZ, j10);
                        return f0(kVarZ, kVarZ.getKey(), i10, obj2, j10, this.map.f26219t);
                    }
                    i0();
                }
                return null;
            } finally {
                K();
            }
        }

        Object v(Object obj, int i10, CacheLoader cacheLoader) {
            com.google.common.cache.k kVarX;
            Preconditions.checkNotNull(obj);
            Preconditions.checkNotNull(cacheLoader);
            try {
                try {
                    if (this.count != 0 && (kVarX = x(obj, i10)) != null) {
                        long j10 = this.map.f26216q.read();
                        Object objA = A(kVarX, j10);
                        if (objA != null) {
                            R(kVarX, j10);
                            this.statsCounter.recordHits(1);
                            return f0(kVarX, obj, i10, objA, j10, cacheLoader);
                        }
                        s valueReference = kVarX.getValueReference();
                        if (valueReference.isLoading()) {
                            return k0(kVarX, obj, valueReference);
                        }
                    }
                    return H(obj, i10, cacheLoader);
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e10;
                }
            } finally {
                K();
            }
        }

        Object w(Object obj, int i10, k kVar, k0 k0Var) throws Throwable {
            Object uninterruptibly;
            try {
                uninterruptibly = Uninterruptibles.getUninterruptibly(k0Var);
            } catch (Throwable th) {
                th = th;
                uninterruptibly = null;
            }
            try {
                if (uninterruptibly != null) {
                    this.statsCounter.recordLoadSuccess(kVar.elapsedNanos());
                    h0(obj, i10, kVar, uninterruptibly);
                    return uninterruptibly;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + obj + ".");
            } catch (Throwable th2) {
                th = th2;
                if (uninterruptibly == null) {
                    this.statsCounter.recordLoadException(kVar.elapsedNanos());
                    Z(obj, i10, kVar);
                }
                throw th;
            }
        }

        com.google.common.cache.k x(Object obj, int i10) {
            for (com.google.common.cache.k kVarY = y(i10); kVarY != null; kVarY = kVarY.getNext()) {
                if (kVarY.getHash() == i10) {
                    Object key = kVarY.getKey();
                    if (key == null) {
                        i0();
                    } else if (this.map.f26205f.equivalent(obj, key)) {
                        return kVarY;
                    }
                }
            }
            return null;
        }

        com.google.common.cache.k y(int i10) {
            return this.table.get(i10 & (r0.length() - 1));
        }

        com.google.common.cache.k z(Object obj, int i10, long j10) {
            com.google.common.cache.k kVarX = x(obj, i10);
            if (kVarX == null) {
                return null;
            }
            if (!this.map.p(kVarX, j10)) {
                return kVarX;
            }
            j0(j10);
            return null;
        }
    }

    enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence g() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            s h(Segment segment, com.google.common.cache.k kVar, Object obj, int i10) {
                return i10 == 1 ? new p(obj) : new a0(obj, i10);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence g() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            s h(Segment segment, com.google.common.cache.k kVar, Object obj, int i10) {
                return i10 == 1 ? new l(segment.valueReferenceQueue, obj, kVar) : new z(segment.valueReferenceQueue, obj, kVar, i10);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            Equivalence g() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            s h(Segment segment, com.google.common.cache.k kVar, Object obj, int i10) {
                return i10 == 1 ? new x(segment.valueReferenceQueue, obj, kVar) : new b0(segment.valueReferenceQueue, obj, kVar, i10);
            }
        };

        abstract Equivalence g();

        abstract s h(Segment segment, com.google.common.cache.k kVar, Object obj, int i10);

        /* synthetic */ Strength(a aVar) {
            this();
        }
    }

    class a implements s {
        a() {
        }

        @Override // com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object waitForValue() {
            return null;
        }
    }

    static final class a0 extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26243b;

        a0(Object obj, int i10) {
            super(obj);
            this.f26243b = i10;
        }

        @Override // com.google.common.cache.LocalCache.p, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.f26243b;
        }
    }

    class b extends AbstractQueue {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    static final class b0 extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26244b;

        b0(ReferenceQueue referenceQueue, Object obj, com.google.common.cache.k kVar, int i10) {
            super(referenceQueue, obj, kVar);
            this.f26244b = i10;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return new b0(referenceQueue, obj, kVar, this.f26244b);
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.f26244b;
        }
    }

    abstract class c extends AbstractSet {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }
    }

    static final class c0 extends AbstractQueue {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k f26246a = new a();

        class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            com.google.common.cache.k f26247a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            com.google.common.cache.k f26248b = this;

            a() {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k getNextInWriteQueue() {
                return this.f26247a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k getPreviousInWriteQueue() {
                return this.f26248b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setNextInWriteQueue(com.google.common.cache.k kVar) {
                this.f26247a = kVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
                this.f26248b = kVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setWriteTime(long j10) {
            }
        }

        class b extends com.google.common.collect.g {
            b(com.google.common.cache.k kVar) {
                super(kVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.k a(com.google.common.cache.k kVar) {
                com.google.common.cache.k nextInWriteQueue = kVar.getNextInWriteQueue();
                if (nextInWriteQueue == c0.this.f26246a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        c0() {
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.k nextInWriteQueue = this.f26246a.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.k kVar = this.f26246a;
                if (nextInWriteQueue == kVar) {
                    kVar.setNextInWriteQueue(kVar);
                    com.google.common.cache.k kVar2 = this.f26246a;
                    kVar2.setPreviousInWriteQueue(kVar2);
                    return;
                } else {
                    com.google.common.cache.k nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    LocalCache.v(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.k) obj).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f26246a.getNextInWriteQueue() == this.f26246a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.k> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.k kVar = (com.google.common.cache.k) obj;
            com.google.common.cache.k previousInWriteQueue = kVar.getPreviousInWriteQueue();
            com.google.common.cache.k nextInWriteQueue = kVar.getNextInWriteQueue();
            LocalCache.b(previousInWriteQueue, nextInWriteQueue);
            LocalCache.v(kVar);
            return nextInWriteQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i10 = 0;
            for (com.google.common.cache.k nextInWriteQueue = this.f26246a.getNextInWriteQueue(); nextInWriteQueue != this.f26246a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i10++;
            }
            return i10;
        }

        @Override // java.util.Queue
        public boolean offer(com.google.common.cache.k kVar) {
            LocalCache.b(kVar.getPreviousInWriteQueue(), kVar.getNextInWriteQueue());
            LocalCache.b(this.f26246a.getPreviousInWriteQueue(), kVar);
            LocalCache.b(kVar, this.f26246a);
            return true;
        }

        @Override // java.util.Queue
        public com.google.common.cache.k peek() {
            com.google.common.cache.k nextInWriteQueue = this.f26246a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f26246a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        public com.google.common.cache.k poll() {
            com.google.common.cache.k nextInWriteQueue = this.f26246a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f26246a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }
    }

    static abstract class d implements com.google.common.cache.k {
        d() {
        }

        @Override // com.google.common.cache.k
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public s getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s sVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    final class d0 implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26252b;

        d0(Object obj, Object obj2) {
            this.f26251a = obj;
            this.f26252b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f26251a.equals(entry.getKey()) && this.f26252b.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f26251a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f26252b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f26251a.hashCode() ^ this.f26252b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = LocalCache.this.put(this.f26251a, obj);
            this.f26252b = obj;
            return objPut;
        }

        public String toString() {
            return getKey() + C3411b4.j.f36696b + getValue();
        }
    }

    static final class e extends AbstractQueue {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k f26254a = new a();

        class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            com.google.common.cache.k f26255a = this;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            com.google.common.cache.k f26256b = this;

            a() {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k getNextInAccessQueue() {
                return this.f26255a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public com.google.common.cache.k getPreviousInAccessQueue() {
                return this.f26256b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setAccessTime(long j10) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setNextInAccessQueue(com.google.common.cache.k kVar) {
                this.f26255a = kVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
            public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
                this.f26256b = kVar;
            }
        }

        class b extends com.google.common.collect.g {
            b(com.google.common.cache.k kVar) {
                super(kVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.k a(com.google.common.cache.k kVar) {
                com.google.common.cache.k nextInAccessQueue = kVar.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.f26254a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        e() {
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.k nextInAccessQueue = this.f26254a.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.k kVar = this.f26254a;
                if (nextInAccessQueue == kVar) {
                    kVar.setNextInAccessQueue(kVar);
                    com.google.common.cache.k kVar2 = this.f26254a;
                    kVar2.setPreviousInAccessQueue(kVar2);
                    return;
                } else {
                    com.google.common.cache.k nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    LocalCache.u(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.k) obj).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f26254a.getNextInAccessQueue() == this.f26254a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.k> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.k kVar = (com.google.common.cache.k) obj;
            com.google.common.cache.k previousInAccessQueue = kVar.getPreviousInAccessQueue();
            com.google.common.cache.k nextInAccessQueue = kVar.getNextInAccessQueue();
            LocalCache.a(previousInAccessQueue, nextInAccessQueue);
            LocalCache.u(kVar);
            return nextInAccessQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i10 = 0;
            for (com.google.common.cache.k nextInAccessQueue = this.f26254a.getNextInAccessQueue(); nextInAccessQueue != this.f26254a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i10++;
            }
            return i10;
        }

        @Override // java.util.Queue
        public boolean offer(com.google.common.cache.k kVar) {
            LocalCache.a(kVar.getPreviousInAccessQueue(), kVar.getNextInAccessQueue());
            LocalCache.a(this.f26254a.getPreviousInAccessQueue(), kVar);
            LocalCache.a(kVar, this.f26254a);
            return true;
        }

        @Override // java.util.Queue
        public com.google.common.cache.k peek() {
            com.google.common.cache.k nextInAccessQueue = this.f26254a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f26254a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        public com.google.common.cache.k poll() {
            com.google.common.cache.k nextInAccessQueue = this.f26254a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f26254a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }
    }

    final class f extends h {
        f() {
            super();
        }

        @Override // com.google.common.cache.LocalCache.h, java.util.Iterator
        public Map.Entry<Object, Object> next() {
            return c();
        }
    }

    final class g extends c {
        g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f26206g.equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Object, Object>> iterator() {
            return LocalCache.this.new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    abstract class h implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26262b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Segment f26263c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AtomicReferenceArray f26264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k f26265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        d0 f26266g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        d0 f26267h;

        h() {
            this.f26261a = LocalCache.this.f26203c.length - 1;
            a();
        }

        final void a() {
            this.f26266g = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f26261a;
                if (i10 < 0) {
                    return;
                }
                Segment[] segmentArr = LocalCache.this.f26203c;
                this.f26261a = i10 - 1;
                Segment segment = segmentArr[i10];
                this.f26263c = segment;
                if (segment.count != 0) {
                    this.f26264e = this.f26263c.table;
                    this.f26262b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(com.google.common.cache.k kVar) {
            try {
                long j10 = LocalCache.this.f26216q.read();
                Object key = kVar.getKey();
                Object objL = LocalCache.this.l(kVar, j10);
                if (objL == null) {
                    this.f26263c.K();
                    return false;
                }
                this.f26266g = LocalCache.this.new d0(key, objL);
                this.f26263c.K();
                return true;
            } catch (Throwable th) {
                this.f26263c.K();
                throw th;
            }
        }

        d0 c() {
            d0 d0Var = this.f26266g;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.f26267h = d0Var;
            a();
            return this.f26267h;
        }

        boolean d() {
            com.google.common.cache.k kVar = this.f26265f;
            if (kVar == null) {
                return false;
            }
            while (true) {
                this.f26265f = kVar.getNext();
                com.google.common.cache.k kVar2 = this.f26265f;
                if (kVar2 == null) {
                    return false;
                }
                if (b(kVar2)) {
                    return true;
                }
                kVar = this.f26265f;
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f26262b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f26264e;
                this.f26262b = i10 - 1;
                com.google.common.cache.k kVar = (com.google.common.cache.k) atomicReferenceArray.get(i10);
                this.f26265f = kVar;
                if (kVar != null && (b(kVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26266g != null;
        }

        @Override // java.util.Iterator
        public abstract Object next();

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f26267h != null);
            LocalCache.this.remove(this.f26267h.getKey());
            this.f26267h = null;
        }
    }

    final class i extends h {
        i() {
            super();
        }

        @Override // com.google.common.cache.LocalCache.h, java.util.Iterator
        public Object next() {
            return c().getKey();
        }
    }

    final class j extends c {
        j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return LocalCache.this.new i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    static class k implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile s f26271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SettableFuture f26272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Stopwatch f26273c;

        public k() {
            this(LocalCache.G());
        }

        private k0 b(Throwable th) {
            return Futures.immediateFailedFuture(th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object c(Object obj) {
            set(obj);
            return obj;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return this;
        }

        public long elapsedNanos() {
            return this.f26273c.elapsed(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return this.f26271a.get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k getEntry() {
            return null;
        }

        public s getOldValue() {
            return this.f26271a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.f26271a.getWeight();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return this.f26271a.isActive();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return true;
        }

        public k0 loadFuture(Object obj, CacheLoader<Object, Object> cacheLoader) {
            try {
                this.f26273c.start();
                Object obj2 = this.f26271a.get();
                if (obj2 == null) {
                    Object objLoad = cacheLoader.load(obj);
                    return set(objLoad) ? this.f26272b : Futures.immediateFuture(objLoad);
                }
                k0 k0VarReload = cacheLoader.reload(obj, obj2);
                return k0VarReload == null ? Futures.immediateFuture(null) : Futures.transform(k0VarReload, new com.google.common.base.d() { // from class: com.google.common.cache.h
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj3) {
                        return this.f26345a.c(obj3);
                    }
                }, MoreExecutors.directExecutor());
            } catch (Throwable th) {
                k0 k0VarB = setException(th) ? this.f26272b : b(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return k0VarB;
            }
        }

        @Override // com.google.common.cache.LocalCache.s
        public void notifyNewValue(Object obj) {
            if (obj != null) {
                set(obj);
            } else {
                this.f26271a = LocalCache.G();
            }
        }

        public boolean set(Object obj) {
            return this.f26272b.set(obj);
        }

        public boolean setException(Throwable th) {
            return this.f26272b.setException(th);
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object waitForValue() throws ExecutionException {
            return Uninterruptibles.getUninterruptibly(this.f26272b);
        }

        public k(s sVar) {
            this.f26272b = SettableFuture.create();
            this.f26273c = Stopwatch.createUnstarted();
            this.f26271a = sVar;
        }
    }

    static class l extends SoftReference implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k f26274a;

        l(ReferenceQueue referenceQueue, Object obj, com.google.common.cache.k kVar) {
            super(obj, referenceQueue);
            this.f26274a = kVar;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return new l(referenceQueue, obj, kVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k getEntry() {
            return this.f26274a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object waitForValue() {
            return get();
        }
    }

    static final class m extends o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile long f26275f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26276g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.cache.k f26277h;

        m(Object obj, int i10, com.google.common.cache.k kVar) {
            super(obj, i10, kVar);
            this.f26275f = Long.MAX_VALUE;
            this.f26276g = LocalCache.t();
            this.f26277h = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getAccessTime() {
            return this.f26275f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            return this.f26276g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            return this.f26277h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setAccessTime(long j10) {
            this.f26275f = j10;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            this.f26276g = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            this.f26277h = kVar;
        }
    }

    static final class n extends o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile long f26278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.cache.k f26280h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile long f26281i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        com.google.common.cache.k f26282j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        com.google.common.cache.k f26283k;

        n(Object obj, int i10, com.google.common.cache.k kVar) {
            super(obj, i10, kVar);
            this.f26278f = Long.MAX_VALUE;
            this.f26279g = LocalCache.t();
            this.f26280h = LocalCache.t();
            this.f26281i = Long.MAX_VALUE;
            this.f26282j = LocalCache.t();
            this.f26283k = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getAccessTime() {
            return this.f26278f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            return this.f26279g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            return this.f26282j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            return this.f26280h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            return this.f26283k;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getWriteTime() {
            return this.f26281i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setAccessTime(long j10) {
            this.f26278f = j10;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            this.f26279g = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            this.f26282j = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            this.f26280h = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            this.f26283k = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setWriteTime(long j10) {
            this.f26281i = j10;
        }
    }

    static class o extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.cache.k f26286c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile s f26287e = LocalCache.G();

        o(Object obj, int i10, com.google.common.cache.k kVar) {
            this.f26284a = obj;
            this.f26285b = i10;
            this.f26286c = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public int getHash() {
            return this.f26285b;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public Object getKey() {
            return this.f26284a;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getNext() {
            return this.f26286c;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public s getValueReference() {
            return this.f26287e;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setValueReference(s sVar) {
            this.f26287e = sVar;
        }
    }

    static class p implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26288a;

        p(Object obj) {
            this.f26288a = obj;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return this.f26288a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object waitForValue() {
            return get();
        }
    }

    static final class q extends o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile long f26289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.cache.k f26291h;

        q(Object obj, int i10, com.google.common.cache.k kVar) {
            super(obj, i10, kVar);
            this.f26289f = Long.MAX_VALUE;
            this.f26290g = LocalCache.t();
            this.f26291h = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            return this.f26290g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            return this.f26291h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public long getWriteTime() {
            return this.f26289f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            this.f26290g = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            this.f26291h = kVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.k
        public void setWriteTime(long j10) {
            this.f26289f = j10;
        }
    }

    final class r extends h {
        r() {
            super();
        }

        @Override // com.google.common.cache.LocalCache.h, java.util.Iterator
        public Object next() {
            return c().getValue();
        }
    }

    interface s {
        s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar);

        Object get();

        com.google.common.cache.k getEntry();

        int getWeight();

        boolean isActive();

        boolean isLoading();

        void notifyNewValue(Object obj);

        Object waitForValue() throws ExecutionException;
    }

    final class t extends AbstractCollection {
        t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return LocalCache.this.new r();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }
    }

    static final class u extends w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f26294e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k f26295f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26296g;

        u(ReferenceQueue referenceQueue, Object obj, int i10, com.google.common.cache.k kVar) {
            super(referenceQueue, obj, i10, kVar);
            this.f26294e = Long.MAX_VALUE;
            this.f26295f = LocalCache.t();
            this.f26296g = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getAccessTime() {
            return this.f26294e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            return this.f26295f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            return this.f26296g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setAccessTime(long j10) {
            this.f26294e = j10;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            this.f26295f = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            this.f26296g = kVar;
        }
    }

    static final class v extends w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f26297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k f26298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26299g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile long f26300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        com.google.common.cache.k f26301i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        com.google.common.cache.k f26302j;

        v(ReferenceQueue referenceQueue, Object obj, int i10, com.google.common.cache.k kVar) {
            super(referenceQueue, obj, i10, kVar);
            this.f26297e = Long.MAX_VALUE;
            this.f26298f = LocalCache.t();
            this.f26299g = LocalCache.t();
            this.f26300h = Long.MAX_VALUE;
            this.f26301i = LocalCache.t();
            this.f26302j = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getAccessTime() {
            return this.f26297e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getNextInAccessQueue() {
            return this.f26298f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            return this.f26301i;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInAccessQueue() {
            return this.f26299g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            return this.f26302j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getWriteTime() {
            return this.f26300h;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setAccessTime(long j10) {
            this.f26297e = j10;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            this.f26298f = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            this.f26301i = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            this.f26299g = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            this.f26302j = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setWriteTime(long j10) {
            this.f26300h = j10;
        }
    }

    static class w extends WeakReference implements com.google.common.cache.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f26303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.cache.k f26304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile s f26305c;

        w(ReferenceQueue referenceQueue, Object obj, int i10, com.google.common.cache.k kVar) {
            super(obj, referenceQueue);
            this.f26305c = LocalCache.G();
            this.f26303a = i10;
            this.f26304b = kVar;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public int getHash() {
            return this.f26303a;
        }

        @Override // com.google.common.cache.k
        public Object getKey() {
            return get();
        }

        @Override // com.google.common.cache.k
        public com.google.common.cache.k getNext() {
            return this.f26304b;
        }

        public com.google.common.cache.k getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.k getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public s getValueReference() {
            return this.f26305c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j10) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.k
        public void setValueReference(s sVar) {
            this.f26305c = sVar;
        }

        public void setWriteTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    static class x extends WeakReference implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.cache.k f26306a;

        x(ReferenceQueue referenceQueue, Object obj, com.google.common.cache.k kVar) {
            super(obj, referenceQueue);
            this.f26306a = kVar;
        }

        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return new x(referenceQueue, obj, kVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.k getEntry() {
            return this.f26306a;
        }

        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void notifyNewValue(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object waitForValue() {
            return get();
        }
    }

    static final class y extends w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f26307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.cache.k f26308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.cache.k f26309g;

        y(ReferenceQueue referenceQueue, Object obj, int i10, com.google.common.cache.k kVar) {
            super(referenceQueue, obj, i10, kVar);
            this.f26307e = Long.MAX_VALUE;
            this.f26308f = LocalCache.t();
            this.f26309g = LocalCache.t();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getNextInWriteQueue() {
            return this.f26308f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public com.google.common.cache.k getPreviousInWriteQueue() {
            return this.f26309g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public long getWriteTime() {
            return this.f26307e;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setNextInWriteQueue(com.google.common.cache.k kVar) {
            this.f26308f = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setPreviousInWriteQueue(com.google.common.cache.k kVar) {
            this.f26309g = kVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.k
        public void setWriteTime(long j10) {
            this.f26307e = j10;
        }
    }

    static final class z extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26310b;

        z(ReferenceQueue referenceQueue, Object obj, com.google.common.cache.k kVar, int i10) {
            super(referenceQueue, obj, kVar);
            this.f26310b = i10;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public s copyFor(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.k kVar) {
            return new z(referenceQueue, obj, kVar, this.f26310b);
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.f26310b;
        }
    }

    LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        this.f26204e = Math.min(cacheBuilder.c(), 65536);
        Strength strengthH = cacheBuilder.h();
        this.f26207h = strengthH;
        this.f26208i = cacheBuilder.o();
        this.f26205f = cacheBuilder.g();
        this.f26206g = cacheBuilder.n();
        long jI = cacheBuilder.i();
        this.f26209j = jI;
        this.f26210k = cacheBuilder.p();
        this.f26211l = cacheBuilder.d();
        this.f26212m = cacheBuilder.e();
        this.f26213n = cacheBuilder.j();
        com.google.common.cache.l lVarK = cacheBuilder.k();
        this.f26215p = lVarK;
        this.f26214o = lVarK == CacheBuilder.NullListener.INSTANCE ? e() : new ConcurrentLinkedQueue();
        this.f26216q = cacheBuilder.m(A());
        this.f26217r = EntryFactory.h(strengthH, H(), L());
        this.f26218s = (com.google.common.cache.b) cacheBuilder.l().get();
        this.f26219t = cacheLoader;
        int iMin = Math.min(cacheBuilder.f(), 1073741824);
        if (f() && !d()) {
            iMin = (int) Math.min(iMin, jI);
        }
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f26204e && (!f() || ((long) i13) * 20 <= this.f26209j)) {
            i12++;
            i13 <<= 1;
        }
        this.f26202b = 32 - i12;
        this.f26201a = i13 - 1;
        this.f26203c = s(i13);
        int i14 = iMin / i13;
        while (i11 < (i14 * i13 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        if (f()) {
            long j10 = this.f26209j;
            long j11 = i13;
            long j12 = (j10 / j11) + 1;
            long j13 = j10 % j11;
            while (true) {
                Segment[] segmentArr = this.f26203c;
                if (i10 >= segmentArr.length) {
                    return;
                }
                if (i10 == j13) {
                    j12--;
                }
                segmentArr[i10] = c(i11, j12, (com.google.common.cache.b) cacheBuilder.l().get());
                i10++;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.f26203c;
                if (i10 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i10] = c(i11, -1L, (com.google.common.cache.b) cacheBuilder.l().get());
                i10++;
            }
        }
    }

    static int E(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    static s G() {
        return f26199y;
    }

    static void a(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
        kVar.setNextInAccessQueue(kVar2);
        kVar2.setPreviousInAccessQueue(kVar);
    }

    static void b(com.google.common.cache.k kVar, com.google.common.cache.k kVar2) {
        kVar.setNextInWriteQueue(kVar2);
        kVar2.setPreviousInWriteQueue(kVar);
    }

    static Queue e() {
        return f26200z;
    }

    static com.google.common.cache.k t() {
        return NullEntry.INSTANCE;
    }

    static void u(com.google.common.cache.k kVar) {
        com.google.common.cache.k kVarT = t();
        kVar.setNextInAccessQueue(kVarT);
        kVar.setPreviousInAccessQueue(kVarT);
    }

    static void v(com.google.common.cache.k kVar) {
        com.google.common.cache.k kVarT = t();
        kVar.setNextInWriteQueue(kVarT);
        kVar.setPreviousInWriteQueue(kVarT);
    }

    boolean A() {
        return B() || z();
    }

    boolean B() {
        return h() || D();
    }

    void C(Object obj) {
        int iN = n(Preconditions.checkNotNull(obj));
        F(iN).T(obj, iN, this.f26219t, false);
    }

    boolean D() {
        return this.f26213n > 0;
    }

    Segment F(int i10) {
        return this.f26203c[(i10 >>> this.f26202b) & this.f26201a];
    }

    boolean H() {
        return I() || z();
    }

    boolean I() {
        return g() || f();
    }

    boolean J() {
        return this.f26207h != Strength.STRONG;
    }

    boolean K() {
        return this.f26208i != Strength.STRONG;
    }

    boolean L() {
        return M() || B();
    }

    boolean M() {
        return h();
    }

    Segment c(int i10, long j10, com.google.common.cache.b bVar) {
        return new Segment(this, i10, j10, bVar);
    }

    public void cleanUp() {
        for (Segment segment : this.f26203c) {
            segment.d();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment segment : this.f26203c) {
            segment.g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iN = n(obj);
        return F(iN).k(obj, iN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        long j10 = this.f26216q.read();
        Segment[] segmentArr = this.f26203c;
        long j11 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = segmentArr.length;
            long j12 = 0;
            for (?? r12 = z10; r12 < length; r12++) {
                Segment segment = segmentArr[r12];
                int i11 = segment.count;
                AtomicReferenceArray<com.google.common.cache.k> atomicReferenceArray = segment.table;
                for (?? r15 = z10; r15 < atomicReferenceArray.length(); r15++) {
                    com.google.common.cache.k next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object objA = segment.A(next, j10);
                        long j13 = j10;
                        if (objA != null && this.f26206g.equivalent(obj, objA)) {
                            return true;
                        }
                        next = next.getNext();
                        segmentArr = segmentArr2;
                        j10 = j13;
                    }
                }
                j12 += (long) segment.modCount;
                j10 = j10;
                z10 = false;
            }
            long j14 = j10;
            Segment[] segmentArr3 = segmentArr;
            if (j12 == j11) {
                return false;
            }
            i10++;
            j11 = j12;
            segmentArr = segmentArr3;
            j10 = j14;
            z10 = false;
        }
        return z10;
    }

    boolean d() {
        return this.f26210k != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        Set<Map.Entry<Object, Object>> set = this.f26222w;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.f26222w = gVar;
        return gVar;
    }

    boolean f() {
        return this.f26209j >= 0;
    }

    boolean g() {
        return this.f26211l > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iN = n(obj);
        return F(iN).u(obj, iN);
    }

    public Object getIfPresent(Object obj) {
        int iN = n(Preconditions.checkNotNull(obj));
        Object objU = F(iN).u(obj, iN);
        if (objU == null) {
            this.f26218s.recordMisses(1);
        } else {
            this.f26218s.recordHits(1);
        }
        return objU;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    boolean h() {
        return this.f26212m > 0;
    }

    Object i(Object obj, CacheLoader cacheLoader) {
        int iN = n(Preconditions.checkNotNull(obj));
        return F(iN).v(obj, iN, cacheLoader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.f26203c;
        long j10 = 0;
        for (Segment segment : segmentArr) {
            if (segment.count != 0) {
                return false;
            }
            j10 += (long) segment.modCount;
        }
        if (j10 == 0) {
            return true;
        }
        for (Segment segment2 : segmentArr) {
            if (segment2.count != 0) {
                return false;
            }
            j10 -= (long) segment2.modCount;
        }
        return j10 == 0;
    }

    ImmutableMap j(Iterable iterable) {
        LinkedHashMap linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
        LinkedHashSet linkedHashSetNewLinkedHashSet = Sets.newLinkedHashSet();
        int i10 = 0;
        int i11 = 0;
        for (Object obj : iterable) {
            Object obj2 = get(obj);
            if (!linkedHashMapNewLinkedHashMap.containsKey(obj)) {
                linkedHashMapNewLinkedHashMap.put(obj, obj2);
                if (obj2 == null) {
                    i11++;
                    linkedHashSetNewLinkedHashSet.add(obj);
                } else {
                    i10++;
                }
            }
        }
        try {
            if (!linkedHashSetNewLinkedHashSet.isEmpty()) {
                try {
                    Map mapQ = q(Collections.unmodifiableSet(linkedHashSetNewLinkedHashSet), this.f26219t);
                    for (Object obj3 : linkedHashSetNewLinkedHashSet) {
                        Object obj4 = mapQ.get(obj3);
                        if (obj4 == null) {
                            throw new CacheLoader.InvalidCacheLoadException("loadAll failed to return a value for " + obj3);
                        }
                        linkedHashMapNewLinkedHashMap.put(obj3, obj4);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj5 : linkedHashSetNewLinkedHashSet) {
                        i11--;
                        linkedHashMapNewLinkedHashMap.put(obj5, i(obj5, this.f26219t));
                    }
                }
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapNewLinkedHashMap);
            this.f26218s.recordHits(i10);
            this.f26218s.recordMisses(i11);
            return immutableMapCopyOf;
        } catch (Throwable th) {
            this.f26218s.recordHits(i10);
            this.f26218s.recordMisses(i11);
            throw th;
        }
    }

    ImmutableMap k(Iterable iterable) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        int i10 = 0;
        int i11 = 0;
        for (Object obj : iterable) {
            Object obj2 = get(obj);
            if (obj2 == null) {
                i11++;
            } else {
                bVarBuilder.put(obj, obj2);
                i10++;
            }
        }
        this.f26218s.recordHits(i10);
        this.f26218s.recordMisses(i11);
        return bVarBuilder.buildKeepingLast();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.f26220u;
        if (set != null) {
            return set;
        }
        j jVar = new j();
        this.f26220u = jVar;
        return jVar;
    }

    Object l(com.google.common.cache.k kVar, long j10) {
        Object obj;
        if (kVar.getKey() == null || (obj = kVar.getValueReference().get()) == null || p(kVar, j10)) {
            return null;
        }
        return obj;
    }

    Object m(Object obj) {
        return i(obj, this.f26219t);
    }

    int n(Object obj) {
        return E(this.f26205f.hash(obj));
    }

    void o(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    boolean p(com.google.common.cache.k kVar, long j10) {
        Preconditions.checkNotNull(kVar);
        if (!g() || j10 - kVar.getAccessTime() < this.f26211l) {
            return h() && j10 - kVar.getWriteTime() >= this.f26212m;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        int iN = n(obj);
        return F(iN).N(obj, iN, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<Object, Object> map) {
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        int iN = n(obj);
        return F(iN).N(obj, iN, obj2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.util.Map q(java.util.Set r7, com.google.common.cache.CacheLoader r8) throws java.lang.Throwable {
        /*
            r6 = this;
            com.google.common.base.Preconditions.checkNotNull(r8)
            com.google.common.base.Preconditions.checkNotNull(r7)
            com.google.common.base.Stopwatch r0 = com.google.common.base.Stopwatch.createStarted()
            r1 = 1
            r2 = 0
            java.util.Map r7 = r8.loadAll(r7)     // Catch: java.lang.Throwable -> L8e java.lang.Error -> L91 java.lang.Exception -> L98 java.lang.RuntimeException -> L9f java.lang.InterruptedException -> La6 com.google.common.cache.CacheLoader.UnsupportedLoadingOperationException -> Lb4
            if (r7 == 0) goto L6c
            r0.stop()
            java.util.Set r3 = r7.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            if (r5 == 0) goto L3a
            if (r4 != 0) goto L36
            goto L3a
        L36:
            r6.put(r5, r4)
            goto L1d
        L3a:
            r2 = r1
            goto L1d
        L3c:
            if (r2 != 0) goto L4a
            com.google.common.cache.b r8 = r6.f26218s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.elapsed(r1)
            r8.recordLoadSuccess(r0)
            return r7
        L4a:
            com.google.common.cache.b r7 = r6.f26218s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.elapsed(r1)
            r7.recordLoadException(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = " returned null keys or values from loadAll"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L6c:
            com.google.common.cache.b r7 = r6.f26218s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.elapsed(r1)
            r7.recordLoadException(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = " returned null map from loadAll"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L8e:
            r7 = move-exception
            r1 = r2
            goto Lb7
        L91:
            r7 = move-exception
            com.google.common.util.concurrent.ExecutionError r8 = new com.google.common.util.concurrent.ExecutionError     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        L98:
            r7 = move-exception
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        L9f:
            r7 = move-exception
            com.google.common.util.concurrent.UncheckedExecutionException r8 = new com.google.common.util.concurrent.UncheckedExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        La6:
            r7 = move-exception
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L8e
            r8.interrupt()     // Catch: java.lang.Throwable -> L8e
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            throw r8     // Catch: java.lang.Throwable -> L8e
        Lb4:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lb6
        Lb6:
            r7 = move-exception
        Lb7:
            if (r1 != 0) goto Lc4
            com.google.common.cache.b r8 = r6.f26218s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.elapsed(r1)
            r8.recordLoadException(r0)
        Lc4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.q(java.util.Set, com.google.common.cache.CacheLoader):java.util.Map");
    }

    long r() {
        long jMax = 0;
        for (Segment segment : this.f26203c) {
            jMax += (long) Math.max(0, segment.count);
        }
        return jMax;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iN = n(obj);
        return F(iN).U(obj, iN);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj3);
        if (obj2 == null) {
            return false;
        }
        int iN = n(obj);
        return F(iN).c0(obj, iN, obj2, obj3);
    }

    final Segment[] s(int i10) {
        return new Segment[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.saturatedCast(r());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.f26221v;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.f26221v = tVar;
        return tVar;
    }

    void w() {
        while (true) {
            RemovalNotification<Object, Object> removalNotification = (RemovalNotification) this.f26214o.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                this.f26215p.onRemoval(removalNotification);
            } catch (Throwable th) {
                f26198x.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    void x(com.google.common.cache.k kVar) {
        int hash = kVar.getHash();
        F(hash).O(kVar, hash);
    }

    void y(s sVar) {
        com.google.common.cache.k entry = sVar.getEntry();
        int hash = entry.getHash();
        F(hash).P(entry.getKey(), hash, sVar);
    }

    boolean z() {
        return g();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iN = n(obj);
        return F(iN).V(obj, iN, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        int iN = n(obj);
        return F(iN).b0(obj, iN, obj2);
    }
}
