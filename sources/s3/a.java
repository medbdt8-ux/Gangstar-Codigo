package s3;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f82395h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f82396i = new a(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f82397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f82398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f82399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f82400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f82401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f82402o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f82403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f82404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f82405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f82406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f82407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f82408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f82409g;

    static {
        a aVar = new a(67, 64, 1);
        f82397j = aVar;
        f82398k = new a(19, 16, 1);
        f82399l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f82400m = aVar2;
        f82401n = aVar2;
        f82402o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f82408f = i10;
        this.f82407e = i11;
        this.f82409g = i12;
        this.f82403a = new int[i11];
        this.f82404b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f82403a[i14] = i13;
            i13 *= 2;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f82404b[this.f82403a[i15]] = i15;
        }
        this.f82405c = new b(this, new int[]{0});
        this.f82406d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f82405c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new b(this, iArr);
    }

    int c(int i10) {
        return this.f82403a[i10];
    }

    b d() {
        return this.f82406d;
    }

    b e() {
        return this.f82405c;
    }

    int f(int i10) {
        if (i10 != 0) {
            return this.f82403a[(this.f82407e - this.f82404b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f82404b[i10];
        }
        throw new IllegalArgumentException();
    }

    public int getGeneratorBase() {
        return this.f82409g;
    }

    public int getSize() {
        return this.f82407e;
    }

    int h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f82403a;
        int[] iArr2 = this.f82404b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f82407e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f82408f) + ',' + this.f82407e + ')';
    }
}
