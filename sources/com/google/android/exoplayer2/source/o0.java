package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.b;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f3.b f23852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f23854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f23855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f23856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f23857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f23858g;

    private static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f23860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f3.a f23861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f23862d;

        public a(long j10, int i10) {
            reset(j10, i10);
        }

        public a clear() {
            this.f23861c = null;
            a aVar = this.f23862d;
            this.f23862d = null;
            return aVar;
        }

        @Override // f3.b.a
        public f3.a getAllocation() {
            return (f3.a) Assertions.checkNotNull(this.f23861c);
        }

        public void initialize(f3.a aVar, a aVar2) {
            this.f23861c = aVar;
            this.f23862d = aVar2;
        }

        @Override // f3.b.a
        @Nullable
        public b.a next() {
            a aVar = this.f23862d;
            if (aVar == null || aVar.f23861c == null) {
                return null;
            }
            return aVar;
        }

        public void reset(long j10, int i10) {
            Assertions.checkState(this.f23861c == null);
            this.f23859a = j10;
            this.f23860b = j10 + ((long) i10);
        }

        public int translateOffset(long j10) {
            return ((int) (j10 - this.f23859a)) + this.f23861c.f54681b;
        }
    }

    public o0(f3.b bVar) {
        this.f23852a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.f23853b = individualAllocationLength;
        this.f23854c = new com.google.android.exoplayer2.util.q(32);
        a aVar = new a(0L, individualAllocationLength);
        this.f23855d = aVar;
        this.f23856e = aVar;
        this.f23857f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f23861c == null) {
            return;
        }
        this.f23852a.release(aVar);
        aVar.clear();
    }

    private static a b(a aVar, long j10) {
        while (j10 >= aVar.f23860b) {
            aVar = aVar.f23862d;
        }
        return aVar;
    }

    private void c(int i10) {
        long j10 = this.f23858g + ((long) i10);
        this.f23858g = j10;
        a aVar = this.f23857f;
        if (j10 == aVar.f23860b) {
            this.f23857f = aVar.f23862d;
        }
    }

    private int d(int i10) {
        a aVar = this.f23857f;
        if (aVar.f23861c == null) {
            aVar.initialize(this.f23852a.allocate(), new a(this.f23857f.f23860b, this.f23853b));
        }
        return Math.min(i10, (int) (this.f23857f.f23860b - this.f23858g));
    }

    private static a e(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarB = b(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarB.f23860b - j10));
            byteBuffer.put(aVarB.f23861c.f54680a, aVarB.translateOffset(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarB.f23860b) {
                aVarB = aVarB.f23862d;
            }
        }
        return aVarB;
    }

    private static a f(a aVar, long j10, byte[] bArr, int i10) {
        a aVarB = b(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarB.f23860b - j10));
            System.arraycopy(aVarB.f23861c.f54680a, aVarB.translateOffset(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarB.f23860b) {
                aVarB = aVarB.f23862d;
            }
        }
        return aVarB;
    }

    private static a g(a aVar, DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar, com.google.android.exoplayer2.util.q qVar) {
        long j10 = bVar.f23656b;
        int unsignedShort = 1;
        qVar.reset(1);
        a aVarF = f(aVar, j10, qVar.getData(), 1);
        long j11 = j10 + 1;
        byte b10 = qVar.getData()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        k2.c cVar = decoderInputBuffer.f21777b;
        byte[] bArr = cVar.f77364a;
        if (bArr == null) {
            cVar.f77364a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarF2 = f(aVarF, j11, cVar.f77364a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            qVar.reset(2);
            aVarF2 = f(aVarF2, j12, qVar.getData(), 2);
            j12 += 2;
            unsignedShort = qVar.readUnsignedShort();
        }
        int i11 = unsignedShort;
        int[] iArr = cVar.f77367d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f77368e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            qVar.reset(i12);
            aVarF2 = f(aVarF2, j12, qVar.getData(), i12);
            j12 += (long) i12;
            qVar.setPosition(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = qVar.readUnsignedShort();
                iArr4[i13] = qVar.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f23655a - ((int) (j12 - bVar.f23656b));
        }
        h.a aVar2 = (h.a) Util.castNonNull(bVar.f23657c);
        cVar.set(i11, iArr2, iArr4, aVar2.f22101b, cVar.f77364a, aVar2.f22100a, aVar2.f22102c, aVar2.f22103d);
        long j13 = bVar.f23656b;
        int i14 = (int) (j12 - j13);
        bVar.f23656b = j13 + ((long) i14);
        bVar.f23655a -= i14;
        return aVarF2;
    }

    private static a h(a aVar, DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar, com.google.android.exoplayer2.util.q qVar) {
        if (decoderInputBuffer.isEncrypted()) {
            aVar = g(aVar, decoderInputBuffer, bVar, qVar);
        }
        if (!decoderInputBuffer.hasSupplementalData()) {
            decoderInputBuffer.ensureSpaceForWrite(bVar.f23655a);
            return e(aVar, bVar.f23656b, decoderInputBuffer.f21778c, bVar.f23655a);
        }
        qVar.reset(4);
        a aVarF = f(aVar, bVar.f23656b, qVar.getData(), 4);
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        bVar.f23656b += 4;
        bVar.f23655a -= 4;
        decoderInputBuffer.ensureSpaceForWrite(unsignedIntToInt);
        a aVarE = e(aVarF, bVar.f23656b, decoderInputBuffer.f21778c, unsignedIntToInt);
        bVar.f23656b += (long) unsignedIntToInt;
        int i10 = bVar.f23655a - unsignedIntToInt;
        bVar.f23655a = i10;
        decoderInputBuffer.resetSupplementalData(i10);
        return e(aVarE, bVar.f23656b, decoderInputBuffer.f21781g, bVar.f23655a);
    }

    public void discardDownstreamTo(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f23855d;
            if (j10 < aVar.f23860b) {
                break;
            }
            this.f23852a.release(aVar.f23861c);
            this.f23855d = this.f23855d.clear();
        }
        if (this.f23856e.f23859a < aVar.f23859a) {
            this.f23856e = aVar;
        }
    }

    public void discardUpstreamSampleBytes(long j10) {
        Assertions.checkArgument(j10 <= this.f23858g);
        this.f23858g = j10;
        if (j10 != 0) {
            a aVar = this.f23855d;
            if (j10 != aVar.f23859a) {
                while (this.f23858g > aVar.f23860b) {
                    aVar = aVar.f23862d;
                }
                a aVar2 = (a) Assertions.checkNotNull(aVar.f23862d);
                a(aVar2);
                a aVar3 = new a(aVar.f23860b, this.f23853b);
                aVar.f23862d = aVar3;
                if (this.f23858g == aVar.f23860b) {
                    aVar = aVar3;
                }
                this.f23857f = aVar;
                if (this.f23856e == aVar2) {
                    this.f23856e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f23855d);
        a aVar4 = new a(this.f23858g, this.f23853b);
        this.f23855d = aVar4;
        this.f23856e = aVar4;
        this.f23857f = aVar4;
    }

    public long getTotalBytesWritten() {
        return this.f23858g;
    }

    public void peekToBuffer(DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar) {
        h(this.f23856e, decoderInputBuffer, bVar, this.f23854c);
    }

    public void readToBuffer(DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar) {
        this.f23856e = h(this.f23856e, decoderInputBuffer, bVar, this.f23854c);
    }

    public void reset() {
        a(this.f23855d);
        this.f23855d.reset(0L, this.f23853b);
        a aVar = this.f23855d;
        this.f23856e = aVar;
        this.f23857f = aVar;
        this.f23858g = 0L;
        this.f23852a.trim();
    }

    public void rewind() {
        this.f23856e = this.f23855d;
    }

    public int sampleData(f3.d dVar, int i10, boolean z10) throws IOException {
        int iD = d(i10);
        a aVar = this.f23857f;
        int i11 = dVar.read(aVar.f23861c.f54680a, aVar.translateOffset(this.f23858g), iD);
        if (i11 != -1) {
            c(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void sampleData(com.google.android.exoplayer2.util.q qVar, int i10) {
        while (i10 > 0) {
            int iD = d(i10);
            a aVar = this.f23857f;
            qVar.readBytes(aVar.f23861c.f54680a, aVar.translateOffset(this.f23858g), iD);
            i10 -= iD;
            c(iD);
        }
    }
}
