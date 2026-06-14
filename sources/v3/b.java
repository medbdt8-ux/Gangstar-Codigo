package v3;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f82839f = new b(929, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f82840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f82841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f82842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f82843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f82844e;

    private b(int i10, int i11) {
        this.f82844e = i10;
        this.f82840a = new int[i10];
        this.f82841b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f82840a[i13] = i12;
            i12 = (i12 * i11) % i10;
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f82841b[this.f82840a[i14]] = i14;
        }
        this.f82842c = new c(this, new int[]{0});
        this.f82843d = new c(this, new int[]{1});
    }

    int a(int i10, int i11) {
        return (i10 + i11) % this.f82844e;
    }

    c b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f82842c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new c(this, iArr);
    }

    int c(int i10) {
        return this.f82840a[i10];
    }

    c d() {
        return this.f82843d;
    }

    int e() {
        return this.f82844e;
    }

    c f() {
        return this.f82842c;
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f82840a[(this.f82844e - this.f82841b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int h(int i10) {
        if (i10 != 0) {
            return this.f82841b[i10];
        }
        throw new IllegalArgumentException();
    }

    int i(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f82840a;
        int[] iArr2 = this.f82841b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f82844e - 1)];
    }

    int j(int i10, int i11) {
        int i12 = this.f82844e;
        return ((i10 + i12) - i11) % i12;
    }
}
