package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes8.dex */
public class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45734d;

    public e() {
        this(2500, 1);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public long a() {
        return this.f45732b;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int b() {
        return this.f45731a;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int c() {
        return this.f45733c;
    }

    public e(int i10, int i11) {
        this(i10, 60000L, i11);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public boolean a(b0 b0Var) {
        int i10 = this.f45733c + 1;
        this.f45733c = i10;
        return i10 <= this.f45734d;
    }

    public e(int i10, long j10, int i11) {
        this.f45732b = j10;
        this.f45731a = i10;
        this.f45734d = i11;
    }
}
