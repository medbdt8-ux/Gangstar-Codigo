package io.didomi.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.internal.FacebookRequestErrorClassification;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class fe extends LinearLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f65748c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final m6 f65749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ok f65750b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ fe(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(int i10, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (this.f65750b == null) {
            return;
        }
        TextView textView = this.f65749a.f66556b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, getThemeProvider().i().n());
        textView.setText("•");
        TextView textView2 = this.f65749a.f66557c;
        Intrinsics.checkNotNull(textView2);
        nk.a(textView2, getThemeProvider().i().n());
        textView2.setText(label);
        km.a(this, label, null, null, false, null, 0, Integer.valueOf(i10), null, FacebookRequestErrorClassification.EC_INVALID_TOKEN, null);
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.f65750b;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.f65750b = okVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        m6 m6VarA = m6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(m6VarA, "inflate(...)");
        this.f65749a = m6VarA;
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
    }
}
