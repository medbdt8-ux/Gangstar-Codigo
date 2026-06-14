package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3631o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f38536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f38544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f38545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<String> f38549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f38550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f38551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f38553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f38554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f38555t;

    public C3631o2() {
        this.f38537b = "";
        this.f38538c = "";
        this.f38539d = "";
        this.f38544i = 0L;
        this.f38545j = 0L;
        this.f38546k = 0L;
        this.f38547l = 0L;
        this.f38548m = true;
        this.f38549n = new ArrayList<>();
        this.f38542g = 0;
        this.f38550o = false;
        this.f38551p = false;
        this.f38552q = 1;
    }

    public String a() {
        return this.f38537b;
    }

    public long b() {
        return this.f38545j;
    }

    public int c() {
        return this.f38541f;
    }

    public int d() {
        return this.f38552q;
    }

    public boolean e() {
        return this.f38548m;
    }

    public ArrayList<String> f() {
        return this.f38549n;
    }

    public int g() {
        return this.f38540e;
    }

    public boolean h() {
        return this.f38536a;
    }

    public int i() {
        return this.f38542g;
    }

    public long j() {
        return this.f38546k;
    }

    public long k() {
        return this.f38544i;
    }

    public long l() {
        return this.f38547l;
    }

    public long m() {
        return this.f38543h;
    }

    public boolean n() {
        return this.f38555t;
    }

    public boolean o() {
        return this.f38550o;
    }

    public boolean p() {
        return this.f38551p;
    }

    public boolean q() {
        return this.f38554s;
    }

    public boolean r() {
        return this.f38553r;
    }

    public String a(boolean z10) {
        return z10 ? this.f38539d : this.f38538c;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f38549n.add(str);
    }

    C3631o2(String str, String str2, String str3, int i10, int i11, long j10, long j11, long j12, long j13, long j14, boolean z10, int i12, boolean z11, boolean z12, boolean z13, int i13, boolean z14, boolean z15, boolean z16) {
        this.f38537b = str;
        this.f38538c = str2;
        this.f38539d = str3;
        this.f38540e = i10;
        this.f38541f = i11;
        this.f38543h = j10;
        this.f38536a = z13;
        this.f38544i = j11;
        this.f38545j = j12;
        this.f38546k = j13;
        this.f38547l = j14;
        this.f38548m = z10;
        this.f38542g = i12;
        this.f38549n = new ArrayList<>();
        this.f38550o = z11;
        this.f38551p = z12;
        this.f38552q = i13;
        this.f38553r = z14;
        this.f38554s = z15;
        this.f38555t = z16;
    }
}
