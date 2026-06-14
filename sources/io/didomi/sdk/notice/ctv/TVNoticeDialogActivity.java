package io.didomi.sdk.notice.ctv;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import io.didomi.sdk.Log;
import io.didomi.sdk.R;
import io.didomi.sdk.gf;
import io.didomi.sdk.notice.ctv.a;
import io.didomi.sdk.p2;
import io.didomi.sdk.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TVNoticeDialogActivity extends s implements a.InterfaceC0918a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final a f66969d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p2 f66970e;

    public static final class a extends OnBackPressedCallback {
        a() {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (TVNoticeDialogActivity.this.getSupportFragmentManager().getFragments().size() == 1) {
                return;
            }
            TVNoticeDialogActivity.this.getSupportFragmentManager().popBackStack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TVNoticeDialogActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a(this$0.getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.QR_CODE") != null);
    }

    private final void m() {
        if (getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.QR_CODE") != null) {
            return;
        }
        a(true);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_notice_secondary, new gf(), "io.didomi.dialog.QR_CODE").addToBackStack("io.didomi.dialog.QR_CODE").commit();
    }

    @Override // io.didomi.sdk.notice.ctv.a.InterfaceC0918a
    public void e() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        p2 p2VarA = p2.a(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(p2VarA, "inflate(...)");
        this.f66970e = p2VarA;
        p2 p2Var = null;
        if (p2VarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            p2VarA = null;
        }
        setContentView(p2VarA.getRoot());
        p2 p2Var2 = this.f66970e;
        if (p2Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            p2Var = p2Var2;
        }
        View viewCtvNoticeBackground = p2Var.f67190d;
        Intrinsics.checkNotNullExpressionValue(viewCtvNoticeBackground, "viewCtvNoticeBackground");
        a(viewCtvNoticeBackground);
        getOnBackPressedDispatcher().addCallback(this, this.f66969d);
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: io.didomi.sdk.notice.ctv.b
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                TVNoticeDialogActivity.a(this.f66994a);
            }
        });
        l();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        getWindow().setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), 0, 0, 0, 0));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
    }

    private final void l() {
        if (getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.CONSENT_POPUP") != null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.container_ctv_notice_primary, new io.didomi.sdk.notice.ctv.a(), "io.didomi.dialog.CONSENT_POPUP").commit();
    }

    @Override // io.didomi.sdk.notice.ctv.a.InterfaceC0918a
    public void a() {
        m();
    }

    private final void a(boolean z10) {
        if (z10) {
            g();
        } else {
            h();
        }
        p2 p2Var = this.f66970e;
        if (p2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            p2Var = null;
        }
        FrameLayout frameLayout = p2Var.f67188b;
        frameLayout.setDescendantFocusability(z10 ? 393216 : 131072);
        frameLayout.setImportantForAccessibility(z10 ? 4 : 0);
        if (z10) {
            return;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.CONSENT_POPUP");
        io.didomi.sdk.notice.ctv.a aVar = fragmentFindFragmentByTag instanceof io.didomi.sdk.notice.ctv.a ? (io.didomi.sdk.notice.ctv.a) fragmentFindFragmentByTag : null;
        if (aVar == null) {
            Log.w$default("Cannot revert focus, notice fragment is null.", null, 2, null);
        } else {
            aVar.d();
        }
    }
}
