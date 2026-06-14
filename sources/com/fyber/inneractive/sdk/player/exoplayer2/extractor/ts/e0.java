package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17386e;

    public e0(int i10, int i11, int i12) {
        String str;
        if (i10 != Integer.MIN_VALUE) {
            str = i10 + "/";
        } else {
            str = "";
        }
        this.f17382a = str;
        this.f17383b = i11;
        this.f17384c = i12;
        this.f17385d = Integer.MIN_VALUE;
    }

    public final void a() {
        int i10 = this.f17385d;
        this.f17385d = i10 == Integer.MIN_VALUE ? this.f17383b : i10 + this.f17384c;
        this.f17386e = this.f17382a + this.f17385d;
    }

    public final void b() {
        if (this.f17385d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }
}
