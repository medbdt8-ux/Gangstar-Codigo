package coil.size;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSizeResolvers {
    @NotNull
    public static final <T extends View> ViewSizeResolver create(@NotNull T t10) {
        return create$default(t10, false, 2, null);
    }

    public static /* synthetic */ ViewSizeResolver create$default(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return create(view, z10);
    }

    @NotNull
    public static final <T extends View> ViewSizeResolver create(@NotNull T t10, boolean z10) {
        return new d(t10, z10);
    }
}
