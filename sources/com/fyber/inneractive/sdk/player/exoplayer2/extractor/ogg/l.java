package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f17282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j f17284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f17285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j f17291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17294m;

    public abstract long a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar);

    public void a(boolean z10) {
        if (z10) {
            this.f17291j = new j();
            this.f17287f = 0L;
            this.f17289h = 0;
        } else {
            this.f17289h = 1;
        }
        this.f17286e = -1L;
        this.f17288g = 0L;
    }

    public abstract boolean a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, long j10, j jVar);

    public void a(long j10) {
        this.f17288g = j10;
    }
}
