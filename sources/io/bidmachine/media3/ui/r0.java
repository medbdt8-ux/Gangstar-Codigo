package io.bidmachine.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class r0 {
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;
    private Rect J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f63304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f63305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f63306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f63307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f63308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f63309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f63310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f63311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f63312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f63313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f63314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f63315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f63316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f63317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f63318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f63319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f63320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f63321r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63322s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f63323t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f63324u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f63325v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f63326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f63327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f63328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f63329z;

    public r0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f63308e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f63307d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f63304a = fRound;
        this.f63305b = fRound;
        this.f63306c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f63309f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f63310g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f63311h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    private void b(Canvas canvas) {
        canvas.drawBitmap(this.f63314k, (Rect) null, this.J, this.f63311h);
    }

    private void c(Canvas canvas, boolean z10) {
        if (z10) {
            d(canvas);
            return;
        }
        Assertions.checkNotNull(this.J);
        Assertions.checkNotNull(this.f63314k);
        b(canvas);
    }

    private void d(Canvas canvas) {
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.f63324u) > 0) {
            this.f63310g.setColor(this.f63324u);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f63310g);
        }
        int i10 = this.f63326w;
        if (i10 == 1) {
            this.f63309f.setStrokeJoin(Paint.Join.ROUND);
            this.f63309f.setStrokeWidth(this.f63304a);
            this.f63309f.setColor(this.f63325v);
            this.f63309f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f63309f;
            float f10 = this.f63305b;
            float f11 = this.f63306c;
            textPaint.setShadowLayer(f10, f11, f11, this.f63325v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f63325v;
            int i12 = z10 ? this.f63325v : -1;
            float f12 = this.f63305b / 2.0f;
            this.f63309f.setColor(this.f63322s);
            this.f63309f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f63309f.setShadowLayer(this.f63305b, f13, f13, i11);
            staticLayout2.draw(canvas);
            this.f63309f.setShadowLayer(this.f63305b, f12, f12, i12);
        }
        this.f63309f.setColor(this.f63322s);
        this.f63309f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f63309f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f63314k
            int r1 = r7.C
            int r2 = r7.A
            int r1 = r1 - r2
            int r3 = r7.D
            int r4 = r7.B
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f63318o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f63315l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f63320q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f63321r
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L2e
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L3f
        L2e:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L3f:
            int r3 = r7.f63319p
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L48
            float r3 = (float) r1
        L46:
            float r2 = r2 - r3
            goto L4e
        L48:
            if (r3 != r5) goto L4e
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L46
        L4e:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f63317n
            if (r3 != r6) goto L59
            float r3 = (float) r0
        L57:
            float r4 = r4 - r3
            goto L5f
        L59:
            if (r3 != r5) goto L5f
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L57
        L5f:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.r0.e():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f() {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.r0.f():void");
    }

    public void draw(Cue cue, CaptionStyleCompat captionStyleCompat, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = cue.f57921d == null;
        if (!z10) {
            i14 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(cue.f57918a)) {
            return;
        } else {
            i14 = cue.f57929l ? cue.f57930m : captionStyleCompat.f62932c;
        }
        if (a(this.f63312i, cue.f57918a) && Objects.equals(this.f63313j, cue.f57919b) && this.f63314k == cue.f57921d && this.f63315l == cue.f57922e && this.f63316m == cue.f57923f && Integer.valueOf(this.f63317n).equals(Integer.valueOf(cue.f57924g)) && this.f63318o == cue.f57925h && Integer.valueOf(this.f63319p).equals(Integer.valueOf(cue.f57926i)) && this.f63320q == cue.f57927j && this.f63321r == cue.f57928k && this.f63322s == captionStyleCompat.f62930a && this.f63323t == captionStyleCompat.f62931b && this.f63324u == i14 && this.f63326w == captionStyleCompat.f62933d && this.f63325v == captionStyleCompat.f62934e && Objects.equals(this.f63309f.getTypeface(), captionStyleCompat.f62935f) && this.f63327x == f10 && this.f63328y == f11 && this.f63329z == f12 && this.A == i10 && this.B == i11 && this.C == i12 && this.D == i13) {
            c(canvas, z10);
            return;
        }
        this.f63312i = cue.f57918a;
        this.f63313j = cue.f57919b;
        this.f63314k = cue.f57921d;
        this.f63315l = cue.f57922e;
        this.f63316m = cue.f57923f;
        this.f63317n = cue.f57924g;
        this.f63318o = cue.f57925h;
        this.f63319p = cue.f57926i;
        this.f63320q = cue.f57927j;
        this.f63321r = cue.f57928k;
        this.f63322s = captionStyleCompat.f62930a;
        this.f63323t = captionStyleCompat.f62931b;
        this.f63324u = i14;
        this.f63326w = captionStyleCompat.f62933d;
        this.f63325v = captionStyleCompat.f62934e;
        this.f63309f.setTypeface(captionStyleCompat.f62935f);
        this.f63327x = f10;
        this.f63328y = f11;
        this.f63329z = f12;
        this.A = i10;
        this.B = i11;
        this.C = i12;
        this.D = i13;
        if (z10) {
            Assertions.checkNotNull(this.f63312i);
            f();
        } else {
            Assertions.checkNotNull(this.f63314k);
            e();
        }
        c(canvas, z10);
    }
}
