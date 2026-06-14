package h7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.h;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: classes9.dex */
public class a extends View implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f55005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55007c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f55010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f55011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f55012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f55013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f55014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f55015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f55016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Paint f55017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f55018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Rect f55019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f55020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f55021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f55022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f55023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f55024u;

    public a(@NonNull Context context) {
        super(context);
        this.f55007c = Assets.f56723a;
        this.f55008e = Assets.f56725c;
        this.f55009f = false;
        this.f55010g = 0.0f;
        this.f55011h = 0.071428575f;
        this.f55012i = new RectF();
        this.f55013j = new RectF();
        this.f55014k = 54.0f;
        this.f55015l = 54.0f;
        this.f55016m = 5.0f;
        this.f55023t = 100.0f;
        c(context);
    }

    private float a(float f10, boolean z10) {
        float fWidth = this.f55012i.width();
        if (z10) {
            fWidth -= this.f55016m * 2.0f;
        }
        float fSqrt = (float) (((double) (fWidth / 2.0f)) * Math.sqrt(2.0d));
        return fSqrt - ((f10 * fSqrt) * 2.0f);
    }

    private void b() {
        float fMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float f10 = fMin / 2.0f;
        float width = (getWidth() / 2.0f) - f10;
        float height = (getHeight() / 2.0f) - f10;
        this.f55012i.set(width, height, width + fMin, fMin + height);
        this.f55014k = this.f55012i.centerX();
        this.f55015l = this.f55012i.centerY();
        RectF rectF = this.f55013j;
        RectF rectF2 = this.f55012i;
        float f11 = rectF2.left;
        float f12 = this.f55016m / 2.0f;
        rectF.set(f11 + f12, rectF2.top + f12, rectF2.right - f12, rectF2.bottom - f12);
    }

    private void c(Context context) {
        setLayerType(1, null);
        this.f55016m = Utils.dpToPx(context, 3.0f);
    }

    private void d(Canvas canvas) {
        if (this.f55017n == null) {
            this.f55017n = new Paint(1);
        }
        float f10 = 360.0f - ((this.f55023t * 360.0f) * 0.01f);
        this.f55017n.setColor(this.f55008e);
        this.f55017n.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.f55012i, 0.0f, 360.0f, false, this.f55017n);
        this.f55017n.setColor(this.f55007c);
        this.f55017n.setStyle(Paint.Style.STROKE);
        this.f55017n.setStrokeWidth(this.f55016m);
        canvas.drawArc(this.f55013j, 270.0f, f10, false, this.f55017n);
    }

    private void e(Canvas canvas, Bitmap bitmap) {
        if (this.f55021r == null) {
            Paint paint = new Paint(7);
            this.f55021r = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f55021r.setAntiAlias(true);
        }
        if (this.f55019p == null) {
            this.f55019p = new Rect();
        }
        if (this.f55020q == null) {
            this.f55020q = new RectF();
        }
        float fA = a(this.f55010g, this.f55009f);
        float f10 = fA / 2.0f;
        float f11 = this.f55014k - f10;
        float f12 = this.f55015l - f10;
        this.f55019p.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.f55020q.set(f11, f12, f11 + fA, fA + f12);
        this.f55021r.setColorFilter(new PorterDuffColorFilter(this.f55007c, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, this.f55019p, this.f55020q, this.f55021r);
        if (this.f55009f) {
            if (this.f55022s == null) {
                Paint paint2 = new Paint(1);
                this.f55022s = paint2;
                paint2.setStyle(Paint.Style.STROKE);
            }
            this.f55022s.setStrokeWidth(this.f55016m);
            this.f55022s.setColor(this.f55007c);
            canvas.drawArc(this.f55013j, 0.0f, 360.0f, false, this.f55022s);
        }
    }

    private void f(Canvas canvas) {
        if (this.f55018o == null) {
            Paint paint = new Paint(1);
            this.f55018o = paint;
            paint.setAntiAlias(true);
            this.f55018o.setStyle(Paint.Style.FILL);
            this.f55018o.setTextAlign(Paint.Align.CENTER);
        }
        String strValueOf = String.valueOf(this.f55024u);
        this.f55018o.setColor(this.f55007c);
        this.f55018o.setTypeface(Typeface.create(Typeface.DEFAULT, this.f55006b));
        this.f55018o.setTextSize(a(this.f55011h, true));
        canvas.drawText(strValueOf, this.f55014k, this.f55015l - ((this.f55018o.descent() + this.f55018o.ascent()) / 2.0f), this.f55018o);
    }

    public void changePercentage(float f10, int i10) {
        if (this.f55005a == null || f10 == 100.0f) {
            this.f55023t = f10;
            this.f55024u = i10;
            postInvalidate();
        }
    }

    public int getAccentColor() {
        return this.f55007c;
    }

    public int getBackgroundColor() {
        return this.f55008e;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.f55024u == 0 && this.f55005a == null) {
            return;
        }
        d(canvas);
        Bitmap bitmap = this.f55005a;
        if (bitmap != null) {
            e(canvas, bitmap);
        } else {
            f(canvas);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        b();
    }

    public void setColors(int i10, int i11) {
        this.f55007c = i10;
        this.f55008e = i11;
        b();
    }

    public void setImage(@Nullable Bitmap bitmap) {
        this.f55005a = bitmap;
        if (bitmap != null) {
            this.f55023t = 100.0f;
        }
        postInvalidate();
    }

    @Override // e7.h
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        this.f55006b = iabElementStyle.getFontStyle().intValue();
        this.f55007c = iabElementStyle.getStrokeColor().intValue();
        this.f55008e = iabElementStyle.getFillColor().intValue();
        this.f55009f = iabElementStyle.isOutlined().booleanValue();
        this.f55016m = iabElementStyle.getStrokeWidth(getContext()).floatValue();
        setPadding(iabElementStyle.getPaddingLeft(getContext()).intValue(), iabElementStyle.getPaddingTop(getContext()).intValue(), iabElementStyle.getPaddingRight(getContext()).intValue(), iabElementStyle.getPaddingBottom(getContext()).intValue());
        setAlpha(iabElementStyle.getOpacity().floatValue());
        b();
        postInvalidate();
    }

    public a(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55007c = Assets.f56723a;
        this.f55008e = Assets.f56725c;
        this.f55009f = false;
        this.f55010g = 0.0f;
        this.f55011h = 0.071428575f;
        this.f55012i = new RectF();
        this.f55013j = new RectF();
        this.f55014k = 54.0f;
        this.f55015l = 54.0f;
        this.f55016m = 5.0f;
        this.f55023t = 100.0f;
        c(context);
    }
}
