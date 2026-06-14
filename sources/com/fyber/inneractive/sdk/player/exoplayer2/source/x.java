package com.fyber.inneractive.sdk.player.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends com.fyber.inneractive.sdk.player.exoplayer2.x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f17839g = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17844f;

    public x(long j10, long j11, long j12, long j13, boolean z10, boolean z11) {
        this.f17840b = j10;
        this.f17841c = j11;
        this.f17842d = j12;
        this.f17843e = j13;
        this.f17844f = z11;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.x
    public final int a() {
        return 1;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.x
    public final int b() {
        return 1;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.x
    public final com.fyber.inneractive.sdk.player.exoplayer2.w a(int i10, com.fyber.inneractive.sdk.player.exoplayer2.w wVar, long j10) {
        if (i10 < 0 || i10 >= 1) {
            throw new IndexOutOfBoundsException();
        }
        long j11 = this.f17843e;
        boolean z10 = this.f17844f;
        if (z10) {
            j11 += j10;
            if (j11 > this.f17841c) {
                j11 = -9223372036854775807L;
            }
        }
        long j12 = this.f17841c;
        long j13 = this.f17842d;
        wVar.f18176a = null;
        wVar.f18177b = z10;
        wVar.f18180e = j11;
        wVar.f18181f = j12;
        wVar.f18178c = 0;
        wVar.f18179d = 0;
        wVar.f18182g = j13;
        return wVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.x
    public final com.fyber.inneractive.sdk.player.exoplayer2.v a(int i10, com.fyber.inneractive.sdk.player.exoplayer2.v vVar, boolean z10) {
        if (i10 >= 0 && i10 < 1) {
            Object obj = z10 ? f17839g : null;
            long j10 = this.f17840b;
            long j11 = -this.f17842d;
            vVar.f18102a = obj;
            vVar.f18103b = obj;
            vVar.f18104c = 0;
            vVar.f18105d = j10;
            vVar.f18106e = j11;
            return vVar;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.x
    public final int a(Object obj) {
        return f17839g.equals(obj) ? 0 : -1;
    }
}
