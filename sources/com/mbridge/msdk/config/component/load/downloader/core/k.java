package com.mbridge.msdk.config.component.load.downloader.core;

import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.load.downloader.database.c f40875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f40876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.load.downloader.database.b f40877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d<?> f40878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.b<?> f40879e;

    private k(d<?> dVar, com.mbridge.msdk.config.component.load.downloader.database.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar, String str, com.mbridge.msdk.config.component.load.downloader.b<?> bVar2) {
        this.f40878d = dVar;
        this.f40877c = bVar;
        this.f40875a = cVar;
        this.f40876b = str;
        this.f40879e = bVar2;
    }

    static m a(d<?> dVar, com.mbridge.msdk.config.component.load.downloader.database.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar, String str, com.mbridge.msdk.config.component.load.downloader.b<?> bVar2) {
        return new k(dVar, bVar, cVar, str, bVar2);
    }

    private void b(com.mbridge.msdk.config.component.load.downloader.d dVar, File file) {
        long length = file.length();
        long jLastModified = file.lastModified();
        this.f40878d.b(this.f40877c.g());
        this.f40878d.a(file.length());
        l.c().b().a(com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40877c.c(), file.getAbsolutePath(), this.f40877c.b(), this.f40877c.i(), jLastModified, this.f40877c.g(), this.f40877c.a(), this.f40877c.f(), this.f40877c.d()), this.f40879e.e());
        dVar.b(a(length));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.m
    public com.mbridge.msdk.config.component.load.downloader.d run() {
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(this.f40877c)) {
            return null;
        }
        com.mbridge.msdk.config.component.load.downloader.d dVar = new com.mbridge.msdk.config.component.load.downloader.d();
        File file = new File(this.f40879e.e());
        if (!com.mbridge.msdk.config.component.load.downloader.utils.a.b(file)) {
            this.f40878d.a(0L);
            this.f40875a.remove(this.f40876b);
            dVar.b(false);
            return dVar;
        }
        long jC = com.mbridge.msdk.config.component.load.downloader.resource.a.a().c(file);
        if (jC == this.f40877c.g()) {
            this.f40878d.b(this.f40877c.g());
            this.f40878d.a(jC);
            dVar.b(a(jC));
            return dVar;
        }
        boolean zA = a();
        q0.a(IDownloadTask.TAG, "数据库记录和文件大小不一致，是否以文件大小为基准进行断点续传： " + zA);
        if (zA) {
            b(dVar, file);
        } else {
            a(dVar, file);
        }
        return dVar;
    }

    private boolean a() {
        try {
            return Boolean.parseBoolean(this.f40878d.a("do_us_fi_re", Boolean.toString(true)));
        } catch (Exception unused) {
            q0.a(IDownloadTask.TAG, "类型转换错误： do_us_fi_re");
            return false;
        }
    }

    private void a(com.mbridge.msdk.config.component.load.downloader.d dVar, File file) {
        this.f40878d.a(0L);
        this.f40878d.b(0L);
        this.f40875a.remove(this.f40876b);
        com.mbridge.msdk.config.component.load.downloader.resource.a.a().a(file);
        dVar.b(false);
    }

    private boolean a(long j10) {
        return com.mbridge.msdk.config.component.load.downloader.utils.b.a(this.f40877c.g(), j10) >= this.f40879e.c();
    }
}
