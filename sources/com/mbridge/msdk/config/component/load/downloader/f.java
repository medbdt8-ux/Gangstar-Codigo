package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f40943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f40944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f40945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f40946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40949g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f40950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f40951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f40952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f40953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f40954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f40955f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f40956g;

        public b() {
            this(null);
        }

        public b(f fVar) {
            this.f40950a = 20000L;
            this.f40951b = 10L;
            this.f40952c = 20000L;
            this.f40953d = 20000L;
            this.f40954e = 64;
            this.f40955f = 20;
            this.f40956g = 10;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(fVar)) {
                this.f40952c = fVar.c();
                this.f40950a = fVar.a();
                this.f40954e = fVar.f();
                this.f40953d = fVar.d();
                this.f40955f = fVar.g();
                this.f40951b = fVar.b();
                this.f40956g = fVar.e();
            }
        }

        public f a() {
            return new f(this);
        }

        public b a(int i10) {
            this.f40956g = i10;
            return this;
        }
    }

    public long a() {
        return this.f40943a;
    }

    public long b() {
        return this.f40944b;
    }

    public long c() {
        return this.f40945c;
    }

    public long d() {
        return this.f40946d;
    }

    public int e() {
        return this.f40949g;
    }

    public int f() {
        return this.f40947e;
    }

    public int g() {
        return this.f40948f;
    }

    private f(b bVar) {
        this.f40943a = bVar.f40950a;
        this.f40945c = bVar.f40952c;
        this.f40946d = bVar.f40953d;
        this.f40947e = bVar.f40954e;
        this.f40948f = bVar.f40955f;
        this.f40944b = bVar.f40951b;
        this.f40949g = bVar.f40956g;
    }
}
