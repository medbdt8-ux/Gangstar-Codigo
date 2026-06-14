package io.bidmachine.rendering.internal;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 extends Drawable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f63683u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ImageView.ScaleType f63684v = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f63685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f63686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f63687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f63688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f63689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f63690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f63691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f63692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f63693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Matrix f63694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f63695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Shader.TileMode f63696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Shader.TileMode f63697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f63698n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f63699o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean[] f63700p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f63701q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f63702r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f63703s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView.ScaleType f63704t;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63705a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f63705a = iArr;
        }
    }

    public b0(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f63685a = bitmap;
        this.f63686b = new RectF();
        this.f63687c = new RectF();
        int width = bitmap.getWidth();
        this.f63688d = width;
        int height = bitmap.getHeight();
        this.f63689e = height;
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, width, height);
        this.f63690f = rectF;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f63691g = paint;
        this.f63692h = new RectF();
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f63693i = paint2;
        this.f63694j = new Matrix();
        this.f63695k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f63696l = tileMode;
        this.f63697m = tileMode;
        this.f63698n = true;
        this.f63700p = new boolean[]{true, true, true, true};
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(DEFAULT_BORDER_COLOR)");
        this.f63703s = colorStateListValueOf;
        this.f63704t = f63684v;
        paint2.setColor(colorStateListValueOf.getColorForState(getState(), 0));
        paint2.setStrokeWidth(this.f63702r);
    }

    private final void b() {
        float fWidth;
        float fWidth2;
        switch (b.f63705a[this.f63704t.ordinal()]) {
            case 1:
                this.f63692h.set(this.f63686b);
                RectF rectF = this.f63692h;
                float f10 = this.f63702r / 2;
                rectF.inset(f10, f10);
                this.f63694j.reset();
                this.f63694j.setTranslate(((this.f63692h.width() - this.f63688d) * 0.5f) + 0.5f, ((this.f63692h.height() - this.f63689e) * 0.5f) + 0.5f);
                break;
            case 2:
                this.f63692h.set(this.f63686b);
                RectF rectF2 = this.f63692h;
                float f11 = 2;
                float f12 = this.f63702r / f11;
                rectF2.inset(f12, f12);
                this.f63694j.reset();
                float fHeight = 0.0f;
                if (this.f63688d * this.f63692h.height() > this.f63692h.width() * this.f63689e) {
                    fWidth = this.f63692h.height() / this.f63689e;
                    fWidth2 = (this.f63692h.width() - (this.f63688d * fWidth)) * 0.5f;
                } else {
                    fWidth = this.f63692h.width() / this.f63688d;
                    fWidth2 = 0.0f;
                    fHeight = (this.f63692h.height() - (this.f63689e * fWidth)) * 0.5f;
                }
                this.f63694j.setScale(fWidth, fWidth);
                Matrix matrix = this.f63694j;
                float f13 = this.f63702r / f11;
                matrix.postTranslate(((int) (fWidth2 + 0.5f)) + f13, ((int) (fHeight + 0.5f)) + f13);
                break;
            case 3:
                this.f63694j.reset();
                float fMin = (((float) this.f63688d) > this.f63686b.width() || ((float) this.f63689e) > this.f63686b.height()) ? Math.min(this.f63686b.width() / this.f63688d, this.f63686b.height() / this.f63689e) : 1.0f;
                float fWidth3 = ((this.f63686b.width() - (this.f63688d * fMin)) * 0.5f) + 0.5f;
                float fHeight2 = ((this.f63686b.height() - (this.f63689e * fMin)) * 0.5f) + 0.5f;
                this.f63694j.setScale(fMin, fMin);
                this.f63694j.postTranslate(fWidth3, fHeight2);
                this.f63692h.set(this.f63690f);
                this.f63694j.mapRect(this.f63692h);
                RectF rectF3 = this.f63692h;
                float f14 = this.f63702r / 2;
                rectF3.inset(f14, f14);
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
            case 4:
                this.f63692h.set(this.f63690f);
                this.f63694j.setRectToRect(this.f63690f, this.f63686b, Matrix.ScaleToFit.CENTER);
                this.f63694j.mapRect(this.f63692h);
                RectF rectF4 = this.f63692h;
                float f15 = this.f63702r / 2;
                rectF4.inset(f15, f15);
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
            case 5:
                this.f63692h.set(this.f63690f);
                this.f63694j.setRectToRect(this.f63690f, this.f63686b, Matrix.ScaleToFit.END);
                this.f63694j.mapRect(this.f63692h);
                RectF rectF5 = this.f63692h;
                float f16 = this.f63702r / 2;
                rectF5.inset(f16, f16);
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
            case 6:
                this.f63692h.set(this.f63690f);
                this.f63694j.setRectToRect(this.f63690f, this.f63686b, Matrix.ScaleToFit.START);
                this.f63694j.mapRect(this.f63692h);
                RectF rectF6 = this.f63692h;
                float f17 = this.f63702r / 2;
                rectF6.inset(f17, f17);
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
            case 7:
                this.f63692h.set(this.f63686b);
                RectF rectF7 = this.f63692h;
                float f18 = this.f63702r / 2;
                rectF7.inset(f18, f18);
                this.f63694j.reset();
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
            default:
                this.f63692h.set(this.f63690f);
                this.f63694j.setRectToRect(this.f63690f, this.f63686b, Matrix.ScaleToFit.CENTER);
                this.f63694j.mapRect(this.f63692h);
                RectF rectF8 = this.f63692h;
                float f19 = this.f63702r / 2;
                rectF8.inset(f19, f19);
                this.f63694j.setRectToRect(this.f63690f, this.f63692h, Matrix.ScaleToFit.FILL);
                break;
        }
        this.f63687c.set(this.f63692h);
        this.f63698n = true;
    }

    private final void c(Canvas canvas) {
        if (d(this.f63700p) || this.f63699o == 0.0f) {
            return;
        }
        RectF rectF = this.f63687c;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float fWidth = rectF.width() + f10;
        float fHeight = this.f63687c.height() + f11;
        float f12 = this.f63699o;
        if (!this.f63700p[0]) {
            this.f63695k.set(f10, f11, f10 + f12, f11 + f12);
            canvas.drawRect(this.f63695k, this.f63691g);
        }
        if (!this.f63700p[1]) {
            this.f63695k.set(fWidth - f12, f11, fWidth, f12);
            canvas.drawRect(this.f63695k, this.f63691g);
        }
        if (!this.f63700p[2]) {
            this.f63695k.set(fWidth - f12, fHeight - f12, fWidth, fHeight);
            canvas.drawRect(this.f63695k, this.f63691g);
        }
        if (this.f63700p[3]) {
            return;
        }
        this.f63695k.set(f10, fHeight - f12, f12 + f10, fHeight);
        canvas.drawRect(this.f63695k, this.f63691g);
    }

    private final boolean d(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return false;
            }
        }
        return true;
    }

    private final void e(Canvas canvas) {
        float f10;
        if (d(this.f63700p) || this.f63699o == 0.0f) {
            return;
        }
        RectF rectF = this.f63687c;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float fWidth = rectF.width() + f11;
        float fHeight = f12 + this.f63687c.height();
        float f13 = this.f63699o;
        float f14 = this.f63702r / 2;
        if (!this.f63700p[0]) {
            canvas.drawLine(f11 - f14, f12, f11 + f13, f12, this.f63693i);
            canvas.drawLine(f11, f12 - f14, f11, f12 + f13, this.f63693i);
        }
        if (!this.f63700p[1]) {
            canvas.drawLine((fWidth - f13) - f14, f12, fWidth, f12, this.f63693i);
            canvas.drawLine(fWidth, f12 - f14, fWidth, f12 + f13, this.f63693i);
        }
        if (this.f63700p[2]) {
            f10 = f13;
        } else {
            f10 = f13;
            canvas.drawLine((fWidth - f13) - f14, fHeight, fWidth + f14, fHeight, this.f63693i);
            canvas.drawLine(fWidth, fHeight - f10, fWidth, fHeight, this.f63693i);
        }
        if (this.f63700p[3]) {
            return;
        }
        canvas.drawLine(f11 - f14, fHeight, f11 + f10, fHeight, this.f63693i);
        canvas.drawLine(f11, fHeight - f10, f11, fHeight, this.f63693i);
    }

    private final boolean f(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final b0 a(float f10, float f11, float f12, float f13) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f10));
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (hashSet.isEmpty()) {
                this.f63699o = 0.0f;
            } else {
                float fFloatValue = ((Number) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.f63699o = fFloatValue;
                }
            }
            boolean[] zArr = this.f63700p;
            zArr[0] = f10 > 0.0f;
            zArr[1] = f11 > 0.0f;
            zArr[2] = f12 > 0.0f;
            zArr[3] = f13 > 0.0f;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f63698n) {
            BitmapShader bitmapShader = new BitmapShader(this.f63685a, this.f63696l, this.f63697m);
            Shader.TileMode tileMode = this.f63696l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f63697m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f63694j);
            }
            this.f63691g.setShader(bitmapShader);
            this.f63698n = false;
        }
        if (this.f63701q) {
            if (this.f63702r <= 0.0f) {
                canvas.drawOval(this.f63687c, this.f63691g);
                return;
            } else {
                canvas.drawOval(this.f63687c, this.f63691g);
                canvas.drawOval(this.f63692h, this.f63693i);
                return;
            }
        }
        if (!f(this.f63700p)) {
            canvas.drawRect(this.f63687c, this.f63691g);
            if (this.f63702r > 0.0f) {
                canvas.drawRect(this.f63692h, this.f63693i);
                return;
            }
            return;
        }
        float f10 = this.f63699o;
        if (this.f63702r <= 0.0f) {
            canvas.drawRoundRect(this.f63687c, f10, f10, this.f63691g);
            c(canvas);
        } else {
            canvas.drawRoundRect(this.f63687c, f10, f10, this.f63691g);
            canvas.drawRoundRect(this.f63692h, f10, f10, this.f63693i);
            c(canvas);
            e(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f63691g.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f63691g.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f63689e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f63688d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f63703s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f63686b.set(bounds);
        b();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int colorForState = this.f63703s.getColorForState(state, 0);
        if (this.f63693i.getColor() == colorForState) {
            return super.onStateChange(state);
        }
        this.f63693i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f63691g.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f63691g.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f63691g.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f63691g.setFilterBitmap(z10);
        invalidateSelf();
    }

    public final b0 a(float f10) {
        this.f63702r = f10;
        this.f63693i.setStrokeWidth(f10);
        return this;
    }

    public final b0 a(int i10) {
        return a(ColorStateList.valueOf(i10));
    }

    public final b0 a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
            Intrinsics.checkNotNullExpressionValue(colorStateList, "valueOf(0)");
        }
        this.f63703s = colorStateList;
        this.f63693i.setColor(colorStateList.getColorForState(getState(), 0));
        return this;
    }

    public final b0 a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = f63684v;
        }
        if (this.f63704t != scaleType) {
            this.f63704t = scaleType;
            b();
        }
        return this;
    }

    public final b0 b(float f10) {
        a(f10, f10, f10, f10);
        return this;
    }
}
