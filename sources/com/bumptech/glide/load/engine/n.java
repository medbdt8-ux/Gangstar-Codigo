package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f10819c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f10820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s.b f10821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10823h;

    interface a {
        void onResourceReleased(s.b bVar, n nVar);
    }

    n(s sVar, boolean z10, boolean z11, s.b bVar, a aVar) {
        this.f10819c = (s) Preconditions.checkNotNull(sVar);
        this.f10817a = z10;
        this.f10818b = z11;
        this.f10821f = bVar;
        this.f10820e = (a) Preconditions.checkNotNull(aVar);
    }

    synchronized void a() {
        if (this.f10823h) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f10822g++;
    }

    s b() {
        return this.f10819c;
    }

    boolean c() {
        return this.f10817a;
    }

    void d() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f10822g;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f10822g = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f10820e.onResourceReleased(this.f10821f, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Object get() {
        return this.f10819c.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Object> getResourceClass() {
        return this.f10819c.getResourceClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public int getSize() {
        return this.f10819c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.s
    public synchronized void recycle() {
        if (this.f10822g > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f10823h) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f10823h = true;
        if (this.f10818b) {
            this.f10819c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f10817a + ", listener=" + this.f10820e + ", key=" + this.f10821f + ", acquired=" + this.f10822g + ", isRecycled=" + this.f10823h + ", resource=" + this.f10819c + '}';
    }
}
