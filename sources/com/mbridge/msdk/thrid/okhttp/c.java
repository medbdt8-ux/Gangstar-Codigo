package com.mbridge.msdk.thrid.okhttp;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f44943n = new a().b().a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f44944o = new a().c().a(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f44945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f44949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f44950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f44951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f44954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f44955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f44956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f44957m;

    private c(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f44945a = z10;
        this.f44946b = z11;
        this.f44947c = i10;
        this.f44948d = i11;
        this.f44949e = z12;
        this.f44950f = z13;
        this.f44951g = z14;
        this.f44952h = i12;
        this.f44953i = i13;
        this.f44954j = z15;
        this.f44955k = z16;
        this.f44956l = z17;
        this.f44957m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.mbridge.msdk.thrid.okhttp.c a(com.mbridge.msdk.thrid.okhttp.r r22) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.c.a(com.mbridge.msdk.thrid.okhttp.r):com.mbridge.msdk.thrid.okhttp.c");
    }

    public boolean b() {
        return this.f44949e;
    }

    public boolean c() {
        return this.f44950f;
    }

    public int d() {
        return this.f44947c;
    }

    public int e() {
        return this.f44952h;
    }

    public int f() {
        return this.f44953i;
    }

    public boolean g() {
        return this.f44951g;
    }

    public boolean h() {
        return this.f44945a;
    }

    public boolean i() {
        return this.f44946b;
    }

    public boolean j() {
        return this.f44954j;
    }

    public String toString() {
        String str = this.f44957m;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.f44957m = strA;
        return strA;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f44958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f44959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44960c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f44961d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f44962e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f44963f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f44964g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f44965h;

        public a a(int i10, TimeUnit timeUnit) {
            if (i10 >= 0) {
                long seconds = timeUnit.toSeconds(i10);
                this.f44961d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i10);
        }

        public a b() {
            this.f44958a = true;
            return this;
        }

        public a c() {
            this.f44963f = true;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    c(a aVar) {
        this.f44945a = aVar.f44958a;
        this.f44946b = aVar.f44959b;
        this.f44947c = aVar.f44960c;
        this.f44948d = -1;
        this.f44949e = false;
        this.f44950f = false;
        this.f44951g = false;
        this.f44952h = aVar.f44961d;
        this.f44953i = aVar.f44962e;
        this.f44954j = aVar.f44963f;
        this.f44955k = aVar.f44964g;
        this.f44956l = aVar.f44965h;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f44945a) {
            sb2.append("no-cache, ");
        }
        if (this.f44946b) {
            sb2.append("no-store, ");
        }
        if (this.f44947c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f44947c);
            sb2.append(", ");
        }
        if (this.f44948d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f44948d);
            sb2.append(", ");
        }
        if (this.f44949e) {
            sb2.append("private, ");
        }
        if (this.f44950f) {
            sb2.append("public, ");
        }
        if (this.f44951g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f44952h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f44952h);
            sb2.append(", ");
        }
        if (this.f44953i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f44953i);
            sb2.append(", ");
        }
        if (this.f44954j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f44955k) {
            sb2.append("no-transform, ");
        }
        if (this.f44956l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        return sb2.toString();
    }
}
