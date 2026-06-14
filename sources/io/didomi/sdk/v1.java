package io.didomi.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v1 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final k6 f68145a;

    public /* synthetic */ v1(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(@NotNull u1 dataCategoryDisplay, @NotNull lk theme) {
        Intrinsics.checkNotNullParameter(dataCategoryDisplay, "dataCategoryDisplay");
        Intrinsics.checkNotNullParameter(theme, "theme");
        TextView textView = this.f68145a.f66301c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, theme);
        textView.setText(dataCategoryDisplay.b());
        TextView textView2 = this.f68145a.f66300b;
        Intrinsics.checkNotNull(textView2);
        nk.a(textView2, theme);
        textView2.setText(dataCategoryDisplay.a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        k6 k6VarA = k6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(k6VarA, "inflate(...)");
        this.f68145a = k6VarA;
    }
}
