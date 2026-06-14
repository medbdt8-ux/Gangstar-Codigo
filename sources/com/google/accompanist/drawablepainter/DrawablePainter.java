package com.google.accompanist.drawablepainter;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidColorFilter_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.b;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class DrawablePainter extends Painter implements RememberObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f20479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableState f20480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableState f20481c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f20482e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            iArr[LayoutDirection.Ltr.ordinal()] = 1;
            iArr[LayoutDirection.Rtl.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DrawablePainter(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f20479a = drawable;
        this.f20480b = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.f20481c = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1652boximpl(DrawablePainterKt.a(drawable)), null, 2, null);
        this.f20482e = g.lazy(new oc.a() { // from class: com.google.accompanist.drawablepainter.DrawablePainter$callback$2

            public static final class a implements Drawable.Callback {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ DrawablePainter f20483a;

                a(DrawablePainter drawablePainter) {
                    this.f20483a = drawablePainter;
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void invalidateDrawable(@NotNull Drawable d10) {
                    Intrinsics.checkNotNullParameter(d10, "d");
                    DrawablePainter drawablePainter = this.f20483a;
                    drawablePainter.d(drawablePainter.b() + 1);
                    DrawablePainter drawablePainter2 = this.f20483a;
                    drawablePainter2.e(DrawablePainterKt.a(drawablePainter2.getDrawable()));
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void scheduleDrawable(@NotNull Drawable d10, @NotNull Runnable what, long j10) {
                    Intrinsics.checkNotNullParameter(d10, "d");
                    Intrinsics.checkNotNullParameter(what, "what");
                    DrawablePainterKt.b().postAtTime(what, j10);
                }

                @Override // android.graphics.drawable.Drawable.Callback
                public void unscheduleDrawable(@NotNull Drawable d10, @NotNull Runnable what) {
                    Intrinsics.checkNotNullParameter(d10, "d");
                    Intrinsics.checkNotNullParameter(what, "what");
                    DrawablePainterKt.b().removeCallbacks(what);
                }
            }

            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final a invoke() {
                return new a(this.this$0);
            }
        });
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    private final Drawable.Callback a() {
        return (Drawable.Callback) this.f20482e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final int b() {
        return ((Number) this.f20480b.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long c() {
        return ((Size) this.f20481c.getValue()).m1669unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i10) {
        this.f20480b.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(long j10) {
        this.f20481c.setValue(Size.m1652boximpl(j10));
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float f10) {
        this.f20479a.setAlpha(m.coerceIn(b.roundToInt(f10 * 255), 0, 255));
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(ColorFilter colorFilter) {
        this.f20479a.setColorFilter(colorFilter != null ? AndroidColorFilter_androidKt.asAndroidColorFilter(colorFilter) : null);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyLayoutDirection(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Drawable drawable = this.f20479a;
        int i10 = a.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return drawable.setLayoutDirection(i11);
    }

    @NotNull
    public final Drawable getDrawable() {
        return this.f20479a;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2394getIntrinsicSizeNHjbRc() {
        return c();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        onForgotten();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        Canvas canvas = drawScope.getDrawContext().getCanvas();
        b();
        this.f20479a.setBounds(0, 0, b.roundToInt(Size.m1664getWidthimpl(drawScope.mo2325getSizeNHjbRc())), b.roundToInt(Size.m1661getHeightimpl(drawScope.mo2325getSizeNHjbRc())));
        try {
            canvas.save();
            this.f20479a.draw(AndroidCanvas_androidKt.getNativeCanvas(canvas));
        } finally {
            canvas.restore();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        Object obj = this.f20479a;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.f20479a.setVisible(false, false);
        this.f20479a.setCallback(null);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
        this.f20479a.setCallback(a());
        this.f20479a.setVisible(true, true);
        Object obj = this.f20479a;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }
}
