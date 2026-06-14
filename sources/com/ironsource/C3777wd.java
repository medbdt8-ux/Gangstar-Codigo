package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* JADX INFO: renamed from: com.ironsource.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3777wd extends C3699s3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3777wd f39763d = new C3777wd();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3657pb f39764b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3657pb f39765c = null;

    /* JADX INFO: renamed from: com.ironsource.wd$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f39766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39767b;

        a(boolean z10, AdInfo adInfo) {
            this.f39766a = z10;
            this.f39767b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                if (!this.f39766a) {
                    ((InterfaceC3674qb) interfaceC3657pb).a();
                    IronLog.CALLBACK.info("onAdUnavailable()");
                    return;
                }
                ((InterfaceC3674qb) interfaceC3657pb).d(c3777wd.a(this.f39767b));
                IronLog.CALLBACK.info("onAdAvailable() adInfo = " + C3777wd.this.a(this.f39767b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3454dd f39769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39770b;

        b(C3454dd c3454dd, AdInfo adInfo) {
            this.f39769a = c3454dd;
            this.f39770b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.b(this.f39769a, c3777wd.a(this.f39770b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f39769a + ", adInfo = " + C3777wd.this.a(this.f39770b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3454dd f39772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39773b;

        c(C3454dd c3454dd, AdInfo adInfo) {
            this.f39772a = c3454dd;
            this.f39773b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.b(this.f39772a, c3777wd.a(this.f39773b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f39772a + ", adInfo = " + C3777wd.this.a(this.f39773b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$d */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39776b;

        d(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f39775a = ironSourceError;
            this.f39776b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.a(this.f39775a, c3777wd.a(this.f39776b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C3777wd.this.a(this.f39776b) + ", error = " + this.f39775a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$e */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39779b;

        e(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f39778a = ironSourceError;
            this.f39779b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.a(this.f39778a, c3777wd.a(this.f39779b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C3777wd.this.a(this.f39779b) + ", error = " + this.f39778a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$f */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3454dd f39781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39782b;

        f(C3454dd c3454dd, AdInfo adInfo) {
            this.f39781a = c3454dd;
            this.f39782b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.a(this.f39781a, c3777wd.a(this.f39782b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f39781a + ", adInfo = " + C3777wd.this.a(this.f39782b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$g */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3454dd f39784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39785b;

        g(C3454dd c3454dd, AdInfo adInfo) {
            this.f39784a = c3454dd;
            this.f39785b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.a(this.f39784a, c3777wd.a(this.f39785b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f39784a + ", adInfo = " + C3777wd.this.a(this.f39785b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$h */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39787a;

        h(AdInfo adInfo) {
            this.f39787a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                ((InterfaceC3690rb) interfaceC3657pb).a(c3777wd.a(this.f39787a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C3777wd.this.a(this.f39787a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$i */
    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39789a;

        i(AdInfo adInfo) {
            this.f39789a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                ((InterfaceC3690rb) interfaceC3657pb).a(c3777wd.a(this.f39789a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C3777wd.this.a(this.f39789a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$j */
    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39791a;

        j(IronSourceError ironSourceError) {
            this.f39791a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3657pb interfaceC3657pb = C3777wd.this.f39765c;
            if (interfaceC3657pb != null) {
                ((InterfaceC3690rb) interfaceC3657pb).b(this.f39791a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f39791a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$k */
    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39793a;

        k(IronSourceError ironSourceError) {
            this.f39793a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3657pb interfaceC3657pb = C3777wd.this.f39764b;
            if (interfaceC3657pb != null) {
                ((InterfaceC3690rb) interfaceC3657pb).b(this.f39793a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f39793a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$l */
    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39795a;

        l(AdInfo adInfo) {
            this.f39795a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.c(c3777wd.a(this.f39795a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C3777wd.this.a(this.f39795a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$m */
    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39797a;

        m(AdInfo adInfo) {
            this.f39797a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.c(c3777wd.a(this.f39797a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C3777wd.this.a(this.f39797a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$n */
    class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39799a;

        n(AdInfo adInfo) {
            this.f39799a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.b(c3777wd.a(this.f39799a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C3777wd.this.a(this.f39799a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$o */
    class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39801a;

        o(AdInfo adInfo) {
            this.f39801a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39764b;
            if (interfaceC3657pb != null) {
                interfaceC3657pb.b(c3777wd.a(this.f39801a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C3777wd.this.a(this.f39801a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.wd$p */
    class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f39803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f39804b;

        p(boolean z10, AdInfo adInfo) {
            this.f39803a = z10;
            this.f39804b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3777wd c3777wd = C3777wd.this;
            InterfaceC3657pb interfaceC3657pb = c3777wd.f39765c;
            if (interfaceC3657pb != null) {
                if (!this.f39803a) {
                    ((InterfaceC3674qb) interfaceC3657pb).a();
                    IronLog.CALLBACK.info("onAdUnavailable()");
                    return;
                }
                ((InterfaceC3674qb) interfaceC3657pb).d(c3777wd.a(this.f39804b));
                IronLog.CALLBACK.info("onAdAvailable() adInfo = " + C3777wd.this.a(this.f39804b));
            }
        }
    }

    private C3777wd() {
    }

    public static C3777wd a() {
        return f39763d;
    }

    public void b() {
    }

    public void c() {
    }

    public void d(AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
            return;
        }
        InterfaceC3657pb interfaceC3657pb = this.f39764b;
        if (interfaceC3657pb == null || !(interfaceC3657pb instanceof InterfaceC3690rb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
    }

    public void a(InterfaceC3657pb interfaceC3657pb) {
        this.f39764b = interfaceC3657pb;
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(ironSourceError));
            return;
        }
        InterfaceC3657pb interfaceC3657pb = this.f39764b;
        if (interfaceC3657pb == null || !(interfaceC3657pb instanceof InterfaceC3690rb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(ironSourceError));
    }

    public void b(InterfaceC3657pb interfaceC3657pb) {
        this.f39765c = interfaceC3657pb;
    }

    public void c(AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f39764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void b(AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f39764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    public void a(boolean z10, AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(z10, adInfo));
            return;
        }
        InterfaceC3657pb interfaceC3657pb = this.f39764b;
        if (interfaceC3657pb == null || !(interfaceC3657pb instanceof InterfaceC3674qb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(z10, adInfo));
    }

    public void b(C3454dd c3454dd, AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(c3454dd, adInfo));
        } else if (this.f39764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(c3454dd, adInfo));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(ironSourceError, adInfo));
        } else if (this.f39764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(ironSourceError, adInfo));
        }
    }

    public void a(C3454dd c3454dd, AdInfo adInfo) {
        if (this.f39765c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(c3454dd, adInfo));
        } else if (this.f39764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(c3454dd, adInfo));
        }
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }
}
