package com.hyprmx.android.sdk.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsCompat;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.i1;
import com.tapjoy.TJAdUnitConstants;
import io.didomi.sdk.user.model.UserAuth;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXNoOffersActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f31329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f31330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31331c;

    public static final void a(HyprMXNoOffersActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.hyprmx.android.sdk.api.data.s sVar;
        com.hyprmx.android.sdk.api.data.j jVar;
        int color;
        super.onCreate(bundle);
        c cVar = a.f31353c;
        if (cVar == null) {
            HyprMXLog.w("Cancelling ad. Cannot recreate HyprMXNoOffersActivity.");
            finish();
            return;
        }
        Intrinsics.checkNotNullParameter(this, "activity");
        this.f31329a = new e0(cVar.f31362a, cVar.f31363b, cVar.f31364c);
        int i10 = 0;
        if (bundle != null) {
            HyprMXLog.d("Cancelling ad because activity was destroyed.");
            e0 e0Var = this.f31329a;
            if (e0Var != null) {
                BuildersKt__Builders_commonKt.launch$default(e0Var, null, null, new d0(e0Var, false, null), 3, null);
            }
            finish();
            return;
        }
        setContentView(R.layout.hyprmx_no_ad);
        View viewFindViewById = findViewById(R.id.hyprmx_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.hyprmx_close_button)");
        ImageView imageView = (ImageView) viewFindViewById;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: v4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyprMXNoOffersActivity.a(this.f82848a, view);
            }
        });
        View viewFindViewById2 = findViewById(R.id.hyprmx_no_ad_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.hyprmx_no_ad_title)");
        TextView textView = (TextView) viewFindViewById2;
        this.f31330b = textView;
        e0 e0Var2 = this.f31329a;
        if (e0Var2 != null && (sVar = e0Var2.f31381b) != null && (jVar = sVar.f31527a) != null) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView = null;
            }
            textView.setText(jVar.f31514a);
            TextView textView2 = this.f31330b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView2 = null;
            }
            String color2 = jVar.f31515b;
            Intrinsics.checkNotNullParameter(color2, "color");
            try {
                try {
                    color = Color.parseColor(UserAuth.SUFFIX_SEPARATOR + color2);
                } catch (IllegalArgumentException e10) {
                    HyprMXLog.d(e10.getMessage());
                }
            } catch (IllegalArgumentException unused) {
                color = Color.parseColor(UserAuth.SUFFIX_SEPARATOR + Integer.toHexString((int) (255 * 1.0f)) + color2);
            }
            i10 = color;
            textView2.setTextColor(i10);
            TextView textView3 = this.f31330b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView3 = null;
            }
            textView3.setTextSize(jVar.f31516c);
        }
        View viewFindViewById3 = findViewById(R.id.hyprmx_header);
        View rootView = viewFindViewById3 != null ? viewFindViewById3.getRootView() : null;
        if (rootView != null) {
            i1.a(rootView, WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.systemBars());
        }
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
        OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, null, false, new f0(this), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        e0 e0Var;
        if (!this.f31331c && (e0Var = this.f31329a) != null) {
            BuildersKt__Builders_commonKt.launch$default(e0Var, null, null, new d0(e0Var, false, null), 3, null);
        }
        super.onDestroy();
    }
}
