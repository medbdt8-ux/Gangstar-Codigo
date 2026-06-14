package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f40136z = "NativeAdvancedLoadManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f40139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.advanced.middle.b f40140d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBNativeAdvancedView f40142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.setting.l f40143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<CampaignEx> f40144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CampaignEx f40145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f40149m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f40150n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40151o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f40152p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f40153q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f40154r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private H5DownLoadManager.ZipDownloadListener f40155s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private H5DownLoadManager.ZipDownloadListener f40156t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f40157u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40158v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f40159w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Handler f40160x = new e(Looper.getMainLooper());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Runnable f40161y = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f40141e = com.mbridge.msdk.foundation.controller.c.n().d();

    class a implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40163b;

        a(CampaignEx campaignEx, int i10) {
            this.f40162a = campaignEx;
            this.f40163b = i10;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            q0.a(b.f40136z, "zip 下载失败： " + str2 + " " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f40162a);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            messageObtain.obj = bundle;
            b.this.f40160x.sendMessage(messageObtain);
            b.this.a(this.f40162a, str2, false, str);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z10) {
            q0.a(b.f40136z, "zip 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.f40162a;
            messageObtain.arg1 = this.f40163b;
            b.this.f40160x.sendMessage(messageObtain);
            if (z10) {
                return;
            }
            b.this.a(this.f40162a, str, true, "");
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$b, reason: collision with other inner class name */
    class C0469b extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f40167c;

        C0469b(CampaignEx campaignEx, int i10, long j10) {
            this.f40165a = campaignEx;
            this.f40166b = i10;
            this.f40167c = j10;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i10) throws Throwable {
            super.a(webView, i10);
            q0.b("NativeAdvancedLoadManager", "=========readyState: " + i10);
            if (i10 != 1) {
                b.this.a(this.f40165a, "readyState 2", this.f40166b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40165a, b.this.f40137a, "readyState 2", this.f40167c, 3);
                return;
            }
            b.this.f40142f.setH5Ready(true);
            com.mbridge.msdk.advanced.common.c.a(b.this.f40138b + b.this.f40137a + this.f40165a.getRequestId(), true);
            b.this.h(this.f40165a, this.f40166b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40165a, b.this.f40137a, "", this.f40167c, 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            q0.b("NativeAdvancedLoadManager", "onPageFinished");
            if (!this.f40165a.isHasMBTplMark()) {
                b.this.f40142f.setH5Ready(true);
                q0.b("NativeAdvancedLoadManager", "=======onPageFinished OK");
                com.mbridge.msdk.advanced.common.c.a(b.this.f40138b + b.this.f40137a + this.f40165a.getRequestId(), true);
                b.this.h(this.f40165a, this.f40166b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40165a, b.this.f40137a, "", this.f40167c, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) throws Throwable {
            super.onReceivedError(webView, i10, str, str2);
            q0.b("NativeAdvancedLoadManager", "onReceivedError： " + i10 + "  " + str + "  " + str2);
            b.this.a(this.f40165a, str, this.f40166b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40165a, b.this.f40137a, "error code:" + i10 + str, this.f40167c, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws Throwable {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            q0.b("NativeAdvancedLoadManager", "onReceivedSslError: " + sslError.getPrimaryError());
            b.this.a(this.f40165a, "onReceivedSslError:" + sslError.getUrl(), this.f40166b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40165a, b.this.f40137a, "error url:" + sslError.getUrl(), this.f40167c, 3);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MBNativeAdvancedWebview f40169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40170b;

        c(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.f40169a = mBNativeAdvancedWebview;
            this.f40170b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f40169a.loadUrl(this.f40170b);
        }
    }

    class e extends Handler {
        e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) throws Throwable {
            Object obj;
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 1) {
                Object obj2 = message.obj;
                int i11 = message.arg1;
                if (obj2 == null || !(obj2 instanceof CampaignEx)) {
                    return;
                }
                CampaignEx campaignEx = (CampaignEx) obj2;
                b.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip()), campaignEx, i11);
                return;
            }
            if (i10 == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        int i12 = ((Bundle) obj3).getInt("type");
                        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i12 == 1 ? 880004 : i12 == 2 ? 880007 : i12 == 3 ? 880006 : 880024);
                        String string = ((Bundle) obj3).getString("msg");
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                        bVar.c(string);
                        bVar.a(campaignEx2);
                        b bVar2 = b.this;
                        bVar2.a(bVar, bVar2.f40150n, b.this.f40151o, campaignEx2);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880000);
                    bVar3.a((Throwable) e10);
                    b bVar4 = b.this;
                    bVar4.a(bVar3, bVar4.f40150n, b.this.f40151o, (CampaignEx) null);
                    return;
                }
            }
            if (i10 == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof CampaignEx)) {
                    return;
                }
                b bVar5 = b.this;
                bVar5.i((CampaignEx) obj4, bVar5.f40151o);
                return;
            }
            if (i10 != 4) {
                if (i10 == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                    if (b.this.f40142f != null) {
                        b.this.f40142f.setVideoReady(true);
                    }
                    b bVar6 = b.this;
                    bVar6.i((CampaignEx) obj, bVar6.f40151o);
                    return;
                }
                return;
            }
            Object obj5 = message.obj;
            if (obj5 == null || !(obj5 instanceof CampaignEx)) {
                return;
            }
            if (b.this.f40142f != null) {
                b.this.f40142f.setEndCardReady(true);
            }
            b bVar7 = b.this;
            bVar7.i((CampaignEx) obj5, bVar7.f40151o);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            b bVar2 = b.this;
            bVar2.a(bVar, bVar2.f40150n, b.this.f40151o, (CampaignEx) null);
        }
    }

    class g extends com.mbridge.msdk.advanced.request.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f40176e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f40177f;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Exception f40179a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f40180b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f40181c;

            a(Exception exc, int i10, CampaignUnit campaignUnit) {
                this.f40179a = exc;
                this.f40180b = i10;
                this.f40181c = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a((Throwable) this.f40179a);
                g gVar = g.this;
                b bVar2 = b.this;
                String str = gVar.f40176e;
                int i10 = this.f40180b;
                CampaignUnit campaignUnit = this.f40181c;
                bVar2.a(bVar, str, i10, (campaignUnit == null || campaignUnit.getAds() == null || this.f40181c.getAds().size() == 0) ? null : this.f40181c.getAds().get(0));
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$g$b, reason: collision with other inner class name */
        class RunnableC0470b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f40183a;

            RunnableC0470b(String str) {
                this.f40183a = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
                bVar.c(this.f40183a);
                g gVar = g.this;
                b.this.a(bVar, gVar.f40176e, gVar.f40177f, (CampaignEx) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i10, String str, int i11) {
            super(i10);
            this.f40176e = str;
            this.f40177f = i11;
        }

        @Override // com.mbridge.msdk.advanced.request.b
        public void a(CampaignUnit campaignUnit, int i10) throws Throwable {
            try {
                b bVar = b.this;
                bVar.a(campaignUnit, i10, bVar.f40137a, this.f40176e);
                b.this.f40159w = campaignUnit.getRequestId();
                b.this.f40144h = campaignUnit.getAds();
            } catch (Exception e10) {
                q0.b(b.f40136z, e10.getMessage());
                q0.c(b.f40136z, "onLoadCompaginSuccess 数据刚请求失败");
                if (b.this.f40160x != null) {
                    b.this.f40160x.post(new a(e10, i10, campaignUnit));
                }
                b.this.f();
            }
        }

        @Override // com.mbridge.msdk.advanced.request.b
        public void b(int i10, String str) {
            q0.b(b.f40136z, str);
            q0.c(b.f40136z, "onLoadCompaginFailed load failed errorCode:" + i10 + " msg:" + str);
            if (b.this.f40160x != null) {
                b.this.f40160x.post(new RunnableC0470b(str));
            }
            b.this.f();
        }
    }

    class h extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40185a;

        h(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.f40185a = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.advanced.report.a.a(str, cVar, this.f40185a, b.this.f40141e, null);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40187a;

        i(CampaignEx campaignEx) {
            this.f40187a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(b.this.f40141e)).d();
            y.a(b.this.f40141e, this.f40187a);
        }
    }

    class j implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40190b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.f40189a, jVar.f40190b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$j$b, reason: collision with other inner class name */
        class RunnableC0471b implements Runnable {
            RunnableC0471b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.f40189a, jVar.f40190b);
            }
        }

        j(CampaignEx campaignEx, int i10) {
            this.f40189a = campaignEx;
            this.f40190b = i10;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            q0.a(b.f40136z, "gifurl 下载失败： " + str2);
            if (b.this.f40160x != null) {
                b.this.f40160x.post(new RunnableC0471b());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            q0.a(b.f40136z, "giturl 下载成功： " + str);
            if (b.this.f40160x != null) {
                b.this.f40160x.post(new a());
            }
        }
    }

    class k implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40195b;

        k(CampaignEx campaignEx, int i10) {
            this.f40194a = campaignEx;
            this.f40195b = i10;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            q0.a(b.f40136z, "endcard 下载失败： " + str2);
            if (b.this.f40142f != null) {
                b.this.f40142f.setEndCardReady(false);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f40194a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            b.this.f40160x.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z10) {
            q0.a(b.f40136z, "endcard 下载成功： " + str);
            if (b.this.f40160x != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = this.f40194a;
                messageObtain.arg1 = this.f40195b;
                b.this.f40160x.sendMessage(messageObtain);
            }
        }
    }

    class l implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40198b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.f40197a, lVar.f40198b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$l$b, reason: collision with other inner class name */
        class RunnableC0472b implements Runnable {
            RunnableC0472b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.f40197a, lVar.f40198b);
            }
        }

        l(CampaignEx campaignEx, int i10) {
            this.f40197a = campaignEx;
            this.f40198b = i10;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            q0.a(b.f40136z, "image 下载失败： " + str2);
            if (b.this.f40160x != null) {
                b.this.f40160x.post(new RunnableC0472b());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            q0.a(b.f40136z, "image 下载成功： " + str);
            if (b.this.f40160x != null) {
                b.this.f40160x.post(new a());
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f40202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f40204c;

        m(File file, CampaignEx campaignEx, int i10) {
            this.f40202a = file;
            this.f40203b = campaignEx;
            this.f40204c = i10;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            b.this.a("file:////" + this.f40202a.getAbsolutePath(), this.f40203b, this.f40204c);
        }
    }

    public b(String str, String str2, long j10) {
        this.f40138b = str;
        this.f40137a = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(CampaignEx campaignEx, int i10) {
        if (!com.mbridge.msdk.advanced.manager.d.a(this.f40142f, campaignEx, this.f40138b, this.f40137a) || this.f40153q) {
            return;
        }
        b();
        com.mbridge.msdk.advanced.manager.d.a(campaignEx, this.f40137a);
        this.f40153q = true;
        com.mbridge.msdk.advanced.middle.b bVar = this.f40140d;
        if (bVar != null) {
            bVar.a(campaignEx, i10);
        }
    }

    private void j(CampaignEx campaignEx, int i10) throws Throwable {
        this.f40145i = campaignEx;
        if (com.mbridge.msdk.advanced.manager.d.a(this.f40142f, campaignEx, this.f40138b, this.f40137a)) {
            i(campaignEx, i10);
        } else {
            e(campaignEx, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f40158v = 0;
    }

    private void g() {
        try {
            int i10 = this.f40158v + 1;
            this.f40158v = i10;
            com.mbridge.msdk.setting.l lVar = this.f40143g;
            if (lVar == null || i10 > lVar.y()) {
                q0.c(f40136z, "onload 重置offset为0");
                this.f40158v = 0;
            }
            q0.c(f40136z, "onload 算出 下次的offset是:" + this.f40158v);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i10) {
        if (this.f40142f.isH5Ready()) {
            i(campaignEx, i10);
            com.mbridge.msdk.advanced.report.a.a(1, "", this.f40137a, campaignEx);
        }
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.f40144h);
    }

    public String d() {
        return this.f40159w;
    }

    public void e() {
        if (this.f40140d != null) {
            this.f40140d = null;
        }
        if (this.f40154r != null) {
            this.f40154r = null;
        }
        if (this.f40155s != null) {
            this.f40155s = null;
        }
    }

    private void c(CampaignEx campaignEx, int i10) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(campaignEx.getImageUrl(), new l(campaignEx, i10));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:79|3|(2:90|4)|(8:6|(1:8)|13|80|14|(6:16|94|17|(1:19)|24|25)|88|71)(1:29)|86|30|(1:32)|44|(1:53)(2:50|(1:52))|(3:55|88|71)(1:97)|(2:(0)|(1:93))) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bc, code lost:
    
        r5 = r4;
        r4 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[Catch: all -> 0x00b8, Exception -> 0x0131, TRY_ENTER, TryCatch #6 {Exception -> 0x0131, blocks: (B:42:0x00d6, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:50:0x00ec, B:52:0x00fe, B:53:0x0107, B:32:0x00b4), top: B:84:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0107 A[Catch: all -> 0x00b8, Exception -> 0x0131, TRY_LEAVE, TryCatch #6 {Exception -> 0x0131, blocks: (B:42:0x00d6, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:50:0x00ec, B:52:0x00fe, B:53:0x0107, B:32:0x00b4), top: B:84:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f A[Catch: IOException -> 0x0123, TRY_ENTER, TRY_LEAVE, TryCatch #10 {IOException -> 0x0123, blocks: (B:68:0x013d, B:55:0x011f), top: B:79:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(com.mbridge.msdk.foundation.entity.CampaignEx r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.b.d(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    private void f(CampaignEx campaignEx, int i10) {
        this.f40154r = new d(campaignEx);
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.f40141e, this.f40137a, copyOnWriteArrayList, 298, this.f40154r);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(298, this.f40137a, campaignEx.isBidCampaign())) {
            q0.a(f40136z, " load Video");
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.f40137a);
        } else {
            q0.a(f40136z, " load Video isReady true");
            this.f40142f.setVideoReady(true);
            i(campaignEx, i10);
        }
    }

    public void b(String str, int i10) throws Throwable {
        CampaignEx campaignExA;
        List<Integer> listC;
        this.f40153q = false;
        this.f40150n = str;
        this.f40151o = i10;
        this.f40145i = null;
        if (this.f40142f == null) {
            a(new com.mbridge.msdk.foundation.error.b(880030), str, i10, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f40142f, this.f40138b, this.f40137a, str, this.f40146j, false, false);
        } else {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f40142f, this.f40138b, this.f40137a, str, this.f40146j, false, true);
        }
        long timestamp = campaignExA != null ? campaignExA.getTimestamp() : 0L;
        com.mbridge.msdk.setting.l lVar = this.f40143g;
        if (lVar != null && lVar.t() == 1 && this.f40142f != null && campaignExA != null) {
            j(campaignExA, i10);
            return;
        }
        this.f40152p = false;
        com.mbridge.msdk.setting.l lVar2 = this.f40143g;
        if (lVar2 != null && (listC = lVar2.c()) != null && listC.size() > 0) {
            this.f40139c = listC.get(0).intValue() * 1000;
        } else {
            this.f40139c = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        }
        q0.a(f40136z, "开始从V3请求新的 offer，超时 ：" + this.f40139c);
        if (this.f40143g == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.f40139c);
            a(this.f40141e, str, i10);
        } else if (System.currentTimeMillis() - timestamp > this.f40143g.v() * 1000) {
            a(this.f40139c);
            a(this.f40141e, str, i10);
        } else {
            j(campaignExA, i10);
        }
    }

    class d implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f40172a;

        d(CampaignEx campaignEx) {
            this.f40172a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            q0.a(b.f40136z, "Video 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.f40172a;
            messageObtain.what = 5;
            b.this.f40160x.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            q0.a(b.f40136z, "Video 下载失败： " + str);
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f40172a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            b.this.f40160x.sendMessage(messageObtain);
        }
    }

    private void e(CampaignEx campaignEx, int i10) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f40142f;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            q0.a(f40136z, "开始下载zip： " + campaignEx.getAdZip());
            g(campaignEx, i10);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            q0.a(f40136z, "开始下载HTML： " + campaignEx.getAdHtml());
            d(campaignEx, i10);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            q0.a(f40136z, "开始下载Video： " + campaignEx.getVideoUrlEncode());
            f(campaignEx, i10);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            q0.a(f40136z, "开始下载image： " + campaignEx.getImageUrl());
            c(campaignEx, i10);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            q0.a(f40136z, "开始下载EndCard： " + campaignEx.getendcard_url());
            a(campaignEx, i10);
        }
        if (TextUtils.isEmpty(campaignEx.getGifUrl())) {
            return;
        }
        q0.a(f40136z, "开始下载gitUrl： " + campaignEx.getGifUrl());
        b(campaignEx, i10);
    }

    private void g(CampaignEx campaignEx, int i10) {
        String adZip;
        this.f40155s = new a(campaignEx, i10);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        if (campaignEx != null) {
            i = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            adZip = campaignEx.getAdZip();
        } else {
            adZip = "";
        }
        cVar.f(i);
        cVar.e(2);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, adZip, this.f40155s);
    }

    public void a(com.mbridge.msdk.setting.l lVar) {
        this.f40143g = lVar;
    }

    public void a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f40142f = mBNativeAdvancedView;
    }

    public void a(int i10) {
        this.f40146j = i10;
    }

    public void a(int i10, int i11) {
        this.f40149m = i10;
        this.f40148l = i11;
    }

    private void a(long j10) {
        this.f40160x.postDelayed(this.f40161y, j10);
    }

    private void a(Context context, String str, int i10) throws Throwable {
        try {
            if (context == null) {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i10, (CampaignEx) null);
                return;
            }
            if (a1.a(this.f40137a)) {
                a(new com.mbridge.msdk.foundation.error.b(880032), str, i10, (CampaignEx) null);
                return;
            }
            try {
                com.mbridge.msdk.advanced.manager.d.b(this.f40137a);
            } catch (Throwable th) {
                q0.b(f40136z, th.getMessage());
            }
            q0.c(f40136z, "load 开始准备请求参数");
            MBridgeIds mBridgeIds = new MBridgeIds(this.f40138b, this.f40137a);
            com.mbridge.msdk.advanced.request.f fVar = new com.mbridge.msdk.advanced.request.f();
            fVar.d(i10);
            fVar.c(this.f40158v);
            fVar.a(this.f40157u);
            fVar.b(this.f40149m);
            fVar.a(this.f40148l);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarB = com.mbridge.msdk.advanced.request.e.b(context, mBridgeIds, fVar);
            if (eVarB == null) {
                q0.c(f40136z, "load 请求参数为空 load失败");
                a(new com.mbridge.msdk.foundation.error.b(880001), str, i10, (CampaignEx) null);
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                eVarB.a("token", str);
            }
            String strD = v0.d(this.f40137a);
            if (!TextUtils.isEmpty(strD)) {
                eVarB.a("j", strD);
            }
            new com.mbridge.msdk.advanced.request.c(context).choiceV3OrV5BySetting(1, eVarB, a(str, i10), str, com.mbridge.msdk.foundation.same.c.a(this.f40139c, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
        } catch (Exception e10) {
            q0.b(f40136z, e10.getMessage());
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
            bVar.a((Throwable) e10);
            a(bVar, str, i10, (CampaignEx) null);
            f();
        }
    }

    private void b() {
        this.f40160x.removeCallbacks(this.f40161y);
    }

    private void b(CampaignEx campaignEx, int i10) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(campaignEx.getGifUrl(), new j(campaignEx, i10));
    }

    @NonNull
    private com.mbridge.msdk.advanced.request.b a(String str, int i10) {
        g gVar = new g(i10, str, i10);
        gVar.a(str);
        gVar.setUnitId(this.f40137a);
        gVar.setPlacementId(this.f40138b);
        gVar.setAdType(298);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i10, String str, String str2) throws Throwable {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", 298);
        if (!TextUtils.isEmpty(str2)) {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        }
        if (campaignUnit != null && campaignUnit.getAds() != null) {
            campaignUnit.setLocalRequestId(com.mbridge.msdk.foundation.same.report.metrics.d.b().a(i10 == 1, str2, eVar, campaignUnit.getAds().get(0), str).t());
        }
        List<CampaignEx> listA = a(campaignUnit);
        if (listA != null && listA.size() > 0) {
            g();
            q0.c(f40136z, "onload load成功 size:" + listA.size());
            CampaignEx campaignEx = listA.get(0);
            if (TextUtils.isEmpty(campaignEx.getAdZip()) && (TextUtils.isEmpty(campaignEx.getAdHtml()) || !campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
                campaignEx.setHasMBTplMark(false);
                campaignEx.setIsMraid(true);
            } else {
                campaignEx.setHasMBTplMark(true);
                campaignEx.setIsMraid(false);
            }
            j(campaignEx, i10);
            return;
        }
        q0.c(f40136z, "onload load失败 返回的compaign没有可以用的");
        a(new com.mbridge.msdk.foundation.error.b(880033), str2, i10, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setLocalRequestId(campaignUnit.getLocalRequestId());
        campaignEx.setCampaignUnitId(this.f40137a);
        a(campaignEx);
        this.f40157u = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (v0.c(campaignEx)) {
                campaignEx.setRtinsType(v0.c(this.f40141e, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.f40141e, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                v0.a(this.f40137a, campaignEx, com.mbridge.msdk.foundation.same.a.f42476x);
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f40141e, cVar, new h(campaignEx, aVar));
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new i(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.advanced.middle.b bVar) {
        this.f40140d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i10, CampaignEx campaignEx) throws Throwable {
        if (this.f40152p) {
            this.f40152p = false;
            a(bVar, i10, str);
        } else {
            if (bVar != null) {
                bVar.a(campaignEx);
            }
            a(bVar, i10, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i10, String str) throws Throwable {
        CampaignEx campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f40142f, this.f40138b, this.f40137a, str, this.f40146j, true, true);
        if (campaignExA != null) {
            q0.b(f40136z, "load failed cache ");
            j(campaignExA, i10);
        } else {
            a(bVar, i10, campaignExA);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i10, CampaignEx campaignEx) {
        if (this.f40153q) {
            return;
        }
        b();
        if (bVar != null) {
            q0.b(f40136z, "real failed: " + bVar.l());
        }
        this.f40153q = true;
        com.mbridge.msdk.advanced.middle.b bVar2 = this.f40140d;
        if (bVar2 != null) {
            bVar2.a(bVar, i10);
        }
    }

    private void a(CampaignEx campaignEx, int i10) {
        String str;
        this.f40156t = new k(campaignEx, i10);
        if (campaignEx != null) {
            i = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            str = campaignEx.getendcard_url();
        } else {
            str = "";
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        cVar.f(i);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, str, this.f40156t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i10) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f40142f;
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        com.mbridge.msdk.advanced.report.a.b(this.f40137a, campaignEx);
        com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(this.f40142f.getContext(), this.f40138b, this.f40137a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        bVar.a(arrayList);
        bVar.a(this.f40146j);
        bVar.b(this.f40147k);
        this.f40142f.setAdvancedNativeSignalCommunicationImpl(bVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MBNativeAdvancedWebview advancedNativeWebview = this.f40142f.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            a(campaignEx, "webview is null", i10);
            return;
        }
        if (advancedNativeWebview.isDestoryed()) {
            a(campaignEx, "webview is destroyed", i10);
            return;
        }
        advancedNativeWebview.setWebViewListener(new C0469b(campaignEx, i10, jCurrentTimeMillis));
        if (!advancedNativeWebview.isDestoryed()) {
            q0.b(f40136z, "=======开始渲染: " + str);
            Handler handler = this.f40160x;
            if (handler != null) {
                handler.post(new c(advancedNativeWebview, str));
                return;
            }
            return;
        }
        a(new com.mbridge.msdk.foundation.error.b(880031), this.f40150n, i10, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx, this.f40137a, "webview had destory", jCurrentTimeMillis, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, int i10) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.f40150n, i10, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(2, str, this.f40137a, campaignEx);
    }

    public String a(String str) {
        int iO;
        if (this.f40145i != null) {
            try {
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f40137a, this.f40145i.getId() + this.f40145i.getVideoUrlEncode() + this.f40145i.getBidToken());
                if (aVarA == null || (iO = aVarA.o()) != 5) {
                    return str;
                }
                String strP = aVarA.p();
                if (!new File(strP).exists()) {
                    return str;
                }
                q0.b(f40136z, "本地已下载完 拿本地播放地址：" + strP + " state：" + iO);
                return strP;
            } catch (Exception e10) {
                q0.b(f40136z, e10.getMessage());
                return str;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, boolean z10, String str2) {
        try {
            n nVar = new n();
            nVar.e(2);
            nVar.j("m_download_end");
            if (campaignEx != null) {
                nVar.b(campaignEx.isMraid() ? n.N : n.O);
                nVar.o(campaignEx.getRequestIdNotice());
            }
            nVar.b("url", str);
            nVar.b("scenes", "1");
            if (z10) {
                nVar.d(1);
            } else {
                nVar.d(3);
                nVar.m(str2);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, campaignEx);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b(f40136z, e10.getMessage());
            }
        }
    }
}
