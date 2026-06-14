package com.mbridge.msdk.config.component.load.downloader.core;

import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mbridge.msdk.config.component.load.downloader.c f40869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d f40871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.b f40872d;

    h(d<?> dVar) {
        this.f40871c = dVar;
        this.f40869a = dVar.e();
        this.f40870b = dVar.i();
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.a(IDownloadTask.TAG, "开始下载任务");
        if (this.f40871c.j() != com.mbridge.msdk.config.component.load.downloader.e.RETRY) {
            this.f40871c.d(this.f40871c.d());
        }
        this.f40871c.a(com.mbridge.msdk.config.component.load.downloader.e.RUNNING);
        this.f40872d = this.f40871c.d();
        q0.a(IDownloadTask.TAG, "filePath ： " + this.f40872d.e());
        com.mbridge.msdk.config.component.load.downloader.d dVarRun = g.a(this.f40871c, this.f40872d, l.c().b()).run();
        if (dVarRun.c()) {
            this.f40871c.e(this.f40872d);
        } else if (dVarRun.a() != null) {
            this.f40871c.a(this.f40872d, dVarRun.a());
        } else if (dVarRun.b()) {
            this.f40871c.b(this.f40872d);
        }
    }
}
