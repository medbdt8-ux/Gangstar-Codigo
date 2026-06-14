package io.odeeo.internal.l2;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import io.odeeo.internal.k2.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a f73279q = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f73280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f73281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Paint f73282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Paint f73283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f73284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final m f73285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f73286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f73287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f73288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Path f73289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final RectF f73290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final RectF f73291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final RectF f73292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final RectF f73293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final b f73294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f73295p;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f73296a;

        public b(float f10) {
            this.f73296a = f10;
        }

        public static /* synthetic */ b copy$default(b bVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = bVar.f73296a;
            }
            return bVar.copy(f10);
        }

        public final float component1() {
            return this.f73296a;
        }

        @NotNull
        public final b copy(float f10) {
            return new b(f10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual((Object) Float.valueOf(this.f73296a), (Object) Float.valueOf(((b) obj).f73296a));
        }

        public final float getLocation() {
            return this.f73296a;
        }

        public int hashCode() {
            return Float.hashCode(this.f73296a);
        }

        public final void setLocation(float f10) {
            this.f73296a = f10;
        }

        @NotNull
        public String toString() {
            return "MutableDrawData(location=" + this.f73296a + ')';
        }
    }

    public static final class c extends Lambda implements oc.l {
        public c() {
            super(1);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return kotlin.m.f77947a;
        }

        public final void invoke(float f10) {
            n.this.setCurrentProgress$odeeoSdk_release(f10);
            n.this.invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73284e = 10.0f;
        this.f73285f = new m();
        this.f73288i = 1.0f;
        this.f73289j = new Path();
        this.f73290k = new RectF();
        this.f73291l = new RectF();
        this.f73292m = new RectF();
        this.f73293n = new RectF();
        this.f73294o = new b(0.0f);
        a(context);
    }

    public final void a(Context context) {
        Paint paint = new Paint(1);
        this.f73282c = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(context.getResources().getColor(R.color.white));
        r rVar = r.f72921a;
        float deviceDensityPixelScale = rVar.getDeviceDensityPixelScale(context);
        this.f73288i = deviceDensityPixelScale;
        int iDensityPixelsToPixels = rVar.densityPixelsToPixels(deviceDensityPixelScale, (int) this.f73284e);
        Paint paint2 = this.f73282c;
        Intrinsics.checkNotNull(paint2);
        float f10 = iDensityPixelsToPixels;
        paint2.setStrokeWidth(f10);
        Paint paint3 = this.f73282c;
        Intrinsics.checkNotNull(paint3);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        Paint paint4 = new Paint(1);
        this.f73283d = paint4;
        Intrinsics.checkNotNull(paint4);
        paint4.setStrokeWidth(f10);
        Paint paint5 = this.f73283d;
        Intrinsics.checkNotNull(paint5);
        paint5.setStyle(style);
        Paint paint6 = this.f73283d;
        Intrinsics.checkNotNull(paint6);
        paint6.setColor(context.getResources().getColor(R.color.black));
        Paint paint7 = this.f73283d;
        Intrinsics.checkNotNull(paint7);
        paint7.setAlpha(102);
    }

    public final void addArcToPath$odeeoSdk_release(@NotNull Path path, float f10, @NotNull RectF rect, float f11) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(rect, "rect");
        float f12 = 2;
        path.addArc(rect, f11, (this.f73294o.getLocation() / ((this.f73287h * f12) + (f10 * f12))) * 90);
    }

    public final void drawCenterline$odeeoSdk_release(float f10, @NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f11 = 2;
        float f12 = f10 / f11;
        Path path = new Path();
        path.moveTo(getWidth() / 2.0f, f12);
        path.lineTo((getWidth() - this.f73287h) - f12, f12);
        this.f73290k.set((getWidth() - (this.f73287h * f11)) - f12, f12, getWidth() - f12, (this.f73287h * f11) + f12);
        path.addArc(this.f73290k, 270.0f, 90.0f);
        path.lineTo(getWidth() - f12, (getHeight() - this.f73287h) - f12);
        this.f73291l.set((getWidth() - (this.f73287h * f11)) - f12, (getHeight() - (this.f73287h * f11)) - f12, getWidth() - f12, getHeight() - f12);
        path.addArc(this.f73291l, 0.0f, 90.0f);
        path.lineTo(this.f73287h + f12, getHeight() - f12);
        RectF rectF = this.f73292m;
        float height = getHeight();
        float f13 = this.f73287h * f11;
        rectF.set(f12, (height - f13) - f12, f13 + f12, getHeight() - f12);
        path.addArc(this.f73292m, 90.0f, 90.0f);
        path.lineTo(f12, this.f73287h + f12);
        RectF rectF2 = this.f73293n;
        float f14 = (this.f73287h * f11) + f12;
        rectF2.set(f12, f12, f14, f14);
        path.addArc(this.f73293n, 180.0f, 90.0f);
        path.lineTo(getWidth() / 2.0f, f12);
        Paint paint = this.f73283d;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path, paint);
    }

    public final void drawEnd$odeeoSdk_release(@NotNull Path path, float f10, @NotNull b data) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(data, "data");
        path.lineTo(this.f73287h + f10, getHeight() - f10);
        RectF rectF = this.f73292m;
        float height = getHeight();
        float f11 = 2;
        float f12 = this.f73287h * f11;
        rectF.set(f10, (height - f12) - f10, f12 + f10, getHeight() - f10);
        b bVar = this.f73294o;
        bVar.setLocation(bVar.getLocation() - ((getWidth() - this.f73287h) - f10));
        float f13 = f10 * f11;
        if (data.getLocation() < (this.f73287h * f11) + f13) {
            addArcToPath$odeeoSdk_release(path, f10, this.f73292m, 90.0f);
            return;
        }
        path.addArc(this.f73292m, 90.0f, 90.0f);
        data.setLocation(data.getLocation() - (this.f73287h + f10));
        float location = data.getLocation();
        float height2 = getHeight();
        float f14 = this.f73287h;
        if (location < (height2 - f14) - f10) {
            path.lineTo(f10, getHeight() - data.getLocation());
            return;
        }
        path.lineTo(f10, f14 + f10);
        RectF rectF2 = this.f73293n;
        float f15 = (this.f73287h * f11) + f10;
        rectF2.set(f10, f10, f15, f15);
        data.setLocation(data.getLocation() - ((getHeight() - this.f73287h) - f10));
        if (data.getLocation() < (this.f73287h * f11) + f13) {
            addArcToPath$odeeoSdk_release(path, f10, this.f73293n, 180.0f);
            return;
        }
        path.addArc(this.f73293n, 180.0f, 90.0f);
        data.setLocation(data.getLocation() - (this.f73287h + f10));
        if (data.getLocation() < (getWidth() - this.f73287h) - f10) {
            path.lineTo(data.getLocation(), f10);
        } else {
            path.lineTo(getWidth() / 2.0f, f10);
        }
    }

    public final void drawStart$odeeoSdk_release(@NotNull Path path, float f10, @NotNull b data, @NotNull RectF rect) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(rect, "rect");
        path.addArc(rect, 270.0f, 90.0f);
        data.setLocation(data.getLocation() - (this.f73287h + f10));
        if (data.getLocation() < (getHeight() - this.f73287h) - f10) {
            path.lineTo(getWidth() - f10, data.getLocation());
            return;
        }
        path.lineTo(getWidth() - f10, (getHeight() - this.f73287h) - f10);
        float f11 = 2;
        this.f73291l.set((getWidth() - (this.f73287h * f11)) - f10, (getHeight() - (this.f73287h * f11)) - f10, getWidth() - f10, getHeight() - f10);
        data.setLocation(data.getLocation() - ((getHeight() - this.f73287h) - f10));
        if (data.getLocation() < (this.f73287h * f11) + (f11 * f10)) {
            addArcToPath$odeeoSdk_release(path, f10, this.f73291l, 0.0f);
            return;
        }
        path.addArc(this.f73291l, 0.0f, 90.0f);
        data.setLocation(data.getLocation() - (this.f73287h + f10));
        if (data.getLocation() < (getWidth() - this.f73287h) - f10) {
            path.lineTo(getWidth() - data.getLocation(), getHeight() - f10);
        } else {
            drawEnd$odeeoSdk_release(path, f10, data);
        }
    }

    public final float getCurrentProgress$odeeoSdk_release() {
        return this.f73281b;
    }

    public final double getProgress() {
        return this.f73280a;
    }

    public final float getRoundedCornersRadius$odeeoSdk_release() {
        return this.f73287h;
    }

    public final long getStartTime$odeeoSdk_release() {
        return this.f73295p;
    }

    public final float getWidthInDp$odeeoSdk_release() {
        return this.f73284e;
    }

    public final boolean isCenterline() {
        return this.f73286g;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float fDensityPixelsToPixels = r.f72921a.densityPixelsToPixels(this.f73288i, (int) this.f73284e);
        float width = (getWidth() * 2) + (getHeight() * 2) + this.f73287h;
        float f10 = 2;
        float f11 = fDensityPixelsToPixels / f10;
        if (this.f73286g) {
            drawCenterline$odeeoSdk_release(fDensityPixelsToPixels, canvas);
        }
        this.f73289j.reset();
        float f12 = (width / 100) * this.f73281b;
        this.f73294o.setLocation(getWidth() / 2.0f);
        this.f73289j.moveTo(this.f73294o.getLocation(), f11);
        b bVar = this.f73294o;
        bVar.setLocation(bVar.getLocation() + f12);
        if (this.f73294o.getLocation() < (getWidth() - this.f73287h) - f11) {
            this.f73289j.lineTo(this.f73294o.getLocation(), f11);
        } else {
            this.f73289j.lineTo((getWidth() - this.f73287h) - f11, f11);
            this.f73290k.set((getWidth() - (this.f73287h * f10)) - f11, f11, getWidth() - f11, (this.f73287h * f10) + f11);
            b bVar2 = this.f73294o;
            bVar2.setLocation(bVar2.getLocation() - ((getWidth() - this.f73287h) - f11));
            if (this.f73294o.getLocation() < (this.f73287h * f10) + (f10 * f11)) {
                addArcToPath$odeeoSdk_release(this.f73289j, f11, this.f73290k, 270.0f);
            } else {
                drawStart$odeeoSdk_release(this.f73289j, f11, this.f73294o, this.f73290k);
            }
        }
        Path path = this.f73289j;
        Paint paint = this.f73282c;
        Intrinsics.checkNotNull(paint);
        canvas.drawPath(path, paint);
    }

    public final void setCenterline(boolean z10) {
        this.f73286g = z10;
        invalidate();
    }

    public final void setColor(int i10) {
        Paint paint = this.f73282c;
        Intrinsics.checkNotNull(paint);
        paint.setColor(i10);
        invalidate();
    }

    public final void setCurrentProgress$odeeoSdk_release(float f10) {
        this.f73281b = f10;
    }

    public final void setProgress(float f10) {
        this.f73281b = f10;
        this.f73280a = f10;
        invalidate();
    }

    public final void setProgressAnimated(float f10, long j10) {
        this.f73285f.setSmoothProgress(f10, j10, new c());
        this.f73280a = f10;
    }

    public final void setRoundedCorners(float f10) {
        this.f73287h = r.f72921a.densityPixelsToPixels(this.f73288i, (int) f10);
        invalidate();
    }

    public final void setRoundedCornersRadius$odeeoSdk_release(float f10) {
        this.f73287h = f10;
    }

    public final void setStartTime$odeeoSdk_release(long j10) {
        this.f73295p = j10;
    }

    public final void setWidthInDp(int i10) {
        float f10 = i10;
        this.f73284e = f10;
        int iDensityPixelsToPixels = r.f72921a.densityPixelsToPixels(this.f73288i, (int) f10);
        Paint paint = this.f73283d;
        Intrinsics.checkNotNull(paint);
        float f11 = iDensityPixelsToPixels;
        paint.setStrokeWidth(f11);
        Paint paint2 = this.f73282c;
        Intrinsics.checkNotNull(paint2);
        paint2.setStrokeWidth(f11);
        invalidate();
    }

    public final void setWidthInDp$odeeoSdk_release(float f10) {
        this.f73284e = f10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73284e = 10.0f;
        this.f73285f = new m();
        this.f73288i = 1.0f;
        this.f73289j = new Path();
        this.f73290k = new RectF();
        this.f73291l = new RectF();
        this.f73292m = new RectF();
        this.f73293n = new RectF();
        this.f73294o = new b(0.0f);
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f73284e = 10.0f;
        this.f73285f = new m();
        this.f73288i = 1.0f;
        this.f73289j = new Path();
        this.f73290k = new RectF();
        this.f73291l = new RectF();
        this.f73292m = new RectF();
        this.f73293n = new RectF();
        this.f73294o = new b(0.0f);
        a(context);
    }
}
