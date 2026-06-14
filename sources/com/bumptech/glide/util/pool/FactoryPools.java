package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FactoryPools {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f11268a = new a();

    class a implements g {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.g
        public void reset(@NonNull Object obj) {
        }
    }

    class b implements d {
        b() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.d
        @NonNull
        public List<T> create() {
            return new ArrayList();
        }
    }

    class c implements g {
        c() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.g
        public void reset(@NonNull List<T> list) {
            list.clear();
        }
    }

    public interface d {
        Object create();
    }

    private static final class e implements Pools.Pool {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f11269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f11270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Pools.Pool f11271c;

        e(Pools.Pool pool, d dVar, g gVar) {
            this.f11271c = pool;
            this.f11269a = dVar;
            this.f11270b = gVar;
        }

        @Override // androidx.core.util.Pools.Pool
        public Object acquire() {
            Object objAcquire = this.f11271c.acquire();
            if (objAcquire == null) {
                objAcquire = this.f11269a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objAcquire.getClass());
                }
            }
            if (objAcquire instanceof f) {
                ((f) objAcquire).getVerifier().setRecycled(false);
            }
            return objAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(@NonNull Object obj) {
            if (obj instanceof f) {
                ((f) obj).getVerifier().setRecycled(true);
            }
            this.f11270b.reset(obj);
            return this.f11271c.release(obj);
        }
    }

    public interface f {
        @NonNull
        StateVerifier getVerifier();
    }

    public interface g {
        void reset(@NonNull Object obj);
    }

    private static Pools.Pool a(Pools.Pool pool, d dVar) {
        return b(pool, dVar, c());
    }

    private static Pools.Pool b(Pools.Pool pool, d dVar, g gVar) {
        return new e(pool, dVar, gVar);
    }

    private static g c() {
        return f11268a;
    }

    @NonNull
    public static <T extends f> Pools.Pool<T> simple(int i10, @NonNull d dVar) {
        return a(new Pools.SimplePool(i10), dVar);
    }

    @NonNull
    public static <T extends f> Pools.Pool<T> threadSafe(int i10, @NonNull d dVar) {
        return a(new Pools.SynchronizedPool(i10), dVar);
    }

    @NonNull
    public static <T> Pools.Pool<List<T>> threadSafeList() {
        return threadSafeList(20);
    }

    @NonNull
    public static <T> Pools.Pool<List<T>> threadSafeList(int i10) {
        return b(new Pools.SynchronizedPool(i10), new b(), new c());
    }
}
