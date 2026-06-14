package io.odeeo.internal.l2;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o {
    public static final void checkForUnsafeZones(int i10, int i11, int i12, @NotNull Rect safeAreaInsets, int i13, int i14) {
        Intrinsics.checkNotNullParameter(safeAreaInsets, "safeAreaInsets");
        int i15 = safeAreaInsets.top;
        int i16 = safeAreaInsets.bottom;
        int i17 = safeAreaInsets.left;
        int i18 = safeAreaInsets.right;
        if (i10 == 0 && i11 == 0) {
            return;
        }
        boolean z10 = true;
        boolean z11 = i10 < i17 || i10 + i12 > i13 - i18;
        if (i11 >= i16 && i11 + i12 <= i14 - i15) {
            z10 = false;
        }
        if (z11) {
            io.odeeo.internal.w1.b.f76269a.d("Icon was displayed at offset X due to unsafe zone restrictions.");
        }
        if (z10) {
            io.odeeo.internal.w1.b.f76269a.d("Icon was displayed at offset Y due to unsafe zone restrictions.");
        }
    }

    @NotNull
    public static final Rect getSafeAreaInsets(@NotNull View view, @Nullable DisplayCutoutCompat displayCutoutCompat) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        if (displayCutoutCompat != null) {
            rect.set(displayCutoutCompat.getSafeInsetLeft(), displayCutoutCompat.getSafeInsetTop(), displayCutoutCompat.getSafeInsetRight(), displayCutoutCompat.getSafeInsetBottom());
        }
        return rect;
    }

    public static /* synthetic */ Rect getSafeAreaInsets$default(View view, DisplayCutoutCompat displayCutoutCompat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
            displayCutoutCompat = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
        }
        return getSafeAreaInsets(view, displayCutoutCompat);
    }

    public static final void setDebounceClickListener(@NotNull View view, long j10, @NotNull oc.a action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setOnClickListener(new d(j10, action));
    }

    public static /* synthetic */ void setDebounceClickListener$default(View view, long j10, oc.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 1000;
        }
        setDebounceClickListener(view, j10, aVar);
    }
}
