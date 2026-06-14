package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f17991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f17992c;

    public o(Context context, m mVar, q qVar) {
        this.f17990a = context.getApplicationContext();
        this.f17991b = mVar;
        this.f17992c = qVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.g
    public final h a() {
        return new n(this.f17990a, this.f17991b, this.f17992c.a());
    }
}
