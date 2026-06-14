package c8;

import androidx.annotation.Nullable;
import c8.b;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f5103g;

    public e(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // c8.b
    public synchronized a allocate() {
        a aVar;
        try {
            this.f5101e++;
            int i10 = this.f5102f;
            if (i10 > 0) {
                a[] aVarArr = this.f5103g;
                int i11 = i10 - 1;
                this.f5102f = i11;
                aVar = (a) Assertions.checkNotNull(aVarArr[i11]);
                this.f5103g[this.f5102f] = null;
            } else {
                aVar = new a(new byte[this.f5098b], 0);
                int i12 = this.f5101e;
                a[] aVarArr2 = this.f5103g;
                if (i12 > aVarArr2.length) {
                    this.f5103g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // c8.b
    public int getIndividualAllocationLength() {
        return this.f5098b;
    }

    @Override // c8.b
    public synchronized int getTotalBytesAllocated() {
        return this.f5101e * this.f5098b;
    }

    @Override // c8.b
    public synchronized void release(a aVar) {
        a[] aVarArr = this.f5103g;
        int i10 = this.f5102f;
        this.f5102f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f5101e--;
        notifyAll();
    }

    public synchronized void reset() {
        if (this.f5097a) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i10) {
        boolean z10 = i10 < this.f5100d;
        this.f5100d = i10;
        if (z10) {
            trim();
        }
    }

    @Override // c8.b
    public synchronized void trim() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, Util.ceilDivide(this.f5100d, this.f5098b) - this.f5101e);
            int i11 = this.f5102f;
            if (iMax >= i11) {
                return;
            }
            if (this.f5099c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) Assertions.checkNotNull(this.f5103g[i10]);
                    if (aVar.f5079a == this.f5099c) {
                        i10++;
                    } else {
                        a aVar2 = (a) Assertions.checkNotNull(this.f5103g[i12]);
                        if (aVar2.f5079a != this.f5099c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f5103g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f5102f) {
                    return;
                }
            }
            Arrays.fill(this.f5103g, iMax, this.f5102f, (Object) null);
            this.f5102f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(boolean z10, int i10, int i11) {
        Assertions.checkArgument(i10 > 0);
        Assertions.checkArgument(i11 >= 0);
        this.f5097a = z10;
        this.f5098b = i10;
        this.f5102f = i11;
        this.f5103g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f5099c = null;
            return;
        }
        this.f5099c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f5103g[i12] = new a(this.f5099c, i12 * i10);
        }
    }

    @Override // c8.b
    public synchronized void release(@Nullable b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f5103g;
                int i10 = this.f5102f;
                this.f5102f = i10 + 1;
                aVarArr[i10] = aVar.getAllocation();
                this.f5101e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }
}
