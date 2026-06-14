package io.bidmachine.media3.common.util;

import androidx.annotation.Nullable;
import com.applovin.shadow.okio.Utf8;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.Ints;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f58124d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f58125e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ImmutableSet f58126f = ImmutableSet.of(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f58127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58129c;

    public v() {
        this.f58127a = Util.f58031f;
    }

    private int a(Charset charset) {
        int i10;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f58128b;
        while (true) {
            int i12 = this.f58129c;
            if (i11 >= i12 - (i10 - 1)) {
                return i12;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && Util.isLinebreak(this.f58127a[i11])) {
                return i11;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f58127a;
                if (bArr[i11] == 0 && Util.isLinebreak(bArr[i11 + 1])) {
                    return i11;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f58127a;
                if (bArr2[i11 + 1] == 0 && Util.isLinebreak(bArr2[i11])) {
                    return i11;
                }
            }
            i11 += i10;
        }
    }

    private int b(Charset charset) {
        byte b10;
        byte b11;
        byte b12 = 1;
        if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && bytesLeft() >= 1) {
            b10 = this.f58127a[this.f58128b];
            b11 = 0;
        } else {
            if ((charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) && bytesLeft() >= 2) {
                byte[] bArr = this.f58127a;
                int i10 = this.f58128b;
                b11 = bArr[i10];
                b10 = bArr[i10 + 1];
            } else {
                if (!charset.equals(StandardCharsets.UTF_16LE) || bytesLeft() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f58127a;
                int i11 = this.f58128b;
                b11 = bArr2[i11 + 1];
                b10 = bArr2[i11];
            }
            b12 = 2;
        }
        return Ints.fromBytes(b11, b10, (byte) 0, b12);
    }

    private char c(Charset charset, char[] cArr) {
        int iB = b(charset);
        if (iB == 0) {
            return (char) 0;
        }
        char c10 = (char) (iB >> 16);
        if (!Chars.contains(cArr, c10)) {
            return (char) 0;
        }
        this.f58128b += iB & 65535;
        return c10;
    }

    private void d(Charset charset) {
        if (c(charset, f58124d) == '\r') {
            c(charset, f58125e);
        }
    }

    public int bytesLeft() {
        return this.f58129c - this.f58128b;
    }

    public int capacity() {
        return this.f58127a.length;
    }

    public void ensureCapacity(int i10) {
        if (i10 > capacity()) {
            this.f58127a = Arrays.copyOf(this.f58127a, i10);
        }
    }

    public byte[] getData() {
        return this.f58127a;
    }

    public int getPosition() {
        return this.f58128b;
    }

    public int limit() {
        return this.f58129c;
    }

    public char peekChar() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        return (char) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.f58127a[this.f58128b] & 255;
    }

    public void readBytes(u uVar, int i10) {
        readBytes(uVar.f58120a, 0, i10);
        uVar.setPosition(0);
    }

    @Nullable
    public String readDelimiterTerminatedString(char c10) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i10 = this.f58128b;
        while (i10 < this.f58129c && this.f58127a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f58127a;
        int i11 = this.f58128b;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i11, i10 - i11);
        this.f58128b = i10;
        if (i10 < this.f58129c) {
            this.f58128b = i10 + 1;
        }
        return strFromUtf8Bytes;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f58128b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f58128b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public int readInt24() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f58128b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    @Nullable
    public String readLine() {
        return readLine(StandardCharsets.UTF_8);
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f58128b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f58128b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f58128b = i10 + 3;
        return ((bArr[i13] & 255) << 16) | i14;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f58128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f58128b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f58128b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f58128b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f58128b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f58128b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f58128b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = bArr[i10] & 255;
        this.f58128b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f58128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f58128b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f58128b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f58128b = i10 + 3;
        return ((bArr[i13] & 255) << 16) | i14;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException("Top bit not zero: " + littleEndianInt);
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = bArr[i10] & 255;
        this.f58128b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public long readLong() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f58128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f58128b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f58128b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f58128b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f58128b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f58128b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f58128b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public String readNullTerminatedString(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f58128b;
        int i12 = (i11 + i10) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.f58127a, i11, (i12 >= this.f58129c || this.f58127a[i12] != 0) ? i10 : i10 - 1);
        this.f58128b += i10;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f58128b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String readString(int i10) {
        return readString(i10, StandardCharsets.UTF_8);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        this.f58128b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f58128b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f58128b = i10 + 4;
        return i13;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f58128b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f58128b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f58128b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f58128b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f58128b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public int readUnsignedIntToInt() {
        int i10 = readInt();
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalStateException("Top bit not zero: " + i10);
    }

    public int readUnsignedLeb128ToInt() {
        return Ints.checkedCast(readUnsignedLeb128ToLong());
    }

    public long readUnsignedLeb128ToLong() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f58128b == this.f58129c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long unsignedByte = readUnsignedByte();
            j10 |= (127 & unsignedByte) << (i10 * 7);
            if ((unsignedByte & 128) == 0) {
                break;
            }
        }
        return j10;
    }

    public long readUnsignedLongToLong() {
        long j10 = readLong();
        if (j10 >= 0) {
            return j10;
        }
        throw new IllegalStateException("Top bit not zero: " + j10);
    }

    public int readUnsignedShort() {
        byte[] bArr = this.f58127a;
        int i10 = this.f58128b;
        int i11 = i10 + 1;
        this.f58128b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f58128b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public long readUtf8EncodedLong() {
        int i10;
        int i11;
        long j10 = this.f58127a[this.f58128b];
        int i12 = 7;
        while (true) {
            if (i12 < 0) {
                break;
            }
            int i13 = 1 << i12;
            if ((((long) i13) & j10) != 0) {
                i12--;
            } else if (i12 < 6) {
                j10 &= (long) (i13 - 1);
                i11 = 7 - i12;
            } else if (i12 == 7) {
                i11 = 1;
            }
        }
        i11 = 0;
        if (i11 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j10);
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f58127a[this.f58128b + i10];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & Utf8.REPLACEMENT_BYTE));
        }
        this.f58128b += i11;
        return j10;
    }

    @Nullable
    public Charset readUtfCharsetFromBom() {
        if (bytesLeft() >= 3) {
            byte[] bArr = this.f58127a;
            int i10 = this.f58128b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f58128b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (bytesLeft() < 2) {
            return null;
        }
        byte[] bArr2 = this.f58127a;
        int i11 = this.f58128b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f58128b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f58128b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public void reset(int i10) {
        reset(capacity() < i10 ? new byte[i10] : this.f58127a, i10);
    }

    public void setLimit(int i10) {
        Assertions.checkArgument(i10 >= 0 && i10 <= this.f58127a.length);
        this.f58129c = i10;
    }

    public void setPosition(int i10) {
        Assertions.checkArgument(i10 >= 0 && i10 <= this.f58129c);
        this.f58128b = i10;
    }

    public void skipBytes(int i10) {
        setPosition(this.f58128b + i10);
    }

    public char peekChar(Charset charset) {
        Assertions.checkArgument(f58126f.contains(charset), "Unsupported charset: " + charset);
        return (char) (b(charset) >> 16);
    }

    @Nullable
    public String readLine(Charset charset) {
        Assertions.checkArgument(f58126f.contains(charset), "Unsupported charset: " + charset);
        if (bytesLeft() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            readUtfCharsetFromBom();
        }
        String string = readString(a(charset) - this.f58128b, charset);
        if (this.f58128b == this.f58129c) {
            return string;
        }
        d(charset);
        return string;
    }

    public String readString(int i10, Charset charset) {
        String str = new String(this.f58127a, this.f58128b, i10, charset);
        this.f58128b += i10;
        return str;
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public v(int i10) {
        this.f58127a = new byte[i10];
        this.f58129c = i10;
    }

    public void readBytes(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f58127a, this.f58128b, bArr, i10, i11);
        this.f58128b += i11;
    }

    public void reset(byte[] bArr, int i10) {
        this.f58127a = bArr;
        this.f58129c = i10;
        this.f58128b = 0;
    }

    public void readBytes(ByteBuffer byteBuffer, int i10) {
        byteBuffer.put(this.f58127a, this.f58128b, i10);
        this.f58128b += i10;
    }

    public v(byte[] bArr) {
        this.f58127a = bArr;
        this.f58129c = bArr.length;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public v(byte[] bArr, int i10) {
        this.f58127a = bArr;
        this.f58129c = i10;
    }
}
