package io.didomi.sdk.purpose.mobile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.l8;
import io.didomi.sdk.lm;
import io.didomi.sdk.nk;
import io.didomi.sdk.ok;
import io.didomi.sdk.q6;
import io.didomi.sdk.s2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PurposesFooterView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private String f67309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ok f67310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private q6 f67311c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PurposesFooterView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void a(PurposesFooterView purposesFooterView, boolean z10, boolean z11, boolean z12, Boolean bool, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bool = null;
        }
        purposesFooterView.a(z10, z11, z12, bool);
    }

    public final void b() {
        TextView textView;
        Button saveButton$android_release = getSaveButton$android_release();
        if (saveButton$android_release != null) {
            lm.b(saveButton$android_release);
        }
        q6 q6Var = this.f67311c;
        if (q6Var == null || (textView = q6Var.f67347f) == null) {
            return;
        }
        textView.setText((CharSequence) null);
        textView.setVisibility(8);
    }

    @Nullable
    public final Button getAgreeToAllButton$android_release() {
        q6 q6Var = this.f67311c;
        if (q6Var != null) {
            return q6Var.f67343b;
        }
        return null;
    }

    @Nullable
    public final String getDescriptionText() {
        return this.f67309a;
    }

    @Nullable
    public final Button getDisagreeToAllButton$android_release() {
        q6 q6Var = this.f67311c;
        if (q6Var != null) {
            return q6Var.f67344c;
        }
        return null;
    }

    @Nullable
    public final ImageView getLogoImage$android_release() {
        q6 q6Var = this.f67311c;
        if (q6Var != null) {
            return q6Var.f67346e;
        }
        return null;
    }

    @Nullable
    public final Button getSaveButton$android_release() {
        q6 q6Var = this.f67311c;
        if (q6Var != null) {
            return q6Var.f67345d;
        }
        return null;
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.f67310b;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f67311c = null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        TextView textView;
        super.onFinishInflate();
        this.f67311c = q6.a(LayoutInflater.from(getContext()), this, true);
        if (isInEditMode() || this.f67310b == null) {
            return;
        }
        q6 q6Var = this.f67311c;
        if (q6Var != null && (textView = q6Var.f67347f) != null) {
            nk.a(textView, getThemeProvider().i().d());
        }
        ImageView logoImage$android_release = getLogoImage$android_release();
        if (logoImage$android_release != null) {
            l8.a(logoImage$android_release, getThemeProvider().g());
        }
    }

    public final void setDescriptionText(@Nullable String str) {
        TextView textView;
        this.f67309a = str;
        q6 q6Var = this.f67311c;
        if (q6Var == null || (textView = q6Var.f67347f) == null || textView.getVisibility() != 0) {
            return;
        }
        textView.setText(str);
        requestLayout();
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.f67310b = okVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PurposesFooterView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(boolean z10, boolean z11, boolean z12, @Nullable Boolean bool) {
        Button saveButton$android_release = getSaveButton$android_release();
        if (saveButton$android_release != null) {
            saveButton$android_release.setVisibility(z10 ? 0 : 8);
        }
        Button agreeToAllButton$android_release = getAgreeToAllButton$android_release();
        if (agreeToAllButton$android_release != null) {
            agreeToAllButton$android_release.setVisibility(z12 ? 0 : 8);
        }
        Button disagreeToAllButton$android_release = getDisagreeToAllButton$android_release();
        if (disagreeToAllButton$android_release != null) {
            disagreeToAllButton$android_release.setVisibility(z12 ? 0 : 8);
        }
        if (!z10) {
            q6 q6Var = this.f67311c;
            TextView textView = q6Var != null ? q6Var.f67347f : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (z11) {
            b();
        } else {
            a();
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                Button agreeToAllButton$android_release2 = getAgreeToAllButton$android_release();
                if (agreeToAllButton$android_release2 != null) {
                    lm.b(agreeToAllButton$android_release2);
                }
                Button disagreeToAllButton$android_release2 = getDisagreeToAllButton$android_release();
                if (disagreeToAllButton$android_release2 != null) {
                    lm.b(disagreeToAllButton$android_release2);
                    return;
                }
                return;
            }
            Button agreeToAllButton$android_release3 = getAgreeToAllButton$android_release();
            if (agreeToAllButton$android_release3 != null) {
                lm.a(agreeToAllButton$android_release3);
            }
            Button disagreeToAllButton$android_release3 = getDisagreeToAllButton$android_release();
            if (disagreeToAllButton$android_release3 != null) {
                lm.a(disagreeToAllButton$android_release3);
            }
        }
    }

    public /* synthetic */ PurposesFooterView(Context context, AttributeSet attributeSet, int i10, int i11, l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurposesFooterView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        s2 component$android_release;
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode() || (component$android_release = Didomi.Companion.getInstance().getComponent$android_release()) == null) {
            return;
        }
        component$android_release.a(this);
    }

    public final void a() {
        TextView textView;
        Button saveButton$android_release = getSaveButton$android_release();
        if (saveButton$android_release != null) {
            lm.a(saveButton$android_release);
        }
        q6 q6Var = this.f67311c;
        if (q6Var == null || (textView = q6Var.f67347f) == null) {
            return;
        }
        textView.setText(this.f67309a);
        textView.setVisibility(0);
    }
}
