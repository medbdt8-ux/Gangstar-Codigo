package io.odeeo.internal.g;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.odeeo.internal.g.f;
import io.odeeo.internal.g.g;
import io.odeeo.internal.g.h;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes10.dex */
public abstract class j<I extends g, O extends h, E extends f> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread f72061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f72062b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<I> f72063c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<O> f72064d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I[] f72065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O[] f72066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f72068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public I f72069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public E f72070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f72071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f72072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f72073m;

    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            j.this.g();
        }
    }

    public j(I[] iArr, O[] oArr) {
        this.f72065e = iArr;
        this.f72067g = iArr.length;
        for (int i10 = 0; i10 < this.f72067g; i10++) {
            ((I[]) this.f72065e)[i10] = b();
        }
        this.f72066f = oArr;
        this.f72068h = oArr.length;
        for (int i11 = 0; i11 < this.f72068h; i11++) {
            ((O[]) this.f72066f)[i11] = c();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f72061a = aVar;
        aVar.start();
    }

    @Nullable
    public abstract E a(I i10, O o10, boolean z10);

    public abstract E a(Throwable th);

    public abstract I b();

    public final void b(O o10) {
        o10.clear();
        O[] oArr = this.f72066f;
        int i10 = this.f72068h;
        this.f72068h = i10 + 1;
        oArr[i10] = o10;
    }

    public abstract O c();

    public final boolean d() throws InterruptedException {
        E e10;
        synchronized (this.f72062b) {
            while (!this.f72072l && !a()) {
                try {
                    this.f72062b.wait();
                } finally {
                }
            }
            if (this.f72072l) {
                return false;
            }
            I iRemoveFirst = this.f72063c.removeFirst();
            O[] oArr = this.f72066f;
            int i10 = this.f72068h - 1;
            this.f72068h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f72071k;
            this.f72071k = false;
            if (iRemoveFirst.isEndOfStream()) {
                o10.addFlag(4);
            } else {
                if (iRemoveFirst.isDecodeOnly()) {
                    o10.addFlag(Integer.MIN_VALUE);
                }
                try {
                    e10 = (E) a(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) a(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) a(e12);
                }
                if (e10 != null) {
                    synchronized (this.f72062b) {
                        this.f72070j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f72062b) {
                try {
                    if (this.f72071k) {
                        o10.release();
                    } else if (o10.isDecodeOnly()) {
                        this.f72073m++;
                        o10.release();
                    } else {
                        o10.f72055c = this.f72073m;
                        this.f72073m = 0;
                        this.f72064d.addLast(o10);
                    }
                    a(iRemoveFirst);
                } finally {
                }
            }
            return true;
        }
    }

    public final void e() {
        if (a()) {
            this.f72062b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends io.odeeo.internal.g.f */
    public final void f() throws E, f {
        E e10 = this.f72070j;
        if (e10 != null) {
            throw e10;
        }
    }

    @Override // io.odeeo.internal.g.d
    public final void flush() {
        synchronized (this.f72062b) {
            try {
                this.f72071k = true;
                this.f72073m = 0;
                I i10 = this.f72069i;
                if (i10 != null) {
                    a(i10);
                    this.f72069i = null;
                }
                while (!this.f72063c.isEmpty()) {
                    a(this.f72063c.removeFirst());
                }
                while (!this.f72064d.isEmpty()) {
                    this.f72064d.removeFirst().release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (d());
    }

    @Override // io.odeeo.internal.g.d
    public abstract /* synthetic */ String getName();

    @Override // io.odeeo.internal.g.d
    @CallSuper
    public void release() {
        synchronized (this.f72062b) {
            this.f72072l = true;
            this.f72062b.notify();
        }
        try {
            this.f72061a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void a(int i10) {
        io.odeeo.internal.s0.a.checkState(this.f72067g == this.f72065e.length);
        for (I i11 : this.f72065e) {
            i11.ensureSpaceForWrite(i10);
        }
    }

    @Override // io.odeeo.internal.g.d
    @Nullable
    public final I dequeueInputBuffer() throws f {
        I i10;
        synchronized (this.f72062b) {
            f();
            io.odeeo.internal.s0.a.checkState(this.f72069i == null);
            int i11 = this.f72067g;
            if (i11 == 0) {
                i10 = null;
            } else {
                I[] iArr = this.f72065e;
                int i12 = i11 - 1;
                this.f72067g = i12;
                i10 = iArr[i12];
            }
            this.f72069i = i10;
        }
        return i10;
    }

    @Override // io.odeeo.internal.g.d
    @Nullable
    public final O dequeueOutputBuffer() throws f {
        synchronized (this.f72062b) {
            try {
                f();
                if (this.f72064d.isEmpty()) {
                    return null;
                }
                return this.f72064d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.odeeo.internal.g.d
    public final void queueInputBuffer(I i10) throws f {
        synchronized (this.f72062b) {
            f();
            io.odeeo.internal.s0.a.checkArgument(i10 == this.f72069i);
            this.f72063c.addLast(i10);
            e();
            this.f72069i = null;
        }
    }

    @CallSuper
    public void a(O o10) {
        synchronized (this.f72062b) {
            b(o10);
            e();
        }
    }

    public final boolean a() {
        return !this.f72063c.isEmpty() && this.f72068h > 0;
    }

    public final void a(I i10) {
        i10.clear();
        I[] iArr = this.f72065e;
        int i11 = this.f72067g;
        this.f72067g = i11 + 1;
        iArr[i11] = i10;
    }
}
