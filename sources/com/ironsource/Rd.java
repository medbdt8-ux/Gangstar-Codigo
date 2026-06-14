package com.ironsource;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class Rd {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f35681o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<C3454dd> f35682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G1 f35683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f35692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C3454dd f35693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C3631o2 f35694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35695n;

    public Rd() {
        this.f35682a = new ArrayList<>();
        this.f35683b = new G1();
    }

    public void a(C3454dd c3454dd) {
        if (c3454dd != null) {
            this.f35682a.add(c3454dd);
            if (this.f35693l == null) {
                this.f35693l = c3454dd;
            } else if (c3454dd.a(0)) {
                this.f35693l = c3454dd;
            }
        }
    }

    public int b() {
        return this.f35688g;
    }

    public int c() {
        return this.f35687f;
    }

    public boolean d() {
        return this.f35695n;
    }

    public ArrayList<C3454dd> e() {
        return this.f35682a;
    }

    public boolean f() {
        return this.f35690i;
    }

    public int g() {
        return this.f35684c;
    }

    public int h() {
        return this.f35686e;
    }

    public long i() {
        return TimeUnit.SECONDS.toMillis(this.f35686e);
    }

    public boolean j() {
        return this.f35685d;
    }

    public C3631o2 k() {
        return this.f35694m;
    }

    public long l() {
        return this.f35689h;
    }

    public G1 m() {
        return this.f35683b;
    }

    public boolean n() {
        return this.f35692k;
    }

    public boolean o() {
        return this.f35691j;
    }

    public String toString() {
        return "RewardedVideoConfigurations{parallelLoad=" + this.f35684c + ", bidderExclusive=" + this.f35685d + '}';
    }

    public Rd(int i10, boolean z10, int i11, int i12, G1 g12, C3631o2 c3631o2, int i13, boolean z11, long j10, boolean z12, boolean z13, boolean z14) {
        this.f35682a = new ArrayList<>();
        this.f35684c = i10;
        this.f35685d = z10;
        this.f35686e = i11;
        this.f35683b = g12;
        this.f35687f = i12;
        this.f35694m = c3631o2;
        this.f35688g = i13;
        this.f35695n = z11;
        this.f35689h = j10;
        this.f35690i = z12;
        this.f35691j = z13;
        this.f35692k = z14;
    }

    public C3454dd a(String str) {
        for (C3454dd c3454dd : this.f35682a) {
            if (c3454dd.c().equals(str)) {
                return c3454dd;
            }
        }
        return null;
    }

    public C3454dd a() {
        for (C3454dd c3454dd : this.f35682a) {
            if (c3454dd.d()) {
                return c3454dd;
            }
        }
        return this.f35693l;
    }
}
