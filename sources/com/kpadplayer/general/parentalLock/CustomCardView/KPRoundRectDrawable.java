package com.kpadplayer.general.parentalLock.CustomCardView;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes7.dex */
class KPRoundRectDrawable extends Drawable {
    private final RectF mBoundsF;
    private final Rect mBoundsI;
    private boolean mInsetForPadding = false;
    private boolean mInsetForRadius = true;
    private float mPadding;
    private final Paint mPaint;
    private float mRadius;

    public KPRoundRectDrawable(int i10, float f10) {
        this.mRadius = f10;
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setColor(i10);
        this.mBoundsF = new RectF();
        this.mBoundsI = new Rect();
    }

    private void updateBounds(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.mBoundsF.set(rect.left, rect.top, rect.right, rect.bottom);
        this.mBoundsI.set(rect);
        if (this.mInsetForPadding) {
            this.mBoundsI.inset((int) Math.ceil(KPRoundRectDrawableWithShadow.calculateHorizontalPadding(this.mPadding, this.mRadius, this.mInsetForRadius)), (int) Math.ceil(KPRoundRectDrawableWithShadow.calculateVerticalPadding(this.mPadding, this.mRadius, this.mInsetForRadius)));
            this.mBoundsF.set(this.mBoundsI);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.mBoundsF;
        float f10 = this.mRadius;
        canvas.drawRoundRect(rectF, f10, f10, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.mBoundsI, this.mRadius);
    }

    float getPadding() {
        return this.mPadding;
    }

    public float getRadius() {
        return this.mRadius;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        updateBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    public void setColor(int i10) {
        this.mPaint.setColor(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    void setPadding(float f10, boolean z10, boolean z11) {
        if (f10 == this.mPadding && this.mInsetForPadding == z10 && this.mInsetForRadius == z11) {
            return;
        }
        this.mPadding = f10;
        this.mInsetForPadding = z10;
        this.mInsetForRadius = z11;
        updateBounds(null);
        invalidateSelf();
    }

    void setRadius(float f10) {
        if (f10 == this.mRadius) {
            return;
        }
        this.mRadius = f10;
        updateBounds(null);
        invalidateSelf();
    }
}
