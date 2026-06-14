package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class SipHashFunction extends c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f27675a = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27677d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f27678k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f27679k1;

    private static final class a extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f27680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f27681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f27682f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f27683g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f27684h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f27685i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f27686j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f27687k;

        a(int i10, int i11, long j10, long j11) {
            super(8);
            this.f27686j = 0L;
            this.f27687k = 0L;
            this.f27680d = i10;
            this.f27681e = i11;
            this.f27682f = 8317987319222330741L ^ j10;
            this.f27683g = 7237128888997146477L ^ j11;
            this.f27684h = 7816392313619706465L ^ j10;
            this.f27685i = 8387220255154660723L ^ j11;
        }

        private void g(long j10) {
            this.f27685i ^= j10;
            h(this.f27680d);
            this.f27682f = j10 ^ this.f27682f;
        }

        private void h(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = this.f27682f;
                long j11 = this.f27683g;
                this.f27682f = j10 + j11;
                this.f27684h += this.f27685i;
                this.f27683g = Long.rotateLeft(j11, 13);
                long jRotateLeft = Long.rotateLeft(this.f27685i, 16);
                long j12 = this.f27683g;
                long j13 = this.f27682f;
                this.f27683g = j12 ^ j13;
                this.f27685i = jRotateLeft ^ this.f27684h;
                long jRotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.f27684h;
                long j15 = this.f27683g;
                this.f27684h = j14 + j15;
                this.f27682f = jRotateLeft2 + this.f27685i;
                this.f27683g = Long.rotateLeft(j15, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f27685i, 21);
                long j16 = this.f27683g;
                long j17 = this.f27684h;
                this.f27683g = j16 ^ j17;
                this.f27685i = jRotateLeft3 ^ this.f27682f;
                this.f27684h = Long.rotateLeft(j17, 32);
            }
        }

        @Override // com.google.common.hash.f
        protected HashCode a() {
            long j10 = this.f27687k ^ (this.f27686j << 56);
            this.f27687k = j10;
            g(j10);
            this.f27684h ^= 255;
            h(this.f27681e);
            return HashCode.fromLong(((this.f27682f ^ this.f27683g) ^ this.f27684h) ^ this.f27685i);
        }

        @Override // com.google.common.hash.f
        protected void d(ByteBuffer byteBuffer) {
            this.f27686j += 8;
            g(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.f
        protected void e(ByteBuffer byteBuffer) {
            this.f27686j += (long) byteBuffer.remaining();
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                this.f27687k ^= (((long) byteBuffer.get()) & 255) << i10;
                i10 += 8;
            }
        }
    }

    SipHashFunction(int i10, int i11, long j10, long j11) {
        Preconditions.checkArgument(i10 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i10);
        Preconditions.checkArgument(i11 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i11);
        this.f27676c = i10;
        this.f27677d = i11;
        this.f27678k0 = j10;
        this.f27679k1 = j11;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f27676c == sipHashFunction.f27676c && this.f27677d == sipHashFunction.f27677d && this.f27678k0 == sipHashFunction.f27678k0 && this.f27679k1 == sipHashFunction.f27679k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f27676c) ^ this.f27677d)) ^ this.f27678k0) ^ this.f27679k1);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        return new a(this.f27676c, this.f27677d, this.f27678k0, this.f27679k1);
    }

    public String toString() {
        return "Hashing.sipHash" + this.f27676c + "" + this.f27677d + "(" + this.f27678k0 + ", " + this.f27679k1 + ")";
    }
}
