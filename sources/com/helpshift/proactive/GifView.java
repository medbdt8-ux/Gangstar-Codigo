package com.helpshift.proactive;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Movie;
import android.graphics.Paint;
import android.view.View;
import com.helpshift.log.HSLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes7.dex */
public class GifView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Movie f31148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f31149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f31150c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f31151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f31152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f31153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ScaleType f31154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f31155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f31156j;

    public enum ScaleType {
        CENTER_CROP,
        FIT_CENTER,
        FIT_XY
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31161a;

        static {
            int[] iArr = new int[ScaleType.values().length];
            f31161a = iArr;
            try {
                iArr[ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31161a[ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31161a[ScaleType.FIT_XY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public GifView(Context context) {
        super(context);
        this.f31149b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.f31150c = 0L;
        this.f31152f = 1.0f;
        this.f31153g = 1.0f;
        this.f31154h = ScaleType.CENTER_CROP;
        this.f31155i = 1.0f;
        this.f31156j = "GifView";
    }

    private void a(Canvas canvas, float f10, float f11, float f12, float f13) {
        float f14;
        float f15 = 0.0f;
        if (f12 <= 0.0f || f13 <= 0.0f || f10 <= 0.0f || f11 <= 0.0f) {
            return;
        }
        float f16 = f10 / f12;
        float f17 = f11 / f13;
        float fMin = Math.min(f16, f17);
        float fMax = Math.max(f16, f17);
        int i10 = a.f31161a[this.f31154h.ordinal()];
        if (i10 == 1) {
            f15 = (f10 - (f12 * fMin)) / 2.0f;
            f14 = (f11 - (f13 * fMin)) / 2.0f;
        } else if (i10 == 2) {
            f15 = (f10 - (f12 * fMax)) / 2.0f;
            f14 = (f11 - (f13 * fMax)) / 2.0f;
            fMin = fMax;
        } else {
            if (i10 == 3) {
                canvas.save();
                canvas.translate(0.0f, 0.0f);
                canvas.scale(f16, f17);
                return;
            }
            fMin = 1.0f;
            f14 = 0.0f;
        }
        canvas.translate(f15, f14);
        canvas.scale(fMin, fMin);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            if (this.f31148a == null) {
                return;
            }
            float width = getWidth();
            float height = getHeight();
            float fWidth = this.f31148a.width();
            float fHeight = this.f31148a.height();
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f31150c) % ((long) Math.max(this.f31148a.duration(), 1000)));
            int iSave = canvas.save();
            InAppViewUtil.i(canvas, this.f31149b, width, height);
            a(canvas, width, height, fWidth, fHeight);
            this.f31148a.setTime(iCurrentTimeMillis);
            this.f31148a.draw(canvas, 0.0f, 0.0f);
            InAppViewUtil.e(canvas, this.f31151e, width, height, 0);
            canvas.restoreToCount(iSave);
            postInvalidateOnAnimation();
        } catch (Exception e10) {
            HSLogger.e("GifView", "Error in drawing canvas in GifView", e10);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int iWidth = this.f31148a.width();
        int iHeight = this.f31148a.height();
        float f10 = this.f31155i;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
            iHeight = (int) (size / f10);
            iWidth = size;
        } else if (mode2 == 1073741824 || mode2 == Integer.MIN_VALUE) {
            iHeight = size2;
        }
        setMeasuredDimension(iWidth, iHeight);
    }

    public void setAspectRatio(float f10) {
        this.f31155i = f10;
    }

    public void setCornerRadius(float[] fArr) {
        this.f31149b = fArr;
    }

    public void setGif(File file) throws FileNotFoundException {
        this.f31148a = Movie.decodeStream(new FileInputStream(file));
    }

    public void setScaleType(ScaleType scaleType) {
        this.f31154h = scaleType;
    }

    public void setStroke(int i10, String str) {
        Paint paint = new Paint(1);
        this.f31151e = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f31151e.setStrokeWidth(i10);
        this.f31151e.setColor(Color.parseColor(str));
        invalidate();
    }
}
