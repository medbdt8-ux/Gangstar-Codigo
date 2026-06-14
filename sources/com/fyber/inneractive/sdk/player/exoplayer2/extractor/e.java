package com.fyber.inneractive.sdk.player.exoplayer2.extractor;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16693l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o f16698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16699r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16682a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f16683b = new int[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f16684c = new long[1000];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f16687f = new long[1000];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f16686e = new int[1000];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f16685d = new int[1000];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[][] f16688g = new byte[1000][];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o[] f16689h = new com.fyber.inneractive.sdk.player.exoplayer2.o[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f16694m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f16695n = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16697p = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16696o = true;

    public final synchronized void a(long j10, int i10, long j11, int i11, byte[] bArr) {
        try {
            if (this.f16696o) {
                if ((i10 & 1) == 0) {
                    return;
                } else {
                    this.f16696o = false;
                }
            }
            if (this.f16697p) {
                throw new IllegalStateException();
            }
            b(j10);
            long[] jArr = this.f16687f;
            int i12 = this.f16693l;
            jArr[i12] = j10;
            long[] jArr2 = this.f16684c;
            jArr2[i12] = j11;
            this.f16685d[i12] = i11;
            this.f16686e[i12] = i10;
            this.f16688g[i12] = bArr;
            this.f16689h[i12] = this.f16698q;
            this.f16683b[i12] = this.f16699r;
            int i13 = this.f16690i + 1;
            this.f16690i = i13;
            int i14 = this.f16682a;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                int[] iArr = new int[i15];
                long[] jArr3 = new long[i15];
                long[] jArr4 = new long[i15];
                int[] iArr2 = new int[i15];
                int[] iArr3 = new int[i15];
                byte[][] bArr2 = new byte[i15][];
                com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = new com.fyber.inneractive.sdk.player.exoplayer2.o[i15];
                int i16 = this.f16692k;
                int i17 = i14 - i16;
                System.arraycopy(jArr2, i16, jArr3, 0, i17);
                System.arraycopy(this.f16687f, this.f16692k, jArr4, 0, i17);
                System.arraycopy(this.f16686e, this.f16692k, iArr2, 0, i17);
                System.arraycopy(this.f16685d, this.f16692k, iArr3, 0, i17);
                System.arraycopy(this.f16688g, this.f16692k, bArr2, 0, i17);
                System.arraycopy(this.f16689h, this.f16692k, oVarArr, 0, i17);
                System.arraycopy(this.f16683b, this.f16692k, iArr, 0, i17);
                int i18 = this.f16692k;
                System.arraycopy(this.f16684c, 0, jArr3, i17, i18);
                System.arraycopy(this.f16687f, 0, jArr4, i17, i18);
                System.arraycopy(this.f16686e, 0, iArr2, i17, i18);
                System.arraycopy(this.f16685d, 0, iArr3, i17, i18);
                System.arraycopy(this.f16688g, 0, bArr2, i17, i18);
                System.arraycopy(this.f16689h, 0, oVarArr, i17, i18);
                System.arraycopy(this.f16683b, 0, iArr, i17, i18);
                this.f16684c = jArr3;
                this.f16687f = jArr4;
                this.f16686e = iArr2;
                this.f16685d = iArr3;
                this.f16688g = bArr2;
                this.f16689h = oVarArr;
                this.f16683b = iArr;
                this.f16692k = 0;
                int i19 = this.f16682a;
                this.f16693l = i19;
                this.f16690i = i19;
                this.f16682a = i15;
            } else {
                int i20 = i12 + 1;
                this.f16693l = i20;
                if (i20 == i14) {
                    this.f16693l = 0;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(long j10) {
        this.f16695n = Math.max(this.f16695n, j10);
    }

    public final synchronized boolean a(long j10) {
        try {
            if (this.f16694m >= j10) {
                return false;
            }
            int i10 = this.f16690i;
            while (i10 > 0 && this.f16687f[((this.f16692k + i10) - 1) % this.f16682a] >= j10) {
                i10--;
            }
            int i11 = this.f16691j;
            int i12 = this.f16690i;
            int i13 = (i11 + i12) - (i10 + i11);
            if (i13 < 0 || i13 > i12) {
                throw new IllegalArgumentException();
            }
            if (i13 != 0) {
                int i14 = i12 - i13;
                this.f16690i = i14;
                int i15 = this.f16693l;
                int i16 = this.f16682a;
                this.f16693l = ((i15 + i16) - i13) % i16;
                this.f16695n = Long.MIN_VALUE;
                for (int i17 = i14 - 1; i17 >= 0; i17--) {
                    int i18 = (this.f16692k + i17) % this.f16682a;
                    this.f16695n = Math.max(this.f16695n, this.f16687f[i18]);
                    if ((this.f16686e[i18] & 1) != 0) {
                        break;
                    }
                }
                long j11 = this.f16684c[this.f16693l];
            } else if (i11 != 0) {
                int i19 = this.f16693l;
                if (i19 == 0) {
                    i19 = this.f16682a;
                }
                int i20 = i19 - 1;
                long j12 = this.f16684c[i20];
                int i21 = this.f16685d[i20];
            }
            return true;
        } finally {
        }
    }
}
