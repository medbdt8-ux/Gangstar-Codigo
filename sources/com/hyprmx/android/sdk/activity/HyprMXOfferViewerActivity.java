package com.hyprmx.android.sdk.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXOfferViewerActivity extends AppCompatActivity implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HyprMXBaseViewController f31332a;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            BuildersKt__Builders_commonKt.launch$default(hyprMXBaseViewController, null, null, new m(hyprMXBaseViewController, i10, i11, intent, null), 3, null);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            hyprMXBaseViewController.f31323r.getWebView().scrollTo(0, 0);
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        HyprMXBaseViewController hyprMXBaseViewControllerA;
        super.onCreate(bundle);
        HyprMXLog.d("onCreate");
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        if (a.a() == null) {
            HyprMXLog.w("Cancelling ad. Cannot recreate HyprMXOfferViewerActivity.");
            finish();
            return;
        }
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
        b bVarA = a.a();
        if (bVarA != null) {
            hyprMXBaseViewControllerA = bVarA.a(this, bundle, this);
            hyprMXBaseViewControllerA.E();
            getLifecycle().addObserver(hyprMXBaseViewControllerA);
            getLifecycle().addObserver(hyprMXBaseViewControllerA.C());
        } else {
            hyprMXBaseViewControllerA = null;
        }
        this.f31332a = hyprMXBaseViewControllerA;
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
        OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, null, false, new g0(this), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        HyprMXLog.d("onDestroy");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            hyprMXBaseViewController.F();
        }
        this.f31332a = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        HyprMXBaseViewController hyprMXBaseViewController;
        HyprMXLog.d(C3411b4.i.f36681t0);
        super.onPause();
        HyprMXBaseViewController hyprMXBaseViewController2 = this.f31332a;
        if (hyprMXBaseViewController2 != null) {
            Intrinsics.checkNotNullParameter(C3411b4.i.f36681t0, NotificationCompat.CATEGORY_EVENT);
            hyprMXBaseViewController2.f31319n.e(C3411b4.i.f36681t0);
            hyprMXBaseViewController2.f31323r.b();
        }
        if (!isFinishing() || (hyprMXBaseViewController = this.f31332a) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(hyprMXBaseViewController, null, null, new l(hyprMXBaseViewController, null), 3, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i10, permissions, grantResults);
        ArrayList permissionResults = new ArrayList();
        int length = permissions.length;
        for (int i11 = 0; i11 < length; i11++) {
            permissionResults.add(new com.hyprmx.android.sdk.utility.s0(grantResults[i11] == 0, permissions[i11]));
        }
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
            HyprMXLog.d("onPermissionResponse - " + i10);
            Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
            hyprMXBaseViewController.f31318m.b(permissionResults, i10);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        HyprMXLog.d(C3411b4.i.f36683u0);
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            Intrinsics.checkNotNullParameter(C3411b4.i.f36683u0, NotificationCompat.CATEGORY_EVENT);
            hyprMXBaseViewController.f31319n.e(C3411b4.i.f36683u0);
            hyprMXBaseViewController.f31318m.a(true);
            hyprMXBaseViewController.f31317l.d();
            hyprMXBaseViewController.f31323r.d();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        HyprMXLog.d("onStart");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            Intrinsics.checkNotNullParameter("onStart", NotificationCompat.CATEGORY_EVENT);
            hyprMXBaseViewController.f31319n.e("onStart");
            if (!hyprMXBaseViewController.f31318m.y()) {
                hyprMXBaseViewController.f31314i.a(hyprMXBaseViewController);
            }
            RelativeLayout relativeLayout = hyprMXBaseViewController.f31321p;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layout");
                relativeLayout = null;
            }
            relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(hyprMXBaseViewController);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        HyprMXLog.d("onStop");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31332a;
        if (hyprMXBaseViewController != null) {
            hyprMXBaseViewController.G();
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        if (z10) {
            WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
            WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
        }
    }
}
