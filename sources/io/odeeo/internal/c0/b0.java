package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.c0;
import io.odeeo.internal.i.x;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.r0.b f70448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f70450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f70451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f70452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f70453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f70454g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f70455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f70457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.r0.a f70458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public a f70459e;

        public a(long j10, int i10) {
            this.f70455a = j10;
            this.f70456b = j10 + ((long) i10);
        }

        public a clear() {
            this.f70458d = null;
            a aVar = this.f70459e;
            this.f70459e = null;
            return aVar;
        }

        public void initialize(io.odeeo.internal.r0.a aVar, a aVar2) {
            this.f70458d = aVar;
            this.f70459e = aVar2;
            this.f70457c = true;
        }

        public int translateOffset(long j10) {
            return ((int) (j10 - this.f70455a)) + this.f70458d.f74596b;
        }
    }

    public b0(io.odeeo.internal.r0.b bVar) {
        this.f70448a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.f70449b = individualAllocationLength;
        this.f70450c = new io.odeeo.internal.s0.x(32);
        a aVar = new a(0L, individualAllocationLength);
        this.f70451d = aVar;
        this.f70452e = aVar;
        this.f70453f = aVar;
    }

    public final void a(a aVar) {
        if (aVar.f70457c) {
            a aVar2 = this.f70453f;
            boolean z10 = aVar2.f70457c;
            int i10 = (z10 ? 1 : 0) + (((int) (aVar2.f70455a - aVar.f70455a)) / this.f70449b);
            io.odeeo.internal.r0.a[] aVarArr = new io.odeeo.internal.r0.a[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                aVarArr[i11] = aVar.f70458d;
                aVar = aVar.clear();
            }
            this.f70448a.release(aVarArr);
        }
    }

    public final int b(int i10) {
        a aVar = this.f70453f;
        if (!aVar.f70457c) {
            aVar.initialize(this.f70448a.allocate(), new a(this.f70453f.f70456b, this.f70449b));
        }
        return Math.min(i10, (int) (this.f70453f.f70456b - this.f70454g));
    }

    public void discardDownstreamTo(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f70451d;
            if (j10 < aVar.f70456b) {
                break;
            }
            this.f70448a.release(aVar.f70458d);
            this.f70451d = this.f70451d.clear();
        }
        if (this.f70452e.f70455a < aVar.f70455a) {
            this.f70452e = aVar;
        }
    }

    public void discardUpstreamSampleBytes(long j10) {
        this.f70454g = j10;
        if (j10 != 0) {
            a aVar = this.f70451d;
            if (j10 != aVar.f70455a) {
                while (this.f70454g > aVar.f70456b) {
                    aVar = aVar.f70459e;
                }
                a aVar2 = aVar.f70459e;
                a(aVar2);
                a aVar3 = new a(aVar.f70456b, this.f70449b);
                aVar.f70459e = aVar3;
                if (this.f70454g == aVar.f70456b) {
                    aVar = aVar3;
                }
                this.f70453f = aVar;
                if (this.f70452e == aVar2) {
                    this.f70452e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f70451d);
        a aVar4 = new a(this.f70454g, this.f70449b);
        this.f70451d = aVar4;
        this.f70452e = aVar4;
        this.f70453f = aVar4;
    }

    public long getTotalBytesWritten() {
        return this.f70454g;
    }

    public void peekToBuffer(io.odeeo.internal.g.g gVar, c0.b bVar) {
        b(this.f70452e, gVar, bVar, this.f70450c);
    }

    public void readToBuffer(io.odeeo.internal.g.g gVar, c0.b bVar) {
        this.f70452e = b(this.f70452e, gVar, bVar, this.f70450c);
    }

    public void reset() {
        a(this.f70451d);
        a aVar = new a(0L, this.f70449b);
        this.f70451d = aVar;
        this.f70452e = aVar;
        this.f70453f = aVar;
        this.f70454g = 0L;
        this.f70448a.trim();
    }

    public void rewind() {
        this.f70452e = this.f70451d;
    }

    public int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10) throws IOException {
        int iB = b(i10);
        a aVar = this.f70453f;
        int i11 = gVar.read(aVar.f70458d.f74595a, aVar.translateOffset(this.f70454g), iB);
        if (i11 != -1) {
            a(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public static a b(a aVar, io.odeeo.internal.g.g gVar, c0.b bVar, io.odeeo.internal.s0.x xVar) {
        if (gVar.isEncrypted()) {
            aVar = a(aVar, gVar, bVar, xVar);
        }
        if (gVar.hasSupplementalData()) {
            xVar.reset(4);
            a aVarA = a(aVar, bVar.f70490b, xVar.getData(), 4);
            int unsignedIntToInt = xVar.readUnsignedIntToInt();
            bVar.f70490b += 4;
            bVar.f70489a -= 4;
            gVar.ensureSpaceForWrite(unsignedIntToInt);
            a aVarA2 = a(aVarA, bVar.f70490b, gVar.f72046c, unsignedIntToInt);
            bVar.f70490b += (long) unsignedIntToInt;
            int i10 = bVar.f70489a - unsignedIntToInt;
            bVar.f70489a = i10;
            gVar.resetSupplementalData(i10);
            return a(aVarA2, bVar.f70490b, gVar.f72049f, bVar.f70489a);
        }
        gVar.ensureSpaceForWrite(bVar.f70489a);
        return a(aVar, bVar.f70490b, gVar.f72046c, bVar.f70489a);
    }

    public final void a(int i10) {
        long j10 = this.f70454g + ((long) i10);
        this.f70454g = j10;
        a aVar = this.f70453f;
        if (j10 == aVar.f70456b) {
            this.f70453f = aVar.f70459e;
        }
    }

    public void sampleData(io.odeeo.internal.s0.x xVar, int i10) {
        while (i10 > 0) {
            int iB = b(i10);
            a aVar = this.f70453f;
            xVar.readBytes(aVar.f70458d.f74595a, aVar.translateOffset(this.f70454g), iB);
            i10 -= iB;
            a(iB);
        }
    }

    public static a a(a aVar, io.odeeo.internal.g.g gVar, c0.b bVar, io.odeeo.internal.s0.x xVar) {
        long j10 = bVar.f70490b;
        int unsignedShort = 1;
        xVar.reset(1);
        a aVarA = a(aVar, j10, xVar.getData(), 1);
        long j11 = j10 + 1;
        byte b10 = xVar.getData()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        io.odeeo.internal.g.c cVar = gVar.f72045b;
        byte[] bArr = cVar.f72022a;
        if (bArr == null) {
            cVar.f72022a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarA2 = a(aVarA, j11, cVar.f72022a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            xVar.reset(2);
            aVarA2 = a(aVarA2, j12, xVar.getData(), 2);
            j12 += 2;
            unsignedShort = xVar.readUnsignedShort();
        }
        int i11 = unsignedShort;
        int[] iArr = cVar.f72025d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f72026e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            xVar.reset(i12);
            aVarA2 = a(aVarA2, j12, xVar.getData(), i12);
            j12 += (long) i12;
            xVar.setPosition(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = xVar.readUnsignedShort();
                iArr4[i13] = xVar.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f70489a - ((int) (j12 - bVar.f70490b));
        }
        x.a aVar2 = (x.a) io.odeeo.internal.s0.g0.castNonNull(bVar.f70491c);
        cVar.set(i11, iArr2, iArr4, aVar2.f72574b, cVar.f72022a, aVar2.f72573a, aVar2.f72575c, aVar2.f72576d);
        long j13 = bVar.f70490b;
        int i14 = (int) (j12 - j13);
        bVar.f70490b = j13 + ((long) i14);
        bVar.f70489a -= i14;
        return aVarA2;
    }

    public static a a(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarA = a(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarA.f70456b - j10));
            byteBuffer.put(aVarA.f70458d.f74595a, aVarA.translateOffset(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarA.f70456b) {
                aVarA = aVarA.f70459e;
            }
        }
        return aVarA;
    }

    public static a a(a aVar, long j10, byte[] bArr, int i10) {
        a aVarA = a(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarA.f70456b - j10));
            System.arraycopy(aVarA.f70458d.f74595a, aVarA.translateOffset(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarA.f70456b) {
                aVarA = aVarA.f70459e;
            }
        }
        return aVarA;
    }

    public static a a(a aVar, long j10) {
        while (j10 >= aVar.f70456b) {
            aVar = aVar.f70459e;
        }
        return aVar;
    }
}
