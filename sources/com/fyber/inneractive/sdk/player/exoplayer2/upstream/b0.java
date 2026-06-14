package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f17875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f17876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f17877c;

    public b0(String str) {
        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18094a;
        this.f17875a = Executors.newSingleThreadExecutor(new com.fyber.inneractive.sdk.player.exoplayer2.util.y(str));
    }

    public final boolean a() {
        return this.f17876b != null;
    }

    public final void b() throws IOException {
        IOException iOException = this.f17877c;
        if (iOException != null) {
            throw iOException;
        }
        y yVar = this.f17876b;
        if (yVar != null) {
            int i10 = yVar.f18025c;
            IOException iOException2 = yVar.f18027e;
            if (iOException2 != null && yVar.f18028f > i10) {
                throw iOException2;
            }
        }
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.source.k kVar) {
        y yVar = this.f17876b;
        if (yVar != null) {
            yVar.a(true);
        }
        if (kVar != null) {
            this.f17875a.execute(kVar);
        }
        this.f17875a.shutdown();
    }
}
