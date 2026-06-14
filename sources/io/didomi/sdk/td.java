package io.didomi.sdk;

import android.graphics.Rect;
import android.view.View;
import android.widget.ScrollView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class td {
    public static final boolean a(@NotNull ScrollView scrollView, @NotNull View children) {
        Intrinsics.checkNotNullParameter(scrollView, "<this>");
        Intrinsics.checkNotNullParameter(children, "children");
        Rect rect = new Rect();
        scrollView.getDrawingRect(rect);
        return rect.bottom >= ((int) (children.getY() + ((float) children.getHeight())));
    }
}
