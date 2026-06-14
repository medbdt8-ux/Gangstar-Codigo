package io.odeeo.internal.l2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import io.odeeo.internal.k2.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends io.odeeo.internal.o2.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public Path f73272e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73272e = new Path();
        a();
    }

    public final void a() {
        this.f73271d = 0;
    }

    public final void clipCanvas$odeeoSdk_release(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipPath(this.f73272e);
    }

    @NotNull
    public final Path getPath$odeeoSdk_release() {
        return this.f73272e;
    }

    public final int getRadius$odeeoSdk_release() {
        return this.f73271d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        clipCanvas$odeeoSdk_release(canvas);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f73269b = i10;
        this.f73270c = i11;
        updatePath$odeeoSdk_release();
    }

    public final void setPath$odeeoSdk_release(@NotNull Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.f73272e = path;
    }

    public final void setRadius(int i10) {
        r rVar = r.f72921a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.f73271d = rVar.densityPixelsToPixels(rVar.getDeviceDensityPixelScale(context), i10);
        invalidate();
    }

    public final void setRadius$odeeoSdk_release(int i10) {
        this.f73271d = i10;
    }

    public final void updatePath$odeeoSdk_release() {
        this.f73272e.reset();
        Path path = this.f73272e;
        RectF rectF = new RectF(0.0f, 0.0f, this.f73269b, this.f73270c);
        float f10 = this.f73271d;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
    }
}
