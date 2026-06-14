package io.odeeo.internal.n;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.i;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f73410a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f73411b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f73412c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.odeeo.internal.n.b f73413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f73416g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f73418b;

        public b(int i10, long j10) {
            this.f73417a = i10;
            this.f73418b = j10;
        }
    }

    public static String c(i iVar, int i10) throws IOException {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        iVar.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    public final long a(i iVar) throws IOException {
        iVar.resetPeekPosition();
        while (true) {
            iVar.peekFully(this.f73410a, 0, 4);
            int unsignedVarintLength = f.parseUnsignedVarintLength(this.f73410a[0]);
            if (unsignedVarintLength != -1 && unsignedVarintLength <= 4) {
                int iAssembleVarint = (int) f.assembleVarint(this.f73410a, unsignedVarintLength, false);
                if (this.f73413d.isLevel1Element(iAssembleVarint)) {
                    iVar.skipFully(unsignedVarintLength);
                    return iAssembleVarint;
                }
            }
            iVar.skipFully(1);
        }
    }

    public final long b(i iVar, int i10) throws IOException {
        iVar.readFully(this.f73410a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f73410a[i11] & 255));
        }
        return j10;
    }

    @Override // io.odeeo.internal.n.c
    public void init(io.odeeo.internal.n.b bVar) {
        this.f73413d = bVar;
    }

    @Override // io.odeeo.internal.n.c
    public boolean read(i iVar) throws IOException {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f73413d);
        while (true) {
            b bVarPeek = this.f73411b.peek();
            if (bVarPeek != null && iVar.getPosition() >= bVarPeek.f73418b) {
                this.f73413d.endMasterElement(this.f73411b.pop().f73417a);
                return true;
            }
            if (this.f73414e == 0) {
                long unsignedVarint = this.f73412c.readUnsignedVarint(iVar, true, false, 4);
                if (unsignedVarint == -2) {
                    unsignedVarint = a(iVar);
                }
                if (unsignedVarint == -1) {
                    return false;
                }
                this.f73415f = (int) unsignedVarint;
                this.f73414e = 1;
            }
            if (this.f73414e == 1) {
                this.f73416g = this.f73412c.readUnsignedVarint(iVar, false, true, 8);
                this.f73414e = 2;
            }
            int elementType = this.f73413d.getElementType(this.f73415f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = iVar.getPosition();
                    this.f73411b.push(new b(this.f73415f, this.f73416g + position));
                    this.f73413d.startMasterElement(this.f73415f, position, this.f73416g);
                    this.f73414e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j10 = this.f73416g;
                    if (j10 <= 8) {
                        this.f73413d.integerElement(this.f73415f, b(iVar, (int) j10));
                        this.f73414e = 0;
                        return true;
                    }
                    throw g0.createForMalformedContainer("Invalid integer size: " + this.f73416g, null);
                }
                if (elementType == 3) {
                    long j11 = this.f73416g;
                    if (j11 <= 2147483647L) {
                        this.f73413d.stringElement(this.f73415f, c(iVar, (int) j11));
                        this.f73414e = 0;
                        return true;
                    }
                    throw g0.createForMalformedContainer("String element size: " + this.f73416g, null);
                }
                if (elementType == 4) {
                    this.f73413d.binaryElement(this.f73415f, (int) this.f73416g, iVar);
                    this.f73414e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw g0.createForMalformedContainer("Invalid element type " + elementType, null);
                }
                long j12 = this.f73416g;
                if (j12 == 4 || j12 == 8) {
                    this.f73413d.floatElement(this.f73415f, a(iVar, (int) j12));
                    this.f73414e = 0;
                    return true;
                }
                throw g0.createForMalformedContainer("Invalid float size: " + this.f73416g, null);
            }
            iVar.skipFully((int) this.f73416g);
            this.f73414e = 0;
        }
    }

    @Override // io.odeeo.internal.n.c
    public void reset() {
        this.f73414e = 0;
        this.f73411b.clear();
        this.f73412c.reset();
    }

    public final double a(i iVar, int i10) throws IOException {
        long jB = b(iVar, i10);
        if (i10 == 4) {
            return Float.intBitsToFloat((int) jB);
        }
        return Double.longBitsToDouble(jB);
    }
}
