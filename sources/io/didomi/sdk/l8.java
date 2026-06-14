package io.didomi.sdk;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l8 {
    public static final void a(@NotNull ImageView imageView, @ColorInt int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (Build.VERSION.SDK_INT < 29) {
            imageView.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
        } else {
            androidx.compose.ui.graphics.b1.a();
            imageView.setColorFilter(androidx.compose.ui.graphics.a1.a(i10, BlendMode.SRC_IN));
        }
    }
}
