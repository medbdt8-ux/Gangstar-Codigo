package com.google.common.cache;

import com.google.common.base.Preconditions;
import com.google.common.cache.CacheLoader;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.k0;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CacheLoader<K, V> {

    private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.d computingFunction;

        public FunctionToCacheLoader(com.google.common.base.d dVar) {
            this.computingFunction = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k10) {
            return (V) this.computingFunction.apply(Preconditions.checkNotNull(k10));
        }
    }

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.k computingSupplier;

        public SupplierToCacheLoader(com.google.common.base.k kVar) {
            this.computingSupplier = (com.google.common.base.k) Preconditions.checkNotNull(kVar);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(Object obj) {
            Preconditions.checkNotNull(obj);
            return (V) this.computingSupplier.get();
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    class a extends CacheLoader {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f26197b;

        a(Executor executor) {
            this.f26197b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object b(CacheLoader cacheLoader, Object obj, Object obj2) {
            return cacheLoader.reload(obj, obj2).get();
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k10) throws Exception {
            return (V) CacheLoader.this.load(k10);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
            return CacheLoader.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.CacheLoader
        public k0 reload(final K k10, final V v10) {
            final CacheLoader cacheLoader = CacheLoader.this;
            ListenableFutureTask listenableFutureTaskCreate = ListenableFutureTask.create(new Callable() { // from class: com.google.common.cache.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return CacheLoader.a.b(cacheLoader, k10, v10);
                }
            });
            this.f26197b.execute(listenableFutureTaskCreate);
            return listenableFutureTaskCreate;
        }
    }

    protected CacheLoader() {
    }

    public static <K, V> CacheLoader<K, V> asyncReloading(CacheLoader<K, V> cacheLoader, Executor executor) {
        Preconditions.checkNotNull(cacheLoader);
        Preconditions.checkNotNull(executor);
        return cacheLoader.new a(executor);
    }

    public static <K, V> CacheLoader<K, V> from(com.google.common.base.d dVar) {
        return new FunctionToCacheLoader(dVar);
    }

    public abstract V load(K k10) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    public k0 reload(K k10, V v10) throws Exception {
        Preconditions.checkNotNull(k10);
        Preconditions.checkNotNull(v10);
        return Futures.immediateFuture(load(k10));
    }

    public static <V> CacheLoader<Object, V> from(com.google.common.base.k kVar) {
        return new SupplierToCacheLoader(kVar);
    }
}
