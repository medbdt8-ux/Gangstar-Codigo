package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f27379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f27380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f27381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f27382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f27383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient long[] f27384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient float f27385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f27386h;

    class a extends Multisets.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27388b;

        a(int i10) {
            this.f27387a = s4.this.f27379a[i10];
            this.f27388b = i10;
        }

        void d() {
            int i10 = this.f27388b;
            if (i10 == -1 || i10 >= s4.this.y() || !Objects.equal(this.f27387a, s4.this.f27379a[this.f27388b])) {
                this.f27388b = s4.this.k(this.f27387a);
            }
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public int getCount() {
            d();
            int i10 = this.f27388b;
            if (i10 == -1) {
                return 0;
            }
            return s4.this.f27380b[i10];
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public Object getElement() {
            return this.f27387a;
        }

        public int setCount(int i10) {
            d();
            int i11 = this.f27388b;
            if (i11 == -1) {
                s4.this.put(this.f27387a, i10);
                return 0;
            }
            int[] iArr = s4.this.f27380b;
            int i12 = iArr[i11];
            iArr[i11] = i10;
            return i12;
        }
    }

    s4() {
        l(3, 1.0f);
    }

    static s4 a() {
        return new s4();
    }

    static s4 b(int i10) {
        return new s4(i10);
    }

    private static int f(long j10) {
        return (int) (j10 >>> 32);
    }

    private static int h(long j10) {
        return (int) j10;
    }

    private int j() {
        return this.f27383e.length - 1;
    }

    private static long[] o(int i10) {
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] p(int i10) {
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int s(Object obj, int i10) {
        int iJ = j() & i10;
        int i11 = this.f27383e[iJ];
        if (i11 == -1) {
            return 0;
        }
        int i12 = -1;
        while (true) {
            if (f(this.f27384f[i11]) == i10 && Objects.equal(obj, this.f27379a[i11])) {
                int i13 = this.f27380b[i11];
                if (i12 == -1) {
                    this.f27383e[iJ] = h(this.f27384f[i11]);
                } else {
                    long[] jArr = this.f27384f;
                    jArr[i12] = z(jArr[i12], h(jArr[i11]));
                }
                n(i11);
                this.f27381c--;
                this.f27382d++;
                return i13;
            }
            int iH = h(this.f27384f[i11]);
            if (iH == -1) {
                return 0;
            }
            i12 = i11;
            i11 = iH;
        }
    }

    private void v(int i10) {
        int length = this.f27384f.length;
        if (i10 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                u(iMax);
            }
        }
    }

    private void w(int i10) {
        if (this.f27383e.length >= 1073741824) {
            this.f27386h = Integer.MAX_VALUE;
            return;
        }
        int i11 = ((int) (i10 * this.f27385g)) + 1;
        int[] iArrP = p(i10);
        long[] jArr = this.f27384f;
        int length = iArrP.length - 1;
        for (int i12 = 0; i12 < this.f27381c; i12++) {
            int iF = f(jArr[i12]);
            int i13 = iF & length;
            int i14 = iArrP[i13];
            iArrP[i13] = i12;
            jArr[i12] = (((long) iF) << 32) | (((long) i14) & 4294967295L);
        }
        this.f27386h = i11;
        this.f27383e = iArrP;
    }

    private static long z(long j10, int i10) {
        return (j10 & (-4294967296L)) | (4294967295L & ((long) i10));
    }

    void c(int i10) {
        if (i10 > this.f27384f.length) {
            u(i10);
        }
        if (i10 >= this.f27386h) {
            w(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    public void clear() {
        this.f27382d++;
        Arrays.fill(this.f27379a, 0, this.f27381c, (Object) null);
        Arrays.fill(this.f27380b, 0, this.f27381c, 0);
        Arrays.fill(this.f27383e, -1);
        Arrays.fill(this.f27384f, -1L);
        this.f27381c = 0;
    }

    public boolean containsKey(Object obj) {
        return k(obj) != -1;
    }

    int d() {
        return this.f27381c == 0 ? -1 : 0;
    }

    q4.a e(int i10) {
        Preconditions.checkElementIndex(i10, this.f27381c);
        return new a(i10);
    }

    Object g(int i10) {
        Preconditions.checkElementIndex(i10, this.f27381c);
        return this.f27379a[i10];
    }

    public int get(Object obj) {
        int iK = k(obj);
        if (iK == -1) {
            return 0;
        }
        return this.f27380b[iK];
    }

    int i(int i10) {
        Preconditions.checkElementIndex(i10, this.f27381c);
        return this.f27380b[i10];
    }

    int k(Object obj) {
        int iD = s3.d(obj);
        int iH = this.f27383e[j() & iD];
        while (iH != -1) {
            long j10 = this.f27384f[iH];
            if (f(j10) == iD && Objects.equal(obj, this.f27379a[iH])) {
                return iH;
            }
            iH = h(j10);
        }
        return -1;
    }

    void l(int i10, float f10) {
        Preconditions.checkArgument(i10 >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(f10 > 0.0f, "Illegal load factor");
        int iA = s3.a(i10, f10);
        this.f27383e = p(iA);
        this.f27385g = f10;
        this.f27379a = new Object[i10];
        this.f27380b = new int[i10];
        this.f27384f = o(i10);
        this.f27386h = Math.max(1, (int) (iA * f10));
    }

    void m(int i10, Object obj, int i11, int i12) {
        this.f27384f[i10] = (((long) i12) << 32) | 4294967295L;
        this.f27379a[i10] = obj;
        this.f27380b[i10] = i11;
    }

    void n(int i10) {
        int iY = y() - 1;
        if (i10 >= iY) {
            this.f27379a[i10] = null;
            this.f27380b[i10] = 0;
            this.f27384f[i10] = -1;
            return;
        }
        Object[] objArr = this.f27379a;
        objArr[i10] = objArr[iY];
        int[] iArr = this.f27380b;
        iArr[i10] = iArr[iY];
        objArr[iY] = null;
        iArr[iY] = 0;
        long[] jArr = this.f27384f;
        long j10 = jArr[iY];
        jArr[i10] = j10;
        jArr[iY] = -1;
        int iF = f(j10) & j();
        int[] iArr2 = this.f27383e;
        int i11 = iArr2[iF];
        if (i11 == iY) {
            iArr2[iF] = i10;
            return;
        }
        while (true) {
            long j11 = this.f27384f[i11];
            int iH = h(j11);
            if (iH == iY) {
                this.f27384f[i11] = z(j11, i10);
                return;
            }
            i11 = iH;
        }
    }

    public int put(Object obj, int i10) {
        l2.d(i10, "count");
        long[] jArr = this.f27384f;
        Object[] objArr = this.f27379a;
        int[] iArr = this.f27380b;
        int iD = s3.d(obj);
        int iJ = j() & iD;
        int i11 = this.f27381c;
        int[] iArr2 = this.f27383e;
        int i12 = iArr2[iJ];
        if (i12 == -1) {
            iArr2[iJ] = i11;
        } else {
            while (true) {
                long j10 = jArr[i12];
                if (f(j10) == iD && Objects.equal(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return i13;
                }
                int iH = h(j10);
                if (iH == -1) {
                    jArr[i12] = z(j10, i11);
                    break;
                }
                i12 = iH;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i14 = i11 + 1;
        v(i14);
        m(i11, obj, i10, iD);
        this.f27381c = i14;
        if (i11 >= this.f27386h) {
            w(this.f27383e.length * 2);
        }
        this.f27382d++;
        return 0;
    }

    int q(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f27381c) {
            return i11;
        }
        return -1;
    }

    int r(int i10, int i11) {
        return i10 - 1;
    }

    public int remove(Object obj) {
        return s(obj, s3.d(obj));
    }

    int t(int i10) {
        return s(this.f27379a[i10], f(this.f27384f[i10]));
    }

    void u(int i10) {
        this.f27379a = Arrays.copyOf(this.f27379a, i10);
        this.f27380b = Arrays.copyOf(this.f27380b, i10);
        long[] jArr = this.f27384f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.f27384f = jArrCopyOf;
    }

    void x(int i10, int i11) {
        Preconditions.checkElementIndex(i10, this.f27381c);
        this.f27380b[i10] = i11;
    }

    int y() {
        return this.f27381c;
    }

    s4(s4 s4Var) {
        l(s4Var.y(), 1.0f);
        int iD = s4Var.d();
        while (iD != -1) {
            put(s4Var.g(iD), s4Var.i(iD));
            iD = s4Var.q(iD);
        }
    }

    s4(int i10) {
        this(i10, 1.0f);
    }

    s4(int i10, float f10) {
        l(i10, f10);
    }
}
