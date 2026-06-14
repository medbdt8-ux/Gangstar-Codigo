package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16859i;

    public c(String str, long j10, int i10, long j11, boolean z10, String str2, String str3, long j12, long j13) {
        this.f16851a = str;
        this.f16852b = j10;
        this.f16853c = i10;
        this.f16854d = j11;
        this.f16855e = z10;
        this.f16856f = str2;
        this.f16857g = str3;
        this.f16858h = j12;
        this.f16859i = j13;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l10 = (Long) obj;
        if (this.f16854d > l10.longValue()) {
            return 1;
        }
        return this.f16854d < l10.longValue() ? -1 : 0;
    }
}
