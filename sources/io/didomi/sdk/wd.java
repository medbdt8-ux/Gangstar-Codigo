package io.didomi.sdk;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.facebook.internal.FacebookRequestErrorClassification;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class wd extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f68341d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final r6 f68342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h9 f68343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ok f68344c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            wd.this.f68342a.getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(wd.this.f68342a.getRoot());
            if (wd.this.f68342a.f67484d.getLineCount() > 1) {
                constraintSet.connect(wd.this.f68342a.f67484d.getId(), 7, 0, 7);
                constraintSet.connect(wd.this.f68342a.f67483c.getId(), 3, wd.this.f68342a.f67484d.getId(), 4);
                constraintSet.connect(wd.this.f68342a.f67483c.getId(), 6, wd.this.f68342a.f67484d.getId(), 6);
                constraintSet.clear(wd.this.f68342a.f67483c.getId(), 7);
            } else {
                constraintSet.connect(wd.this.f68342a.f67484d.getId(), 7, wd.this.f68342a.f67483c.getId(), 6);
                constraintSet.connect(wd.this.f68342a.f67483c.getId(), 3, 0, 3);
                constraintSet.connect(wd.this.f68342a.f67483c.getId(), 6, wd.this.f68342a.f67484d.getId(), 7);
                constraintSet.connect(wd.this.f68342a.f67483c.getId(), 7, 0, 7);
            }
            constraintSet.applyTo(wd.this.f68342a.getRoot());
        }
    }

    public /* synthetic */ wd(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @NotNull
    public final h9 getLanguagesHelper() {
        h9 h9Var = this.f68343b;
        if (h9Var != null) {
            return h9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("languagesHelper");
        return null;
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.f68344c;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    public final void setLanguagesHelper(@NotNull h9 h9Var) {
        Intrinsics.checkNotNullParameter(h9Var, "<set-?>");
        this.f68343b = h9Var;
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.f68344c = okVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        r6 r6VarA = r6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(r6VarA, "inflate(...)");
        this.f68342a = r6VarA;
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
    }

    public final void a(int i10, @NotNull String label, @NotNull String durationLabel) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(durationLabel, "durationLabel");
        if (this.f68344c == null) {
            return;
        }
        TextView textView = this.f68342a.f67482b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, getThemeProvider().i().n());
        textView.setText("•");
        TextView textView2 = this.f68342a.f67484d;
        Intrinsics.checkNotNull(textView2);
        nk.a(textView2, getThemeProvider().i().n());
        textView2.setText(label);
        TextView textView3 = this.f68342a.f67483c;
        Intrinsics.checkNotNull(textView3);
        a(textView3, R.color.didomi_retention_time_background, 4);
        nk.a(textView3, lk.a(getThemeProvider().i().c(), null, ViewCompat.MEASURED_STATE_MASK, null, 5, null));
        SpannableString spannableString = new SpannableString(durationLabel);
        int length = spannableString.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            } else if (Character.isDigit(spannableString.charAt(i11))) {
                break;
            } else {
                i11++;
            }
        }
        spannableString.setSpan(new StyleSpan(1), 0, i11 - 1, 33);
        textView3.setText(spannableString);
        this.f68342a.getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new b());
        km.a(this, label + ", " + durationLabel, null, null, false, null, 0, Integer.valueOf(i10), null, FacebookRequestErrorClassification.EC_INVALID_TOKEN, null);
    }

    private final void a(TextView textView, @ColorRes int i10, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(i11 * textView.getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(ContextCompat.getColor(textView.getContext(), i10));
        textView.setBackground(gradientDrawable);
    }
}
