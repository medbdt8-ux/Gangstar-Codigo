package com.hyprmx.android.sdk.activity;

import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.i1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXBaseFullScreenWebViewController extends HyprMXBaseViewController {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.a f31303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RelativeLayout f31304y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RelativeLayout f31305z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HyprMXBaseFullScreenWebViewController(AppCompatActivity activity, Bundle bundle, com.hyprmx.android.sdk.api.data.a ad2, e hyprMXBaseViewControllerListener, com.hyprmx.android.sdk.webview.z webViewFactory, com.hyprmx.android.sdk.analytics.a clientErrorController, com.hyprmx.android.sdk.presentation.a activityResultListener, com.hyprmx.android.sdk.om.a aVar, com.hyprmx.android.sdk.powersavemode.d powerSaveMode, kotlinx.coroutines.s scope, com.hyprmx.android.sdk.network.l networkConnectionMonitor, com.hyprmx.android.sdk.utility.l0 internetConnectionDialog, com.hyprmx.android.sdk.presentation.p eventPublisher, com.hyprmx.android.sdk.fullscreen.k0 fullScreenSharedConnector) {
        super(activity, bundle, hyprMXBaseViewControllerListener, activityResultListener, powerSaveMode, webViewFactory, aVar, ad2, scope, networkConnectionMonitor, internetConnectionDialog, eventPublisher, fullScreenSharedConnector);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(hyprMXBaseViewControllerListener, "hyprMXBaseViewControllerListener");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Intrinsics.checkNotNullParameter(clientErrorController, "clientErrorController");
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(powerSaveMode, "powerSaveMode");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(networkConnectionMonitor, "networkConnectionMonitor");
        Intrinsics.checkNotNullParameter(internetConnectionDialog, "internetConnectionDialog");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(fullScreenSharedConnector, "fullScreenSharedConnector");
        this.f31303x = clientErrorController;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public final void H() {
        super.H();
        RelativeLayout relativeLayout = new RelativeLayout(this.f31306a);
        this.f31304y = relativeLayout;
        relativeLayout.setId(R.id.hyprmx_offer_container);
        RelativeLayout relativeLayout2 = this.f31304y;
        RelativeLayout relativeLayout3 = null;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerContainer");
            relativeLayout2 = null;
        }
        relativeLayout2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout relativeLayoutD = D();
        RelativeLayout relativeLayout4 = this.f31304y;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerContainer");
            relativeLayout4 = null;
        }
        relativeLayoutD.addView(relativeLayout4, -1, -1);
        this.f31323r.setId(R.id.hyprmx_primary_web_view);
        this.f31323r.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout relativeLayout5 = this.f31304y;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerContainer");
            relativeLayout5 = null;
        }
        relativeLayout5.addView(this.f31323r, -1, -1);
        RelativeLayout relativeLayout6 = this.f31304y;
        if (relativeLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offerContainer");
        } else {
            relativeLayout3 = relativeLayout6;
        }
        i1.a(relativeLayout3, WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.systemBars());
        RelativeLayout relativeLayout7 = new RelativeLayout(this.f31306a);
        this.f31305z = relativeLayout7;
        Intrinsics.checkNotNull(relativeLayout7);
        relativeLayout7.setId(R.id.hyprmx_full_screen_video_container);
        RelativeLayout relativeLayout8 = this.f31305z;
        Intrinsics.checkNotNull(relativeLayout8);
        relativeLayout8.setVisibility(4);
        RelativeLayout relativeLayout9 = this.f31305z;
        Intrinsics.checkNotNull(relativeLayout9);
        relativeLayout9.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        D().addView(this.f31305z, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public final void a(Bundle savedInstanceState) {
        com.hyprmx.android.sdk.om.a aVar;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        if (!this.f31318m.y()) {
            this.f31318m.c();
            this.f31324s = true;
            aVar = this.f31311f;
            if (aVar != null) {
                com.hyprmx.android.sdk.om.c cVar = aVar.f32015c;
                if (cVar != null) {
                    com.iab.omid.library.jungroup.adsession.b bVar = cVar.f32021c;
                    if (bVar != null) {
                        bVar.a();
                    }
                    cVar.f32021c = null;
                }
                aVar.f32015c = null;
            }
        } else {
            if (this.f31318m.g() != null) {
                HyprMXLog.d("loading thank you url");
                String strG = this.f31318m.g();
                if (strG != null) {
                    this.f31323r.b(strG, null);
                    return;
                }
                return;
            }
            this.f31303x.a(com.hyprmx.android.sdk.utility.t.HYPRErrorTypeSDKInternalError, "thank you url cannot be null, when payout is complete.", 4);
            this.f31318m.c();
            this.f31324s = true;
            aVar = this.f31311f;
            if (aVar != null) {
                com.hyprmx.android.sdk.om.c cVar2 = aVar.f32015c;
                if (cVar2 != null) {
                    com.iab.omid.library.jungroup.adsession.b bVar2 = cVar2.f32021c;
                    if (bVar2 != null) {
                        bVar2.a();
                    }
                    cVar2.f32021c = null;
                }
                aVar.f32015c = null;
            }
        }
        this.f31306a.finish();
    }

    @Override // com.hyprmx.android.sdk.jsAlertDialog.c
    public final void c(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        this.f31323r.b("javascript:".concat(script), null);
    }
}
