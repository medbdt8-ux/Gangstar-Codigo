package e7;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes9.dex */
public class c extends Drawable implements Animatable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Interpolator f54511h = new LinearInterpolator();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Interpolator f54512i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f54513j = {ViewCompat.MEASURED_STATE_MASK};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f54514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d f54515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f54516c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animator f54517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f54518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f54519g;

    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float[] f54520a = {0.0f, 1.0E-4f, 2.0E-4f, 5.0E-4f, 9.0E-4f, 0.0014f, 0.002f, 0.0027f, 0.0036f, 0.0046f, 0.0058f, 0.0071f, 0.0085f, 0.0101f, 0.0118f, 0.0137f, 0.0158f, 0.018f, 0.0205f, 0.0231f, 0.0259f, 0.0289f, 0.0321f, 0.0355f, 0.0391f, 0.043f, 0.0471f, 0.0514f, 0.056f, 0.0608f, 0.066f, 0.0714f, 0.0771f, 0.083f, 0.0893f, 0.0959f, 0.1029f, 0.1101f, 0.1177f, 0.1257f, 0.1339f, 0.1426f, 0.1516f, 0.161f, 0.1707f, 0.1808f, 0.1913f, 0.2021f, 0.2133f, 0.2248f, 0.2366f, 0.2487f, 0.2611f, 0.2738f, 0.2867f, 0.2998f, 0.3131f, 0.3265f, 0.34f, 0.3536f, 0.3673f, 0.381f, 0.3946f, 0.4082f, 0.4217f, 0.4352f, 0.4485f, 0.4616f, 0.4746f, 0.4874f, 0.5f, 0.5124f, 0.5246f, 0.5365f, 0.5482f, 0.5597f, 0.571f, 0.582f, 0.5928f, 0.6033f, 0.6136f, 0.6237f, 0.6335f, 0.6431f, 0.6525f, 0.6616f, 0.6706f, 0.6793f, 0.6878f, 0.6961f, 0.7043f, 0.7122f, 0.7199f, 0.7275f, 0.7349f, 0.7421f, 0.7491f, 0.7559f, 0.7626f, 0.7692f, 0.7756f, 0.7818f, 0.7879f, 0.7938f, 0.7996f, 0.8053f, 0.8108f, 0.8162f, 0.8215f, 0.8266f, 0.8317f, 0.8366f, 0.8414f, 0.8461f, 0.8507f, 0.8551f, 0.8595f, 0.8638f, 0.8679f, 0.872f, 0.876f, 0.8798f, 0.8836f, 0.8873f, 0.8909f, 0.8945f, 0.8979f, 0.9013f, 0.9046f, 0.9078f, 0.9109f, 0.9139f, 0.9169f, 0.9198f, 0.9227f, 0.9254f, 0.9281f, 0.9307f, 0.9333f, 0.9358f, 0.9382f, 0.9406f, 0.9429f, 0.9452f, 0.9474f, 0.9495f, 0.9516f, 0.9536f, 0.9556f, 0.9575f, 0.9594f, 0.9612f, 0.9629f, 0.9646f, 0.9663f, 0.9679f, 0.9695f, 0.971f, 0.9725f, 0.9739f, 0.9753f, 0.9766f, 0.9779f, 0.9791f, 0.9803f, 0.9815f, 0.9826f, 0.9837f, 0.9848f, 0.9858f, 0.9867f, 0.9877f, 0.9885f, 0.9894f, 0.9902f, 0.991f, 0.9917f, 0.9924f, 0.9931f, 0.9937f, 0.9944f, 0.9949f, 0.9955f, 0.996f, 0.9964f, 0.9969f, 0.9973f, 0.9977f, 0.998f, 0.9984f, 0.9986f, 0.9989f, 0.9991f, 0.9993f, 0.9995f, 0.9997f, 0.9998f, 0.9999f, 0.9999f, 1.0f, 1.0f};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f54521b = 1.0f / 200;

        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 >= 1.0f) {
                return 1.0f;
            }
            if (f10 <= 0.0f) {
                return 0.0f;
            }
            float[] fArr = this.f54520a;
            int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
            float f11 = this.f54521b;
            float f12 = (f10 - (iMin * f11)) / f11;
            float[] fArr2 = this.f54520a;
            float f13 = fArr2[iMin];
            return f13 + (f12 * (fArr2[iMin + 1] - f13));
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f54522a;

        b(d dVar) {
            this.f54522a = dVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            c.this.l(fFloatValue, this.f54522a);
            c.this.h(fFloatValue, this.f54522a, false);
            c.this.invalidateSelf();
        }
    }

    static class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f54527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f54528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f54529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Paint f54530e;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int[] f54535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f54536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f54537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f54538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f54539n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f54540o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f54542q;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f54531f = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f54532g = 0.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f54533h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f54534i = 5.0f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f54541p = 255;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f54526a = new RectF();

        d() {
            Paint paint = new Paint();
            this.f54527b = paint;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f54528c = paint2;
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            Paint paint3 = new Paint();
            this.f54529d = paint3;
            paint3.setColor(0);
            Paint paint4 = new Paint();
            this.f54530e = paint4;
            paint4.setColor(0);
        }

        int a() {
            return this.f54541p;
        }

        void b(float f10) {
            this.f54540o = f10;
        }

        void c(int i10) {
            this.f54541p = i10;
        }

        void d(Canvas canvas, Rect rect) {
            RectF rectF = this.f54526a;
            float f10 = this.f54540o;
            float fMin = (this.f54534i / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - (this.f54534i / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f54531f;
            float f12 = this.f54533h;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f54532g + f12) * 360.0f) - f13;
            this.f54527b.setColor(this.f54542q);
            this.f54527b.setAlpha(this.f54541p);
            float f15 = this.f54534i / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f54529d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f54527b);
        }

        void e(ColorFilter colorFilter) {
            this.f54527b.setColorFilter(colorFilter);
        }

        void f(Paint.Cap cap) {
            this.f54527b.setStrokeCap(cap);
        }

        void g(int[] iArr) {
            this.f54535j = iArr;
            p(0);
        }

        int h() {
            return this.f54529d.getColor();
        }

        void i(float f10) {
            this.f54532g = f10;
        }

        void j(int i10) {
            this.f54529d.setColor(i10);
        }

        float k() {
            return this.f54532g;
        }

        void l(float f10) {
            this.f54533h = f10;
        }

        void m(int i10) {
            this.f54542q = i10;
        }

        int n() {
            return this.f54535j[q()];
        }

        void o(float f10) {
            this.f54531f = f10;
        }

        void p(int i10) {
            this.f54536k = i10;
            this.f54542q = this.f54535j[i10];
        }

        int q() {
            return (this.f54536k + 1) % this.f54535j.length;
        }

        void r(float f10) {
            this.f54534i = f10;
            this.f54527b.setStrokeWidth(f10);
        }

        float s() {
            return this.f54531f;
        }

        int t() {
            return this.f54535j[this.f54536k];
        }

        float u() {
            return this.f54538m;
        }

        float v() {
            return this.f54539n;
        }

        float w() {
            return this.f54537l;
        }

        void x() {
            p(q());
        }

        void y() {
            this.f54537l = 0.0f;
            this.f54538m = 0.0f;
            this.f54539n = 0.0f;
            o(0.0f);
            i(0.0f);
            l(0.0f);
        }

        void z() {
            this.f54537l = this.f54531f;
            this.f54538m = this.f54532g;
            this.f54539n = this.f54533h;
        }
    }

    public c(@NonNull Context context) {
        this.f54514a = context.getResources();
        d dVar = new d();
        this.f54515b = dVar;
        dVar.g(f54513j);
        setStrokeWidth(2.5f);
        d();
    }

    private int c(float f10, int i10, int i11) {
        return ((((i10 >> 24) & 255) + ((int) ((((i11 >> 24) & 255) - r0) * f10))) << 24) | ((((i10 >> 16) & 255) + ((int) ((((i11 >> 16) & 255) - r1) * f10))) << 16) | ((((i10 >> 8) & 255) + ((int) ((((i11 >> 8) & 255) - r2) * f10))) << 8) | ((i10 & 255) + ((int) (f10 * ((i11 & 255) - r8))));
    }

    private void d() {
        d dVar = this.f54515b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(dVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f54511h);
        valueAnimatorOfFloat.addListener(new C0768c(dVar));
        this.f54517e = valueAnimatorOfFloat;
    }

    private void e(float f10) {
        this.f54516c = f10;
    }

    private void f(float f10, float f11, float f12, float f13) {
        d dVar = this.f54515b;
        float f14 = this.f54514a.getDisplayMetrics().density;
        dVar.r(f11 * f14);
        dVar.b(f10 * f14);
        dVar.p(0);
    }

    private void g(float f10, d dVar) {
        l(f10, dVar);
        float fFloor = (float) (Math.floor(dVar.v() / 0.8f) + 1.0d);
        dVar.o(dVar.w() + (((dVar.u() - 0.01f) - dVar.w()) * f10));
        dVar.i(dVar.u());
        dVar.l(dVar.v() + ((fFloor - dVar.v()) * f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f10, d dVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f54519g) {
            g(f10, dVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fV = dVar.v();
            if (f10 < 0.5f) {
                interpolation = dVar.w();
                interpolation2 = (f54512i.getInterpolation(f10 / 0.5f) * 0.79f) + interpolation + 0.01f;
            } else {
                float fW = dVar.w() + 0.79f;
                interpolation = fW - (((1.0f - f54512i.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fW;
            }
            float f11 = fV + (0.20999998f * f10);
            float f12 = (f10 + this.f54518f) * 216.0f;
            dVar.o(interpolation);
            dVar.i(interpolation2);
            dVar.l(f11);
            e(f12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(float f10, d dVar) {
        if (f10 > 0.75f) {
            dVar.m(c((f10 - 0.75f) / 0.25f, dVar.t(), dVar.n()));
        } else {
            dVar.m(dVar.t());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f54516c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f54515b.d(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f54515b.a();
    }

    public int getBackgroundColor() {
        return this.f54515b.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getStrokeWidth() {
        return this.f54515b.f54534i;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f54517e.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f54515b.c(i10);
        invalidateSelf();
    }

    public void setBackgroundColor(int i10) {
        this.f54515b.j(i10);
        invalidateSelf();
    }

    public void setCenterRadius(float f10) {
        this.f54515b.b(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f54515b.e(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(int... iArr) {
        this.f54515b.g(iArr);
        this.f54515b.p(0);
        invalidateSelf();
    }

    public void setStrokeCap(Paint.Cap cap) {
        this.f54515b.f(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f10) {
        this.f54515b.r(f10);
        invalidateSelf();
    }

    public void setStyle(int i10) {
        if (i10 == 0) {
            f(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            f(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f54517e.cancel();
        this.f54515b.z();
        if (this.f54515b.k() != this.f54515b.s()) {
            this.f54519g = true;
            this.f54517e.setDuration(666L);
            this.f54517e.start();
        } else {
            this.f54515b.p(0);
            this.f54515b.y();
            this.f54517e.setDuration(1332L);
            this.f54517e.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f54517e.cancel();
        e(0.0f);
        this.f54515b.p(0);
        this.f54515b.y();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: e7.c$c, reason: collision with other inner class name */
    class C0768c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f54524a;

        C0768c(d dVar) {
            this.f54524a = dVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            c.this.h(1.0f, this.f54524a, true);
            this.f54524a.z();
            this.f54524a.x();
            if (!c.this.f54519g) {
                c.this.f54518f += 1.0f;
            } else {
                c.this.f54519g = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.f54518f = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
