package com.fyber.inneractive.sdk.player.cache;

import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f16405a;

    public m(n nVar) {
        this.f16405a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10;
        File fileA = n.a(this.f16405a.f16407a, "fyb.vamp.vid.cache");
        if (fileA != null) {
            try {
                IAlog.a("VideoCache opening the cache in directory - %s", fileA);
                this.f16405a.f16408b = g.a(fileA, 52428800L);
                g gVar = this.f16405a.f16408b;
                gVar.getClass();
                IAlog.e("DiskLruCache delete cache", new Object[0]);
                gVar.close();
                l.a(gVar.f16382a);
                this.f16405a.f16408b = g.a(fileA, 52428800L);
                g gVar2 = this.f16405a.f16408b;
                synchronized (gVar2) {
                    j10 = gVar2.f16389h;
                }
                IAlog.a("VideoCache opened the cache in directory - %s current size is %d", fileA, Long.valueOf(j10));
                n nVar = this.f16405a;
                nVar.f16408b.f16393l = nVar;
                nVar.f16409c = true;
            } catch (Throwable th) {
                z.a("Failed to open cache directory", th.getMessage(), null, null);
                IAlog.a("Failed to open cache directory", th, new Object[0]);
            }
        }
    }
}
