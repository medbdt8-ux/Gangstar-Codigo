package io.odeeo.internal.l2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.webkit.WebView;
import io.odeeo.internal.k2.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class l extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f73273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Path f73276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Paint f73277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73276d = new Path();
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f73277e = paint;
        a();
    }

    public final void a() {
        this.f73275c = 0;
    }

    public final int getRadius$odeeoSdk_release() {
        return this.f73275c;
    }

    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.f73276d, this.f73277e);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f73273a = i10;
        this.f73274b = i11;
        updatePath$odeeoSdk_release();
    }

    public final void setRadius(int i10) {
        r rVar = r.f72921a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.f73275c = rVar.densityPixelsToPixels(rVar.getDeviceDensityPixelScale(context), i10);
        invalidate();
    }

    public final void setRadius$odeeoSdk_release(int i10) {
        this.f73275c = i10;
    }

    public final void updatePath$odeeoSdk_release() {
        this.f73276d.reset();
        this.f73276d.setFillType(Path.FillType.INVERSE_WINDING);
        Path path = this.f73276d;
        RectF rectF = new RectF(0.0f, getScrollY(), this.f73273a, getScrollY() + this.f73274b);
        float f10 = this.f73275c;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
    }
}
