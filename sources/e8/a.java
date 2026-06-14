package e8;

import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.f f54582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f54583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f54584d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54587g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f54585e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f54581a = new byte[4096];

    static {
        MediaLibraryInfo.registerModule("media3.extractor");
    }

    public a(io.bidmachine.media3.common.f fVar, long j10, long j11) {
        this.f54582b = fVar;
        this.f54584d = j10;
        this.f54583c = j11;
    }

    private void a(int i10) {
        if (i10 != -1) {
            this.f54584d += (long) i10;
        }
    }

    private void b(int i10) {
        int i11 = this.f54586f + i10;
        byte[] bArr = this.f54585e;
        if (i11 > bArr.length) {
            this.f54585e = Arrays.copyOf(this.f54585e, Util.constrainValue(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int c(byte[] bArr, int i10, int i11) {
        int i12 = this.f54587g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f54585e, 0, bArr, i10, iMin);
        f(iMin);
        return iMin;
    }

    private int d(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f54582b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int e(int i10) {
        int iMin = Math.min(this.f54587g, i10);
        f(iMin);
        return iMin;
    }

    private void f(int i10) {
        int i11 = this.f54587g - i10;
        this.f54587g = i11;
        this.f54586f = 0;
        byte[] bArr = this.f54585e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f54585e = bArr2;
    }

    @Override // e8.f
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        b(i10);
        int iD = this.f54587g - this.f54586f;
        while (iD < i10) {
            iD = d(this.f54585e, this.f54586f, i10, iD, z10);
            if (iD == -1) {
                return false;
            }
            this.f54587g = this.f54586f + iD;
        }
        this.f54586f += i10;
        return true;
    }

    public io.bidmachine.media3.common.f getDataReader() {
        return this.f54582b;
    }

    @Override // e8.f
    public long getLength() {
        return this.f54583c;
    }

    @Override // e8.f
    public long getPeekPosition() {
        return this.f54584d + ((long) this.f54586f);
    }

    @Override // e8.f
    public long getPosition() {
        return this.f54584d;
    }

    @Override // e8.f
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        int iMin;
        b(i11);
        int i12 = this.f54587g;
        int i13 = this.f54586f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            iMin = d(this.f54585e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f54587g += iMin;
        } else {
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(this.f54585e, this.f54586f, bArr, i10, iMin);
        this.f54586f += iMin;
        return iMin;
    }

    @Override // e8.f
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!advancePeekPosition(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f54585e, this.f54586f - i11, bArr, i10, i11);
        return true;
    }

    @Override // e8.f, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iC = c(bArr, i10, i11);
        if (iC == 0) {
            iC = d(bArr, i10, i11, 0, true);
        }
        a(iC);
        return iC;
    }

    @Override // e8.f
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iC = c(bArr, i10, i11);
        while (iC < i11 && iC != -1) {
            iC = d(bArr, i10, i11, iC, z10);
        }
        a(iC);
        return iC != -1;
    }

    @Override // e8.f
    public void resetPeekPosition() {
        this.f54586f = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // e8.f
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        Assertions.checkArgument(j10 >= 0);
        this.f54584d = j10;
        throw e10;
    }

    @Override // e8.f
    public int skip(int i10) throws IOException {
        int iE = e(i10);
        if (iE == 0) {
            byte[] bArr = this.f54581a;
            iE = d(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        a(iE);
        return iE;
    }

    @Override // e8.f
    public boolean skipFully(int i10, boolean z10) throws IOException {
        int iE = e(i10);
        while (iE < i10 && iE != -1) {
            iE = d(this.f54581a, -iE, Math.min(i10, this.f54581a.length + iE), iE, z10);
        }
        a(iE);
        return iE != -1;
    }

    @Override // e8.f
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        peekFully(bArr, i10, i11, false);
    }

    @Override // e8.f
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        readFully(bArr, i10, i11, false);
    }

    @Override // e8.f
    public void skipFully(int i10) throws IOException {
        skipFully(i10, false);
    }

    @Override // e8.f
    public void advancePeekPosition(int i10) throws IOException {
        advancePeekPosition(i10, false);
    }
}
