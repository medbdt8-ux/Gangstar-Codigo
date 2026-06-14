package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;
import l2.g;

/* JADX INFO: loaded from: classes5.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f22139a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f22140b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final VarintReader f22141c = new VarintReader();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.mkv.b f22142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22145g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f22147b;

        private b(int i10, long j10) {
            this.f22146a = i10;
            this.f22147b = j10;
        }
    }

    private long a(g gVar) throws IOException {
        gVar.resetPeekPosition();
        while (true) {
            gVar.peekFully(this.f22139a, 0, 4);
            int unsignedVarintLength = VarintReader.parseUnsignedVarintLength(this.f22139a[0]);
            if (unsignedVarintLength != -1 && unsignedVarintLength <= 4) {
                int iAssembleVarint = (int) VarintReader.assembleVarint(this.f22139a, unsignedVarintLength, false);
                if (this.f22142d.isLevel1Element(iAssembleVarint)) {
                    gVar.skipFully(unsignedVarintLength);
                    return iAssembleVarint;
                }
            }
            gVar.skipFully(1);
        }
    }

    private double b(g gVar, int i10) throws IOException {
        return i10 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(c(gVar, i10));
    }

    private long c(g gVar, int i10) throws IOException {
        gVar.readFully(this.f22139a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f22139a[i11] & 255));
        }
        return j10;
    }

    private static String d(g gVar, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        gVar.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.c
    public void init(com.google.android.exoplayer2.extractor.mkv.b bVar) {
        this.f22142d = bVar;
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.c
    public boolean read(g gVar) throws IOException {
        Assertions.checkStateNotNull(this.f22142d);
        while (true) {
            b bVar = (b) this.f22140b.peek();
            if (bVar != null && gVar.getPosition() >= bVar.f22147b) {
                this.f22142d.endMasterElement(((b) this.f22140b.pop()).f22146a);
                return true;
            }
            if (this.f22143e == 0) {
                long unsignedVarint = this.f22141c.readUnsignedVarint(gVar, true, false, 4);
                if (unsignedVarint == -2) {
                    unsignedVarint = a(gVar);
                }
                if (unsignedVarint == -1) {
                    return false;
                }
                this.f22144f = (int) unsignedVarint;
                this.f22143e = 1;
            }
            if (this.f22143e == 1) {
                this.f22145g = this.f22141c.readUnsignedVarint(gVar, false, true, 8);
                this.f22143e = 2;
            }
            int elementType = this.f22142d.getElementType(this.f22144f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = gVar.getPosition();
                    this.f22140b.push(new b(this.f22144f, this.f22145g + position));
                    this.f22142d.startMasterElement(this.f22144f, position, this.f22145g);
                    this.f22143e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j10 = this.f22145g;
                    if (j10 <= 8) {
                        this.f22142d.integerElement(this.f22144f, c(gVar, (int) j10));
                        this.f22143e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("Invalid integer size: " + this.f22145g, null);
                }
                if (elementType == 3) {
                    long j11 = this.f22145g;
                    if (j11 <= 2147483647L) {
                        this.f22142d.stringElement(this.f22144f, d(gVar, (int) j11));
                        this.f22143e = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("String element size: " + this.f22145g, null);
                }
                if (elementType == 4) {
                    this.f22142d.binaryElement(this.f22144f, (int) this.f22145g, gVar);
                    this.f22143e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw ParserException.createForMalformedContainer("Invalid element type " + elementType, null);
                }
                long j12 = this.f22145g;
                if (j12 == 4 || j12 == 8) {
                    this.f22142d.floatElement(this.f22144f, b(gVar, (int) j12));
                    this.f22143e = 0;
                    return true;
                }
                throw ParserException.createForMalformedContainer("Invalid float size: " + this.f22145g, null);
            }
            gVar.skipFully((int) this.f22145g);
            this.f22143e = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.c
    public void reset() {
        this.f22143e = 0;
        this.f22140b.clear();
        this.f22141c.reset();
    }
}
