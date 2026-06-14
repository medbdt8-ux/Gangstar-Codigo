package com.google.android.exoplayer2.ui;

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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class j0 {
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
    private final float f24796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f24797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f24798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f24799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f24800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f24801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f24802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f24803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f24804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f24805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f24806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f24807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f24809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f24810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f24812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f24813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f24815t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f24816u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f24818w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f24819x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f24820y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f24821z;

    public j0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f24800e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f24799d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f24796a = fRound;
        this.f24797b = fRound;
        this.f24798c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f24801f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f24802g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f24803h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    private void b(Canvas canvas) {
        canvas.drawBitmap(this.f24806k, (Rect) null, this.J, this.f24803h);
    }

    private void c(Canvas canvas, boolean z10) {
        if (z10) {
            d(canvas);
            return;
        }
        Assertions.checkNotNull(this.J);
        Assertions.checkNotNull(this.f24806k);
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
        if (Color.alpha(this.f24816u) > 0) {
            this.f24802g.setColor(this.f24816u);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f24802g);
        }
        int i10 = this.f24818w;
        if (i10 == 1) {
            this.f24801f.setStrokeJoin(Paint.Join.ROUND);
            this.f24801f.setStrokeWidth(this.f24796a);
            this.f24801f.setColor(this.f24817v);
            this.f24801f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f24801f;
            float f10 = this.f24797b;
            float f11 = this.f24798c;
            textPaint.setShadowLayer(f10, f11, f11, this.f24817v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f24817v;
            int i12 = z10 ? this.f24817v : -1;
            float f12 = this.f24797b / 2.0f;
            this.f24801f.setColor(this.f24814s);
            this.f24801f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f24801f.setShadowLayer(this.f24797b, f13, f13, i11);
            staticLayout2.draw(canvas);
            this.f24801f.setShadowLayer(this.f24797b, f12, f12, i12);
        }
        this.f24801f.setColor(this.f24814s);
        this.f24801f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f24801f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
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
            android.graphics.Bitmap r0 = r7.f24806k
            int r1 = r7.C
            int r2 = r7.A
            int r1 = r1 - r2
            int r3 = r7.D
            int r4 = r7.B
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f24810o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f24807l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f24812q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f24813r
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
            int r3 = r7.f24811p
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
            int r3 = r7.f24809n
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.j0.e():void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.j0.f():void");
    }

    public void draw(z2.b bVar, CaptionStyleCompat captionStyleCompat, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = bVar.f83465e == null;
        if (!z10) {
            i14 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(bVar.f83462a)) {
            return;
        } else {
            i14 = bVar.f83473m ? bVar.f83474n : captionStyleCompat.f24443c;
        }
        if (a(this.f24804i, bVar.f83462a) && Util.areEqual(this.f24805j, bVar.f83463b) && this.f24806k == bVar.f83465e && this.f24807l == bVar.f83466f && this.f24808m == bVar.f83467g && Util.areEqual(Integer.valueOf(this.f24809n), Integer.valueOf(bVar.f83468h)) && this.f24810o == bVar.f83469i && Util.areEqual(Integer.valueOf(this.f24811p), Integer.valueOf(bVar.f83470j)) && this.f24812q == bVar.f83471k && this.f24813r == bVar.f83472l && this.f24814s == captionStyleCompat.f24441a && this.f24815t == captionStyleCompat.f24442b && this.f24816u == i14 && this.f24818w == captionStyleCompat.f24444d && this.f24817v == captionStyleCompat.f24445e && Util.areEqual(this.f24801f.getTypeface(), captionStyleCompat.f24446f) && this.f24819x == f10 && this.f24820y == f11 && this.f24821z == f12 && this.A == i10 && this.B == i11 && this.C == i12 && this.D == i13) {
            c(canvas, z10);
            return;
        }
        this.f24804i = bVar.f83462a;
        this.f24805j = bVar.f83463b;
        this.f24806k = bVar.f83465e;
        this.f24807l = bVar.f83466f;
        this.f24808m = bVar.f83467g;
        this.f24809n = bVar.f83468h;
        this.f24810o = bVar.f83469i;
        this.f24811p = bVar.f83470j;
        this.f24812q = bVar.f83471k;
        this.f24813r = bVar.f83472l;
        this.f24814s = captionStyleCompat.f24441a;
        this.f24815t = captionStyleCompat.f24442b;
        this.f24816u = i14;
        this.f24818w = captionStyleCompat.f24444d;
        this.f24817v = captionStyleCompat.f24445e;
        this.f24801f.setTypeface(captionStyleCompat.f24446f);
        this.f24819x = f10;
        this.f24820y = f11;
        this.f24821z = f12;
        this.A = i10;
        this.B = i11;
        this.C = i12;
        this.D = i13;
        if (z10) {
            Assertions.checkNotNull(this.f24804i);
            f();
        } else {
            Assertions.checkNotNull(this.f24806k);
            e();
        }
        c(canvas, z10);
    }
}
