package com.mbridge.msdk.config.component.load.downloader.core;

import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.config.component.load.downloader.database.c;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class g implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.database.c f40862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.b f40863c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile d f40866f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40861a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.database.b f40864d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f40865e = true;

    class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f40867a;

        a(CountDownLatch countDownLatch) {
            this.f40867a = countDownLatch;
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.database.c.a
        public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
            synchronized (g.this.f40861a) {
                try {
                    if (g.this.f40865e) {
                        g.this.f40864d = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f40867a.countDown();
        }
    }

    private g(d dVar, com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar) {
        this.f40866f = dVar;
        this.f40863c = bVar;
        this.f40862b = cVar;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.m
    public com.mbridge.msdk.config.component.load.downloader.d run() {
        String strF = this.f40866f.f();
        if (this.f40866f.j() == com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            com.mbridge.msdk.config.component.load.downloader.d dVar = new com.mbridge.msdk.config.component.load.downloader.d();
            dVar.a(true);
            return dVar;
        }
        if (this.f40863c.c() == 0) {
            com.mbridge.msdk.config.component.load.downloader.d dVar2 = new com.mbridge.msdk.config.component.load.downloader.d();
            dVar2.b(true);
            return dVar2;
        }
        String strE = this.f40863c.e();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f40862b.a(strF, strE, new a(countDownLatch));
        try {
            try {
                countDownLatch.await(10L, TimeUnit.SECONDS);
                synchronized (this.f40861a) {
                    this.f40865e = false;
                }
            } catch (InterruptedException e10) {
                q0.a(IDownloadTask.TAG, e10.getMessage(), e10);
                countDownLatch.countDown();
                synchronized (this.f40861a) {
                    this.f40865e = false;
                }
            }
            com.mbridge.msdk.config.component.load.downloader.d dVarRun = k.a(this.f40866f, this.f40864d, this.f40862b, strF, this.f40863c).run();
            if (!com.mbridge.msdk.config.component.load.downloader.utils.a.a(dVarRun) || !dVarRun.c()) {
                if (this.f40863c != null) {
                    this.f40863c.a(false);
                }
                return n.a(this.f40866f, this.f40864d, this.f40862b, this.f40863c).run();
            }
            if (this.f40863c != null) {
                this.f40863c.a(true);
                this.f40863c.a(this.f40866f.l());
                this.f40863c.a(this.f40864d.d());
                this.f40863c.a(((this.f40866f.g() * 1.0f) / this.f40866f.l()) * 100.0f);
            }
            a(this.f40866f, this.f40863c);
            this.f40864d = com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40864d.c(), this.f40864d.e(), this.f40864d.b(), this.f40864d.i(), System.currentTimeMillis(), this.f40866f.l(), this.f40864d.a(), this.f40864d.f(), this.f40864d.d());
            this.f40862b.a(this.f40864d, this.f40863c.e());
            return dVarRun;
        } catch (Throwable th) {
            synchronized (this.f40861a) {
                this.f40865e = false;
                throw th;
            }
        }
    }

    static m a(d dVar, com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar) {
        return new g(dVar, bVar, cVar);
    }

    private void a(d dVar, com.mbridge.msdk.config.component.load.downloader.b bVar) {
        if (dVar.j() != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            long jG = this.f40866f.g();
            long jL = this.f40866f.l();
            dVar.a(bVar, new DownloadProgress(jG, jL, com.mbridge.msdk.config.component.load.downloader.utils.b.a(jL, jG)));
        }
    }
}
