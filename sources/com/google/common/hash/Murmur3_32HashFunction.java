package com.google.common.hash;

import androidx.collection.ScatterMapKt;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes6.dex */
final class Murmur3_32HashFunction extends c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f27667a = new Murmur3_32HashFunction(0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final j f27668b = new Murmur3_32HashFunction(0, true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final j f27669e = new Murmur3_32HashFunction(Hashing.f27640a, true);
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;

    private static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f27670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f27671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27673d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f27674e = false;

        a(int i10) {
            this.f27670a = i10;
        }

        private void a(int i10, long j10) {
            long j11 = this.f27671b;
            int i11 = this.f27672c;
            long j12 = ((j10 & 4294967295L) << i11) | j11;
            this.f27671b = j12;
            int i12 = i11 + (i10 * 8);
            this.f27672c = i12;
            this.f27673d += i10;
            if (i12 >= 32) {
                this.f27670a = Murmur3_32HashFunction.m(this.f27670a, Murmur3_32HashFunction.n((int) j12));
                this.f27671b >>>= 32;
                this.f27672c -= 32;
            }
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k
        public HashCode hash() {
            Preconditions.checkState(!this.f27674e);
            this.f27674e = true;
            int iN = this.f27670a ^ Murmur3_32HashFunction.n((int) this.f27671b);
            this.f27670a = iN;
            return Murmur3_32HashFunction.k(iN, this.f27673d);
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putByte(byte b10) {
            a(1, b10 & 255);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putChar(char c10) {
            a(2, c10);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putInt(int i10) {
            a(4, i10);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putLong(long j10) {
            a(4, (int) j10);
            a(4, j10 >>> 32);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putString(CharSequence charSequence, Charset charset) {
            if (!StandardCharsets.UTF_8.equals(charset)) {
                return super.putString(charSequence, charset);
            }
            int length = charSequence.length();
            int i10 = 0;
            while (true) {
                int i11 = i10 + 4;
                if (i11 > length) {
                    break;
                }
                char cCharAt = charSequence.charAt(i10);
                char cCharAt2 = charSequence.charAt(i10 + 1);
                char cCharAt3 = charSequence.charAt(i10 + 2);
                char cCharAt4 = charSequence.charAt(i10 + 3);
                if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                    break;
                }
                a(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
                i10 = i11;
            }
            while (i10 < length) {
                char cCharAt5 = charSequence.charAt(i10);
                if (cCharAt5 < 128) {
                    a(1, cCharAt5);
                } else if (cCharAt5 < 2048) {
                    a(2, Murmur3_32HashFunction.i(cCharAt5));
                } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                    a(3, Murmur3_32HashFunction.h(cCharAt5));
                } else {
                    int iCodePointAt = Character.codePointAt(charSequence, i10);
                    if (iCodePointAt == cCharAt5) {
                        putBytes(charSequence.subSequence(i10, length).toString().getBytes(charset));
                        return this;
                    }
                    i10++;
                    a(4, Murmur3_32HashFunction.j(iCodePointAt));
                }
                i10++;
            }
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(byte[] bArr, int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (true) {
                int i13 = i12 + 4;
                if (i13 > i11) {
                    break;
                }
                a(4, Murmur3_32HashFunction.l(bArr, i12 + i10));
                i12 = i13;
            }
            while (i12 < i11) {
                putByte(bArr[i10 + i12]);
                i12++;
            }
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(ByteBuffer byteBuffer) {
            ByteOrder byteOrderOrder = byteBuffer.order();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            while (byteBuffer.remaining() >= 4) {
                putInt(byteBuffer.getInt());
            }
            while (byteBuffer.hasRemaining()) {
                putByte(byteBuffer.get());
            }
            byteBuffer.order(byteOrderOrder);
            return this;
        }
    }

    Murmur3_32HashFunction(int i10, boolean z10) {
        this.seed = i10;
        this.supplementaryPlaneFix = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long h(char c10) {
        return ((long) (c10 >>> '\f')) | 224 | ((long) ((((c10 >>> 6) & 63) | 128) << 8)) | ((long) (((c10 & '?') | 128) << 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long i(char c10) {
        return ((long) (c10 >>> 6)) | 192 | ((long) (((c10 & '?') | 128) << 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long j(int i10) {
        return ((long) (i10 >>> 18)) | 240 | ((((long) ((i10 >>> 12) & 63)) | 128) << 8) | ((((long) ((i10 >>> 6) & 63)) | 128) << 16) | ((((long) (i10 & 63)) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashCode k(int i10, int i11) {
        int i12 = i10 ^ i11;
        int i13 = (i12 ^ (i12 >>> 16)) * (-2048144789);
        int i14 = (i13 ^ (i13 >>> 13)) * (-1028477387);
        return HashCode.fromInt(i14 ^ (i14 >>> 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(byte[] bArr, int i10) {
        return Ints.fromBytes(bArr[i10 + 3], bArr[i10 + 2], bArr[i10 + 1], bArr[i10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i10, int i11) {
        return (Integer.rotateLeft(i10 ^ i11, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int i10) {
        return Integer.rotateLeft(i10 * ScatterMapKt.MurmurHashC1, 15) * 461845907;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return 32;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Murmur3_32HashFunction)) {
            return false;
        }
        Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
        return this.seed == murmur3_32HashFunction.seed && this.supplementaryPlaneFix == murmur3_32HashFunction.supplementaryPlaneFix;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashBytes(byte[] bArr, int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
        int iM = this.seed;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = i13 + 4;
            if (i14 > i11) {
                break;
            }
            iM = m(iM, n(l(bArr, i13 + i10)));
            i13 = i14;
        }
        int i15 = i13;
        int i16 = 0;
        while (i15 < i11) {
            i12 ^= UnsignedBytes.toInt(bArr[i10 + i15]) << i16;
            i15++;
            i16 += 8;
        }
        return k(n(i12) ^ iM, i11);
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashInt(int i10) {
        return k(m(this.seed, n(i10)), 4);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashLong(long j10) {
        return k(m(m(this.seed, n((int) j10)), n((int) (j10 >>> 32))), 8);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        if (!StandardCharsets.UTF_8.equals(charset)) {
            return hashBytes(charSequence.toString().getBytes(charset));
        }
        int length = charSequence.length();
        int iM = this.seed;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = i11 + 4;
            if (i13 > length) {
                break;
            }
            char cCharAt = charSequence.charAt(i11);
            char cCharAt2 = charSequence.charAt(i11 + 1);
            char cCharAt3 = charSequence.charAt(i11 + 2);
            char cCharAt4 = charSequence.charAt(i11 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            iM = m(iM, n((cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24)));
            i12 += 4;
            i11 = i13;
        }
        long jH = 0;
        while (i11 < length) {
            char cCharAt5 = charSequence.charAt(i11);
            if (cCharAt5 < 128) {
                jH |= ((long) cCharAt5) << i10;
                i10 += 8;
                i12++;
            } else if (cCharAt5 < 2048) {
                jH |= i(cCharAt5) << i10;
                i10 += 16;
                i12 += 2;
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                jH |= h(cCharAt5) << i10;
                i10 += 24;
                i12 += 3;
            } else {
                int iCodePointAt = Character.codePointAt(charSequence, i11);
                if (iCodePointAt == cCharAt5) {
                    return hashBytes(charSequence.toString().getBytes(charset));
                }
                i11++;
                jH |= j(iCodePointAt) << i10;
                if (this.supplementaryPlaneFix) {
                    i10 += 32;
                }
                i12 += 4;
            }
            if (i10 >= 32) {
                iM = m(iM, n((int) jH));
                jH >>>= 32;
                i10 -= 32;
            }
            i11++;
        }
        return k(n((int) jH) ^ iM, i12);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashUnencodedChars(CharSequence charSequence) {
        int iN = this.seed;
        for (int i10 = 1; i10 < charSequence.length(); i10 += 2) {
            iN = m(iN, n(charSequence.charAt(i10 - 1) | (charSequence.charAt(i10) << 16)));
        }
        if ((charSequence.length() & 1) == 1) {
            iN ^= n(charSequence.charAt(charSequence.length() - 1));
        }
        return k(iN, charSequence.length() * 2);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        return "Hashing.murmur3_32(" + this.seed + ")";
    }
}
