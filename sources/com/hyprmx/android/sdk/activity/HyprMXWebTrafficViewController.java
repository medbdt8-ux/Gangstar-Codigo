package com.hyprmx.android.sdk.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.footer.FooterContract;
import com.hyprmx.android.sdk.footer.FooterFragment;
import com.hyprmx.android.sdk.header.WebTrafficHeaderFragment;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.i1;
import java.util.Arrays;
import java.util.Locale;
import java.util.UnknownFormatConversionException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXWebTrafficViewController extends HyprMXBaseViewController implements FooterContract.URLPresenter, FooterContract.NavigationPresenter, com.hyprmx.android.sdk.header.c {
    public FooterFragment A;
    public com.hyprmx.android.sdk.footer.e B;
    public WebTrafficHeaderFragment C;
    public com.hyprmx.android.sdk.header.f D;
    public RelativeLayout E;
    public RelativeLayout F;
    public RelativeLayout G;
    public Job H;
    public int I;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.hyprmx.android.sdk.api.data.v f31348x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.hyprmx.android.sdk.utility.k0 f31349y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f31350z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HyprMXWebTrafficViewController(AppCompatActivity activity, Bundle bundle, String distributorId, com.hyprmx.android.sdk.api.data.v ad2, e viewControllerListener, com.hyprmx.android.sdk.analytics.c eventController, com.hyprmx.android.sdk.utility.k0 imageCacheManager, com.hyprmx.android.sdk.webview.z webViewFactory, com.hyprmx.android.sdk.presentation.a activityResultListener, com.hyprmx.android.sdk.om.a aVar, com.hyprmx.android.sdk.powersavemode.d powerSaveMode, kotlinx.coroutines.s scope, com.hyprmx.android.sdk.network.l networkConnectionMonitor, com.hyprmx.android.sdk.utility.l0 internetConnectionDialog, com.hyprmx.android.sdk.presentation.p eventPublisher, com.hyprmx.android.sdk.fullscreen.k0 fullScreenSharedConnector) {
        super(activity, bundle, viewControllerListener, activityResultListener, powerSaveMode, webViewFactory, aVar, ad2, scope, networkConnectionMonitor, internetConnectionDialog, eventPublisher, fullScreenSharedConnector);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(viewControllerListener, "viewControllerListener");
        Intrinsics.checkNotNullParameter(eventController, "eventController");
        Intrinsics.checkNotNullParameter(imageCacheManager, "imageCacheManager");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(powerSaveMode, "powerSaveMode");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(networkConnectionMonitor, "networkConnectionMonitor");
        Intrinsics.checkNotNullParameter(internetConnectionDialog, "internetConnectionDialog");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(fullScreenSharedConnector, "fullScreenSharedConnector");
        this.f31348x = ad2;
        this.f31349y = imageCacheManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r7, jc.c r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.hyprmx.android.sdk.activity.q0
            if (r0 == 0) goto L16
            r0 = r8
            com.hyprmx.android.sdk.activity.q0 r0 = (com.hyprmx.android.sdk.activity.q0) r0
            int r1 = r0.f31438e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f31438e = r1
            goto L1b
        L16:
            com.hyprmx.android.sdk.activity.q0 r0 = new com.hyprmx.android.sdk.activity.q0
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f31436c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31438e
            java.lang.String r3 = "webTrafficContainer"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            android.view.ViewGroup$LayoutParams r7 = r0.f31435b
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r0 = r0.f31434a
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r0
            goto L7c
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.hyprmx.android.sdk.webview.d r8 = r7.f31323r
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            android.widget.RelativeLayout r2 = r7.E
            if (r2 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r2 = r5
        L4e:
            com.hyprmx.android.sdk.webview.d r6 = r7.f31323r
            r2.removeView(r6)
            boolean r2 = r7.f31350z
            if (r2 == 0) goto L70
            r2 = 0
            r7.f31350z = r2
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.hyprmx.android.sdk.activity.s0 r6 = new com.hyprmx.android.sdk.activity.s0
            r6.<init>(r7, r5)
            r0.f31434a = r7
            r0.f31435b = r8
            r0.f31438e = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0)
            if (r0 != r1) goto L7c
            goto Lb9
        L70:
            com.hyprmx.android.sdk.webview.d r0 = r7.f31323r
            android.webkit.WebView r0 = r0.f32304a
            r0.stopLoading()
            com.hyprmx.android.sdk.webview.d r0 = r7.f31323r
            r0.a()
        L7c:
            com.hyprmx.android.sdk.webview.d r0 = new com.hyprmx.android.sdk.webview.d
            androidx.appcompat.app.AppCompatActivity r1 = r7.f31306a
            android.content.Context r1 = r1.getBaseContext()
            java.lang.String r2 = "activity.baseContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r2 = 30
            r0.<init>(r1, r5, r5, r2)
            com.hyprmx.android.sdk.fullscreen.k0 r1 = r7.f31318m
            java.lang.String r1 = r1.a()
            com.hyprmx.android.sdk.api.data.a r2 = r7.f31312g
            java.lang.String r2 = r2.a()
            r0.a(r1, r2)
            androidx.appcompat.app.AppCompatActivity r1 = r7.f31306a
            r0.setContainingActivity(r1)
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r7.f31323r = r0
            android.widget.RelativeLayout r0 = r7.E
            if (r0 != 0) goto Lb1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto Lb2
        Lb1:
            r5 = r0
        Lb2:
            com.hyprmx.android.sdk.webview.d r7 = r7.f31323r
            r5.addView(r7, r8)
            kotlin.m r1 = kotlin.m.f77947a
        Lb9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.a(com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController, jc.c):java.lang.Object");
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public final void F() {
        if (this.f31323r.getParent() != null) {
            RelativeLayout relativeLayout = this.E;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webTrafficContainer");
                relativeLayout = null;
            }
            relativeLayout.removeView(this.f31323r);
        }
        super.F();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public final void H() {
        FooterFragment footerFragment;
        super.H();
        LayoutInflater layoutInflater = this.f31306a.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "activity.layoutInflater");
        View viewFindViewById = layoutInflater.inflate(R.layout.hyprmx_web_traffic, (ViewGroup) D(), true).findViewById(R.id.hyprmx_webtraffic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "webTrafficRootLayout.fin…d(R.id.hyprmx_webtraffic)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.G = relativeLayout;
        WebTrafficHeaderFragment webTrafficHeaderFragment = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficLayout");
            relativeLayout = null;
        }
        View viewFindViewById2 = relativeLayout.findViewById(R.id.webtraffic_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "webTrafficLayout.findVie….id.webtraffic_container)");
        RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById2;
        this.E = relativeLayout2;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficContainer");
            relativeLayout2 = null;
        }
        View viewFindViewById3 = relativeLayout2.findViewById(R.id.webview_stub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "webTrafficContainer.find…ewById(R.id.webview_stub)");
        ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
        RelativeLayout relativeLayout3 = this.E;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficContainer");
            relativeLayout3 = null;
        }
        relativeLayout3.removeView(viewFindViewById3);
        RelativeLayout relativeLayout4 = this.E;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficContainer");
            relativeLayout4 = null;
        }
        relativeLayout4.addView(this.f31323r, layoutParams);
        RelativeLayout relativeLayout5 = this.G;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficLayout");
            relativeLayout5 = null;
        }
        View viewFindViewById4 = relativeLayout5.findViewById(R.id.offer_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "webTrafficLayout.findVie…yId(R.id.offer_container)");
        this.F = (RelativeLayout) viewFindViewById4;
        RelativeLayout relativeLayout6 = this.G;
        if (relativeLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficLayout");
            relativeLayout6 = null;
        }
        View viewFindViewById5 = relativeLayout6.findViewById(R.id.fullScreenVideoContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "webTrafficLayout.findVie…fullScreenVideoContainer)");
        RelativeLayout relativeLayout7 = this.F;
        if (relativeLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerContainer");
            relativeLayout7 = null;
        }
        i1.a(relativeLayout7, WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.systemBars());
        Fragment fragmentFindFragmentById = this.f31306a.getSupportFragmentManager().findFragmentById(R.id.hyprmx_footer_fragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.hyprmx.android.sdk.footer.FooterFragment");
        this.A = (FooterFragment) fragmentFindFragmentById;
        Fragment fragmentFindFragmentById2 = this.f31306a.getSupportFragmentManager().findFragmentById(R.id.header_fragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById2, "null cannot be cast to non-null type com.hyprmx.android.sdk.header.WebTrafficHeaderFragment");
        this.C = (WebTrafficHeaderFragment) fragmentFindFragmentById2;
        com.hyprmx.android.sdk.footer.b bVar = this.f31348x.f31535b;
        FooterFragment footerFragment2 = this.A;
        if (footerFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerFragment");
            footerFragment = null;
        } else {
            footerFragment = footerFragment2;
        }
        this.B = new com.hyprmx.android.sdk.footer.e(this, this, bVar, footerFragment, true, this.f31349y);
        com.hyprmx.android.sdk.header.b bVar2 = this.f31348x.f31534a;
        WebTrafficHeaderFragment webTrafficHeaderFragment2 = this.C;
        if (webTrafficHeaderFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderFragment");
        } else {
            webTrafficHeaderFragment = webTrafficHeaderFragment2;
        }
        this.D = new com.hyprmx.android.sdk.header.f(bVar2, webTrafficHeaderFragment, this.f31318m.v(), this);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object b(String str, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new t0(this, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.jsAlertDialog.c
    public final void c(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        this.f31323r.b("javascript:".concat(script), null);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object d(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new v0(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapBack() {
        this.f31323r.f32304a.goBack();
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapForward() {
        this.f31323r.f32304a.goForward();
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapIcon(int i10) {
        HyprMXLog.d("did tap icon at index " + i10);
        this.f31318m.b(i10);
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.URLPresenter
    public final void didTapURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HyprMXLog.d("did tap url " + url);
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31318m.a(url);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object b(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new w0(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object b(boolean z10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new z0(this, null, z10), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object c(boolean z10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new x0(this, null, z10), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object b(int i10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new e1(i10, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object c(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new a1(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public static final void a(HyprMXWebTrafficViewController hyprMXWebTrafficViewController) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i10 = hyprMXWebTrafficViewController.I;
        int i11 = i10 % 60;
        int i12 = (i10 - i11) / 60;
        int i13 = i12 % 60;
        int i14 = (i12 - i13) / 60;
        if (i14 > 0) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            str = String.format(Locale.US, "%d:%2d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i14), Integer.valueOf(i13), Integer.valueOf(i11)}, 3));
        } else {
            kotlin.jvm.internal.r rVar2 = kotlin.jvm.internal.r.f77944a;
            Locale locale = Locale.US;
            str = i13 > 0 ? String.format(locale, "%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i13), Integer.valueOf(i11)}, 2)) : String.format(locale, ":%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        sb2.append(str);
        com.hyprmx.android.sdk.header.f fVar = hyprMXWebTrafficViewController.D;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
            fVar = null;
        }
        String time = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(time, "b.toString()");
        fVar.getClass();
        Intrinsics.checkNotNullParameter(time, "time");
        fVar.f31915b.hideFinishButton();
        fVar.f31915b.hideNextButton();
        fVar.f31915b.hideProgressSpinner();
        try {
            String str2 = String.format(fVar.f31914a.f31901e, Arrays.copyOf(new Object[]{time}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(this, *args)");
            time = str2;
        } catch (UnknownFormatConversionException unused) {
            HyprMXLog.e("UnknownFormatConversionException formatting time.  Using default time format.");
        }
        fVar.f31915b.setCountDown(time);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object a(String str, int i10, String str2, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new u0(i10, this, str2, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public final void a(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.f31318m.z();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController, com.hyprmx.android.sdk.fullscreen.i0
    public final Object a(boolean z10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new y0(this, null, z10), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object a(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new b1(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.fullscreen.i0
    public final Object a(int i10, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new c1(i10, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController, com.hyprmx.android.sdk.fullscreen.i0
    public final Object a(String str, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new f1(this, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }
}
