package kotlinx.serialization.json.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f79583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f79584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f79585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79586d;

    public l0(@NotNull OutputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.f79583a = stream;
        this.f79584b = h.f79567c.take();
        this.f79585c = j.f79575c.take();
    }

    private final void a(int i10, String str) throws IOException {
        byte b10;
        int length = str.length();
        for (int i11 = i10 - 1; i11 < length; i11++) {
            int iB = b(i10, 2);
            char cCharAt = str.charAt(i11);
            if (cCharAt >= StringOpsKt.getESCAPE_MARKERS().length || (b10 = StringOpsKt.getESCAPE_MARKERS()[cCharAt]) == 0) {
                int i12 = iB + 1;
                this.f79585c[iB] = cCharAt;
                i10 = i12;
            } else {
                if (b10 == 1) {
                    String str2 = StringOpsKt.getESCAPE_STRINGS()[cCharAt];
                    Intrinsics.checkNotNull(str2);
                    int iB2 = b(iB, str2.length());
                    str2.getChars(0, str2.length(), this.f79585c, iB2);
                    i10 = iB2 + str2.length();
                } else {
                    char[] cArr = this.f79585c;
                    cArr[iB] = '\\';
                    cArr[iB + 1] = (char) b10;
                    i10 = iB + 2;
                }
            }
        }
        b(i10, 1);
        char[] cArr2 = this.f79585c;
        cArr2[i10] = '\"';
        d(cArr2, i10 + 1);
        c();
    }

    private final int b(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f79585c;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, kotlin.ranges.m.coerceAtLeast(i12, i10 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f79585c = cArrCopyOf;
        }
        return i10;
    }

    private final void c() throws IOException {
        this.f79583a.write(this.f79584b, 0, this.f79586d);
        this.f79586d = 0;
    }

    private final void d(char[] cArr, int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("count < 0");
        }
        if (i10 > cArr.length) {
            throw new IllegalArgumentException(("count > string.length: " + i10 + " > " + cArr.length).toString());
        }
        int i11 = 0;
        while (i11 < i10) {
            char c10 = cArr[i11];
            if (c10 < 128) {
                if (this.f79584b.length - this.f79586d < 1) {
                    c();
                }
                byte[] bArr = this.f79584b;
                int i12 = this.f79586d;
                int i13 = i12 + 1;
                this.f79586d = i13;
                bArr[i12] = (byte) c10;
                i11++;
                int iMin = Math.min(i10, (bArr.length - i13) + i11);
                while (i11 < iMin) {
                    char c11 = cArr[i11];
                    if (c11 < 128) {
                        byte[] bArr2 = this.f79584b;
                        int i14 = this.f79586d;
                        this.f79586d = i14 + 1;
                        bArr2[i14] = (byte) c11;
                        i11++;
                    }
                }
            } else {
                if (c10 < 2048) {
                    if (this.f79584b.length - this.f79586d < 2) {
                        c();
                    }
                    byte[] bArr3 = this.f79584b;
                    int i15 = this.f79586d;
                    int i16 = i15 + 1;
                    this.f79586d = i16;
                    bArr3[i15] = (byte) ((c10 >> 6) | 192);
                    this.f79586d = i15 + 2;
                    bArr3[i16] = (byte) ((c10 & '?') | 128);
                } else if (c10 < 55296 || c10 > 57343) {
                    if (this.f79584b.length - this.f79586d < 3) {
                        c();
                    }
                    byte[] bArr4 = this.f79584b;
                    int i17 = this.f79586d;
                    int i18 = i17 + 1;
                    this.f79586d = i18;
                    bArr4[i17] = (byte) ((c10 >> '\f') | 224);
                    int i19 = i17 + 2;
                    this.f79586d = i19;
                    bArr4[i18] = (byte) (((c10 >> 6) & 63) | 128);
                    this.f79586d = i17 + 3;
                    bArr4[i19] = (byte) ((c10 & '?') | 128);
                } else {
                    int i20 = i11 + 1;
                    char c12 = i20 < i10 ? cArr[i20] : (char) 0;
                    if (c10 > 56319 || 56320 > c12 || c12 >= 57344) {
                        if (this.f79584b.length - this.f79586d < 1) {
                            c();
                        }
                        byte[] bArr5 = this.f79584b;
                        int i21 = this.f79586d;
                        this.f79586d = i21 + 1;
                        bArr5[i21] = (byte) 63;
                        i11 = i20;
                    } else {
                        int i22 = (((c10 & 1023) << 10) | (c12 & 1023)) + 65536;
                        if (this.f79584b.length - this.f79586d < 4) {
                            c();
                        }
                        byte[] bArr6 = this.f79584b;
                        int i23 = this.f79586d;
                        int i24 = i23 + 1;
                        this.f79586d = i24;
                        bArr6[i23] = (byte) ((i22 >> 18) | 240);
                        int i25 = i23 + 2;
                        this.f79586d = i25;
                        bArr6[i24] = (byte) (((i22 >> 12) & 63) | 128);
                        int i26 = i23 + 3;
                        this.f79586d = i26;
                        bArr6[i25] = (byte) (((i22 >> 6) & 63) | 128);
                        this.f79586d = i23 + 4;
                        bArr6[i26] = (byte) ((i22 & 63) | 128);
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
    }

    private final void e(int i10) throws IOException {
        if (i10 < 128) {
            if (this.f79584b.length - this.f79586d < 1) {
                c();
            }
            byte[] bArr = this.f79584b;
            int i11 = this.f79586d;
            this.f79586d = i11 + 1;
            bArr[i11] = (byte) i10;
            return;
        }
        if (i10 < 2048) {
            if (this.f79584b.length - this.f79586d < 2) {
                c();
            }
            byte[] bArr2 = this.f79584b;
            int i12 = this.f79586d;
            int i13 = i12 + 1;
            this.f79586d = i13;
            bArr2[i12] = (byte) ((i10 >> 6) | 192);
            this.f79586d = i12 + 2;
            bArr2[i13] = (byte) ((i10 & 63) | 128);
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            if (this.f79584b.length - this.f79586d < 1) {
                c();
            }
            byte[] bArr3 = this.f79584b;
            int i14 = this.f79586d;
            this.f79586d = i14 + 1;
            bArr3[i14] = (byte) 63;
            return;
        }
        if (i10 < 65536) {
            if (this.f79584b.length - this.f79586d < 3) {
                c();
            }
            byte[] bArr4 = this.f79584b;
            int i15 = this.f79586d;
            int i16 = i15 + 1;
            this.f79586d = i16;
            bArr4[i15] = (byte) ((i10 >> 12) | 224);
            int i17 = i15 + 2;
            this.f79586d = i17;
            bArr4[i16] = (byte) (((i10 >> 6) & 63) | 128);
            this.f79586d = i15 + 3;
            bArr4[i17] = (byte) ((i10 & 63) | 128);
            return;
        }
        if (i10 > 1114111) {
            throw new JsonEncodingException("Unexpected code point: " + i10);
        }
        if (this.f79584b.length - this.f79586d < 4) {
            c();
        }
        byte[] bArr5 = this.f79584b;
        int i18 = this.f79586d;
        int i19 = i18 + 1;
        this.f79586d = i19;
        bArr5[i18] = (byte) ((i10 >> 18) | 240);
        int i20 = i18 + 2;
        this.f79586d = i20;
        bArr5[i19] = (byte) (((i10 >> 12) & 63) | 128);
        int i21 = i18 + 3;
        this.f79586d = i21;
        bArr5[i20] = (byte) (((i10 >> 6) & 63) | 128);
        this.f79586d = i18 + 4;
        bArr5[i21] = (byte) ((i10 & 63) | 128);
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void release() throws IOException {
        c();
        j.f79575c.release(this.f79585c);
        h.f79567c.release(this.f79584b);
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void write(@NotNull String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        b(0, length);
        text.getChars(0, length, this.f79585c, 0);
        d(this.f79585c, length);
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeChar(char c10) throws IOException {
        e(c10);
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeLong(long j10) throws IOException {
        write(String.valueOf(j10));
    }

    @Override // kotlinx.serialization.json.internal.a0
    public void writeQuoted(@NotNull String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        b(0, text.length() + 2);
        char[] cArr = this.f79585c;
        cArr[0] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, 1);
        int i10 = length + 1;
        for (int i11 = 1; i11 < i10; i11++) {
            char c10 = cArr[i11];
            if (c10 < StringOpsKt.getESCAPE_MARKERS().length && StringOpsKt.getESCAPE_MARKERS()[c10] != 0) {
                a(i11, text);
                return;
            }
        }
        cArr[i10] = '\"';
        d(cArr, length + 2);
        c();
    }
}
