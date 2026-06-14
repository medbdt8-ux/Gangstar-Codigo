package com.mbridge.msdk.splash.middle;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.f1;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.splash.manager.e;
import com.mbridge.msdk.splash.manager.f;
import com.mbridge.msdk.splash.view.BaseSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashPopView;
import com.mbridge.msdk.splash.view.MBSplashView;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    private static String D = "SplashProvider";
    private CampaignEx A;
    private MBSplashPopView B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f44682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f44684c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f44686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f44687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f44688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f44689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBSplashShowListener f44690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f44691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MBSplashView f44692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewGroup f44693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f44694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l f44695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f44696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewGroup f44697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f44698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f44699r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Activity f44706y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f44707z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44685d = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f44700s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f44701t = m0.n(com.mbridge.msdk.foundation.controller.c.n().d());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f44702u = m0.m(com.mbridge.msdk.foundation.controller.c.n().d());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f44703v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f44704w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f44705x = false;
    private boolean C = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f44709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f44710c;

        a(CampaignEx campaignEx, int i10, boolean z10) {
            this.f44708a = campaignEx;
            this.f44709b = i10;
            this.f44710c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(this.f44708a, this.f44709b - 1, this.f44710c);
        }
    }

    public c(Activity activity, String str, String str2) {
        this.f44683b = TextUtils.isEmpty(str) ? "" : str;
        this.f44682a = str2;
        this.f44684c = new MBridgeIds(str, str2);
        this.f44706y = activity;
        b(activity);
    }

    public void b(boolean z10) {
        this.f44696o = z10;
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            b(str);
        } else if (this.f44689h != null) {
            this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880035), 1);
        }
    }

    public int d() {
        return this.f44685d;
    }

    public long e() {
        return this.f44686e;
    }

    public boolean f() {
        return this.f44699r;
    }

    public boolean g() {
        return this.f44696o;
    }

    public void h() {
        f fVar = this.f44688g;
        if (fVar != null) {
            fVar.f();
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView == null || !this.C) {
            return;
        }
        mBSplashPopView.pauseCountDown();
    }

    public void i() {
        f fVar = this.f44688g;
        if (fVar != null) {
            fVar.g();
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView == null || !this.C) {
            return;
        }
        mBSplashPopView.reStartCountDown();
    }

    public void j() {
        this.C = true;
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null) {
            mBSplashPopView.startCountDown();
        }
    }

    public void k() {
        this.C = false;
        MBSplashShowListener mBSplashShowListener = this.f44690i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayFinish(new MBridgeIds(this.f44683b, this.f44682a));
        }
        MBSplashPopView mBSplashPopView = this.B;
        if (mBSplashPopView != null) {
            mBSplashPopView.release();
        }
    }

    public void a(ViewGroup viewGroup) {
        this.f44697p = viewGroup;
    }

    public void b(String str) {
        a(str, 1);
    }

    public void d(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA != null) {
            d(str, viewGroupA);
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f44690i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f44684c, "activity is except,please check it");
        }
    }

    public void a(int i10) {
        this.f44700s = i10;
    }

    public void b(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            if (this.f44689h != null) {
                this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880036), 1);
                return;
            }
            return;
        }
        b(str, viewGroupA);
    }

    public void a(long j10) {
        this.f44686e = j10;
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        if (this.f44689h == null) {
            this.f44689h = new b(this, this.f44684c);
        }
        this.f44689h.a(mBSplashLoadListener);
    }

    public void c(boolean z10) {
        this.f44699r = z10;
    }

    public void d(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            MBSplashShowListener mBSplashShowListener = this.f44690i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f44684c, "token is null or empty");
                return;
            }
            return;
        }
        c(str, viewGroup);
    }

    public String c() {
        if (!this.f44705x) {
            e eVar = this.f44687f;
            if (eVar != null) {
                return eVar.d();
            }
            return "";
        }
        f fVar = this.f44688g;
        if (fVar != null) {
            return fVar.d();
        }
        return "";
    }

    public void a(MBSplashShowListener mBSplashShowListener) {
        this.f44690i = mBSplashShowListener;
    }

    public void b(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            if (this.f44689h != null) {
                this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880035), 1);
                return;
            }
            return;
        }
        a(str, viewGroup);
    }

    public void a(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            if (this.f44689h != null) {
                this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880036), 1);
                return;
            }
            return;
        }
        a(str, viewGroupA);
    }

    public void d(boolean z10) {
        this.f44707z = z10;
    }

    public void b(int i10) {
        this.f44685d = i10;
    }

    public void c(String str, Activity activity) {
        ViewGroup viewGroupA = a(activity);
        if (viewGroupA == null) {
            MBSplashShowListener mBSplashShowListener = this.f44690i;
            if (mBSplashShowListener != null) {
                mBSplashShowListener.onShowFailed(this.f44684c, "activity is except,please check it");
                return;
            }
            return;
        }
        c(str, viewGroupA);
    }

    public void a(String str, ViewGroup viewGroup) {
        this.f44693l = viewGroup;
        MBSplashView mBSplashView = this.f44692k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        a(str, 2);
    }

    public void b(int i10, int i11) {
        a(i11, i10);
    }

    public String b() {
        if (!this.f44705x) {
            e eVar = this.f44687f;
            if (eVar != null) {
                return eVar.c();
            }
            return "";
        }
        f fVar = this.f44688g;
        if (fVar != null) {
            return fVar.c();
        }
        return "";
    }

    public void c(String str, ViewGroup viewGroup) {
        this.f44693l = viewGroup;
        MBSplashView mBSplashView = this.f44692k;
        if (mBSplashView != null) {
            mBSplashView.setDevContainer(viewGroup);
        }
        CampaignEx campaignExA = com.mbridge.msdk.splash.manager.d.a(this.f44692k, this.f44683b, this.f44682a, str, this.f44699r, this.f44685d, true, false);
        if (campaignExA != null) {
            if (this.f44695n == null) {
                this.f44695n = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44682a);
            }
            d dVar = new d(this, this.f44690i, campaignExA);
            this.f44691j = dVar;
            if (this.f44701t != 0 && this.f44702u != 0) {
                int i10 = this.f44685d;
                if (i10 >= 2 && i10 <= 10) {
                    b(campaignExA, this.f44695n.E(), false);
                    return;
                }
                dVar.a(this.f44684c, "countDownTime must in 2 - 10 ,but now is " + this.f44685d);
                return;
            }
            dVar.a(this.f44684c, "width or height is 0  or width or height is too small");
            return;
        }
        MBSplashShowListener mBSplashShowListener = this.f44690i;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(this.f44684c, "campaignEx is vali");
        }
    }

    public boolean a(String str) {
        return com.mbridge.msdk.splash.manager.d.a(this.f44692k, this.f44683b, this.f44682a, str, this.f44699r, this.f44685d, false, true) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, int i10, boolean z10) {
        if (!com.mbridge.msdk.splash.manager.d.a(this.f44692k, campaignEx)) {
            if (i10 > 0) {
                this.f44688g.f44583y.postDelayed(new a(campaignEx, i10, z10), 1L);
                return;
            }
            d dVar = this.f44691j;
            if (dVar != null) {
                dVar.a(this.f44684c, "campaignEx is not ready");
                return;
            }
            return;
        }
        a(true);
        ViewGroup.LayoutParams layoutParams = this.f44693l.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
        this.f44693l.setLayoutParams(layoutParams);
        this.f44693l.removeAllViews();
        this.f44688g.c(this.f44685d);
        this.f44688g.a(this.f44697p);
        this.f44688g.a(this.f44691j);
        q0.b(D, "start show process");
        ViewGroup viewGroup = this.f44693l;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            f1.a(this.f44692k);
            this.f44693l.addView(this.f44692k);
        }
        this.f44688g.a(this.f44699r);
        this.f44688g.a(campaignEx, this.f44692k);
    }

    void b(CampaignEx campaignEx, int i10, boolean z10) {
        if (campaignEx != null && z10) {
            if (this.f44695n == null) {
                this.f44695n = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44682a);
            }
            this.f44691j = new d(this, this.f44690i, campaignEx);
        }
        ViewGroup viewGroup = this.f44693l;
        if (viewGroup == null) {
            d dVar = this.f44691j;
            if (dVar != null) {
                dVar.a(this.f44684c, "container is null");
                return;
            }
            return;
        }
        if (this.f44688g == null) {
            this.f44688g = new f(viewGroup.getContext(), this.f44683b, this.f44682a);
        }
        this.A = campaignEx;
        a(campaignEx, i10, z10);
    }

    private void b(Activity activity) {
        if (this.f44688g == null) {
            if (activity != null) {
                this.f44688g = new f(activity, this.f44683b, this.f44682a);
            } else {
                this.f44688g = new f(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44683b, this.f44682a);
            }
        }
        if (this.f44692k == null) {
            if (activity != null) {
                this.f44692k = new MBSplashView(activity);
            } else {
                this.f44692k = new MBSplashView(com.mbridge.msdk.foundation.controller.c.n().d());
            }
        }
        if (this.f44698q == null) {
            this.f44698q = new j();
        }
        this.f44698q.a(com.mbridge.msdk.foundation.controller.c.n().d(), com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c(), this.f44682a);
    }

    private void a(String str, int i10) {
        boolean zB;
        synchronized (this.f44703v) {
            try {
                if (this.f44696o) {
                    if (this.f44689h != null) {
                        this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880016, "current unit is loading"), i10);
                        this.f44696o = true;
                    }
                    return;
                }
                this.f44696o = true;
                int i11 = this.f44685d;
                if (i11 >= 2 && i11 <= 10) {
                    if (this.f44701t != 0 && this.f44702u != 0) {
                        try {
                            zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.n().d());
                        } catch (Exception unused) {
                            zB = false;
                        }
                        if (!zB) {
                            if (this.f44689h != null) {
                                this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880029), i10);
                                return;
                            }
                            return;
                        }
                        this.f44692k.clearResState();
                        this.f44695n = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44682a);
                        if (this.f44687f == null) {
                            this.f44687f = new e(this.f44683b, this.f44682a, this.f44686e * 1000);
                        }
                        b bVar = this.f44689h;
                        if (bVar != null) {
                            bVar.a(str);
                            this.f44687f.a(this.f44689h);
                        }
                        this.f44692k.resetLoadState();
                        this.f44687f.a(this.f44685d);
                        this.f44687f.a(this.f44692k);
                        this.f44687f.a(this.f44695n);
                        this.f44687f.a(this.f44701t, this.f44702u);
                        this.f44687f.a(this.f44699r);
                        this.f44687f.b(this.f44700s);
                        this.f44687f.a(str, i10);
                        return;
                    }
                    if (this.f44689h != null) {
                        this.f44689h.a(new com.mbridge.msdk.foundation.error.b(880028), i10);
                        return;
                    }
                    return;
                }
                if (this.f44689h != null) {
                    com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880037);
                    bVar2.c("countDownTime must in 2 - 10");
                    this.f44689h.a(bVar2, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f44694m = view;
        if (view != null) {
            a(layoutParams.width, layoutParams.height);
            MBSplashView mBSplashView = this.f44692k;
            if (mBSplashView != null) {
                mBSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    public ViewGroup a(ZoomOutTypeEnum zoomOutTypeEnum) {
        MBSplashPopView mBSplashPopView = new MBSplashPopView(com.mbridge.msdk.foundation.controller.c.n().d(), new BaseSplashPopView.i(this.f44683b, this.f44682a, zoomOutTypeEnum.getIndex(), this.A), this.f44691j);
        this.B = mBSplashPopView;
        return mBSplashPopView;
    }

    private void a(int i10, int i11) {
        int iN = m0.n(com.mbridge.msdk.foundation.controller.c.n().d());
        int iM = m0.m(com.mbridge.msdk.foundation.controller.c.n().d());
        int i12 = this.f44700s;
        if (i12 == 1) {
            if (iM >= i11 * 4) {
                this.f44702u = iM - i11;
                this.f44701t = iN;
                return;
            } else {
                this.f44702u = 0;
                this.f44701t = 0;
                return;
            }
        }
        if (i12 == 2) {
            if (iN >= i10 * 4) {
                this.f44701t = iN - i10;
                this.f44702u = iM;
            } else {
                this.f44702u = 0;
                this.f44701t = 0;
            }
        }
    }

    public void a(boolean z10) {
        MBSplashView mBSplashView = this.f44692k;
        if (mBSplashView != null) {
            mBSplashView.setAllowClickSplash(z10);
        }
    }

    private ViewGroup a(Activity activity) {
        Throwable th;
        ViewGroup viewGroup;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (activity == null) {
            q0.d(D, "splash can't show because, activity is null or activity is finishing");
            return null;
        }
        try {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
        } catch (Throwable th2) {
            th = th2;
            viewGroup = null;
        }
        try {
            try {
                return (ViewGroup) viewGroup.getChildAt(0);
            } catch (Exception e10) {
                e10.printStackTrace();
                return viewGroup;
            }
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            return viewGroup;
        }
    }

    public void a(int i10, int i11, int i12, int i13) {
        try {
            MBSplashView mBSplashView = this.f44692k;
            if (mBSplashView != null) {
                mBSplashView.setNotchPadding(i10, i11, i12, i13);
            }
        } catch (Throwable th) {
            q0.b(D, th.getMessage());
        }
    }

    public void a() {
        this.A = null;
        if (this.f44690i != null) {
            this.f44690i = null;
        }
        if (this.f44689h != null) {
            this.f44689h = null;
        }
        if (this.f44691j != null) {
            this.f44691j = null;
        }
        e eVar = this.f44687f;
        if (eVar != null) {
            eVar.e();
        }
        f fVar = this.f44688g;
        if (fVar != null) {
            fVar.h();
        }
        if (this.f44706y != null) {
            this.f44706y = null;
        }
    }
}
