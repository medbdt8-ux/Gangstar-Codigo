package io.odeeo.internal.l2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.ColorInt;
import io.odeeo.internal.k2.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Paint f73201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f73202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f73206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final RectF f73207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final RectF f73208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Handler f73210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f73211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f73212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public a[] f73213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final b f73214n;

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f73215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f73216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g f73217c;

        public a(g this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f73217c = this$0;
            this.f73216b = true;
        }

        public final float getAnimationPercent() {
            return this.f73215a;
        }

        public final boolean isRising() {
            return this.f73216b;
        }

        public final void setAnimationPercent(float f10) {
            this.f73215a = f10;
        }

        public final void setRising(boolean z10) {
            this.f73216b = z10;
        }
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final WeakReference<g> f73218a;

        public b(@NotNull g view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f73218a = new WeakReference<>(view);
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = this.f73218a.get();
            if (gVar == null) {
                return;
            }
            gVar.invalidate();
            gVar.f73210j.postDelayed(this, 1000 / ((long) gVar.f73211k));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.f73201a = paint;
        this.f73202b = r.f72921a.getDeviceDensityPixelScale(context);
        this.f73203c = 6;
        this.f73204d = 6;
        this.f73205e = 36;
        this.f73206f = 1.0f;
        this.f73207g = new RectF();
        this.f73208h = new RectF();
        Handler handler = new Handler(Looper.getMainLooper());
        this.f73210j = handler;
        this.f73211k = 20;
        this.f73212l = System.currentTimeMillis();
        this.f73213m = new a[]{new a(this)};
        paint.setColor(-1);
        paint.setStrokeWidth(r1.densityPixelsToPixels(r6, this.f73203c));
        b bVar = new b(this);
        this.f73214n = bVar;
        handler.post(bVar);
    }

    public final float animateLine$odeeoSdk_release(@NotNull a line, float f10) {
        Intrinsics.checkNotNullParameter(line, "line");
        line.setAnimationPercent(line.getAnimationPercent() + ((float) (((((double) (-16)) * Math.pow(((double) kotlin.ranges.m.coerceIn(line.getAnimationPercent(), 0.1f, 0.9f)) - 0.5d, 4.0d)) + ((double) 1)) * ((double) f10) * 1.7d * (line.isRising() ? 1.0d : -1.0d))));
        float f11 = this.f73213m.length == 7 ? -0.04f : 0.0f;
        if (line.isRising() && line.getAnimationPercent() >= 1.0f) {
            line.setRising(false);
            line.setAnimationPercent(1.0f - (line.getAnimationPercent() - 1.0f));
        } else if (!line.isRising() && line.getAnimationPercent() <= f11) {
            line.setRising(true);
            line.setAnimationPercent(f11 + (f11 - line.getAnimationPercent()));
        }
        return kotlin.ranges.m.coerceIn(line.getAnimationPercent(), 0.0f, 1.0f);
    }

    public final void drawLine$odeeoSdk_release(@NotNull Canvas canvas, int i10, float f10) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        r rVar = r.f72921a;
        float fDensityPixelsToPixels = rVar.densityPixelsToPixels(this.f73202b, this.f73203c);
        float fDensityPixelsToPixels2 = rVar.densityPixelsToPixels(this.f73202b, this.f73205e) * f10;
        float fDensityPixelsToPixels3 = rVar.densityPixelsToPixels(this.f73202b, this.f73204d);
        a[] aVarArr = this.f73213m;
        float width = (getWidth() / 2.0f) - (((aVarArr.length * fDensityPixelsToPixels) + ((aVarArr.length - 1.0f) * fDensityPixelsToPixels3)) / 2.0f);
        float height = (getHeight() / 2.0f) - (fDensityPixelsToPixels2 / 2.0f);
        float f11 = i10 * (fDensityPixelsToPixels3 + fDensityPixelsToPixels);
        float f12 = width + f11;
        float f13 = f12 + fDensityPixelsToPixels;
        float f14 = fDensityPixelsToPixels / 2.0f;
        float f15 = height - f14;
        float f16 = height + fDensityPixelsToPixels2;
        float f17 = f16 + f14;
        float f18 = 2;
        this.f73207g.set(f12, f15, f13, f15 + fDensityPixelsToPixels + f18);
        this.f73208h.set(f12, (f17 - fDensityPixelsToPixels) - f18, f13, f17);
        float f19 = width + f14 + f11;
        canvas.drawLine(f19, height, f19, f16, this.f73201a);
        canvas.drawArc(this.f73207g, 180.0f, 180.0f, true, this.f73201a);
        canvas.drawArc(this.f73208h, 0.0f, 180.0f, true, this.f73201a);
    }

    @NotNull
    public final a[] getLines$odeeoSdk_release() {
        return this.f73213m;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f73210j.removeCallbacks(this.f73214n);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fCoerceAtMost = kotlin.ranges.m.coerceAtMost(r0 - this.f73212l, 50L) / 1000.0f;
        this.f73212l = System.currentTimeMillis();
        a[] aVarArr = this.f73213m;
        int length = aVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i11 + 1;
            drawLine$odeeoSdk_release(canvas, i11, animateLine$odeeoSdk_release(aVarArr[i10], this.f73209i ? 0.0f : fCoerceAtMost));
            i10++;
            i11 = i12;
        }
    }

    public final void pause$odeeoSdk_release() {
        this.f73209i = true;
    }

    public final void resume$odeeoSdk_release() {
        this.f73209i = false;
    }

    public final void setColor(@ColorInt int i10) {
        this.f73201a.setColor(i10);
    }

    public final void setLength(int i10) {
        this.f73205e = i10;
    }

    public final void setLines(int i10) {
        a[] aVarArr = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11] = new a(this);
        }
        this.f73213m = aVarArr;
        if (i10 == 3) {
            Float[] fArr = {Float.valueOf(0.0f), Float.valueOf(0.8f), Float.valueOf(0.2f)};
            ArrayList arrayList = new ArrayList(3);
            for (int i12 = 0; i12 < 3; i12++) {
                float fFloatValue = fArr[i12].floatValue();
                a aVar = new a(this);
                aVar.setAnimationPercent(fFloatValue);
                arrayList.add(aVar);
            }
            Object[] array = arrayList.toArray(new a[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            this.f73213m = (a[]) array;
            return;
        }
        if (i10 != 7) {
            throw new IllegalArgumentException("Only 3 or 7 lines are supported");
        }
        Float[] fArr2 = {Float.valueOf(0.0f), Float.valueOf(0.3f), Float.valueOf(0.7f), Float.valueOf(1.0f), Float.valueOf(0.7f), Float.valueOf(0.3f), Float.valueOf(0.0f)};
        ArrayList arrayList2 = new ArrayList(7);
        for (int i13 = 0; i13 < 7; i13++) {
            float fFloatValue2 = fArr2[i13].floatValue();
            a aVar2 = new a(this);
            aVar2.setAnimationPercent(fFloatValue2);
            arrayList2.add(aVar2);
        }
        Object[] array2 = arrayList2.toArray(new a[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        this.f73213m = (a[]) array2;
    }

    public final void setLines$odeeoSdk_release(@NotNull a[] aVarArr) {
        Intrinsics.checkNotNullParameter(aVarArr, "<set-?>");
        this.f73213m = aVarArr;
    }

    public final void setSpace(int i10) {
        this.f73204d = i10;
    }

    public final void setSpeed(float f10) {
        this.f73206f = f10;
    }

    public final void setWidth(int i10) {
        this.f73203c = i10;
        this.f73201a.setStrokeWidth(r.f72921a.densityPixelsToPixels(this.f73202b, i10));
    }
}
