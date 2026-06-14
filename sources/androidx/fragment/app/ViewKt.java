package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewKt {
    @NotNull
    public static final <F extends Fragment> F findFragment(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        F f10 = (F) FragmentManager.findFragment(view);
        Intrinsics.checkNotNullExpressionValue(f10, "findFragment(this)");
        return f10;
    }
}
