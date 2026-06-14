package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class g {

    static final class a {
    }

    static int A(byte[] bArr, int i10, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int B(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        G(bArr, i11, aVar);
        throw null;
    }

    static int C(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        G(bArr, i11, aVar);
        throw null;
    }

    static int D(byte[] bArr, int i10, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int E(int i10, byte[] bArr, int i11, int i12, UnknownFieldSetLite unknownFieldSetLite, a aVar) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i10) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i10);
        if (tagWireType == 0) {
            J(bArr, i11, aVar);
            throw null;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.i(i10, Long.valueOf(h(bArr, i11)));
            return i11 + 8;
        }
        if (tagWireType == 2) {
            G(bArr, i11, aVar);
            throw null;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.i(i10, Integer.valueOf(f(bArr, i11)));
            return i11 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteF = UnknownFieldSetLite.f();
        int i13 = (i10 & (-8)) | 4;
        if (i11 < i12) {
            G(bArr, i11, aVar);
            throw null;
        }
        if (i11 > i12 || i13 != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.i(i10, unknownFieldSetLiteF);
        return i11;
    }

    static int F(int i10, byte[] bArr, int i11, a aVar) {
        int i12 = i11 + 1;
        if (bArr[i11] >= 0) {
            throw null;
        }
        int i13 = i11 + 2;
        if (bArr[i12] >= 0) {
            throw null;
        }
        int i14 = i11 + 3;
        if (bArr[i13] >= 0) {
            throw null;
        }
        int i15 = i11 + 4;
        if (bArr[i14] >= 0) {
            throw null;
        }
        while (true) {
            int i16 = i15 + 1;
            if (bArr[i15] >= 0) {
                throw null;
            }
            i15 = i16;
        }
    }

    static int G(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return F(b10, bArr, i11, aVar);
        }
        throw null;
    }

    static int H(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        G(bArr, i11, aVar);
        throw null;
    }

    static int I(long j10, byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        while (b10 < 0) {
            b10 = bArr[i11];
            i11++;
        }
        throw null;
    }

    static int J(byte[] bArr, int i10, a aVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return I(j10, bArr, i11, aVar);
        }
        throw null;
    }

    static int K(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        J(bArr, i11, aVar);
        throw null;
    }

    static int a(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        J(bArr, i11, aVar);
        throw null;
    }

    static int b(byte[] bArr, int i10, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int c(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        G(bArr, i11, aVar);
        throw null;
    }

    static double d(byte[] bArr, int i10) {
        return Double.longBitsToDouble(h(bArr, i10));
    }

    static int e(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        ((DoubleArrayList) jVar).addDouble(d(bArr, i11));
        int i13 = i11 + 8;
        if (i13 >= i12) {
            return i13;
        }
        G(bArr, i13, aVar);
        throw null;
    }

    static int f(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int g(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        ((IntArrayList) jVar).addInt(f(bArr, i11));
        int i13 = i11 + 4;
        if (i13 >= i12) {
            return i13;
        }
        G(bArr, i13, aVar);
        throw null;
    }

    static long h(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int i(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        ((LongArrayList) jVar).addLong(h(bArr, i11));
        int i13 = i11 + 8;
        if (i13 >= i12) {
            return i13;
        }
        G(bArr, i13, aVar);
        throw null;
    }

    static float j(byte[] bArr, int i10) {
        return Float.intBitsToFloat(f(bArr, i10));
    }

    static int k(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        ((FloatArrayList) jVar).addFloat(j(bArr, i11));
        int i13 = i11 + 4;
        if (i13 >= i12) {
            return i13;
        }
        G(bArr, i13, aVar);
        throw null;
    }

    static int l(h1 h1Var, byte[] bArr, int i10, int i11, int i12, a aVar) {
        p0 p0Var = (p0) h1Var;
        Object objNewInstance = p0Var.newInstance();
        p0Var.R(objNewInstance, bArr, i10, i11, i12, aVar);
        p0Var.makeImmutable(objNewInstance);
        throw null;
    }

    static int m(h1 h1Var, int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        l(h1Var, bArr, i11, i12, (i10 & (-8)) | 4, aVar);
        throw null;
    }

    static int n(h1 h1Var, byte[] bArr, int i10, int i11, a aVar) throws IOException {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            F(i13, bArr, i12, aVar);
            throw null;
        }
        if (i13 < 0 || i13 > i11 - i12) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        Object objNewInstance = h1Var.newInstance();
        h1Var.mergeFrom(objNewInstance, bArr, i12, i12 + i13, aVar);
        h1Var.makeImmutable(objNewInstance);
        throw null;
    }

    static int o(h1 h1Var, int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) throws IOException {
        n(h1Var, bArr, i11, i12, aVar);
        throw null;
    }

    static int p(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int q(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int r(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int s(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int t(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int u(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int v(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int w(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int x(byte[] bArr, int i10, Internal.j jVar, a aVar) {
        G(bArr, i10, aVar);
        throw null;
    }

    static int y(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        G(bArr, i11, aVar);
        throw null;
    }

    static int z(int i10, byte[] bArr, int i11, int i12, Internal.j jVar, a aVar) {
        J(bArr, i11, aVar);
        throw null;
    }
}
