package io.odeeo.internal.i;

import io.odeeo.internal.s0.g0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.r0.g f72513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f72514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f72515d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72518g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f72516e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72512a = new byte[4096];

    static {
        io.odeeo.internal.d.r.registerModule("goog.exo.extractor");
    }

    public e(io.odeeo.internal.r0.g gVar, long j10, long j11) {
        this.f72513b = gVar;
        this.f72515d = j10;
        this.f72514c = j11;
    }

    public final int a(byte[] bArr, int i10, int i11) {
        int i12 = this.f72518g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f72516e, 0, bArr, i10, iMin);
        d(iMin);
        return iMin;
    }

    @Override // io.odeeo.internal.i.i
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        b(i10);
        int iA = this.f72518g - this.f72517f;
        while (iA < i10) {
            iA = a(this.f72516e, this.f72517f, i10, iA, z10);
            if (iA == -1) {
                return false;
            }
            this.f72518g = this.f72517f + iA;
        }
        this.f72517f += i10;
        return true;
    }

    public final void b(int i10) {
        int i11 = this.f72517f + i10;
        byte[] bArr = this.f72516e;
        if (i11 > bArr.length) {
            this.f72516e = Arrays.copyOf(this.f72516e, g0.constrainValue(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    public final int c(int i10) {
        int iMin = Math.min(this.f72518g, i10);
        d(iMin);
        return iMin;
    }

    public final void d(int i10) {
        int i11 = this.f72518g - i10;
        this.f72518g = i11;
        this.f72517f = 0;
        byte[] bArr = this.f72516e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f72516e = bArr2;
    }

    @Override // io.odeeo.internal.i.i
    public long getLength() {
        return this.f72514c;
    }

    @Override // io.odeeo.internal.i.i
    public long getPeekPosition() {
        return this.f72515d + ((long) this.f72517f);
    }

    @Override // io.odeeo.internal.i.i
    public long getPosition() {
        return this.f72515d;
    }

    @Override // io.odeeo.internal.i.i
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        int iMin;
        b(i11);
        int i12 = this.f72518g;
        int i13 = this.f72517f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            iMin = a(this.f72516e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f72518g += iMin;
        } else {
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(this.f72516e, this.f72517f, bArr, i10, iMin);
        this.f72517f += iMin;
        return iMin;
    }

    @Override // io.odeeo.internal.i.i
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!advancePeekPosition(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f72516e, this.f72517f - i11, bArr, i10, i11);
        return true;
    }

    @Override // io.odeeo.internal.i.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iA = a(bArr, i10, i11);
        if (iA == 0) {
            iA = a(bArr, i10, i11, 0, true);
        }
        a(iA);
        return iA;
    }

    @Override // io.odeeo.internal.i.i
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iA = a(bArr, i10, i11);
        while (iA < i11 && iA != -1) {
            iA = a(bArr, i10, i11, iA, z10);
        }
        a(iA);
        return iA != -1;
    }

    @Override // io.odeeo.internal.i.i
    public void resetPeekPosition() {
        this.f72517f = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // io.odeeo.internal.i.i
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
        this.f72515d = j10;
        throw e10;
    }

    @Override // io.odeeo.internal.i.i
    public int skip(int i10) throws IOException {
        int iC = c(i10);
        if (iC == 0) {
            byte[] bArr = this.f72512a;
            iC = a(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        a(iC);
        return iC;
    }

    @Override // io.odeeo.internal.i.i
    public boolean skipFully(int i10, boolean z10) throws IOException {
        int iC = c(i10);
        while (iC < i10 && iC != -1) {
            iC = a(this.f72512a, -iC, Math.min(i10, this.f72512a.length + iC), iC, z10);
        }
        a(iC);
        return iC != -1;
    }

    @Override // io.odeeo.internal.i.i
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        peekFully(bArr, i10, i11, false);
    }

    @Override // io.odeeo.internal.i.i
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        readFully(bArr, i10, i11, false);
    }

    public final int a(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (!Thread.interrupted()) {
            int i13 = this.f72513b.read(bArr, i10 + i12, i11 - i12);
            if (i13 != -1) {
                return i12 + i13;
            }
            if (i12 == 0 && z10) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedIOException();
    }

    @Override // io.odeeo.internal.i.i
    public void skipFully(int i10) throws IOException {
        skipFully(i10, false);
    }

    @Override // io.odeeo.internal.i.i
    public void advancePeekPosition(int i10) throws IOException {
        advancePeekPosition(i10, false);
    }

    public final void a(int i10) {
        if (i10 != -1) {
            this.f72515d += (long) i10;
        }
    }
}
