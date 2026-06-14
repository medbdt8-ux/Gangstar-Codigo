package com.mbridge.msdk.videocommon.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.widget.MBImageView;

/* JADX INFO: loaded from: classes8.dex */
public class RoundImageView extends MBImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f47183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f47184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f47185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Matrix f47186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BitmapShader f47187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RectF f47189j;

    public RoundImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f47186g = new Matrix();
        Paint paint = new Paint();
        this.f47184e = paint;
        paint.setAntiAlias(true);
        this.f47183d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f47182c = 1;
    }

    private Bitmap a(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            q0.b("View", th.getMessage());
            return null;
        }
    }

    private void b() {
        Bitmap bitmapA;
        try {
            Drawable drawable = getDrawable();
            if (drawable == null || (bitmapA = a(drawable)) == null || bitmapA.isRecycled()) {
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f47187h = new BitmapShader(bitmapA, tileMode, tileMode);
            int i10 = this.f47182c;
            float fMax = 1.0f;
            if (i10 == 0) {
                fMax = (this.f47188i * 1.0f) / Math.min(bitmapA.getWidth(), bitmapA.getHeight());
            } else if (i10 == 1) {
                fMax = Math.max((getWidth() * 1.0f) / bitmapA.getWidth(), (getHeight() * 1.0f) / bitmapA.getHeight());
            }
            this.f47186g.setScale(fMax, fMax);
            this.f47187h.setLocalMatrix(this.f47186g);
            this.f47184e.setShader(this.f47187h);
        } catch (Throwable th) {
            q0.b("RoundImageView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.widget.MBImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            if (getDrawable() == null) {
                return;
            }
            b();
            if (this.f47182c == 1) {
                RectF rectF = this.f47189j;
                float f10 = this.f47183d;
                canvas.drawRoundRect(rectF, f10, f10, this.f47184e);
            } else {
                float f11 = this.f47185f;
                canvas.drawCircle(f11, f11, f11, this.f47184e);
            }
        } catch (Throwable th) {
            q0.b("RoundImageView", th.getMessage());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f47182c == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.f47188i = iMin;
            this.f47185f = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
        this.f47182c = bundle.getInt("state_type");
        this.f47183d = bundle.getInt("state_border_radius");
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.f47182c);
        bundle.putInt("state_border_radius", this.f47183d);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f47182c == 1) {
            this.f47189j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public void setBorderRadius(int i10) {
        int iA = v0.a(getContext(), i10);
        if (this.f47183d != iA) {
            this.f47183d = iA;
            invalidate();
        }
    }

    public void setType(int i10) {
        if (this.f47182c != i10) {
            this.f47182c = i10;
            if (i10 != 1 && i10 != 0) {
                this.f47182c = 0;
            }
            requestLayout();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f47186g = new Matrix();
        Paint paint = new Paint();
        this.f47184e = paint;
        paint.setAntiAlias(true);
        this.f47183d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f47182c = 1;
    }

    public RoundImageView(Context context) {
        super(context);
        this.f47186g = new Matrix();
        Paint paint = new Paint();
        this.f47184e = paint;
        paint.setAntiAlias(true);
        this.f47183d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.f47182c = 1;
    }
}
