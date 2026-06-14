package q4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f81748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81749c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f81751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f81752g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81753a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f81753a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81753a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81753a[ImageView.ScaleType.FIT_XY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(Context context) {
        super(context);
        this.f81747a = 1.0f;
        this.f81748b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.f81749c = 0;
        this.f81750e = 0;
        this.f81751f = new Paint(1);
        this.f81752g = null;
    }

    private RectF a(float f10, float f11, float f12, float f13) {
        RectF rectF = new RectF(0.0f, 0.0f, f10, f11);
        int i10 = a.f81753a[getScaleType().ordinal()];
        if (i10 == 1) {
            float fMin = Math.min(f10 / f12, f11 / f13);
            float f14 = f12 * fMin;
            float f15 = f13 * fMin;
            float f16 = (f10 - f14) / 2.0f;
            float f17 = (f11 - f15) / 2.0f;
            rectF.set(f16, f17, f14 + f16, f15 + f17);
        } else if (i10 == 2) {
            float fMax = Math.max(f10 / f12, f11 / f13);
            float f18 = f12 * fMax;
            float f19 = f13 * fMax;
            float f20 = (f10 - f18) / 2.0f;
            float f21 = (f11 - f19) / 2.0f;
            rectF.set(f20, f21, f18 + f20, f19 + f21);
        } else if (i10 == 3) {
            rectF.set(0.0f, 0.0f, f10, f11);
        }
        return rectF;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f81752g == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectFA = a(width, height, this.f81752g.getWidth(), this.f81752g.getHeight());
        int iSave = canvas.save();
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        Path path = new Path();
        path.addRoundRect(rectF, this.f81748b, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawBitmap(this.f81752g, (Rect) null, rectFA, (Paint) null);
        canvas.restoreToCount(iSave);
        int i10 = this.f81750e;
        if (i10 > 0) {
            this.f81751f.setStrokeWidth(i10);
            this.f81751f.setColor(this.f81749c);
            canvas.drawPath(path, this.f81751f);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        if (size > 0) {
            float f10 = this.f81747a;
            if (f10 > 0.0f) {
                setMeasuredDimension(size, (int) (size / f10));
                return;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setAspectRatio(float f10) {
        this.f81747a = f10;
    }

    public void setBitmap(Bitmap bitmap) {
        this.f81752g = bitmap;
        invalidate();
    }

    public void setCornerRadius(float[] fArr) {
        this.f81748b = fArr;
    }

    public void setStroke(int i10, int i11) {
        this.f81749c = i10;
        this.f81750e = i11;
        this.f81751f.setStyle(Paint.Style.STROKE);
        this.f81751f.setStrokeWidth(this.f81750e);
        this.f81751f.setColor(this.f81749c);
        invalidate();
    }
}
