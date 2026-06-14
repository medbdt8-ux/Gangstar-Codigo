package l2;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f3.d f79685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f79686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f79687d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79690g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f79688e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79684a = new byte[4096];

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.extractor");
    }

    public a(f3.d dVar, long j10, long j11) {
        this.f79685b = dVar;
        this.f79687d = j10;
        this.f79686c = j11;
    }

    private void a(int i10) {
        if (i10 != -1) {
            this.f79687d += (long) i10;
        }
    }

    private void b(int i10) {
        int i11 = this.f79689f + i10;
        byte[] bArr = this.f79688e;
        if (i11 > bArr.length) {
            this.f79688e = Arrays.copyOf(this.f79688e, Util.constrainValue(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int c(byte[] bArr, int i10, int i11) {
        int i12 = this.f79690g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f79688e, 0, bArr, i10, iMin);
        f(iMin);
        return iMin;
    }

    private int d(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f79685b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int e(int i10) {
        int iMin = Math.min(this.f79690g, i10);
        f(iMin);
        return iMin;
    }

    private void f(int i10) {
        int i11 = this.f79690g - i10;
        this.f79690g = i11;
        this.f79689f = 0;
        byte[] bArr = this.f79688e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f79688e = bArr2;
    }

    @Override // l2.g
    public boolean advancePeekPosition(int i10, boolean z10) throws IOException {
        b(i10);
        int iD = this.f79690g - this.f79689f;
        while (iD < i10) {
            iD = d(this.f79688e, this.f79689f, i10, iD, z10);
            if (iD == -1) {
                return false;
            }
            this.f79690g = this.f79689f + iD;
        }
        this.f79689f += i10;
        return true;
    }

    @Override // l2.g
    public long getLength() {
        return this.f79686c;
    }

    @Override // l2.g
    public long getPeekPosition() {
        return this.f79687d + ((long) this.f79689f);
    }

    @Override // l2.g
    public long getPosition() {
        return this.f79687d;
    }

    @Override // l2.g
    public int peek(byte[] bArr, int i10, int i11) throws IOException {
        int iMin;
        b(i11);
        int i12 = this.f79690g;
        int i13 = this.f79689f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            iMin = d(this.f79688e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f79690g += iMin;
        } else {
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(this.f79688e, this.f79689f, bArr, i10, iMin);
        this.f79689f += iMin;
        return iMin;
    }

    @Override // l2.g
    public boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!advancePeekPosition(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f79688e, this.f79689f - i11, bArr, i10, i11);
        return true;
    }

    @Override // l2.g, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iC = c(bArr, i10, i11);
        if (iC == 0) {
            iC = d(bArr, i10, i11, 0, true);
        }
        a(iC);
        return iC;
    }

    @Override // l2.g
    public boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iC = c(bArr, i10, i11);
        while (iC < i11 && iC != -1) {
            iC = d(bArr, i10, i11, iC, z10);
        }
        a(iC);
        return iC != -1;
    }

    @Override // l2.g
    public void resetPeekPosition() {
        this.f79689f = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // l2.g
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        Assertions.checkArgument(j10 >= 0);
        this.f79687d = j10;
        throw e10;
    }

    @Override // l2.g
    public int skip(int i10) throws IOException {
        int iE = e(i10);
        if (iE == 0) {
            byte[] bArr = this.f79684a;
            iE = d(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        a(iE);
        return iE;
    }

    @Override // l2.g
    public boolean skipFully(int i10, boolean z10) throws IOException {
        int iE = e(i10);
        while (iE < i10 && iE != -1) {
            iE = d(this.f79684a, -iE, Math.min(i10, this.f79684a.length + iE), iE, z10);
        }
        a(iE);
        return iE != -1;
    }

    @Override // l2.g
    public void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        peekFully(bArr, i10, i11, false);
    }

    @Override // l2.g
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        readFully(bArr, i10, i11, false);
    }

    @Override // l2.g
    public void skipFully(int i10) throws IOException {
        skipFully(i10, false);
    }

    @Override // l2.g
    public void advancePeekPosition(int i10) throws IOException {
        advancePeekPosition(i10, false);
    }
}
