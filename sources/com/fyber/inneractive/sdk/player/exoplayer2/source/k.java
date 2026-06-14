package com.fyber.inneractive.sdk.player.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f17785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f17786b;

    public k(p pVar, n nVar) {
        this.f17786b = pVar;
        this.f17785a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f17785a;
        if (nVar.f17801c != null) {
            nVar.f17801c = null;
        }
        int size = this.f17786b.f17818o.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17786b.f17818o.valueAt(i10)).b();
        }
    }
}
