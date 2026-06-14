package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
final class Murmur3_128HashFunction extends c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f27662a = new Murmur3_128HashFunction(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final j f27663b = new Murmur3_128HashFunction(Hashing.f27640a);
    private static final long serialVersionUID = 0;
    private final int seed;

    private static final class a extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f27664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f27665e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27666f;

        a(int i10) {
            super(16);
            long j10 = i10;
            this.f27664d = j10;
            this.f27665e = j10;
            this.f27666f = 0;
        }

        private void g(long j10, long j11) {
            long jI = i(j10) ^ this.f27664d;
            this.f27664d = jI;
            long jRotateLeft = Long.rotateLeft(jI, 27);
            long j12 = this.f27665e;
            this.f27664d = ((jRotateLeft + j12) * 5) + 1390208809;
            long j13 = j(j11) ^ j12;
            this.f27665e = j13;
            this.f27665e = ((Long.rotateLeft(j13, 31) + this.f27664d) * 5) + 944331445;
        }

        private static long h(long j10) {
            long j11 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
            long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
            return j12 ^ (j12 >>> 33);
        }

        private static long i(long j10) {
            return Long.rotateLeft(j10 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        private static long j(long j10) {
            return Long.rotateLeft(j10 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.f
        protected HashCode a() {
            long j10 = this.f27664d;
            int i10 = this.f27666f;
            long j11 = j10 ^ ((long) i10);
            long j12 = this.f27665e ^ ((long) i10);
            long j13 = j11 + j12;
            this.f27664d = j13;
            this.f27665e = j12 + j13;
            this.f27664d = h(j13);
            long jH = h(this.f27665e);
            long j14 = this.f27664d + jH;
            this.f27664d = j14;
            this.f27665e = jH + j14;
            return HashCode.c(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f27664d).putLong(this.f27665e).array());
        }

        @Override // com.google.common.hash.f
        protected void d(ByteBuffer byteBuffer) {
            g(byteBuffer.getLong(), byteBuffer.getLong());
            this.f27666f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.f
        protected void e(ByteBuffer byteBuffer) {
            long j10;
            long j11;
            long j12;
            long j13;
            long j14;
            long j15;
            long j16;
            this.f27666f += byteBuffer.remaining();
            long j17 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j10 = 0;
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 2:
                    j11 = 0;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 3:
                    j12 = 0;
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 4:
                    j13 = 0;
                    j12 = j13 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 5:
                    j14 = 0;
                    j13 = j14 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j12 = j13 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 6:
                    j15 = 0;
                    j14 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j15;
                    j13 = j14 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j12 = j13 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 7:
                    j15 = ((long) UnsignedBytes.toInt(byteBuffer.get(6))) << 48;
                    j14 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j15;
                    j13 = j14 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j12 = j13 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j11 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j12;
                    j10 = j11 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j16 = j10 ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 8:
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 9:
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 10:
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 11:
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 12:
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 13:
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 14:
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                case 15:
                    j17 = ((long) UnsignedBytes.toInt(byteBuffer.get(14))) << 48;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j17 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j17 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j16 = byteBuffer.getLong();
                    this.f27664d = i(j16) ^ this.f27664d;
                    this.f27665e ^= j(j17);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int i10) {
        this.seed = i10;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.seed + ")";
    }
}
