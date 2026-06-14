package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import c8.b;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.extractor.k;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c8.b f60764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f60766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f60767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f60768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f60769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f60770g;

    private static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f60771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f60772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c8.a f60773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f60774d;

        public a(long j10, int i10) {
            reset(j10, i10);
        }

        public a clear() {
            this.f60773c = null;
            a aVar = this.f60774d;
            this.f60774d = null;
            return aVar;
        }

        @Override // c8.b.a
        public c8.a getAllocation() {
            return (c8.a) Assertions.checkNotNull(this.f60773c);
        }

        public void initialize(c8.a aVar, a aVar2) {
            this.f60773c = aVar;
            this.f60774d = aVar2;
        }

        @Override // c8.b.a
        @Nullable
        public b.a next() {
            a aVar = this.f60774d;
            if (aVar == null || aVar.f60773c == null) {
                return null;
            }
            return aVar;
        }

        public void reset(long j10, int i10) {
            Assertions.checkState(this.f60773c == null);
            this.f60771a = j10;
            this.f60772b = j10 + ((long) i10);
        }

        public int translateOffset(long j10) {
            return ((int) (j10 - this.f60771a)) + this.f60773c.f5080b;
        }
    }

    public u0(c8.b bVar) {
        this.f60764a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.f60765b = individualAllocationLength;
        this.f60766c = new io.bidmachine.media3.common.util.v(32);
        a aVar = new a(0L, individualAllocationLength);
        this.f60767d = aVar;
        this.f60768e = aVar;
        this.f60769f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f60773c == null) {
            return;
        }
        this.f60764a.release(aVar);
        aVar.clear();
    }

    private static a b(a aVar, long j10) {
        while (j10 >= aVar.f60772b) {
            aVar = aVar.f60774d;
        }
        return aVar;
    }

    private void c(int i10) {
        long j10 = this.f60770g + ((long) i10);
        this.f60770g = j10;
        a aVar = this.f60769f;
        if (j10 == aVar.f60772b) {
            this.f60769f = aVar.f60774d;
        }
    }

    private int d(int i10) {
        a aVar = this.f60769f;
        if (aVar.f60773c == null) {
            aVar.initialize(this.f60764a.allocate(), new a(this.f60769f.f60772b, this.f60765b));
        }
        return Math.min(i10, (int) (this.f60769f.f60772b - this.f60770g));
    }

    private static a e(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarB = b(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarB.f60772b - j10));
            byteBuffer.put(aVarB.f60773c.f5079a, aVarB.translateOffset(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarB.f60772b) {
                aVarB = aVarB.f60774d;
            }
        }
        return aVarB;
    }

    private static a f(a aVar, long j10, byte[] bArr, int i10) {
        a aVarB = b(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarB.f60772b - j10));
            System.arraycopy(aVarB.f60773c.f5079a, aVarB.translateOffset(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarB.f60772b) {
                aVarB = aVarB.f60774d;
            }
        }
        return aVarB;
    }

    private static a g(a aVar, DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar, io.bidmachine.media3.common.util.v vVar) {
        long j10 = bVar.f60504b;
        int unsignedShort = 1;
        vVar.reset(1);
        a aVarF = f(aVar, j10, vVar.getData(), 1);
        long j11 = j10 + 1;
        byte b10 = vVar.getData()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        q7.c cVar = decoderInputBuffer.f58453c;
        byte[] bArr = cVar.f81917a;
        if (bArr == null) {
            cVar.f81917a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarF2 = f(aVarF, j11, cVar.f81917a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            vVar.reset(2);
            aVarF2 = f(aVarF2, j12, vVar.getData(), 2);
            j12 += 2;
            unsignedShort = vVar.readUnsignedShort();
        }
        int i11 = unsignedShort;
        int[] iArr = cVar.f81920d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f81921e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            vVar.reset(i12);
            aVarF2 = f(aVarF2, j12, vVar.getData(), i12);
            j12 += (long) i12;
            vVar.setPosition(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = vVar.readUnsignedShort();
                iArr4[i13] = vVar.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f60503a - ((int) (j12 - bVar.f60504b));
        }
        k.a aVar2 = (k.a) Util.castNonNull(bVar.f60505c);
        cVar.set(i11, iArr2, iArr4, aVar2.f61747b, cVar.f81917a, aVar2.f61746a, aVar2.f61748c, aVar2.f61749d);
        long j13 = bVar.f60504b;
        int i14 = (int) (j12 - j13);
        bVar.f60504b = j13 + ((long) i14);
        bVar.f60503a -= i14;
        return aVarF2;
    }

    private static a h(a aVar, DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar, io.bidmachine.media3.common.util.v vVar) {
        if (decoderInputBuffer.isEncrypted()) {
            aVar = g(aVar, decoderInputBuffer, bVar, vVar);
        }
        if (!decoderInputBuffer.hasSupplementalData()) {
            decoderInputBuffer.ensureSpaceForWrite(bVar.f60503a);
            return e(aVar, bVar.f60504b, decoderInputBuffer.f58454e, bVar.f60503a);
        }
        vVar.reset(4);
        a aVarF = f(aVar, bVar.f60504b, vVar.getData(), 4);
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        bVar.f60504b += 4;
        bVar.f60503a -= 4;
        decoderInputBuffer.ensureSpaceForWrite(unsignedIntToInt);
        a aVarE = e(aVarF, bVar.f60504b, decoderInputBuffer.f58454e, unsignedIntToInt);
        bVar.f60504b += (long) unsignedIntToInt;
        int i10 = bVar.f60503a - unsignedIntToInt;
        bVar.f60503a = i10;
        decoderInputBuffer.resetSupplementalData(i10);
        return e(aVarE, bVar.f60504b, decoderInputBuffer.f58457h, bVar.f60503a);
    }

    public void discardDownstreamTo(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f60767d;
            if (j10 < aVar.f60772b) {
                break;
            }
            this.f60764a.release(aVar.f60773c);
            this.f60767d = this.f60767d.clear();
        }
        if (this.f60768e.f60771a < aVar.f60771a) {
            this.f60768e = aVar;
        }
    }

    public void discardUpstreamSampleBytes(long j10) {
        Assertions.checkArgument(j10 <= this.f60770g);
        this.f60770g = j10;
        if (j10 != 0) {
            a aVar = this.f60767d;
            if (j10 != aVar.f60771a) {
                while (this.f60770g > aVar.f60772b) {
                    aVar = aVar.f60774d;
                }
                a aVar2 = (a) Assertions.checkNotNull(aVar.f60774d);
                a(aVar2);
                a aVar3 = new a(aVar.f60772b, this.f60765b);
                aVar.f60774d = aVar3;
                if (this.f60770g == aVar.f60772b) {
                    aVar = aVar3;
                }
                this.f60769f = aVar;
                if (this.f60768e == aVar2) {
                    this.f60768e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f60767d);
        a aVar4 = new a(this.f60770g, this.f60765b);
        this.f60767d = aVar4;
        this.f60768e = aVar4;
        this.f60769f = aVar4;
    }

    public long getTotalBytesWritten() {
        return this.f60770g;
    }

    public void peekToBuffer(DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar) {
        h(this.f60768e, decoderInputBuffer, bVar, this.f60766c);
    }

    public void readToBuffer(DecoderInputBuffer decoderInputBuffer, SampleQueue.b bVar) {
        this.f60768e = h(this.f60768e, decoderInputBuffer, bVar, this.f60766c);
    }

    public void reset() {
        a(this.f60767d);
        this.f60767d.reset(0L, this.f60765b);
        a aVar = this.f60767d;
        this.f60768e = aVar;
        this.f60769f = aVar;
        this.f60770g = 0L;
        this.f60764a.trim();
    }

    public void rewind() {
        this.f60768e = this.f60767d;
    }

    public int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
        int iD = d(i10);
        a aVar = this.f60769f;
        int i11 = fVar.read(aVar.f60773c.f5079a, aVar.translateOffset(this.f60770g), iD);
        if (i11 != -1) {
            c(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void sampleData(io.bidmachine.media3.common.util.v vVar, int i10) {
        while (i10 > 0) {
            int iD = d(i10);
            a aVar = this.f60769f;
            vVar.readBytes(aVar.f60773c.f5079a, aVar.translateOffset(this.f60770g), iD);
            i10 -= iD;
            c(iD);
        }
    }
}
