package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes7.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30770e = -1;

    d(int i10, int i11, int i12, int i13) {
        this.f30766a = i10;
        this.f30767b = i11;
        this.f30768c = i12;
        this.f30769d = i13;
    }

    int a() {
        return this.f30768c;
    }

    int b() {
        return this.f30767b;
    }

    int c() {
        return this.f30770e;
    }

    int d() {
        return this.f30766a;
    }

    int e() {
        return this.f30769d;
    }

    int f() {
        return this.f30767b - this.f30766a;
    }

    boolean g() {
        return h(this.f30770e);
    }

    boolean h(int i10) {
        return i10 != -1 && this.f30768c == (i10 % 3) * 3;
    }

    void i(int i10) {
        this.f30770e = i10;
    }

    void j() {
        this.f30770e = ((this.f30769d / 30) * 3) + (this.f30768c / 3);
    }

    public String toString() {
        return this.f30770e + "|" + this.f30769d;
    }
}
