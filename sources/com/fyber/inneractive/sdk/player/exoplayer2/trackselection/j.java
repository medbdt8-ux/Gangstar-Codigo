package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.fyber.inneractive.sdk.player.exoplayer2.t;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f17869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f17870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t[] f17872d;

    public j(z zVar, h hVar, f fVar, t[] tVarArr) {
        this.f17869a = zVar;
        this.f17870b = hVar;
        this.f17871c = fVar;
        this.f17872d = tVarArr;
    }

    public final boolean a(j jVar, int i10) {
        return jVar != null && com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.f17870b.f17867b[i10], jVar.f17870b.f17867b[i10]) && com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.f17872d[i10], jVar.f17872d[i10]);
    }
}
