package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.ironsource.C3728tf;
import com.ironsource.Cf;
import com.ironsource.Hf;
import com.ironsource.S8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class TestSuiteActivity extends Activity implements S8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RelativeLayout f38294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Hf f38295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Cf f38296c;

    private final String a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    private final JSONObject b() {
        JSONObject jSONObject;
        String strB = new C3728tf().b(this);
        if (strB != null) {
            try {
                jSONObject = strB.length() == 0 ? new JSONObject() : new JSONObject(strB);
            } catch (Exception unused) {
                return new JSONObject();
            }
        }
        return jSONObject;
    }

    @NotNull
    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.f38294a;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContainer");
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.ironsource.S8
    public void onClosed() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.a
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.a(this.f38297a);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f38294a = relativeLayout;
        setContentView(relativeLayout, c());
        Hf hf = new Hf(this, this, b(), a());
        this.f38295b = hf;
        Cf cf = new Cf(hf);
        this.f38296c = cf;
        cf.d();
        RelativeLayout relativeLayout2 = this.f38294a;
        Hf hf2 = null;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            relativeLayout2 = null;
        }
        Hf hf3 = this.f38295b;
        if (hf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
        } else {
            hf2 = hf3;
        }
        relativeLayout2.addView(hf2.d(), c());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Cf cf = this.f38296c;
        Hf hf = null;
        if (cf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNativeBridge");
            cf = null;
        }
        cf.a();
        RelativeLayout relativeLayout = this.f38294a;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        Hf hf2 = this.f38295b;
        if (hf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
        } else {
            hf = hf2;
        }
        hf.a();
        super.onDestroy();
    }

    @Override // com.ironsource.S8
    public void onUIReady() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.b
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.b(this.f38298a);
            }
        });
    }

    private final RelativeLayout.LayoutParams c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TestSuiteActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TestSuiteActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Hf hf = this$0.f38295b;
        Hf hf2 = null;
        if (hf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
            hf = null;
        }
        if (hf.c().getParent() == null) {
            RelativeLayout relativeLayout = this$0.f38294a;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                relativeLayout = null;
            }
            Hf hf3 = this$0.f38295b;
            if (hf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
                hf3 = null;
            }
            relativeLayout.removeView(hf3.d());
            RelativeLayout relativeLayout2 = this$0.f38294a;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                relativeLayout2 = null;
            }
            Hf hf4 = this$0.f38295b;
            if (hf4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
                hf4 = null;
            }
            relativeLayout2.addView(hf4.c(), this$0.c());
            Hf hf5 = this$0.f38295b;
            if (hf5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewWrapper");
            } else {
                hf2 = hf5;
            }
            hf2.b();
        }
    }
}
