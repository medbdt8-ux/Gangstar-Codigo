package com.kpadplayer.general.parentalLock;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes7.dex */
public class XViewDrawable extends Drawable {
    private int mDefaultColor;
    private int mHeight;
    private int mWidth;
    private Paint mXPaint = new Paint(1);

    public XViewDrawable(Context context, int i10) {
        this.mDefaultColor = i10;
        init(context);
    }

    private static int getStrokeSizeByScreenLayout(Context context) {
        int i10 = context.getResources().getConfiguration().screenLayout & 15;
        if (i10 == 1) {
            return 5;
        }
        if (i10 != 2) {
            return (i10 == 3 || i10 == 4) ? 5 : 9;
        }
        return 8;
    }

    private void init(Context context) {
        this.mXPaint.setDither(true);
        Paint paint = new Paint(1);
        this.mXPaint = paint;
        paint.setColor(this.mDefaultColor);
        this.mXPaint.setStrokeWidth(getStrokeSizeByScreenLayout(context));
        this.mXPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mXPaint.setDither(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawLine(0.0f, this.mHeight, this.mWidth, 0.0f, this.mXPaint);
        canvas.drawLine(0.0f, 0.0f, this.mWidth, this.mHeight, this.mXPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mWidth = rect.width();
        this.mHeight = rect.height();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.mXPaint.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mXPaint.setColorFilter(colorFilter);
    }
}
