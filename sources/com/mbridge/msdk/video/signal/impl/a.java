package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements com.mbridge.msdk.video.signal.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f46987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.setting.c f46988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f46989l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f46978a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f46979b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f46980c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f46981d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f46982e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f46983f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f46984g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f46985h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f46986i = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a.InterfaceC0581a f46990m = new C0582a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f46991n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f46992o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdSession f46993p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediaEvents f46994q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdEvents f46995r = null;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.impl.a$a, reason: collision with other inner class name */
    public static class C0582a implements a.InterfaceC0581a {
        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a(boolean z10) {
            q0.a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            q0.a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            q0.a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i10) {
            q0.a("DefaultJSCommon", "onDownloadProgress,progress:" + i10);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            q0.a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            q0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void onInitSuccess() {
            q0.a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            q0.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            q0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            q0.a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            q0.a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a(int i10, String str) {
            q0.a("DefaultJSCommon", "onH5Error,code:" + i10 + "，msg:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a() {
            q0.a("DefaultJSCommon", "videoLocationReady");
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(boolean z10) {
        q0.a("DefaultJSCommon", "setIsShowingTransparent:" + z10);
        this.f46979b = z10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(int i10) {
        this.f46980c = i10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void c(int i10) {
        this.f46982e = i10;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void click(int i10, String str) {
        q0.a("DefaultJSCommon", "click:type" + i10 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void d(int i10) {
        q0.a("DefaultJSCommon", "setAlertDialogRole " + i10);
        this.f46985h = i10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void e(int i10) {
        this.f46981d = i10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String f(int i10) {
        q0.a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void g(int i10) {
        this.f46991n = i10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void h() {
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void handlerH5Exception(int i10, String str) {
        q0.a("DefaultJSCommon", "handlerH5Exception,code=" + i10 + ",msg:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int i() {
        return this.f46986i;
    }

    public AdEvents j() {
        return this.f46995r;
    }

    public AdSession k() {
        return this.f46993p;
    }

    public int l() {
        if (this.f46980c == 0 && this.f46979b) {
            this.f46980c = 1;
        }
        return this.f46980c;
    }

    public int m() {
        if (this.f46981d == 0 && this.f46979b) {
            this.f46981d = 1;
        }
        return this.f46981d;
    }

    public int n() {
        if (this.f46982e == 0 && this.f46979b) {
            this.f46982e = 1;
        }
        return this.f46982e;
    }

    public MediaEvents o() {
        return this.f46994q;
    }

    public boolean p() {
        return this.f46979b;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void release() {
        q0.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a aVar = this.f46989l;
        if (aVar != null) {
            aVar.a(false);
            this.f46989l.a((NativeListener.NativeTrackingListener) null);
            this.f46989l.c();
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setActivity(Activity activity) {
        q0.a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdEvents(AdEvents adEvents) {
        this.f46995r = adEvents;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdSession(AdSession adSession) {
        this.f46993p = adSession;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar) {
        q0.a("DefaultJSCommon", "setSetting:" + cVar);
        this.f46988k = cVar;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setUnitId(String str) {
        q0.a("DefaultJSCommon", "setUnitId:" + str);
        this.f46987j = str;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f46994q = mediaEvents;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setWebViewFront(int i10) {
        this.f46984g = i10;
    }

    public static class b implements a.InterfaceC0581a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.signal.d f46996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.InterfaceC0581a f46997b;

        public b(com.mbridge.msdk.video.signal.d dVar, a.InterfaceC0581a interfaceC0581a) {
            this.f46996a = dVar;
            this.f46997b = interfaceC0581a;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a(boolean z10) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.a(z10);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onDismissLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onDownloadFinish(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i10) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onDownloadProgress(i10);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onDownloadStart(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onFinishRedirection(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.f46996a;
            if (dVar != null) {
                dVar.f();
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void onInitSuccess() {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onInitSuccess();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            return interfaceC0581a != null && interfaceC0581a.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onRedirectionFailed(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.f46996a;
            if (dVar != null) {
                dVar.f();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onShowLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.onStartRedirection(campaign, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a(int i10, String str) {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.a(i10, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0581a
        public void a() {
            a.InterfaceC0581a interfaceC0581a = this.f46997b;
            if (interfaceC0581a != null) {
                interfaceC0581a.a();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int b() {
        return this.f46984g;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String c() {
        q0.a("DefaultJSCommon", C3411b4.a.f36529f);
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String e() {
        q0.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String g() {
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public boolean a() {
        return this.f46978a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(boolean z10) {
        this.f46978a = z10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int d() {
        q0.a("DefaultJSCommon", "getAlertDialogRole " + this.f46985h);
        return this.f46985h;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void f() {
        q0.a("DefaultJSCommon", "finish");
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(a.InterfaceC0581a interfaceC0581a) {
        q0.a("DefaultJSCommon", "setTrackingListener:" + interfaceC0581a);
        this.f46990m = interfaceC0581a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int i10, String str) {
        q0.a("DefaultJSCommon", "statistics,type:" + i10 + ",json:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int i10) {
        this.f46986i = i10;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(String str) {
        q0.a("DefaultJSCommon", "setNotchArea");
    }
}
