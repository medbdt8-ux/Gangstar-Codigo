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
public final class hl extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final v6 f66006a;

    public /* synthetic */ hl(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(@NotNull el item, @NotNull lk theme) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(theme, "theme");
        TextView textView = this.f66006a.f68189b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, theme);
        textView.setText(item.b());
        String strA = item.a();
        if (strA != null) {
            km.a(textView, strA, null, null, false, null, 0, null, null, 254, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        v6 v6VarA = v6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(v6VarA, "inflate(...)");
        this.f66006a = v6VarA;
    }
}
