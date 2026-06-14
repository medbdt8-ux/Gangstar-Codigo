package com.mbridge.msdk.config.component.load.downloader.core;

import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.load.downloader.database.c f40886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f40887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.b f40888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.database.b f40889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.d f40890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream f40891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.resource.stream.a f40892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b0 f40893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f40894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f40895j;

    private n(d dVar, com.mbridge.msdk.config.component.load.downloader.database.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar, com.mbridge.msdk.config.component.load.downloader.b bVar2) {
        this.f40887b = dVar;
        this.f40889d = bVar;
        this.f40886a = cVar;
        this.f40888c = bVar2;
    }

    private boolean a(int i10, com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
        return i10 == 206;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01a7  */
    @Override // com.mbridge.msdk.config.component.load.downloader.core.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.mbridge.msdk.config.component.load.downloader.d run() {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.config.component.load.downloader.core.n.run():com.mbridge.msdk.config.component.load.downloader.d");
    }

    public static m a(d dVar, com.mbridge.msdk.config.component.load.downloader.database.b bVar, com.mbridge.msdk.config.component.load.downloader.database.c cVar, com.mbridge.msdk.config.component.load.downloader.b bVar2) {
        return new n(dVar, bVar, cVar, bVar2);
    }

    private com.mbridge.msdk.config.component.load.downloader.d a(String str, String str2, a0 a0Var, int i10) throws IllegalAccessException, IOException {
        com.mbridge.msdk.config.component.load.downloader.d dVar = new com.mbridge.msdk.config.component.load.downloader.d();
        boolean zA = a(i10, this.f40889d);
        boolean z10 = (a0Var == null || this.f40887b == null || i10 != 206 || a0Var.d() == null || this.f40887b.l() <= 0 || a0Var.d().k() == this.f40887b.l() - this.f40887b.g()) ? false : true;
        if (!zA && z10) {
            this.f40887b.a(0L);
            this.f40887b.b(0L);
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f40886a)) {
                this.f40886a.remove(str2, str);
            }
            this.f40889d = null;
            com.mbridge.msdk.config.component.load.downloader.resource.a.a().a(new File(this.f40888c.e()));
        }
        b0 b0VarD = a0Var.d();
        this.f40893h = b0VarD;
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(b0VarD)) {
            dVar.a(new IOException("response body is null"));
            this.f40887b.b(0L);
            this.f40887b.a(0L);
            return dVar;
        }
        long jK = this.f40893h.k();
        String strA = a0Var.a("Content-Type", "");
        this.f40894i = strA;
        this.f40887b.a(strA);
        if (jK <= 0) {
            dVar.a(new IOException("response content length is null"));
            return dVar;
        }
        if (this.f40887b.l() == 0) {
            this.f40887b.b(jK);
        }
        InputStream inputStreamD = this.f40893h.d();
        this.f40891f = inputStreamD;
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(inputStreamD)) {
            dVar.a(new IOException("response inputStream is null"));
            return dVar;
        }
        this.f40888c.a(this.f40887b.l());
        this.f40887b.c(this.f40888c);
        return a(str, str2);
    }

    private void a(String str, String str2, Exception exc) {
        try {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f40886a) && com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f40887b)) {
                if (!s0.a().a("r_f_s_d_e", true)) {
                    this.f40886a.remove(str2, str);
                    com.mbridge.msdk.config.component.load.downloader.resource.a.a().a(new File(str));
                }
                this.f40887b.a(0L);
                this.f40887b.b(0L);
            }
        } catch (Exception e10) {
            q0.b(IDownloadTask.TAG, e10.getMessage(), e10);
        }
        this.f40890e.a(exc);
    }

    private com.mbridge.msdk.config.component.load.downloader.d a(String str, String str2) throws IllegalAccessException, IOException {
        com.mbridge.msdk.config.component.load.downloader.d dVar;
        com.mbridge.msdk.config.component.load.downloader.d dVar2 = new com.mbridge.msdk.config.component.load.downloader.d();
        this.f40895j = System.currentTimeMillis();
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(this.f40889d)) {
            com.mbridge.msdk.config.component.load.downloader.database.b bVarA = com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40888c.d(), str, this.f40895j, 0L, System.currentTimeMillis(), this.f40887b.l(), this.f40894i, 0, "");
            this.f40889d = bVarA;
            this.f40886a.a(bVarA);
        } else {
            com.mbridge.msdk.config.component.load.downloader.database.b bVarA2 = com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40889d.c(), this.f40889d.e(), this.f40889d.b(), this.f40889d.i(), this.f40889d.h(), this.f40889d.g(), this.f40894i, 0, this.f40889d.d());
            this.f40889d = bVarA2;
            this.f40886a.a(bVarA2, str);
        }
        com.mbridge.msdk.config.component.load.downloader.resource.stream.a aVarB = com.mbridge.msdk.config.component.load.downloader.resource.a.a().b(new File(str));
        this.f40892g = aVarB;
        aVarB.seek(this.f40887b.g());
        byte[] bArr = new byte[l.c().a()];
        while (true) {
            int i10 = this.f40891f.read(bArr);
            if (i10 == -1) {
                dVar = dVar2;
                break;
            }
            this.f40892g.write(bArr, 0, i10);
            d dVar3 = this.f40887b;
            dVar3.a(dVar3.g() + ((long) i10));
            this.f40892g.flushAndSync();
            int iA = com.mbridge.msdk.config.component.load.downloader.utils.b.a(this.f40887b.l(), this.f40887b.g());
            dVar = dVar2;
            a(this.f40887b, this.f40888c, this.f40887b.g(), this.f40887b.l(), iA);
            if (this.f40888c.c() != 100 && iA >= this.f40888c.c()) {
                break;
            }
            if (this.f40887b.j() == com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
                dVar.a(true);
                break;
            }
            dVar2 = dVar;
        }
        l.c().b().a(str2, str, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40888c.d(), this.f40888c.e(), this.f40895j, System.currentTimeMillis(), 0L, this.f40887b.l(), this.f40894i, 0, ""));
        try {
            if (this.f40887b.j() != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED && this.f40887b.l() == this.f40887b.g()) {
                String strC = com.mbridge.msdk.config.component.common.file.a.c(this.f40888c.e());
                this.f40888c.a(strC);
                this.f40886a.a(com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f40888c.d(), this.f40888c.e(), this.f40895j, System.currentTimeMillis(), System.currentTimeMillis(), this.f40887b.l(), this.f40894i, 1, strC), this.f40888c.e());
            }
        } catch (Throwable th) {
            q0.b(IDownloadTask.TAG, th.getMessage(), th);
        }
        if (!dVar.b()) {
            dVar.b(true);
        }
        return dVar;
    }

    private void a(d dVar, com.mbridge.msdk.config.component.load.downloader.b bVar, long j10, long j11, int i10) {
        if (dVar.j() != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            if (bVar != null) {
                bVar.a(i10);
                bVar.a(j11);
            }
            dVar.a(bVar, new DownloadProgress(j10, j11, i10));
        }
    }
}
