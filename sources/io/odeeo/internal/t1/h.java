package io.odeeo.internal.t1;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface h {

    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Rect f75271a = new Rect();

        @Override // io.odeeo.internal.t1.h
        public float visibleRatio(@NotNull View view) {
            int width;
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.isShown() && (width = view.getWidth() * view.getHeight()) != 0) {
                return m.coerceIn((view.getGlobalVisibleRect(this.f75271a) ? this.f75271a.width() * this.f75271a.height() : 0) / width, 0.0f, 1.0f);
            }
            return 0.0f;
        }
    }

    float visibleRatio(@NotNull View view);
}
