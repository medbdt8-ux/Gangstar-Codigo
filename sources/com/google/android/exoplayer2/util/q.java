package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.applovin.shadow.okio.Utf8;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f25350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25352c;

    public q() {
        this.f25350a = Util.f25292f;
    }

    public int bytesLeft() {
        return this.f25352c - this.f25351b;
    }

    public int capacity() {
        return this.f25350a.length;
    }

    public void ensureCapacity(int i10) {
        if (i10 > capacity()) {
            this.f25350a = Arrays.copyOf(this.f25350a, i10);
        }
    }

    public byte[] getData() {
        return this.f25350a;
    }

    public int getPosition() {
        return this.f25351b;
    }

    public int limit() {
        return this.f25352c;
    }

    public char peekChar() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        return (char) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.f25350a[this.f25351b] & 255;
    }

    public void readBytes(p pVar, int i10) {
        readBytes(pVar.f25346a, 0, i10);
        pVar.setPosition(0);
    }

    @Nullable
    public String readDelimiterTerminatedString(char c10) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i10 = this.f25351b;
        while (i10 < this.f25352c && this.f25350a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f25350a;
        int i11 = this.f25351b;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i11, i10 - i11);
        this.f25351b = i10;
        if (i10 < this.f25352c) {
            this.f25351b = i10 + 1;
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
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f25351b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f25351b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public int readInt24() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f25351b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    @Nullable
    public String readLine() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i10 = this.f25351b;
        while (i10 < this.f25352c && !Util.isLinebreak(this.f25350a[i10])) {
            i10++;
        }
        int i11 = this.f25351b;
        if (i10 - i11 >= 3) {
            byte[] bArr = this.f25350a;
            if (bArr[i11] == -17 && bArr[i11 + 1] == -69 && bArr[i11 + 2] == -65) {
                this.f25351b = i11 + 3;
            }
        }
        byte[] bArr2 = this.f25350a;
        int i12 = this.f25351b;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr2, i12, i10 - i12);
        this.f25351b = i10;
        int i13 = this.f25352c;
        if (i10 == i13) {
            return strFromUtf8Bytes;
        }
        byte[] bArr3 = this.f25350a;
        if (bArr3[i10] == 13) {
            int i14 = i10 + 1;
            this.f25351b = i14;
            if (i14 == i13) {
                return strFromUtf8Bytes;
            }
        }
        int i15 = this.f25351b;
        if (bArr3[i15] == 10) {
            this.f25351b = i15 + 1;
        }
        return strFromUtf8Bytes;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f25351b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f25351b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f25351b = i10 + 3;
        return ((bArr[i13] & 255) << 16) | i14;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f25351b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f25351b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f25351b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f25351b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f25351b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f25351b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f25351b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = bArr[i10] & 255;
        this.f25351b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f25351b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f25351b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f25351b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f25351b = i10 + 3;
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
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = bArr[i10] & 255;
        this.f25351b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public long readLong() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f25351b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f25351b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f25351b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f25351b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f25351b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f25351b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f25351b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public String readNullTerminatedString(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f25351b;
        int i12 = (i11 + i10) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.f25350a, i11, (i12 >= this.f25352c || this.f25350a[i12] != 0) ? i10 : i10 - 1);
        this.f25351b += i10;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f25351b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String readString(int i10) {
        return readString(i10, com.google.common.base.a.f26137c);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        this.f25351b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f25351b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f25351b = i10 + 4;
        return i13;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f25351b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f25351b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f25351b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f25351b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f25351b = i10 + 3;
        return (bArr[i13] & 255) | i14;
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
        byte[] bArr = this.f25350a;
        int i10 = this.f25351b;
        int i11 = i10 + 1;
        this.f25351b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f25351b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public long readUtf8EncodedLong() {
        int i10;
        int i11;
        long j10 = this.f25350a[this.f25351b];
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
            byte b10 = this.f25350a[this.f25351b + i10];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & Utf8.REPLACEMENT_BYTE));
        }
        this.f25351b += i11;
        return j10;
    }

    public void reset(int i10) {
        reset(capacity() < i10 ? new byte[i10] : this.f25350a, i10);
    }

    public void setLimit(int i10) {
        Assertions.checkArgument(i10 >= 0 && i10 <= this.f25350a.length);
        this.f25352c = i10;
    }

    public void setPosition(int i10) {
        Assertions.checkArgument(i10 >= 0 && i10 <= this.f25352c);
        this.f25351b = i10;
    }

    public void skipBytes(int i10) {
        setPosition(this.f25351b + i10);
    }

    public String readString(int i10, Charset charset) {
        String str = new String(this.f25350a, this.f25351b, i10, charset);
        this.f25351b += i10;
        return str;
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public q(int i10) {
        this.f25350a = new byte[i10];
        this.f25352c = i10;
    }

    public void readBytes(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f25350a, this.f25351b, bArr, i10, i11);
        this.f25351b += i11;
    }

    public void reset(byte[] bArr, int i10) {
        this.f25350a = bArr;
        this.f25352c = i10;
        this.f25351b = 0;
    }

    public void readBytes(ByteBuffer byteBuffer, int i10) {
        byteBuffer.put(this.f25350a, this.f25351b, i10);
        this.f25351b += i10;
    }

    public q(byte[] bArr) {
        this.f25350a = bArr;
        this.f25352c = bArr.length;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public q(byte[] bArr, int i10) {
        this.f25350a = bArr;
        this.f25352c = i10;
    }
}
