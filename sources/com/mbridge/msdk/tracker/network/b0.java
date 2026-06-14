package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f45725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45728d;

    public b0() {
        this.f45727c = 0;
        this.f45728d = "";
        this.f45725a = null;
    }

    void a(long j10) {
        this.f45726b = j10;
    }

    public abstract int d();

    public int g() {
        return this.f45727c;
    }

    public void a(int i10) {
        this.f45727c = i10;
    }

    public b0(q qVar) {
        this.f45727c = 0;
        this.f45728d = "";
        this.f45725a = qVar;
    }

    public b0(String str) {
        super(str);
        this.f45727c = 0;
        this.f45728d = "";
        this.f45725a = null;
    }

    public b0(Throwable th) {
        super(th);
        this.f45727c = 0;
        this.f45728d = "";
        this.f45725a = null;
    }
}
