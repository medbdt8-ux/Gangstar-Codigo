package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f18011c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f18009a = new w();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18012d = 2000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18013e = 2000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18014f = true;

    public q(String str, m mVar) {
        this.f18010b = str;
        this.f18011c = mVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.g
    public final h a() {
        return new p(this.f18010b, this.f18011c, this.f18012d, this.f18013e, this.f18014f, this.f18009a);
    }
}
