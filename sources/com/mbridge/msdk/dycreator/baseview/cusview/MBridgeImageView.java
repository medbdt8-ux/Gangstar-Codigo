package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class MBridgeImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Xfermode f41726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f41731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f41732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f41734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f41735j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f41736k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float[] f41737l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f41738m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RectF f41739n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f41740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f41741p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f41742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f41743r;

    public MBridgeImageView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        a(canvas, this.f41734i, this.f41735j, this.f41739n, this.f41736k);
    }

    private void b() {
        int i10;
        int i11;
        int i12;
        try {
            if (this.f41736k == null || this.f41737l == null) {
                return;
            }
            int i13 = 0;
            while (true) {
                i10 = 2;
                if (i13 >= 2) {
                    break;
                }
                float[] fArr = this.f41736k;
                float f10 = this.f41730e;
                fArr[i13] = f10;
                this.f41737l[i13] = f10 - (this.f41734i / 2.0f);
                i13++;
            }
            while (true) {
                i11 = 4;
                if (i10 >= 4) {
                    break;
                }
                float[] fArr2 = this.f41736k;
                float f11 = this.f41731f;
                fArr2[i10] = f11;
                this.f41737l[i10] = f11 - (this.f41734i / 2.0f);
                i10++;
            }
            while (true) {
                if (i11 >= 6) {
                    break;
                }
                float[] fArr3 = this.f41736k;
                float f12 = this.f41732g;
                fArr3[i11] = f12;
                this.f41737l[i11] = f12 - (this.f41734i / 2.0f);
                i11++;
            }
            for (i12 = 6; i12 < 8; i12++) {
                float[] fArr4 = this.f41736k;
                float f13 = this.f41733h;
                fArr4[i12] = f13;
                this.f41737l[i12] = f13 - (this.f41734i / 2.0f);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void c() {
        RectF rectF = this.f41739n;
        if (rectF != null) {
            float f10 = this.f41734i / 2.0f;
            rectF.set(f10, f10, this.f41727b - f10, this.f41728c - f10);
        }
    }

    private void d() {
        RectF rectF = this.f41738m;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, this.f41727b, this.f41728c);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f41738m, null, 31);
            int i10 = this.f41727b;
            int i11 = this.f41734i * 2;
            float f10 = (i10 - i11) * 1.0f;
            float f11 = i10;
            float f12 = this.f41728c;
            canvas.scale(f10 / f11, ((r5 - i11) * 1.0f) / f12, f11 / 2.0f, f12 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f41743r;
            if (paint != null) {
                paint.reset();
                this.f41743r.setAntiAlias(true);
                this.f41743r.setStyle(Paint.Style.FILL);
                this.f41743r.setXfermode(this.f41726a);
            }
            Path path = this.f41742q;
            if (path != null) {
                path.reset();
                this.f41742q.addRoundRect(this.f41738m, this.f41737l, Path.Direction.CCW);
            }
            canvas.drawPath(this.f41742q, this.f41743r);
            Paint paint2 = this.f41743r;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f41740o) {
                a(canvas);
            }
        } catch (Exception e10) {
            q0.a("MBridgeImageView", e10.getMessage());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f41727b = i10;
        this.f41728c = i11;
        if (this.f41741p) {
            b();
        } else {
            a();
        }
        c();
        d();
    }

    public void setBorder(int i10, int i11, int i12) {
        this.f41740o = true;
        this.f41734i = i11;
        this.f41735j = i12;
        this.f41729d = i10;
    }

    public void setCornerRadius(int i10) {
        this.f41729d = i10;
    }

    public void setCustomBorder(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f41740o = true;
        this.f41741p = true;
        this.f41734i = i14;
        this.f41735j = i15;
        this.f41730e = i10;
        this.f41732g = i12;
        this.f41731f = i11;
        this.f41733h = i13;
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas, int i10, int i11, RectF rectF, float[] fArr) {
        try {
            a(i10, i11);
            Path path = this.f41742q;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.f41742q, this.f41743r);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41742q = new Path();
        this.f41743r = new Paint();
        this.f41736k = new float[8];
        this.f41737l = new float[8];
        this.f41739n = new RectF();
        this.f41738m = new RectF();
        this.f41726a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int i10, int i11) {
        Path path = this.f41742q;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.f41743r;
        if (paint != null) {
            paint.setStrokeWidth(i10);
            this.f41743r.setColor(i11);
            this.f41743r.setStyle(Paint.Style.STROKE);
        }
    }

    private void a() {
        if (this.f41736k == null || this.f41737l == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                float[] fArr = this.f41736k;
                if (i10 >= fArr.length) {
                    return;
                }
                float f10 = this.f41729d;
                fArr[i10] = f10;
                this.f41737l[i10] = f10 - (this.f41734i / 2.0f);
                i10++;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
    }
}
