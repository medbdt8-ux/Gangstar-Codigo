package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeSet f17918c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17919d;

    public h(int i10, String str, long j10) {
        this.f17916a = i10;
        this.f17917b = str;
        this.f17919d = j10;
    }

    public final m a(long j10) {
        m mVar = new m(this.f17917b, j10, -1L, -9223372036854775807L, null);
        m mVar2 = (m) this.f17918c.floor(mVar);
        if (mVar2 != null && mVar2.f17911b + mVar2.f17912c > j10) {
            return mVar2;
        }
        m mVar3 = (m) this.f17918c.ceiling(mVar);
        return mVar3 == null ? new m(this.f17917b, j10, -1L, -9223372036854775807L, null) : new m(this.f17917b, j10, mVar3.f17911b - j10, -9223372036854775807L, null);
    }
}
