package f3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f54696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f54698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f54702g;

    public h(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // f3.b
    public synchronized a allocate() {
        a aVar;
        try {
            this.f54700e++;
            int i10 = this.f54701f;
            if (i10 > 0) {
                a[] aVarArr = this.f54702g;
                int i11 = i10 - 1;
                this.f54701f = i11;
                aVar = (a) Assertions.checkNotNull(aVarArr[i11]);
                this.f54702g[this.f54701f] = null;
            } else {
                aVar = new a(new byte[this.f54697b], 0);
                int i12 = this.f54700e;
                a[] aVarArr2 = this.f54702g;
                if (i12 > aVarArr2.length) {
                    this.f54702g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // f3.b
    public int getIndividualAllocationLength() {
        return this.f54697b;
    }

    @Override // f3.b
    public synchronized int getTotalBytesAllocated() {
        return this.f54700e * this.f54697b;
    }

    @Override // f3.b
    public synchronized void release(a aVar) {
        a[] aVarArr = this.f54702g;
        int i10 = this.f54701f;
        this.f54701f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f54700e--;
        notifyAll();
    }

    public synchronized void reset() {
        if (this.f54696a) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i10) {
        boolean z10 = i10 < this.f54699d;
        this.f54699d = i10;
        if (z10) {
            trim();
        }
    }

    @Override // f3.b
    public synchronized void trim() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, Util.ceilDivide(this.f54699d, this.f54697b) - this.f54700e);
            int i11 = this.f54701f;
            if (iMax >= i11) {
                return;
            }
            if (this.f54698c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) Assertions.checkNotNull(this.f54702g[i10]);
                    if (aVar.f54680a == this.f54698c) {
                        i10++;
                    } else {
                        a aVar2 = (a) Assertions.checkNotNull(this.f54702g[i12]);
                        if (aVar2.f54680a != this.f54698c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f54702g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f54701f) {
                    return;
                }
            }
            Arrays.fill(this.f54702g, iMax, this.f54701f, (Object) null);
            this.f54701f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public h(boolean z10, int i10, int i11) {
        Assertions.checkArgument(i10 > 0);
        Assertions.checkArgument(i11 >= 0);
        this.f54696a = z10;
        this.f54697b = i10;
        this.f54701f = i11;
        this.f54702g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f54698c = null;
            return;
        }
        this.f54698c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f54702g[i12] = new a(this.f54698c, i12 * i10);
        }
    }

    @Override // f3.b
    public synchronized void release(@Nullable b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f54702g;
                int i10 = this.f54701f;
                this.f54701f = i10 + 1;
                aVarArr[i10] = aVar.getAllocation();
                this.f54700e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }
}
