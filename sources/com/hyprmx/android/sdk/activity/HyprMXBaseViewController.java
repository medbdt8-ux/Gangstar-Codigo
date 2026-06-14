package com.hyprmx.android.sdk.activity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleObserver;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HyprMXBaseViewController implements ViewTreeObserver.OnGlobalLayoutListener, LifecycleObserver, com.hyprmx.android.sdk.jsAlertDialog.a, com.hyprmx.android.sdk.jsAlertDialog.c, kotlinx.coroutines.s, com.hyprmx.android.sdk.utility.l0, com.hyprmx.android.sdk.network.k, com.hyprmx.android.sdk.mvp.c, com.hyprmx.android.sdk.overlay.o0, com.hyprmx.android.sdk.fullscreen.i0, com.hyprmx.android.sdk.fullscreen.k0, com.hyprmx.android.sdk.core.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f31307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f31308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.a f31309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.hyprmx.android.sdk.powersavemode.d f31310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.hyprmx.android.sdk.om.a f31311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.hyprmx.android.sdk.api.data.a f31312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoroutineDispatcher f31313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.hyprmx.android.sdk.network.l f31314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.hyprmx.android.sdk.utility.l0 f31315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Job f31316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.hyprmx.android.sdk.overlay.k0 f31317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.hyprmx.android.sdk.fullscreen.k0 f31318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.mvp.c f31319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.overlay.o0 f31320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RelativeLayout f31321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.hyprmx.android.sdk.jsAlertDialog.d f31322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.hyprmx.android.sdk.webview.d f31323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AlertDialog f31325t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f31326u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f31327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f31328w;

    public /* synthetic */ HyprMXBaseViewController(AppCompatActivity appCompatActivity, Bundle bundle, e eVar, com.hyprmx.android.sdk.presentation.a aVar, com.hyprmx.android.sdk.powersavemode.d dVar, com.hyprmx.android.sdk.webview.z zVar, com.hyprmx.android.sdk.om.a aVar2, com.hyprmx.android.sdk.api.data.a aVar3, kotlinx.coroutines.s sVar, com.hyprmx.android.sdk.network.l lVar, com.hyprmx.android.sdk.utility.l0 l0Var, com.hyprmx.android.sdk.presentation.p pVar, com.hyprmx.android.sdk.fullscreen.k0 k0Var) {
        this(appCompatActivity, bundle, eVar, aVar, dVar, zVar, aVar2, aVar3, sVar, Dispatchers.getMain(), lVar, l0Var, SupervisorKt.SupervisorJob((Job) sVar.getCoroutineContext().get(Job.Q8)), pVar, new com.hyprmx.android.sdk.mvp.b(pVar, sVar), new com.hyprmx.android.sdk.overlay.n0((Context) appCompatActivity, true, 2), new com.hyprmx.android.sdk.overlay.q0(), k0Var);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean B() {
        return this.f31318m.B();
    }

    public final com.hyprmx.android.sdk.powersavemode.d C() {
        return this.f31310e;
    }

    public final RelativeLayout D() {
        RelativeLayout relativeLayout = this.f31321p;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layout");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E() {
        /*
            r2 = this;
            java.lang.String r0 = "event"
            java.lang.String r1 = "onCreate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.hyprmx.android.sdk.mvp.c r0 = r2.f31319n
            r0.e(r1)
            r2.H()
            com.hyprmx.android.sdk.api.data.a r0 = r2.f31312g
            com.hyprmx.android.sdk.api.data.k r0 = r0.b()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L23
            if (r0 == r1) goto L1f
            goto L2a
        L1f:
            com.hyprmx.android.sdk.activity.e r0 = r2.f31308c
            r1 = 0
            goto L25
        L23:
            com.hyprmx.android.sdk.activity.e r0 = r2.f31308c
        L25:
            com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity r0 = (com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity) r0
            r0.setRequestedOrientation(r1)
        L2a:
            android.os.Bundle r0 = r2.f31307b
            if (r0 == 0) goto L31
            r2.a(r0)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.activity.HyprMXBaseViewController.E():void");
    }

    public void F() {
        Intrinsics.checkNotNullParameter("onDestroy", NotificationCompat.CATEGORY_EVENT);
        this.f31319n.e("onDestroy");
        AlertDialog alertDialog = ((com.hyprmx.android.sdk.jsAlertDialog.e) this.f31322q.f31964a).f31969b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialog2 = this.f31325t;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        this.f31315j.k();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new l(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new n(this, null), 3, null);
    }

    public final void G() {
        Intrinsics.checkNotNullParameter("onStop", NotificationCompat.CATEGORY_EVENT);
        this.f31319n.e("onStop");
        this.f31318m.a(false);
        this.f31314i.a((com.hyprmx.android.sdk.network.k) this);
        RelativeLayout relativeLayout = this.f31321p;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            relativeLayout = null;
        }
        relativeLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (this.f31324s) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new l(this, null), 3, null);
        }
    }

    public void H() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f31306a);
        this.f31321p = relativeLayout;
        relativeLayout.setId(R.id.hyprmx_root_layout);
        RelativeLayout relativeLayout2 = this.f31321p;
        RelativeLayout relativeLayout3 = null;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            relativeLayout2 = null;
        }
        relativeLayout2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        AppCompatActivity appCompatActivity = this.f31306a;
        RelativeLayout relativeLayout4 = this.f31321p;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
        } else {
            relativeLayout3 = relativeLayout4;
        }
        appCompatActivity.setContentView(relativeLayout3, layoutParams);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(int i10, int i11) {
        this.f31318m.a(i10, i11);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31318m.b(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void c() {
        this.f31318m.c();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void d() {
        this.f31318m.d();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f31318m.destroy();
    }

    @Override // com.hyprmx.android.sdk.mvp.c
    public final void e(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f31319n.e(event);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final String g() {
        return this.f31318m.g();
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31316k.plus(this.f31313h).plus(new CoroutineName("HyprMXBaseViewController"));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void i() {
        this.f31318m.i();
    }

    @Override // com.hyprmx.android.sdk.core.q0
    public final void imageCaptured(String str) {
        this.f31318m.imageCaptured(str);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void j() {
        this.f31318m.j();
    }

    @Override // com.hyprmx.android.sdk.utility.l0
    public final void k() {
        this.f31315j.k();
    }

    @Override // com.hyprmx.android.sdk.core.p0
    public final void l() {
        this.f31306a.finish();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void m() {
        this.f31318m.m();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void n() {
        this.f31318m.n();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void o() {
        this.f31318m.o();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int width = D().getWidth();
        int height = D().getHeight();
        if (this.f31327v == height && this.f31326u == width) {
            return;
        }
        this.f31327v = height;
        this.f31326u = width;
        Intrinsics.checkNotNullExpressionValue(this.f31306a.getBaseContext(), "activity.baseContext");
        int iFloor = (int) Math.floor(com.hyprmx.android.sdk.utility.z.b(width, r1));
        int i10 = this.f31327v;
        Intrinsics.checkNotNullExpressionValue(this.f31306a.getBaseContext(), "activity.baseContext");
        this.f31318m.a(iFloor, (int) Math.floor(com.hyprmx.android.sdk.utility.z.b(i10, r3)));
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void p() {
        this.f31318m.p();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void t() {
        this.f31318m.t();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean v() {
        return this.f31318m.v();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void w() {
        this.f31318m.w();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final boolean y() {
        return this.f31318m.y();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void z() {
        this.f31318m.z();
    }

    public HyprMXBaseViewController(AppCompatActivity activity, Bundle bundle, e hyprMXBaseViewControllerListener, com.hyprmx.android.sdk.presentation.a activityResultListener, com.hyprmx.android.sdk.powersavemode.d powerSaveMode, com.hyprmx.android.sdk.webview.z webViewFactory, com.hyprmx.android.sdk.om.a aVar, com.hyprmx.android.sdk.api.data.a baseAd, kotlinx.coroutines.s scope, CoroutineDispatcher mainDispatcher, com.hyprmx.android.sdk.network.l networkConnectionMonitor, com.hyprmx.android.sdk.utility.l0 internetConnectionDialog, Job job, com.hyprmx.android.sdk.presentation.p eventPublisher, com.hyprmx.android.sdk.mvp.c lifecycleEventAdapter, com.hyprmx.android.sdk.overlay.k0 hyprMXOverlay, com.hyprmx.android.sdk.overlay.o0 imageCapturer, com.hyprmx.android.sdk.fullscreen.k0 fullScreenSharedConnector) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(hyprMXBaseViewControllerListener, "hyprMXBaseViewControllerListener");
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(powerSaveMode, "powerSaveMode");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Intrinsics.checkNotNullParameter(baseAd, "baseAd");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(networkConnectionMonitor, "networkConnectionMonitor");
        Intrinsics.checkNotNullParameter(internetConnectionDialog, "internetConnectionDialog");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(lifecycleEventAdapter, "lifecycleEventAdapter");
        Intrinsics.checkNotNullParameter(hyprMXOverlay, "hyprMXOverlay");
        Intrinsics.checkNotNullParameter(imageCapturer, "imageCapturer");
        Intrinsics.checkNotNullParameter(fullScreenSharedConnector, "fullScreenSharedConnector");
        this.f31306a = activity;
        this.f31307b = bundle;
        this.f31308c = hyprMXBaseViewControllerListener;
        this.f31309d = activityResultListener;
        this.f31310e = powerSaveMode;
        this.f31311f = aVar;
        this.f31312g = baseAd;
        this.f31313h = mainDispatcher;
        this.f31314i = networkConnectionMonitor;
        this.f31315j = internetConnectionDialog;
        this.f31316k = job;
        this.f31317l = hyprMXOverlay;
        this.f31318m = fullScreenSharedConnector;
        this.f31319n = lifecycleEventAdapter;
        this.f31320o = imageCapturer;
        this.f31322q = new com.hyprmx.android.sdk.jsAlertDialog.d(new com.hyprmx.android.sdk.jsAlertDialog.e(), this, this);
        b(new com.hyprmx.android.sdk.fullscreen.h0(this, this));
        com.hyprmx.android.sdk.core.x xVarA = com.hyprmx.android.sdk.core.n0.a().a();
        if (xVarA != null) {
            xVarA.a(this);
        }
        com.hyprmx.android.sdk.webview.d dVarA = webViewFactory.a(a(), baseAd.a());
        dVarA.setContainingActivity(activity);
        dVarA.a(a(), baseAd.a());
        this.f31323r = dVarA;
        this.f31326u = -1;
        this.f31327v = -1;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(boolean z10) {
        this.f31318m.a(z10);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b() {
        this.f31318m.b();
    }

    @Override // com.hyprmx.android.sdk.overlay.o0
    public final void a(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f31320o.a(activity);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b(int i10) {
        this.f31318m.b(i10);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f31318m.a();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void b(ArrayList permissionResults, int i10) {
        Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
        this.f31318m.b(permissionResults, i10);
    }

    @Override // com.hyprmx.android.sdk.overlay.o0
    public final Object a(Context context, int i10, int i11, Intent intent, com.hyprmx.android.sdk.core.q0 q0Var, jc.c cVar) {
        return this.f31320o.a(context, i10, i11, intent, q0Var, cVar);
    }

    public void a(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public Object a(boolean z10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new s(null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public static final void a(HyprMXBaseViewController this$0, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlertDialog alertDialog = this$0.f31325t;
        if (alertDialog != null && alertDialog.isShowing()) {
            dialogInterface.dismiss();
        }
        BuildersKt__Builders_commonKt.launch$default(this$0, null, null, new u(this$0, null), 3, null);
    }

    public static final void a(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }

    public static kotlin.m a(final HyprMXBaseViewController hyprMXBaseViewController, String str, String str2, String str3) {
        HyprMXLog.d("Displaying offerCancelAlertDialog");
        com.hyprmx.android.sdk.utility.k kVar = new com.hyprmx.android.sdk.utility.k(new DialogInterface.OnClickListener() { // from class: v4.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                HyprMXBaseViewController.a(this.f82847a, dialogInterface, i10);
            }
        });
        Intrinsics.checkNotNullExpressionValue(kVar, "wrap { dialog, _ ->\n    …itPressed()\n      }\n    }");
        AlertDialog alertDialogCreate = new AlertDialog.Builder(hyprMXBaseViewController.f31306a).setMessage(str).setPositiveButton(str3, (DialogInterface.OnClickListener) null).setNegativeButton(str2, kVar).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: v4.b
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                HyprMXBaseViewController.a(dialogInterface);
            }
        }).create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        if (hyprMXBaseViewController.f31306a.isFinishing()) {
            HyprMXLog.d("Not displaying offerCancelAlertDialog because activity is finishing");
        } else {
            HyprMXLog.d("Displaying offerCancelAlertDialog");
            alertDialogCreate.show();
        }
        kVar.a(alertDialogCreate);
        hyprMXBaseViewController.f31325t = alertDialogCreate;
        return kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public Object a(String str, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new a0(this, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.k0
    public final void a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31318m.a(url);
    }
}
