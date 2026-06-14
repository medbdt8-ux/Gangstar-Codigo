package io.bidmachine.rendering.internal;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.compose.ui.graphics.a1;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends Drawable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f63990p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final c f63991q = c.TOP_BOTTOM;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f63992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f63993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f63994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f63995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f63996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f63997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorFilter f63998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BlendModeColorFilter f63999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f64000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f64001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Path f64003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f64004m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f64005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private q9.f f64006o;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends Drawable.ConstantState {
        private boolean A;
        private boolean B;
        private ColorStateList C;
        private BlendMode D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f64007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f64008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f64009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f64010d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f64011e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ColorStateList f64012f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ColorStateList f64013g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ColorStateList[] f64014h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float[] f64015i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f64016j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f64017k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f64018l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f64019m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float[] f64020n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Rect f64021o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f64022p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f64023q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f64024r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private float f64025s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f64026t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f64027u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f64028v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private float f64029w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private float f64030x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private float f64031y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f64032z;

        static final class a extends Lambda implements oc.l {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f64033l = new a();

            a() {
                super(1);
            }

            @Override // oc.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(ColorStateList colorStateList) {
                if (colorStateList != null) {
                    return Integer.valueOf(colorStateList.getDefaultColor());
                }
                return null;
            }
        }

        public b(c orientation, int[] iArr) {
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            this.f64016j = -1;
            this.f64022p = -1;
            this.f64023q = -1;
            this.f64024r = 3.0f;
            this.f64025s = 9.0f;
            this.f64026t = -1;
            this.f64027u = -1;
            this.f64029w = 0.5f;
            this.f64030x = 0.5f;
            this.f64031y = 0.5f;
            this.D = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
            this.f64011e = orientation;
            a(iArr);
        }

        public final int A() {
            return this.f64016j;
        }

        public final int B() {
            return this.f64027u;
        }

        public final float C() {
            return this.f64025s;
        }

        public final ColorStateList D() {
            return this.C;
        }

        public final int E() {
            return this.f64022p;
        }

        public final void a(int i10) {
            this.f64007a = i10;
        }

        public final void b(ColorStateList colorStateList) {
            this.C = colorStateList;
        }

        public final float c() {
            return this.f64029w;
        }

        public final float d() {
            return this.f64030x;
        }

        public final int e() {
            return this.f64007a;
        }

        public final int[] f() {
            ColorStateList[] colorStateListArr = this.f64014h;
            if (colorStateListArr != null) {
                return j.a(colorStateListArr, a.f64033l);
            }
            return null;
        }

        public final boolean g() {
            return this.f64028v;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            int i10 = this.f64007a;
            ColorStateList colorStateList = this.f64013g;
            int changingConfigurations = i10 | (colorStateList != null ? colorStateList.getChangingConfigurations() : 0);
            ColorStateList colorStateList2 = this.f64012f;
            int changingConfigurations2 = changingConfigurations | (colorStateList2 != null ? colorStateList2.getChangingConfigurations() : 0);
            ColorStateList colorStateList3 = this.C;
            return changingConfigurations2 | (colorStateList3 != null ? colorStateList3.getChangingConfigurations() : 0);
        }

        public final ColorStateList[] h() {
            return this.f64014h;
        }

        public final float i() {
            return this.f64031y;
        }

        public final int j() {
            return this.f64032z;
        }

        public final int k() {
            return this.f64009c;
        }

        public final int l() {
            return this.f64023q;
        }

        public final int m() {
            return this.f64026t;
        }

        public final float n() {
            return this.f64024r;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new i(this, (kotlin.jvm.internal.l) null);
        }

        public final boolean o() {
            return this.A;
        }

        public final boolean p() {
            return this.B;
        }

        public final c q() {
            return this.f64011e;
        }

        public final Rect r() {
            return this.f64021o;
        }

        public final float[] s() {
            return this.f64015i;
        }

        public final float t() {
            return this.f64019m;
        }

        public final float[] u() {
            return this.f64020n;
        }

        public final int v() {
            return this.f64008b;
        }

        public final ColorStateList w() {
            return this.f64012f;
        }

        public final ColorStateList x() {
            return this.f64013g;
        }

        public final float y() {
            return this.f64018l;
        }

        public final float z() {
            return this.f64017k;
        }

        public final void a(boolean z10) {
            this.f64028v = z10;
        }

        public final BlendMode b() {
            return this.D;
        }

        public final void a(BlendMode blendMode) {
            this.D = blendMode;
        }

        public final void b(int i10) {
            this.f64009c = i10;
        }

        public final void a(int[] iArr) {
            ColorStateList[] colorStateListArr;
            if (iArr != null) {
                colorStateListArr = this.f64014h;
                if (colorStateListArr == null || colorStateListArr.length != iArr.length) {
                    colorStateListArr = new ColorStateList[iArr.length];
                }
                int length = iArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArr[i10]);
                    Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(it)");
                    colorStateListArr[i10] = colorStateListValueOf;
                }
            } else {
                colorStateListArr = null;
            }
            this.f64014h = colorStateListArr;
            this.f64012f = null;
            a();
        }

        public final void a(ColorStateList colorStateList) {
            this.f64014h = null;
            this.f64012f = colorStateList;
            a();
        }

        public b(b originalGradientState) {
            Intrinsics.checkNotNullParameter(originalGradientState, "originalGradientState");
            this.f64016j = -1;
            this.f64022p = -1;
            this.f64023q = -1;
            this.f64024r = 3.0f;
            this.f64025s = 9.0f;
            this.f64026t = -1;
            this.f64027u = -1;
            this.f64029w = 0.5f;
            this.f64030x = 0.5f;
            this.f64031y = 0.5f;
            this.D = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
            this.f64007a = originalGradientState.f64007a;
            this.f64008b = originalGradientState.f64008b;
            this.f64009c = originalGradientState.f64009c;
            this.f64010d = originalGradientState.f64010d;
            this.f64011e = originalGradientState.f64011e;
            this.f64012f = originalGradientState.f64012f;
            this.f64013g = originalGradientState.f64013g;
            ColorStateList[] colorStateListArr = originalGradientState.f64014h;
            if (colorStateListArr != null) {
                this.f64014h = (ColorStateList[]) colorStateListArr.clone();
            }
            float[] fArr = originalGradientState.f64015i;
            if (fArr != null) {
                this.f64015i = (float[]) fArr.clone();
            }
            this.f64016j = originalGradientState.f64016j;
            this.f64017k = originalGradientState.f64017k;
            this.f64018l = originalGradientState.f64018l;
            this.f64019m = originalGradientState.f64019m;
            float[] fArr2 = originalGradientState.f64020n;
            if (fArr2 != null) {
                this.f64020n = (float[]) fArr2.clone();
            }
            Rect rect = originalGradientState.f64021o;
            if (rect != null) {
                this.f64021o = new Rect(rect);
            }
            this.f64022p = originalGradientState.f64022p;
            this.f64023q = originalGradientState.f64023q;
            this.f64024r = originalGradientState.f64024r;
            this.f64025s = originalGradientState.f64025s;
            this.f64026t = originalGradientState.f64026t;
            this.f64027u = originalGradientState.f64027u;
            this.f64028v = originalGradientState.f64028v;
            this.f64029w = originalGradientState.f64029w;
            this.f64030x = originalGradientState.f64030x;
            this.f64031y = originalGradientState.f64031y;
            this.f64032z = originalGradientState.f64032z;
            this.A = originalGradientState.A;
            this.B = originalGradientState.B;
            this.C = originalGradientState.C;
            this.D = originalGradientState.D;
        }

        public final void a(int i10, ColorStateList colorStateList, float f10, float f11) {
            this.f64016j = i10;
            this.f64013g = colorStateList;
            this.f64017k = f10;
            this.f64018l = f11;
            a();
        }

        public final void a(float f10) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            this.f64019m = f10;
            this.f64020n = null;
            a();
        }

        public final void a(float f10, int i10) {
            this.f64031y = f10;
            this.f64032z = i10;
        }

        public final void a() {
            Boolean boolValueOf;
            boolean z10;
            boolean z11 = false;
            this.A = false;
            this.B = false;
            ColorStateList[] colorStateListArr = this.f64014h;
            if (colorStateListArr == null && this.f64012f == null) {
                return;
            }
            if (colorStateListArr != null) {
                int length = colorStateListArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        ColorStateList colorStateList = colorStateListArr[i10];
                        if (colorStateList != null && !j.a(colorStateList.getDefaultColor())) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    } else {
                        z10 = false;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z10);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
            this.B = true;
            if (this.f64008b == 0 && this.f64019m <= 0.0f && this.f64020n == null) {
                z11 = true;
            }
            this.A = z11;
        }
    }

    public enum c {
        TOP_BOTTOM,
        TR_BL,
        RIGHT_LEFT,
        BR_TL,
        BOTTOM_TOP,
        BL_TR,
        LEFT_RIGHT,
        TL_BR
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64043a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.TOP_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.TR_BL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.RIGHT_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.BR_TL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.BOTTOM_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.BL_TR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.LEFT_RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f64043a = iArr;
        }
    }

    public /* synthetic */ i(b bVar, kotlin.jvm.internal.l lVar) {
        this(bVar);
    }

    private final void d() {
        b bVar = this.f63992a;
        if (this.f64004m) {
            f();
            this.f63993b.reset();
            float[] fArrU = bVar.u();
            if (fArrU != null) {
                this.f63993b.addRoundRect(this.f63994c, fArrU, Path.Direction.CW);
            }
            this.f64004m = false;
        }
    }

    private final void e(int i10, int i11, float f10, float f11) {
        Paint paint = this.f63997f;
        if (paint == null) {
            paint = new Paint(1);
            this.f63997f = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        paint.setStrokeWidth(i10);
        paint.setColor(i11);
        paint.setPathEffect(f10 > 0.0f ? new DashPathEffect(new float[]{f10, f11}, 0.0f) : null);
        this.f64002k = true;
        invalidateSelf();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0054. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean f() {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.i.f():boolean");
    }

    private final boolean g() {
        Paint paint = this.f63997f;
        if (this.f63992a.A() < 0 || paint == null || j.a(paint.getColor())) {
            return this.f63992a.h() != null || j.a(this.f63995d.getColor());
        }
        return false;
    }

    private final void h() {
        b bVar = this.f63992a;
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW != null) {
            this.f63995d.setColor(colorStateListW.getColorForState(getState(), 0));
        } else if (bVar.h() == null) {
            this.f63995d.setColor(0);
        } else {
            this.f63995d.setColor(ViewCompat.MEASURED_STATE_MASK);
        }
        this.f63996e = bVar.r();
        int iA = bVar.A();
        if (iA >= 0) {
            Paint paint = this.f63997f;
            if (paint == null) {
                paint = new Paint(1);
                this.f63997f = paint;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(iA);
            }
            ColorStateList colorStateListX = bVar.x();
            if (colorStateListX != null) {
                paint.setColor(colorStateListX.getColorForState(getState(), 0));
            }
            float fZ = bVar.z();
            if (fZ != 0.0f) {
                paint.setPathEffect(new DashPathEffect(new float[]{fZ, bVar.y()}, 0.0f));
            }
        }
        this.f63999h = b(this.f63999h, bVar.D(), bVar.b());
        this.f64002k = true;
        bVar.a();
    }

    public final void a(float f10) {
        this.f63992a.a(f10);
        this.f64004m = true;
        invalidateSelf();
    }

    public final void b(int i10) {
        this.f63992a.a(ColorStateList.valueOf(i10));
        this.f63995d.setColor(i10);
        invalidateSelf();
    }

    public final void c(int i10) {
        this.f63992a.b(i10);
        this.f64002k = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (f()) {
            Paint paint9 = this.f63995d;
            q9.f fVar = this.f64006o;
            paint9.setShader(fVar != null ? fVar.a(canvas.isHardwareAccelerated()) : null);
            int alpha = this.f63995d.getAlpha();
            Paint paint10 = this.f63997f;
            int alpha2 = paint10 != null ? paint10.getAlpha() : 0;
            int iA = a(alpha);
            int iA2 = a(alpha2);
            Paint paint11 = this.f63997f;
            float strokeWidth = paint11 != null ? paint11.getStrokeWidth() : 0.0f;
            boolean z10 = iA2 > 0 && strokeWidth > 0.0f;
            boolean z11 = iA > 0;
            b bVar = this.f63992a;
            ColorFilter colorFilter = this.f63998g;
            if (colorFilter == null) {
                colorFilter = this.f63999h;
            }
            ColorFilter colorFilter2 = colorFilter;
            boolean z12 = z10 && z11 && bVar.v() != 2 && iA2 < 255 && (this.f64000i < 255 || colorFilter2 != null);
            if (z12) {
                Paint paint12 = this.f64001j;
                if (paint12 == null) {
                    paint12 = new Paint();
                    this.f64001j = paint12;
                }
                Paint paint13 = paint12;
                paint13.setDither(bVar.g());
                paint13.setAlpha(this.f64000i);
                paint13.setColorFilter(colorFilter2);
                RectF rectF = this.f63994c;
                i10 = 2;
                canvas.saveLayer(rectF.left - strokeWidth, rectF.top - strokeWidth, rectF.right + strokeWidth, rectF.bottom + strokeWidth, paint13);
                this.f63995d.setColorFilter(null);
                Paint paint14 = this.f63997f;
                if (paint14 != null) {
                    paint14.setColorFilter(null);
                }
            } else {
                i10 = 2;
                this.f63995d.setAlpha(iA);
                this.f63995d.setDither(bVar.g());
                this.f63995d.setColorFilter(colorFilter2);
                if (colorFilter2 != null && bVar.w() == null) {
                    this.f63995d.setColor(this.f64000i << 24);
                }
                if (z10 && (paint = this.f63997f) != null) {
                    paint.setAlpha(iA2);
                    paint.setDither(bVar.g());
                    paint.setColorFilter(colorFilter2);
                }
            }
            int iV = bVar.v();
            if (iV != 0) {
                if (iV == 1) {
                    canvas.drawOval(this.f63994c, this.f63995d);
                    if (z10 && (paint6 = this.f63997f) != null) {
                        canvas.drawOval(this.f63994c, paint6);
                    }
                } else if (iV == i10) {
                    RectF rectF2 = this.f63994c;
                    float fCenterY = rectF2.centerY();
                    if (z10 && (paint7 = this.f63997f) != null) {
                        canvas.drawLine(rectF2.left, fCenterY, rectF2.right, fCenterY, paint7);
                    }
                } else if (iV == 3) {
                    Path pathC = c(bVar);
                    canvas.drawPath(pathC, this.f63995d);
                    if (z10 && (paint8 = this.f63997f) != null) {
                        canvas.drawPath(pathC, paint8);
                    }
                }
            } else if (bVar.u() != null) {
                d();
                canvas.drawPath(this.f63993b, this.f63995d);
                if (z10 && (paint4 = this.f63997f) != null) {
                    canvas.drawPath(this.f63993b, paint4);
                }
            } else if (bVar.t() > 0.0f) {
                float fMin = (float) Math.min(bVar.t(), Math.min(this.f63994c.width(), this.f63994c.height()) * ((double) 0.5f));
                canvas.drawRoundRect(this.f63994c, fMin, fMin, this.f63995d);
                if (z10 && (paint3 = this.f63997f) != null) {
                    canvas.drawRoundRect(this.f63994c, fMin, fMin, paint3);
                }
            } else {
                if (this.f63995d.getColor() != 0 || colorFilter2 != null || this.f63995d.getShader() != null) {
                    canvas.drawRect(this.f63994c, this.f63995d);
                }
                if (z10 && (paint2 = this.f63997f) != null) {
                    canvas.drawRect(this.f63994c, paint2);
                }
            }
            if (z12) {
                canvas.restore();
                return;
            }
            this.f63995d.setAlpha(alpha);
            if (!z10 || (paint5 = this.f63997f) == null) {
                return;
            }
            paint5.setAlpha(alpha2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f64000i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f63992a.e();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f63998g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        b bVar = this.f63992a;
        bVar.a(getChangingConfigurations());
        return bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f63992a.l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f63992a.E();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (this.f64000i == 255 && this.f63992a.o() && g()) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        b bVar = this.f63992a;
        Paint paint = this.f63997f;
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds()");
        outline.setAlpha((bVar.p() && (this.f63992a.A() <= 0 || paint == null || paint.getAlpha() == this.f63995d.getAlpha())) ? a(this.f63995d.getAlpha()) / 255.0f : 0.0f);
        int iV = bVar.v();
        if (iV != 0) {
            if (iV == 1) {
                outline.setOval(bounds);
                return;
            } else {
                if (iV != 2) {
                    return;
                }
                float strokeWidth = paint != null ? paint.getStrokeWidth() * 0.5f : 1.0E-4f;
                float fCenterY = bounds.centerY();
                outline.setRect(bounds.left, (int) Math.floor(fCenterY - strokeWidth), bounds.right, (int) Math.ceil(fCenterY + strokeWidth));
                return;
            }
        }
        float[] fArrU = bVar.u();
        if (fArrU == null) {
            outline.setRoundRect(bounds, bVar.t() > 0.0f ? (float) Math.min(bVar.t(), Math.min(bounds.width(), bounds.height()) * ((double) 0.5f)) : 0.0f);
            return;
        }
        d();
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(this.f63993b);
        } else {
            outline.setRoundRect(bounds, kotlin.collections.n.sum(fArrU));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        Rect rect = this.f63996e;
        if (rect == null) {
            return super.getPadding(padding);
        }
        padding.set(rect);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        b bVar = this.f63992a;
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW != null && colorStateListW.isStateful()) {
            return true;
        }
        ColorStateList colorStateListX = bVar.x();
        if (colorStateListX != null && colorStateListX.isStateful()) {
            return true;
        }
        ColorStateList colorStateListD = bVar.D();
        return colorStateListD != null && colorStateListD.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (super.mutate() == this) {
            this.f63992a = new b(this.f63992a);
            h();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        super.onBoundsChange(rect);
        this.f64003l = null;
        this.f64004m = true;
        this.f64002k = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        super.onLevelChange(i10);
        this.f64002k = true;
        this.f64004m = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] stateSet) {
        boolean z10;
        ColorStateList colorStateListX;
        int colorForState;
        int colorForState2;
        Intrinsics.checkNotNullParameter(stateSet, "stateSet");
        b bVar = this.f63992a;
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW == null || this.f63995d.getColor() == (colorForState2 = colorStateListW.getColorForState(stateSet, 0))) {
            z10 = false;
        } else {
            this.f63995d.setColor(colorForState2);
            z10 = true;
        }
        Paint paint = this.f63997f;
        if (paint != null && (colorStateListX = bVar.x()) != null && paint.getColor() != (colorForState = colorStateListX.getColorForState(stateSet, 0))) {
            paint.setColor(colorForState);
            z10 = true;
        }
        if (bVar.D() != null && bVar.b() != null) {
            this.f63999h = b(this.f63999h, bVar.D(), bVar.b());
            z10 = true;
        }
        if (!z10) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f64000i != i10) {
            this.f64000i = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f63998g != colorFilter) {
            this.f63998g = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        if (this.f63992a.g() != z10) {
            this.f63992a.a(z10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        this.f63992a.a(blendMode);
        this.f63999h = b(this.f63999h, this.f63992a.D(), blendMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f63992a.b(colorStateList);
        this.f63999h = b(this.f63999h, colorStateList, this.f63992a.b());
        invalidateSelf();
    }

    public i() {
        this(new b(f63991q, null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(c orientation, int[] iArr) {
        this(new b(orientation, iArr));
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    private i(b bVar) {
        this.f63993b = new Path();
        this.f63994c = new RectF();
        this.f63995d = new Paint(1);
        this.f64000i = 255;
        this.f64004m = true;
        this.f63992a = bVar;
        h();
    }

    public static /* synthetic */ void a(i iVar, int i10, int i11, float f10, float f11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i12 & 8) != 0) {
            f11 = 0.0f;
        }
        iVar.a(i10, i11, f10, f11);
    }

    private final BlendModeColorFilter b(BlendModeColorFilter blendModeColorFilter, ColorStateList colorStateList, BlendMode blendMode) {
        if (colorStateList == null || blendMode == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return blendModeColorFilter;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        return (blendModeColorFilter != null && blendModeColorFilter.getColor() == colorForState && blendModeColorFilter.getMode() == blendMode) ? blendModeColorFilter : a1.a(colorForState, blendMode);
    }

    private final Path c(b bVar) {
        float fWidth;
        float fWidth2;
        Path path = this.f64003l;
        if (path != null && !this.f64004m) {
            return path;
        }
        this.f64004m = false;
        float level = (getLevel() * 360.0f) / 10000.0f;
        RectF rectF = new RectF(this.f63994c);
        float fWidth3 = rectF.width() / 2.0f;
        float fHeight = rectF.height() / 2.0f;
        if (bVar.B() != -1) {
            fWidth = bVar.B();
        } else {
            fWidth = rectF.width() / bVar.C();
        }
        if (bVar.m() != -1) {
            fWidth2 = bVar.m();
        } else {
            fWidth2 = rectF.width() / bVar.n();
        }
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fWidth3 - fWidth2, fHeight - fWidth2);
        RectF rectF3 = new RectF(rectF2);
        float f10 = -fWidth;
        rectF3.inset(f10, f10);
        Path path2 = this.f64003l;
        if (path2 != null) {
            path2.reset();
        } else {
            path2 = new Path();
            this.f64003l = path2;
        }
        if (level < 360.0f && level > -360.0f) {
            path2.setFillType(Path.FillType.EVEN_ODD);
            float f11 = fWidth3 + fWidth2;
            path2.moveTo(f11, fHeight);
            path2.lineTo(f11 + fWidth, fHeight);
            path2.arcTo(rectF3, 0.0f, level, false);
            path2.arcTo(rectF2, level, -level, false);
            path2.close();
        } else {
            path2.addOval(rectF3, Path.Direction.CW);
            path2.addOval(rectF2, Path.Direction.CCW);
        }
        path2.addOval(rectF3, Path.Direction.CW);
        path2.addOval(rectF2, Path.Direction.CCW);
        return path2;
    }

    public final void a(int i10, int i11, float f10, float f11) {
        this.f63992a.a(i10, ColorStateList.valueOf(i11), f10, f11);
        e(i10, i11, f10, f11);
    }

    public static /* synthetic */ void a(i iVar, float f10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f10 = 0.5f;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        iVar.a(f10, i10);
    }

    public final void a(float f10, int i10) {
        this.f63992a.a(f10, i10);
        this.f64002k = true;
        invalidateSelf();
    }

    private final int a(int i10) {
        int i11 = this.f64000i;
        return (i10 * (i11 + (i11 >> 7))) >> 8;
    }
}
