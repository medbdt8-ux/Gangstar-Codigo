package io.odeeo.internal.s0;

import androidx.annotation.Nullable;
import com.applovin.shadow.okio.Utf8;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f74988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74990c;

    public x() {
        this.f74988a = g0.f74886f;
    }

    public int bytesLeft() {
        return this.f74990c - this.f74989b;
    }

    public int capacity() {
        return this.f74988a.length;
    }

    public void ensureCapacity(int i10) {
        if (i10 > capacity()) {
            this.f74988a = Arrays.copyOf(this.f74988a, i10);
        }
    }

    public byte[] getData() {
        return this.f74988a;
    }

    public int getPosition() {
        return this.f74989b;
    }

    public int limit() {
        return this.f74990c;
    }

    public char peekChar() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        return (char) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.f74988a[this.f74989b] & 255;
    }

    public void readBytes(w wVar, int i10) {
        readBytes(wVar.f74984a, 0, i10);
        wVar.setPosition(0);
    }

    @Nullable
    public String readDelimiterTerminatedString(char c10) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i10 = this.f74989b;
        while (i10 < this.f74990c && this.f74988a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f74988a;
        int i11 = this.f74989b;
        String strFromUtf8Bytes = g0.fromUtf8Bytes(bArr, i11, i10 - i11);
        this.f74989b = i10;
        if (i10 < this.f74990c) {
            this.f74989b = i10 + 1;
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
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
        int i12 = i10 + 3;
        int i13 = i11 | ((bArr[i10 + 2] & 255) << 8);
        this.f74989b = i10 + 4;
        return (bArr[i12] & 255) | i13;
    }

    public int readInt24() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 2;
        int i12 = ((bArr[i10 + 1] & 255) << 8) | (((bArr[i10] & 255) << 24) >> 8);
        this.f74989b = i10 + 3;
        return (bArr[i11] & 255) | i12;
    }

    @Nullable
    public String readLine() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i10 = this.f74989b;
        while (i10 < this.f74990c && !g0.isLinebreak(this.f74988a[i10])) {
            i10++;
        }
        int i11 = this.f74989b;
        if (i10 - i11 >= 3) {
            byte[] bArr = this.f74988a;
            if (bArr[i11] == -17 && bArr[i11 + 1] == -69 && bArr[i11 + 2] == -65) {
                this.f74989b = i11 + 3;
            }
        }
        byte[] bArr2 = this.f74988a;
        int i12 = this.f74989b;
        String strFromUtf8Bytes = g0.fromUtf8Bytes(bArr2, i12, i10 - i12);
        this.f74989b = i10;
        int i13 = this.f74990c;
        if (i10 == i13) {
            return strFromUtf8Bytes;
        }
        byte[] bArr3 = this.f74988a;
        if (bArr3[i10] == 13) {
            int i14 = i10 + 1;
            this.f74989b = i14;
            if (i14 == i13) {
                return strFromUtf8Bytes;
            }
        }
        int i15 = this.f74989b;
        if (bArr3[i15] == 10) {
            this.f74989b = i15 + 1;
        }
        return strFromUtf8Bytes;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
        int i12 = i10 + 3;
        int i13 = i11 | ((bArr[i10 + 2] & 255) << 16);
        this.f74989b = i10 + 4;
        return ((bArr[i12] & 255) << 24) | i13;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 2;
        int i12 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
        this.f74989b = i10 + 3;
        return ((bArr[i11] & 255) << 16) | i12;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 7;
        long j10 = (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        this.f74989b = i10 + 8;
        return ((((long) bArr[i11]) & 255) << 56) | j10;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f74989b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 3;
        long j10 = (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16);
        this.f74989b = i10 + 4;
        return ((((long) bArr[i11]) & 255) << 24) | j10;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 2;
        int i12 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
        this.f74989b = i10 + 3;
        return ((bArr[i11] & 255) << 16) | i12;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException("Top bit not zero: " + littleEndianInt);
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        this.f74989b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public long readLong() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        this.f74989b = i10 + 8;
        return (((long) bArr[i11]) & 255) | j10;
    }

    public String readNullTerminatedString(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f74989b;
        int i12 = (i11 + i10) - 1;
        String strFromUtf8Bytes = g0.fromUtf8Bytes(this.f74988a, i11, (i12 >= this.f74990c || this.f74988a[i12] != 0) ? i10 : i10 - 1);
        this.f74989b += i10;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f74989b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String readString(int i10) {
        return readString(i10, io.odeeo.internal.v0.e.f75454c);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        this.f74989b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = (bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8);
        this.f74989b = i10 + 4;
        return i11;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 3;
        long j10 = ((((long) bArr[i10]) & 255) << 24) | ((((long) bArr[i10 + 1]) & 255) << 16) | ((((long) bArr[i10 + 2]) & 255) << 8);
        this.f74989b = i10 + 4;
        return (((long) bArr[i11]) & 255) | j10;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 2;
        int i12 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
        this.f74989b = i10 + 3;
        return (bArr[i11] & 255) | i12;
    }

    public int readUnsignedIntToInt() {
        int i10 = readInt();
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalStateException("Top bit not zero: " + i10);
    }

    public long readUnsignedLongToLong() {
        long j10 = readLong();
        if (j10 >= 0) {
            return j10;
        }
        throw new IllegalStateException("Top bit not zero: " + j10);
    }

    public int readUnsignedShort() {
        byte[] bArr = this.f74988a;
        int i10 = this.f74989b;
        int i11 = i10 + 1;
        int i12 = (bArr[i10] & 255) << 8;
        this.f74989b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public long readUtf8EncodedLong() {
        int i10;
        int i11;
        long j10 = this.f74988a[this.f74989b];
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
            byte b10 = this.f74988a[this.f74989b + i10];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & Utf8.REPLACEMENT_BYTE));
        }
        this.f74989b += i11;
        return j10;
    }

    public void reset(int i10) {
        reset(capacity() < i10 ? new byte[i10] : this.f74988a, i10);
    }

    public void setLimit(int i10) {
        a.checkArgument(i10 >= 0 && i10 <= this.f74988a.length);
        this.f74990c = i10;
    }

    public void setPosition(int i10) {
        a.checkArgument(i10 >= 0 && i10 <= this.f74990c);
        this.f74989b = i10;
    }

    public void skipBytes(int i10) {
        setPosition(this.f74989b + i10);
    }

    public String readString(int i10, Charset charset) {
        String str = new String(this.f74988a, this.f74989b, i10, charset);
        this.f74989b += i10;
        return str;
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public x(int i10) {
        this.f74988a = new byte[i10];
        this.f74990c = i10;
    }

    public void readBytes(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f74988a, this.f74989b, bArr, i10, i11);
        this.f74989b += i11;
    }

    public void reset(byte[] bArr, int i10) {
        this.f74988a = bArr;
        this.f74990c = i10;
        this.f74989b = 0;
    }

    public void readBytes(ByteBuffer byteBuffer, int i10) {
        byteBuffer.put(this.f74988a, this.f74989b, i10);
        this.f74989b += i10;
    }

    public x(byte[] bArr) {
        this.f74988a = bArr;
        this.f74990c = bArr.length;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public x(byte[] bArr, int i10) {
        this.f74988a = bArr;
        this.f74990c = i10;
    }
}
