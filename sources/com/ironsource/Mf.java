package com.ironsource;

/* JADX INFO: loaded from: classes7.dex */
public class Mf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f35345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f35346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f35347c;

    public long a() {
        return Math.max(0L, this.f35345a - System.currentTimeMillis());
    }

    public void b(long j10) {
        this.f35347c = j10;
        this.f35345a += j10 - this.f35346b;
    }

    public void c(long j10) {
        this.f35346b = j10;
        this.f35347c = 0L;
    }

    public void a(long j10) {
        this.f35345a = System.currentTimeMillis() + j10;
    }

    public void b() {
        this.f35345a = 0L;
        this.f35346b = 0L;
        this.f35347c = 0L;
    }
}
