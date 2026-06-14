package io.odeeo.internal.r0;

import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final byte[] f74663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f74664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a[] f74668h;

    public n(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // io.odeeo.internal.r0.b
    public synchronized a allocate() {
        a aVar;
        try {
            this.f74666f++;
            int i10 = this.f74667g;
            if (i10 > 0) {
                a[] aVarArr = this.f74668h;
                int i11 = i10 - 1;
                this.f74667g = i11;
                aVar = (a) io.odeeo.internal.s0.a.checkNotNull(aVarArr[i11]);
                this.f74668h[this.f74667g] = null;
            } else {
                aVar = new a(new byte[this.f74662b], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // io.odeeo.internal.r0.b
    public int getIndividualAllocationLength() {
        return this.f74662b;
    }

    @Override // io.odeeo.internal.r0.b
    public synchronized int getTotalBytesAllocated() {
        return this.f74666f * this.f74662b;
    }

    @Override // io.odeeo.internal.r0.b
    public synchronized void release(a aVar) {
        a[] aVarArr = this.f74664d;
        aVarArr[0] = aVar;
        release(aVarArr);
    }

    public synchronized void reset() {
        if (this.f74661a) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i10) {
        boolean z10 = i10 < this.f74665e;
        this.f74665e = i10;
        if (z10) {
            trim();
        }
    }

    @Override // io.odeeo.internal.r0.b
    public synchronized void trim() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, g0.ceilDivide(this.f74665e, this.f74662b) - this.f74666f);
            int i11 = this.f74667g;
            if (iMax >= i11) {
                return;
            }
            if (this.f74663c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) io.odeeo.internal.s0.a.checkNotNull(this.f74668h[i10]);
                    if (aVar.f74595a == this.f74663c) {
                        i10++;
                    } else {
                        a aVar2 = (a) io.odeeo.internal.s0.a.checkNotNull(this.f74668h[i12]);
                        if (aVar2.f74595a != this.f74663c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f74668h;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f74667g) {
                    return;
                }
            }
            Arrays.fill(this.f74668h, iMax, this.f74667g, (Object) null);
            this.f74667g = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public n(boolean z10, int i10, int i11) {
        io.odeeo.internal.s0.a.checkArgument(i10 > 0);
        io.odeeo.internal.s0.a.checkArgument(i11 >= 0);
        this.f74661a = z10;
        this.f74662b = i10;
        this.f74667g = i11;
        this.f74668h = new a[i11 + 100];
        if (i11 > 0) {
            this.f74663c = new byte[i11 * i10];
            for (int i12 = 0; i12 < i11; i12++) {
                this.f74668h[i12] = new a(this.f74663c, i12 * i10);
            }
        } else {
            this.f74663c = null;
        }
        this.f74664d = new a[1];
    }

    @Override // io.odeeo.internal.r0.b
    public synchronized void release(a[] aVarArr) {
        try {
            int i10 = this.f74667g;
            int length = aVarArr.length + i10;
            a[] aVarArr2 = this.f74668h;
            if (length >= aVarArr2.length) {
                this.f74668h = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i10 + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                a[] aVarArr3 = this.f74668h;
                int i11 = this.f74667g;
                this.f74667g = i11 + 1;
                aVarArr3[i11] = aVar;
            }
            this.f74666f -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
