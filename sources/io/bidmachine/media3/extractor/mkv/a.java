package io.bidmachine.media3.extractor.mkv;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes9.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f61842a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f61843b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final VarintReader f61844c = new VarintReader();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.bidmachine.media3.extractor.mkv.b f61845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f61848g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61850b;

        private b(int i10, long j10) {
            this.f61849a = i10;
            this.f61850b = j10;
        }
    }

    private long a(e8.f fVar) throws IOException {
        fVar.resetPeekPosition();
        while (true) {
            fVar.peekFully(this.f61842a, 0, 4);
            int unsignedVarintLength = VarintReader.parseUnsignedVarintLength(this.f61842a[0]);
            if (unsignedVarintLength != -1 && unsignedVarintLength <= 4) {
                int iAssembleVarint = (int) VarintReader.assembleVarint(this.f61842a, unsignedVarintLength, false);
                if (this.f61845d.isLevel1Element(iAssembleVarint)) {
                    fVar.skipFully(unsignedVarintLength);
                    return iAssembleVarint;
                }
            }
            fVar.skipFully(1);
        }
    }

    private double b(e8.f fVar, int i10) throws IOException {
        return i10 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(c(fVar, i10));
    }

    private long c(e8.f fVar, int i10) throws IOException {
        fVar.readFully(this.f61842a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f61842a[i11] & 255));
        }
        return j10;
    }

    private static String d(e8.f fVar, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        fVar.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // io.bidmachine.media3.extractor.mkv.c
    public void init(io.bidmachine.media3.extractor.mkv.b bVar) {
        this.f61845d = bVar;
    }

    @Override // io.bidmachine.media3.extractor.mkv.c
    public boolean read(e8.f fVar) throws IOException {
        Assertions.checkStateNotNull(this.f61845d);
        while (true) {
            b bVar = (b) this.f61843b.peek();
            if (bVar != null && fVar.getPosition() >= bVar.f61850b) {
                this.f61845d.endMasterElement(((b) this.f61843b.pop()).f61849a);
                return true;
            }
            if (this.f61846e == 0) {
                long unsignedVarint = this.f61844c.readUnsignedVarint(fVar, true, false, 4);
                if (unsignedVarint == -2) {
                    unsignedVarint = a(fVar);
                }
                if (unsignedVarint == -1) {
                    return false;
                }
                this.f61847f = (int) unsignedVarint;
                this.f61846e = 1;
            }
            if (this.f61846e == 1) {
                this.f61848g = this.f61844c.readUnsignedVarint(fVar, false, true, 8);
                this.f61846e = 2;
            }
            int elementType = this.f61845d.getElementType(this.f61847f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = fVar.getPosition();
                    this.f61843b.push(new b(this.f61847f, this.f61848g + position));
                    this.f61845d.startMasterElement(this.f61847f, position, this.f61848g);
                    this.f61846e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j10 = this.f61848g;
                    if (j10 <= 8) {
                        this.f61845d.integerElement(this.f61847f, c(fVar, (int) j10));
                        this.f61846e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("Invalid integer size: " + this.f61848g, null);
                }
                if (elementType == 3) {
                    long j11 = this.f61848g;
                    if (j11 <= 2147483647L) {
                        this.f61845d.stringElement(this.f61847f, d(fVar, (int) j11));
                        this.f61846e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("String element size: " + this.f61848g, null);
                }
                if (elementType == 4) {
                    this.f61845d.binaryElement(this.f61847f, (int) this.f61848g, fVar);
                    this.f61846e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw ParserException.createForMalformedContainer("Invalid element type " + elementType, null);
                }
                long j12 = this.f61848g;
                if (j12 == 4 || j12 == 8) {
                    this.f61845d.floatElement(this.f61847f, b(fVar, (int) j12));
                    this.f61846e = 0;
                    return true;
                }
                throw ParserException.createForMalformedContainer("Invalid float size: " + this.f61848g, null);
            }
            fVar.skipFully((int) this.f61848g);
            this.f61846e = 0;
        }
    }

    @Override // io.bidmachine.media3.extractor.mkv.c
    public void reset() {
        this.f61846e = 0;
        this.f61843b.clear();
        this.f61844c.reset();
    }
}
