package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

/* JADX INFO: loaded from: classes.dex */
final class r implements s, FactoryPools.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pools.Pool f10830f = FactoryPools.threadSafe(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StateVerifier f10831a = StateVerifier.newInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f10832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10833c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10834e;

    class a implements FactoryPools.d {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.d
        public r create() {
            return new r();
        }
    }

    r() {
    }

    private void a(s sVar) {
        this.f10834e = false;
        this.f10833c = true;
        this.f10832b = sVar;
    }

    static r b(s sVar) {
        r rVar = (r) Preconditions.checkNotNull((r) f10830f.acquire());
        rVar.a(sVar);
        return rVar;
    }

    private void c() {
        this.f10832b = null;
        f10830f.release(this);
    }

    synchronized void d() {
        this.f10831a.throwIfRecycled();
        if (!this.f10833c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f10833c = false;
        if (this.f10834e) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Object get() {
        return this.f10832b.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Object> getResourceClass() {
        return this.f10832b.getResourceClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public int getSize() {
        return this.f10832b.getSize();
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.f
    @NonNull
    public StateVerifier getVerifier() {
        return this.f10831a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public synchronized void recycle() {
        this.f10831a.throwIfRecycled();
        this.f10834e = true;
        if (!this.f10833c) {
            this.f10832b.recycle();
            c();
        }
    }
}
