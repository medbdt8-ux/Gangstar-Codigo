package j$.sun.nio.cs;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class b extends CharsetEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f76955a;

    @Override // java.nio.charset.CharsetEncoder
    public final boolean canEncode(char c10) {
        return c10 <= 255;
    }

    @Override // java.nio.charset.CharsetEncoder
    public final boolean isLegalReplacement(byte[] bArr) {
        return true;
    }

    b(c cVar) {
        super(cVar, 1.0f, 1.0f);
        this.f76955a = new e();
    }

    private static int a(char[] cArr, int i10, byte[] bArr, int i11, int i12) {
        int i13 = 0;
        if (i12 <= 0) {
            return 0;
        }
        Objects.requireNonNull(cArr);
        Objects.requireNonNull(bArr);
        if (i10 < 0 || i10 >= cArr.length) {
            throw new ArrayIndexOutOfBoundsException(i10);
        }
        if (i11 < 0 || i11 >= bArr.length) {
            throw new ArrayIndexOutOfBoundsException(i11);
        }
        int i14 = (i10 + i12) - 1;
        if (i14 < 0 || i14 >= cArr.length) {
            throw new ArrayIndexOutOfBoundsException(i14);
        }
        int i15 = (i11 + i12) - 1;
        if (i15 < 0 || i15 >= bArr.length) {
            throw new ArrayIndexOutOfBoundsException(i15);
        }
        while (i13 < i12) {
            int i16 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 > 255) {
                break;
            }
            bArr[i11] = (byte) c10;
            i13++;
            i10 = i16;
            i11++;
        }
        return i13;
    }

    @Override // java.nio.charset.CharsetEncoder
    protected final CoderResult encodeLoop(CharBuffer charBuffer, ByteBuffer byteBuffer) {
        CoderResult coderResultD;
        CoderResult coderResultD2;
        boolean zHasArray = charBuffer.hasArray();
        e eVar = this.f76955a;
        if (zHasArray && byteBuffer.hasArray()) {
            char[] cArrArray = charBuffer.array();
            int iArrayOffset = charBuffer.arrayOffset();
            int iPosition = charBuffer.position() + iArrayOffset;
            int iLimit = charBuffer.limit() + iArrayOffset;
            if (iPosition > iLimit) {
                iPosition = iLimit;
            }
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset2 = byteBuffer.arrayOffset();
            int iPosition2 = byteBuffer.position() + iArrayOffset2;
            int iLimit2 = byteBuffer.limit() + iArrayOffset2;
            if (iPosition2 > iLimit2) {
                iPosition2 = iLimit2;
            }
            int i10 = iLimit2 - iPosition2;
            int i11 = iLimit - iPosition;
            if (i10 >= i11) {
                i10 = i11;
            }
            try {
                int iA = a(cArrArray, iPosition, bArrArray, iPosition2, i10);
                int i12 = iPosition + iA;
                int i13 = iPosition2 + iA;
                if (iA != i10) {
                    if (eVar.c(cArrArray[i12], cArrArray, i12, iLimit) < 0) {
                        coderResultD2 = eVar.a();
                    } else {
                        coderResultD2 = eVar.d();
                    }
                } else if (i10 < i11) {
                    coderResultD2 = CoderResult.OVERFLOW;
                } else {
                    coderResultD2 = CoderResult.UNDERFLOW;
                }
                return coderResultD2;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iPosition3 = charBuffer.position();
        while (true) {
            try {
                if (charBuffer.hasRemaining()) {
                    char c10 = charBuffer.get();
                    if (c10 <= 255) {
                        if (!byteBuffer.hasRemaining()) {
                            coderResultD = CoderResult.OVERFLOW;
                            break;
                        }
                        byteBuffer.put((byte) c10);
                        iPosition3++;
                    } else if (eVar.b(c10, charBuffer) < 0) {
                        coderResultD = eVar.a();
                    } else {
                        coderResultD = eVar.d();
                    }
                } else {
                    coderResultD = CoderResult.UNDERFLOW;
                    break;
                }
            } finally {
            }
        }
        return coderResultD;
    }
}
