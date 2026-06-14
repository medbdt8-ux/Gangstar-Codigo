package io.odeeo.internal.p2;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f73954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Shader f73955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f73956c = new RectF();

    public a(@FloatRange(from = 0.0d) float f10) {
        a(f10);
    }

    public final void a(@FloatRange(from = 0.0d) float f10) {
        float fMax = Math.max(0.0f, f10);
        if (fMax != this.f73954a) {
            this.f73954a = fMax;
            this.f73955b = null;
        }
    }

    @NonNull
    public RectF getBounds() {
        return this.f73956c;
    }

    @FloatRange(from = 0.0d)
    public float getCornerRadius() {
        return this.f73954a;
    }

    @Override // io.odeeo.internal.p2.b
    public void onBoundsChange(Rect rect) {
        this.f73956c.set(rect);
        this.f73955b = null;
    }

    @Override // io.odeeo.internal.p2.b
    public void onDraw(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.f73954a == 0.0f) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f73956c, paint);
            return;
        }
        if (this.f73955b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f73955b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.f73956c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.f73956c.width() / bitmap.getWidth(), this.f73956c.height() / bitmap.getHeight());
            this.f73955b.setLocalMatrix(matrix);
        }
        paint.setShader(this.f73955b);
        RectF rectF2 = this.f73956c;
        float f10 = this.f73954a;
        canvas.drawRoundRect(rectF2, f10, f10, paint);
    }

    public void setCornerRadius(@FloatRange(from = 0.0d) float f10) {
        a(f10);
    }
}
