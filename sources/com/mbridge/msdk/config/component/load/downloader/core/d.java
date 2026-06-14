package com.mbridge.msdk.config.component.load.downloader.core;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f40814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.b<T> f40815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.c f40816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f40817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f40818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Future f40819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, List<String>> f40820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.h f40821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f40822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40823j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.e f40826m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f40827n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f40829p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f40830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f40831r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f40824k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f40828o = 0;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40832a;

        a(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.f40832a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40821h != null) {
                    d.this.f40821h.a(this.f40832a);
                }
                d.this.b();
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.a f40835b;

        b(com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.a aVar) {
            this.f40834a = bVar;
            this.f40835b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40824k >= d.this.f40823j) {
                    d.this.a(com.mbridge.msdk.config.component.load.downloader.e.FAILED);
                    if (d.this.f40821h != null) {
                        d.this.f40821h.a(this.f40834a, this.f40835b);
                    }
                    d.this.b();
                    return;
                }
                d.this.a(com.mbridge.msdk.config.component.load.downloader.e.RETRY);
                d.this.f40824k++;
                d.this.a(0L);
                d.this.b(0L);
                com.mbridge.msdk.config.component.load.downloader.core.f.a().b(d.this);
                com.mbridge.msdk.config.component.load.downloader.core.f.a().a(d.this);
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DownloadProgress f40838b;

        c(com.mbridge.msdk.config.component.load.downloader.b bVar, DownloadProgress downloadProgress) {
            this.f40837a = bVar;
            this.f40838b = downloadProgress;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40821h != null) {
                    d.this.f40821h.a(this.f40837a, this.f40838b);
                }
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.core.d$d, reason: collision with other inner class name */
    class RunnableC0480d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40840a;

        RunnableC0480d(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.f40840a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40821h != null) {
                    d.this.f40821h.c(this.f40840a);
                }
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40842a;

        e(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.f40842a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40821h != null) {
                    d.this.f40821h.b(this.f40842a);
                }
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f40844a;

        f(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.f40844a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f40818e != null && !d.this.f40818e.isEmpty()) {
                    String str = (String) d.this.f40818e.get("responseHeaders");
                    if (!TextUtils.isEmpty(str)) {
                        this.f40844a.a("responseHeaders", str);
                    }
                }
                if (d.this.f40821h != null) {
                    d.this.f40821h.d(this.f40844a);
                }
                d.this.b();
            } catch (Exception e10) {
                q0.b("DownloadRequest", e10.getMessage());
            }
        }
    }

    d(com.mbridge.msdk.config.component.load.downloader.core.e<T> eVar) {
        this.f40820g = eVar.f40851f;
        this.f40816c = eVar.f40848c;
        this.f40822i = eVar.f40852g;
        this.f40814a = eVar.f40846a;
        this.f40829p = eVar.f40855j;
        this.f40815b = eVar.f40847b;
        this.f40831r = eVar.f40856k;
        this.f40821h = eVar.f40849d;
        this.f40823j = eVar.f40853h;
        this.f40827n = eVar.f40854i;
        this.f40818e = eVar.f40850e;
    }

    public String f() {
        com.mbridge.msdk.config.component.load.downloader.b<T> bVar = this.f40815b;
        if (bVar != null) {
            return bVar.d();
        }
        return null;
    }

    public long g() {
        return this.f40817d;
    }

    public long h() {
        return this.f40822i;
    }

    public int i() {
        return this.f40825l;
    }

    public com.mbridge.msdk.config.component.load.downloader.e j() {
        return this.f40826m;
    }

    public long k() {
        return this.f40827n;
    }

    public long l() {
        return this.f40828o;
    }

    public long m() {
        return this.f40831r;
    }

    public void n() {
        com.mbridge.msdk.config.component.load.downloader.core.f.a().a(this);
    }

    public void b(long j10) {
        this.f40828o = j10;
    }

    public long c() {
        return this.f40814a;
    }

    public com.mbridge.msdk.config.component.load.downloader.b<T> d() {
        return this.f40815b;
    }

    public com.mbridge.msdk.config.component.load.downloader.c e() {
        return this.f40816c;
    }

    public static d a(com.mbridge.msdk.config.component.load.downloader.core.e eVar) {
        return new d(eVar);
    }

    public void b(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        i.b().a().getDownloadResultTasks().execute(new a(bVar));
    }

    public void c(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        if (this.f40826m != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            i.b().a().getDownloadResultTasks().execute(new e(bVar));
        }
    }

    public void d(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        if (this.f40826m != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            i.b().a().getDownloadResultTasks().execute(new RunnableC0480d(bVar));
        }
    }

    public void e(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        if (this.f40826m != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            a(com.mbridge.msdk.config.component.load.downloader.e.COMPLETED);
            i.b().a().getDownloadResultTasks().execute(new f(bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a();
        com.mbridge.msdk.config.component.load.downloader.core.f.a().b(this);
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> bVar) {
        this.f40826m = com.mbridge.msdk.config.component.load.downloader.e.CANCELLED;
        Future future = this.f40819f;
        if (future != null) {
            future.cancel(false);
        }
    }

    public String a(String str, String str2) {
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(this.f40818e) || !this.f40818e.containsKey(str) || TextUtils.isEmpty(str)) {
            return str2;
        }
        String str3 = this.f40818e.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public void a(long j10) {
        this.f40817d = j10;
    }

    public void a(int i10) {
        this.f40825l = i10;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.e eVar) {
        this.f40826m = eVar;
    }

    public void a(String str) {
        this.f40830q = str;
    }

    private void a() {
        this.f40821h = null;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> bVar, com.mbridge.msdk.config.component.load.downloader.a aVar) {
        if (this.f40826m != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            a(com.mbridge.msdk.config.component.load.downloader.e.FAILED);
            i.b().a().getDownloadResultTasks().execute(new b(bVar, aVar));
        }
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> bVar, DownloadProgress downloadProgress) {
        if (this.f40826m != com.mbridge.msdk.config.component.load.downloader.e.CANCELLED) {
            i.b().a().getDownloadResultTasks().execute(new c(bVar, downloadProgress));
        }
    }

    public void a(Future future) {
        this.f40819f = future;
    }
}
