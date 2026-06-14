package io.bidmachine.rendering.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.rendering.internal.h;
import io.bidmachine.rendering.internal.l;
import io.bidmachine.rendering.internal.x;
import io.bidmachine.rendering.model.AppearanceParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends View implements l, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f64385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f64386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64387c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f64385a = new Paint(1);
        this.f64387c = h.f63987c;
    }

    @VisibleForTesting
    public static /* synthetic */ void getLineBackgroundColor$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLineColor$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLinePaint$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPercent$annotations() {
    }

    @Override // io.bidmachine.rendering.internal.l
    public void a(AppearanceParams appearanceParams) {
        Intrinsics.checkNotNullParameter(appearanceParams, "appearanceParams");
        Integer fillColor = appearanceParams.getFillColor();
        if (fillColor != null) {
            this.f64388e = fillColor.intValue();
        }
        Integer strokeColor = appearanceParams.getStrokeColor();
        if (strokeColor != null) {
            this.f64387c = strokeColor.intValue();
        }
    }

    public final int getLineBackgroundColor() {
        return this.f64388e;
    }

    public final int getLineColor() {
        return this.f64387c;
    }

    @NotNull
    public final Paint getLinePaint() {
        return this.f64385a;
    }

    public final float getPercent() {
        return this.f64386b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float measuredHeight = (getMeasuredHeight() / 2.0f) + getPaddingTop();
        this.f64385a.setColor(this.f64388e);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + width, measuredHeight, this.f64385a);
        this.f64385a.setColor(this.f64387c);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + ((width * this.f64386b) / 100), measuredHeight, this.f64385a);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f64385a.setStrokeWidth(getMeasuredHeight());
    }

    public final void setLineBackgroundColor(int i10) {
        this.f64388e = i10;
    }

    public final void setLineColor(int i10) {
        this.f64387c = i10;
    }

    public final void setPercent(float f10) {
        this.f64386b = f10;
    }

    @Override // io.bidmachine.rendering.internal.x
    public void a(long j10, long j11, float f10) {
        this.f64386b = f10;
        postInvalidate();
    }
}
