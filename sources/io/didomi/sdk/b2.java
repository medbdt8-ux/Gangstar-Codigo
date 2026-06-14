package io.didomi.sdk;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.facebook.internal.FacebookRequestErrorClassification;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b2 extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f65330c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final l6 f65331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ok f65332b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ b2(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(int i10, @NotNull z1 dataProcessingDisplay) {
        String strA;
        Intrinsics.checkNotNullParameter(dataProcessingDisplay, "dataProcessingDisplay");
        if (this.f65332b == null) {
            return;
        }
        ImageView imageView = this.f65331a.f66473b;
        Intrinsics.checkNotNull(imageView);
        l8.a(imageView, getThemeProvider().i().n().b());
        imageView.setPadding(0, this.f65331a.f66474c.getLineHeight() / 2, 0, 0);
        TextView textView = this.f65331a.f66474c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, getThemeProvider().i().n());
        textView.setText(kotlin.text.j.trim(dataProcessingDisplay.a()).toString());
        TextView textView2 = this.f65331a.f66475d;
        if (dataProcessingDisplay.b() == null) {
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(textView2);
            a(textView2, R.color.didomi_retention_time_background, 4);
            nk.a(textView2, lk.a(getThemeProvider().i().c(), null, ViewCompat.MEASURED_STATE_MASK, null, 5, null));
            r rVar = r.f77944a;
            String str = String.format("<b>%s</b> %s", Arrays.copyOf(new Object[]{dataProcessingDisplay.c(), dataProcessingDisplay.b()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(he.n(str));
        }
        if (dataProcessingDisplay.b() != null) {
            strA = dataProcessingDisplay.a() + ", " + dataProcessingDisplay.c() + " " + dataProcessingDisplay.b();
        } else {
            strA = dataProcessingDisplay.a();
        }
        km.a(this, strA, null, null, false, null, 0, Integer.valueOf(i10), null, FacebookRequestErrorClassification.EC_INVALID_TOKEN, null);
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.f65332b;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.f65332b = okVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        l6 l6VarA = l6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(l6VarA, "inflate(...)");
        this.f65331a = l6VarA;
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
    }

    private final void a(TextView textView, @ColorRes int i10, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(i11 * textView.getResources().getDisplayMetrics().density);
        gradientDrawable.setColor(ContextCompat.getColor(textView.getContext(), i10));
        textView.setBackground(gradientDrawable);
    }
}
