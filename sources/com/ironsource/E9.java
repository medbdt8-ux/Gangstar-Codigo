package com.ironsource;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class E9 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f34696n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<J9> f34697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G1 f34698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f34699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f34701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f34702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3631o2 f34703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f34706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f34707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f34708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private J9 f34709m;

    public E9() {
        this.f34697a = new ArrayList<>();
        this.f34698b = new G1();
        this.f34703g = new C3631o2();
    }

    public void a(J9 j92) {
        if (j92 != null) {
            this.f34697a.add(j92);
            if (this.f34709m == null) {
                this.f34709m = j92;
            } else if (j92.a(0)) {
                this.f34709m = j92;
            }
        }
    }

    public int b() {
        return this.f34702f;
    }

    public int c() {
        return this.f34699c;
    }

    public int d() {
        return this.f34701e;
    }

    public long e() {
        return TimeUnit.SECONDS.toMillis(this.f34701e);
    }

    public boolean f() {
        return this.f34700d;
    }

    public C3631o2 g() {
        return this.f34703g;
    }

    public long h() {
        return this.f34705i;
    }

    public G1 i() {
        return this.f34698b;
    }

    public boolean j() {
        return this.f34704h;
    }

    public boolean k() {
        return this.f34706j;
    }

    public boolean l() {
        return this.f34708l;
    }

    public boolean m() {
        return this.f34707k;
    }

    public String toString() {
        return "InterstitialConfigurations{parallelLoad=" + this.f34699c + ", bidderExclusive=" + this.f34700d + '}';
    }

    public E9(int i10, boolean z10, int i11, G1 g12, C3631o2 c3631o2, int i12, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        this.f34697a = new ArrayList<>();
        this.f34699c = i10;
        this.f34700d = z10;
        this.f34701e = i11;
        this.f34698b = g12;
        this.f34703g = c3631o2;
        this.f34706j = z12;
        this.f34707k = z13;
        this.f34702f = i12;
        this.f34704h = z11;
        this.f34705i = j10;
        this.f34708l = z14;
    }

    public J9 a(String str) {
        for (J9 j92 : this.f34697a) {
            if (j92.c().equals(str)) {
                return j92;
            }
        }
        return null;
    }

    public J9 a() {
        for (J9 j92 : this.f34697a) {
            if (j92.d()) {
                return j92;
            }
        }
        return this.f34709m;
    }
}
