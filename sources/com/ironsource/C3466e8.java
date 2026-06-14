package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* JADX INFO: renamed from: com.ironsource.e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3466e8 extends C3699s3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3466e8 f37006d = new C3466e8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3469eb f37007b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3469eb f37008c = null;

    /* JADX INFO: renamed from: com.ironsource.e8$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37009a;

        a(AdInfo adInfo) {
            this.f37009a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.e(c3466e8.a(this.f37009a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C3466e8.this.a(this.f37009a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f37011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f37012b;

        b(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f37011a = ironSourceError;
            this.f37012b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.a(this.f37011a, c3466e8.a(this.f37012b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C3466e8.this.a(this.f37012b) + ", error = " + this.f37011a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f37014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f37015b;

        c(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f37014a = ironSourceError;
            this.f37015b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.a(this.f37014a, c3466e8.a(this.f37015b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C3466e8.this.a(this.f37015b) + ", error = " + this.f37014a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$d */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37017a;

        d(AdInfo adInfo) {
            this.f37017a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.d(c3466e8.a(this.f37017a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3466e8.this.a(this.f37017a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$e */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37019a;

        e(AdInfo adInfo) {
            this.f37019a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.d(c3466e8.a(this.f37019a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3466e8.this.a(this.f37019a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$f */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37021a;

        f(AdInfo adInfo) {
            this.f37021a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.a(c3466e8.a(this.f37021a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C3466e8.this.a(this.f37021a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$g */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37023a;

        g(AdInfo adInfo) {
            this.f37023a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.a(c3466e8.a(this.f37023a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C3466e8.this.a(this.f37023a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$h */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f37025a;

        h(IronSourceError ironSourceError) {
            this.f37025a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3469eb interfaceC3469eb = C3466e8.this.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.b(this.f37025a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f37025a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$i */
    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f37027a;

        i(IronSourceError ironSourceError) {
            this.f37027a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3469eb interfaceC3469eb = C3466e8.this.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.b(this.f37027a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f37027a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$j */
    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37029a;

        j(AdInfo adInfo) {
            this.f37029a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.c(c3466e8.a(this.f37029a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C3466e8.this.a(this.f37029a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$k */
    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37031a;

        k(AdInfo adInfo) {
            this.f37031a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.c(c3466e8.a(this.f37031a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C3466e8.this.a(this.f37031a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$l */
    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37033a;

        l(AdInfo adInfo) {
            this.f37033a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.b(c3466e8.a(this.f37033a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C3466e8.this.a(this.f37033a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$m */
    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37035a;

        m(AdInfo adInfo) {
            this.f37035a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37007b;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.b(c3466e8.a(this.f37035a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C3466e8.this.a(this.f37035a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.e8$n */
    class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f37037a;

        n(AdInfo adInfo) {
            this.f37037a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3466e8 c3466e8 = C3466e8.this;
            InterfaceC3469eb interfaceC3469eb = c3466e8.f37008c;
            if (interfaceC3469eb != null) {
                interfaceC3469eb.e(c3466e8.a(this.f37037a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C3466e8.this.a(this.f37037a));
            }
        }
    }

    private C3466e8() {
    }

    public static synchronized C3466e8 a() {
        return f37006d;
    }

    public void d(AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    public synchronized void a(InterfaceC3469eb interfaceC3469eb) {
        this.f37007b = interfaceC3469eb;
    }

    public synchronized void b(InterfaceC3469eb interfaceC3469eb) {
        this.f37008c = interfaceC3469eb;
    }

    public void c(AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError));
        }
    }

    public void b(AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f37008c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(ironSourceError, adInfo));
        } else if (this.f37007b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(ironSourceError, adInfo));
        }
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }
}
