package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f17946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f17947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f17948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.e f17949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f17950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f17951f;

    public d0(h hVar, Uri uri, c0 c0Var) {
        this.f17947b = hVar;
        this.f17946a = new k(uri, 0L, 0L, -1L, null, 1);
        this.f17948c = c0Var;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final boolean a() {
        return this.f17950e;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void b() {
        this.f17950e = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void load() {
        j jVar = new j(this.f17947b, this.f17946a);
        try {
            jVar.f17962a.a(jVar.f17963b);
            jVar.f17965d = true;
            this.f17949d = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.g) this.f17948c).a(this.f17947b.a(), jVar);
        } finally {
            this.f17951f = jVar.f17967f;
            com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(jVar);
        }
    }
}
