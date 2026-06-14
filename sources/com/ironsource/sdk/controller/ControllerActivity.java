package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import androidx.core.view.InputDeviceCompat;
import com.ironsource.Ag;
import com.ironsource.C3411b4;
import com.ironsource.C3558k;
import com.ironsource.C3575l;
import com.ironsource.C3620n8;
import com.ironsource.C3633o4;
import com.ironsource.C3704s8;
import com.ironsource.C3732u2;
import com.ironsource.C3789x8;
import com.ironsource.D5;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3805y7;
import com.ironsource.Nc;
import com.ironsource.P9;
import com.ironsource.Xd;
import com.ironsource.Z0;
import com.ironsource.dg;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.v;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ControllerActivity extends Activity implements Nc, dg {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f38958o = "ControllerActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f38959p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f38960q = "removeWebViewContainerView | mContainer is null";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f38961r = "removeWebViewContainerView | view is null";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f38963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f38964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout f38965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC3805y7 f38966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedCallback f38967f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f38969h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Z0 f38973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f38975n;
    public int currentRequestedRotation = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38968g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f38970i = new Handler();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f38971j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final RelativeLayout.LayoutParams f38972k = new RelativeLayout.LayoutParams(-1, -1);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f38968g));
        }
    }

    class b implements View.OnSystemUiVisibilityChangeListener {
        b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            if ((i10 & InputDeviceCompat.SOURCE_TOUCHSCREEN) == 0) {
                ControllerActivity controllerActivity = ControllerActivity.this;
                controllerActivity.f38970i.removeCallbacks(controllerActivity.f38971j);
                ControllerActivity controllerActivity2 = ControllerActivity.this;
                controllerActivity2.f38970i.postDelayed(controllerActivity2.f38971j, 500L);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    private void f() {
        runOnUiThread(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        Logger.i(f38958o, "OnBackInvokedCallback");
        if (C3732u2.a().a(this)) {
            return;
        }
        super.onBackPressed();
    }

    private void h() {
        if (Build.VERSION.SDK_INT < 33 || this.f38967f == null) {
            return;
        }
        try {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f38967f);
            Logger.i(f38958o, "OnBackInvokedCallback unregistered");
            this.f38967f = null;
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("Failed to unregister OnBackInvokedCallback: " + e10);
        }
    }

    private void i() {
        ViewGroup viewGroup;
        try {
            if (this.f38964c == null) {
                throw new Exception(f38960q);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f38965d.getParent();
            View viewA = a(viewGroup2);
            if (viewA == null) {
                throw new Exception(f38961r);
            }
            if (isFinishing() && (viewGroup = (ViewGroup) viewA.getParent()) != null) {
                viewGroup.removeView(viewA);
            }
            viewGroup2.removeView(this.f38965d);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            C3789x8.a(Xd.f36099s, new C3704s8().a(D5.A, e10.getMessage()).a());
            Logger.i(f38958o, "removeWebViewContainerView fail " + e10.getMessage());
        }
    }

    private void j() {
        int iK = this.f38966e.K(this);
        String str = f38958o;
        Logger.i(str, "setInitiateLandscapeOrientation");
        if (iK == 0) {
            Logger.i(str, "ROTATION_0");
            setRequestedOrientation(0);
            return;
        }
        if (iK == 2) {
            Logger.i(str, "ROTATION_180");
            setRequestedOrientation(8);
        } else if (iK == 3) {
            Logger.i(str, "ROTATION_270 Right Landscape");
            setRequestedOrientation(8);
        } else if (iK != 1) {
            Logger.i(str, "No Rotation");
        } else {
            Logger.i(str, "ROTATION_90 Left Landscape");
            setRequestedOrientation(0);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void k() {
        int iK = this.f38966e.K(this);
        String str = f38958o;
        Logger.i(str, "setInitiatePortraitOrientation");
        if (iK == 0) {
            Logger.i(str, "ROTATION_0");
            setRequestedOrientation(1);
            return;
        }
        if (iK == 2) {
            Logger.i(str, "ROTATION_180");
            setRequestedOrientation(9);
        } else if (iK == 1) {
            Logger.i(str, "ROTATION_270 Right Landscape");
            setRequestedOrientation(1);
        } else if (iK != 3) {
            Logger.i(str, "No Rotation");
        } else {
            Logger.i(str, "ROTATION_90 Left Landscape");
            setRequestedOrientation(1);
        }
    }

    @Override // com.ironsource.Nc
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.i(f38958o, "onBackPressed");
        if (C3732u2.a().a(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ironsource.Nc
    public void onCloseRequested() {
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f38966e = Ib.U().i();
        try {
            new C3575l(this).a();
            new C3558k(this).a();
            v vVar = (v) P9.b((Context) this).a().k();
            this.f38963b = vVar;
            vVar.r().setId(1);
            this.f38963b.a((Nc) this);
            this.f38963b.a((dg) this);
            Intent intent = getIntent();
            this.f38969h = intent.getStringExtra(C3411b4.i.f36666m);
            this.f38968g = intent.getBooleanExtra(C3411b4.i.f36684v, false);
            this.f38962a = intent.getStringExtra("adViewId");
            this.f38974m = false;
            this.f38975n = intent.getBooleanExtra(C3411b4.i.f36693z0, false);
            if (this.f38968g) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new b());
                runOnUiThread(this.f38971j);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f38964c = relativeLayout;
            setContentView(relativeLayout, this.f38972k);
            this.f38965d = a(this.f38962a);
            if (this.f38964c.findViewById(1) == null && this.f38965d.getParent() != null) {
                finish();
            }
            d();
            this.f38964c.addView(this.f38965d, this.f38972k);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            finish();
        }
        a();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        String str = f38958o;
        Logger.i(str, "onDestroy");
        h();
        i();
        if (this.f38974m) {
            return;
        }
        Logger.i(str, "onDestroy | destroyedFromBackground");
        c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 4 && this.f38963b.x()) {
            this.f38963b.w();
            return true;
        }
        if (this.f38968g && (i10 == 25 || i10 == 24)) {
            this.f38970i.removeCallbacks(this.f38971j);
            this.f38970i.postDelayed(this.f38971j, 500L);
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.ironsource.Nc
    public void onOrientationChanged(String str, int i10) {
        a(str, i10);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.i(f38958o, "onPause, isFinishing=" + isFinishing());
        t.a(this);
        v vVar = this.f38963b;
        if (vVar != null) {
            vVar.a((Context) this);
            if (!this.f38975n) {
                this.f38963b.B();
            }
            this.f38963b.b(false, C3411b4.i.Z);
            this.f38963b.g(this.f38969h, C3411b4.i.f36681t0);
        }
        if (isFinishing()) {
            this.f38974m = true;
            c();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.i(f38958o, C3411b4.i.f36683u0);
        v vVar = this.f38963b;
        if (vVar != null) {
            vVar.b(this);
            if (!this.f38975n) {
                this.f38963b.F();
            }
            this.f38963b.b(true, C3411b4.i.Z);
            this.f38963b.g(this.f38969h, C3411b4.i.f36683u0);
        }
        t.b(this);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Logger.i(f38958o, "onStart");
        v vVar = this.f38963b;
        if (vVar != null) {
            vVar.g(this.f38969h, "onStart");
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.i(f38958o, "onStop");
        v vVar = this.f38963b;
        if (vVar != null) {
            vVar.g(this.f38969h, "onStop");
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.i(f38958o, "onUserLeaveHint");
        v vVar = this.f38963b;
        if (vVar != null) {
            vVar.g(this.f38969h, "onUserLeaveHint");
        }
    }

    @Override // com.ironsource.dg
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.dg
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.dg
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.dg
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.dg
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.f38968g && z10) {
            runOnUiThread(this.f38971j);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i10) {
        if (this.currentRequestedRotation != i10) {
            Logger.i(f38958o, "Rotation: Req = " + i10 + " Curr = " + this.currentRequestedRotation);
            this.currentRequestedRotation = i10;
            super.setRequestedOrientation(i10);
        }
    }

    public void toggleKeepScreen(boolean z10) {
        if (z10) {
            f();
        } else {
            b();
        }
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f38967f = new OnBackInvokedCallback() { // from class: com.ironsource.sdk.controller.w
                public final void onBackInvoked() {
                    this.f39423a.g();
                }
            };
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f38967f);
        }
    }

    private boolean b(String str) {
        return (TextUtils.isEmpty(str) || str.equals(Integer.toString(1))) ? false : true;
    }

    private void c() {
        String str = f38958o;
        Logger.i(str, "clearWebviewController");
        v vVar = this.f38963b;
        if (vVar == null) {
            Logger.i(str, "clearWebviewController, null");
            return;
        }
        vVar.a(v.u.Gone);
        this.f38963b.C();
        this.f38963b.D();
        this.f38963b.g(this.f38969h, "onDestroy");
    }

    private void d() {
        Intent intent = getIntent();
        a(intent.getStringExtra(C3411b4.i.A), intent.getIntExtra(C3411b4.i.B, 0));
    }

    private boolean e() {
        return this.f38962a == null;
    }

    private void b() {
        runOnUiThread(new d());
    }

    private FrameLayout a(String str) {
        if (!b(str)) {
            return this.f38963b.r();
        }
        return Ag.a(getApplicationContext(), C3620n8.a().a(str).getPresentingView());
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void a(String str, int i10) {
        if (str != null) {
            if ("landscape".equalsIgnoreCase(str)) {
                j();
                return;
            }
            if ("portrait".equalsIgnoreCase(str)) {
                k();
                return;
            }
            if ("device".equalsIgnoreCase(str)) {
                if (this.f38966e.w(this)) {
                    setRequestedOrientation(1);
                }
            } else if (getRequestedOrientation() == -1) {
                setRequestedOrientation(4);
            }
        }
    }

    private View a(ViewGroup viewGroup) {
        if (e()) {
            return viewGroup.findViewById(1);
        }
        return C3620n8.a().a(this.f38962a).getPresentingView();
    }
}
