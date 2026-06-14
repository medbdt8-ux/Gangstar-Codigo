package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.ironsource.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3715t2 extends C3699s3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3715t2 f39478d = new C3715t2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Da f39479b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Da f39480c = null;

    /* JADX INFO: renamed from: com.ironsource.t2$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39481a;

        a(AdInfo adInfo) {
            this.f39481a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39479b;
            if (da2 != null) {
                da2.g(c3715t2.a(this.f39481a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C3715t2.this.a(this.f39481a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39483a;

        b(AdInfo adInfo) {
            this.f39483a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39480c;
            if (da2 != null) {
                da2.d(c3715t2.a(this.f39483a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3715t2.this.a(this.f39483a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39485a;

        c(AdInfo adInfo) {
            this.f39485a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39479b;
            if (da2 != null) {
                da2.d(c3715t2.a(this.f39485a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3715t2.this.a(this.f39485a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$d */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39487a;

        d(AdInfo adInfo) {
            this.f39487a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39480c;
            if (da2 != null) {
                da2.e(c3715t2.a(this.f39487a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C3715t2.this.a(this.f39487a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$e */
    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39489a;

        e(AdInfo adInfo) {
            this.f39489a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39479b;
            if (da2 != null) {
                da2.e(c3715t2.a(this.f39489a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C3715t2.this.a(this.f39489a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$f */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39491a;

        f(IronSourceError ironSourceError) {
            this.f39491a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            Da da2 = C3715t2.this.f39480c;
            if (da2 != null) {
                da2.b(this.f39491a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f39491a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$g */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f39493a;

        g(IronSourceError ironSourceError) {
            this.f39493a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            Da da2 = C3715t2.this.f39479b;
            if (da2 != null) {
                da2.b(this.f39493a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f39493a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$h */
    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39495a;

        h(AdInfo adInfo) {
            this.f39495a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39480c;
            if (da2 != null) {
                da2.h(c3715t2.a(this.f39495a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C3715t2.this.a(this.f39495a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$i */
    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39497a;

        i(AdInfo adInfo) {
            this.f39497a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39479b;
            if (da2 != null) {
                da2.h(c3715t2.a(this.f39497a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C3715t2.this.a(this.f39497a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$j */
    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39499a;

        j(AdInfo adInfo) {
            this.f39499a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39480c;
            if (da2 != null) {
                da2.f(c3715t2.a(this.f39499a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C3715t2.this.a(this.f39499a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$k */
    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39501a;

        k(AdInfo adInfo) {
            this.f39501a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39479b;
            if (da2 != null) {
                da2.f(c3715t2.a(this.f39501a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C3715t2.this.a(this.f39501a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.t2$l */
    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f39503a;

        l(AdInfo adInfo) {
            this.f39503a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3715t2 c3715t2 = C3715t2.this;
            Da da2 = c3715t2.f39480c;
            if (da2 != null) {
                da2.g(c3715t2.a(this.f39503a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C3715t2.this.a(this.f39503a));
            }
        }
    }

    private C3715t2() {
    }

    public static C3715t2 a() {
        return f39478d;
    }

    public void d(AdInfo adInfo) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    public void a(Da da2) {
        this.f39479b = da2;
    }

    public void b(Da da2) {
        this.f39480c = da2;
    }

    public void c(AdInfo adInfo) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(ironSourceError));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError));
        }
    }

    public Da b() {
        return this.f39479b;
    }

    public void b(AdInfo adInfo) {
        if (this.f39480c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(adInfo));
        } else if (this.f39479b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }
}
