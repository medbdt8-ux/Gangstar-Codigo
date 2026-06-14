package com.ironsource;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class T2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f35787p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G1 f35788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f35790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<C3495g3> f35792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C3495g3 f35793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C3631o2 f35796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f35799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35802o;

    public T2() {
        this.f35788a = new G1();
        this.f35792e = new ArrayList<>();
    }

    public int a() {
        return this.f35789b;
    }

    public long b() {
        return this.f35790c;
    }

    public boolean c() {
        return this.f35791d;
    }

    public C3631o2 d() {
        return this.f35796i;
    }

    public long e() {
        return this.f35798k;
    }

    public int f() {
        return this.f35795h;
    }

    public G1 g() {
        return this.f35788a;
    }

    public int h() {
        return this.f35794g;
    }

    @NotNull
    public C3495g3 i() {
        for (C3495g3 c3495g3 : this.f35792e) {
            if (c3495g3.d()) {
                return c3495g3;
            }
        }
        C3495g3 c3495g32 = this.f35793f;
        return c3495g32 != null ? c3495g32 : new C3581l5();
    }

    public long j() {
        return this.f35802o;
    }

    public boolean k() {
        return this.f35797j;
    }

    public boolean l() {
        return this.f35799l;
    }

    public boolean m() {
        return this.f35801n;
    }

    public boolean n() {
        return this.f35800m;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.f35789b + ", bidderExclusive=" + this.f35791d + '}';
    }

    public void a(C3495g3 c3495g3) {
        if (c3495g3 != null) {
            this.f35792e.add(c3495g3);
            if (this.f35793f == null) {
                this.f35793f = c3495g3;
            } else if (c3495g3.a(0)) {
                this.f35793f = c3495g3;
            }
        }
    }

    public T2(int i10, long j10, boolean z10, G1 g12, int i11, C3631o2 c3631o2, int i12, boolean z11, long j11, boolean z12, boolean z13, boolean z14, long j12) {
        this.f35792e = new ArrayList<>();
        this.f35789b = i10;
        this.f35790c = j10;
        this.f35791d = z10;
        this.f35788a = g12;
        this.f35794g = i11;
        this.f35795h = i12;
        this.f35796i = c3631o2;
        this.f35797j = z11;
        this.f35798k = j11;
        this.f35799l = z12;
        this.f35800m = z13;
        this.f35801n = z14;
        this.f35802o = j12;
    }

    public C3495g3 a(String str) {
        for (C3495g3 c3495g3 : this.f35792e) {
            if (c3495g3.c().equals(str)) {
                return c3495g3;
            }
        }
        return null;
    }
}
