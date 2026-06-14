package com.kpadplayer.general.loading_progress_view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.kpadplayer.general.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class LoadingProgressView extends View {
    private static final float LINE_WIDTH = 0.037037037f;
    private CircularProgressDrawable mDrawable;

    public LoadingProgressView(Context context) {
        this(context, null);
        setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        CircularProgressDrawable circularProgressDrawable = this.mDrawable;
        if (circularProgressDrawable != null) {
            circularProgressDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.mDrawable.setBounds(0, 0, i10, i11);
    }

    public void setCircleColor(int i10) {
        this.mDrawable.setPaintColor(i10);
    }

    public void setCircleWidth(float f10) {
        this.mDrawable.setStrokeWidth(f10);
    }

    public void setCircleWidthRelativeToSize(float f10) {
        this.mDrawable.setStrokeWidth(f10 * LINE_WIDTH);
    }

    public void startLoadingAnimation() {
        if (this.mDrawable.isRunning()) {
            return;
        }
        setVisibility(0);
        this.mDrawable.start();
    }

    public void stopLoadingAnimation() {
        this.mDrawable.stop();
        setVisibility(8);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.mDrawable || super.verifyDrawable(drawable);
    }

    public LoadingProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setVisibility(8);
    }

    public LoadingProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Point screenSize = Utils.getScreenSize(context);
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(Color.parseColor("#f57900"), Math.min(screenSize.x, screenSize.y) * LINE_WIDTH);
        this.mDrawable = circularProgressDrawable;
        circularProgressDrawable.setCallback(this);
    }
}
