package com.fyber.inneractive.sdk.player.exoplayer2.source.chunk;

import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.h;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.k;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.z;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f17763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f17765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f17769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f17770h;

    public a(int i10, int i11, long j10, long j11, o oVar, h hVar, k kVar, Object obj) {
        hVar.getClass();
        this.f17770h = hVar;
        this.f17763a = kVar;
        this.f17764b = i10;
        this.f17765c = oVar;
        this.f17766d = i11;
        this.f17767e = obj;
        this.f17768f = j10;
        this.f17769g = j11;
    }

    public abstract long c();
}
