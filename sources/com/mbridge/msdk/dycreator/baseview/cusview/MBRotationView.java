package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public class MBRotationView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f41685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f41686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f41690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f41691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f41693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f41694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f41695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f41696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f41697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f41698n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f41699o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Runnable f41700p;

    public MBRotationView(Context context) {
        super(context);
        this.f41689e = 40;
        this.f41690f = 20;
        this.f41691g = 0;
        this.f41692h = 0;
        this.f41694j = 0;
        this.f41695k = 0.5f;
        this.f41696l = 0.9f;
        this.f41697m = true;
        this.f41698n = false;
        this.f41699o = false;
        this.f41700p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void b(Canvas canvas) {
        int height = getHeight() / 2;
        int i10 = ((this.f41691g * this.f41687c) / 2) / this.f41689e;
        a(canvas, i10, height, 0);
        a(canvas, i10, height, 1);
        if (Math.abs(this.f41691g) > this.f41689e / 2) {
            a(canvas, i10, height, 3);
            a(canvas, i10, height, 2);
        } else {
            a(canvas, i10, height, 2);
            a(canvas, i10, height, 3);
        }
    }

    private int c(int i10) {
        int i11;
        int i12;
        int i13;
        if (i10 == 0) {
            i11 = this.f41699o ? this.f41692h - 2 : this.f41692h + 2;
        } else if (i10 != 1) {
            if (i10 != 2) {
                i11 = i10 != 3 ? 0 : this.f41692h;
            } else if (this.f41699o) {
                i12 = this.f41692h;
                i11 = i12 - 1;
            } else {
                i13 = this.f41692h;
                i11 = i13 + 1;
            }
        } else if (this.f41699o) {
            i13 = this.f41692h;
            i11 = i13 + 1;
        } else {
            i12 = this.f41692h;
            i11 = i12 - 1;
        }
        int childCount = i11 % getChildCount();
        return childCount >= 0 ? childCount : childCount + getChildCount();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.f41698n) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        float f10 = i14;
        float f11 = this.f41695k;
        int i15 = (int) (((1.0f - f11) * f10) / 2.0f);
        int i16 = i13 - i11;
        float f12 = i16;
        float f13 = this.f41696l;
        int i17 = (int) (((1.0f - f13) * f12) / 2.0f);
        this.f41687c = (int) (f12 * f13);
        this.f41688d = (int) (f10 * f11);
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            childAt.layout(i15, i17, i14 - i15, i16 - i17);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i19 = layoutParams.width;
            int i20 = this.f41688d;
            if (i19 != i20) {
                layoutParams.width = i20;
                layoutParams.height = this.f41687c;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z10) {
        if (z10) {
            postDelayed(this.f41700p, 1000 / this.f41690f);
        }
        this.f41697m = z10;
    }

    public void setHeightRatio(float f10) {
        this.f41696l = f10;
    }

    public void setRotateV(boolean z10) {
        this.f41698n = z10;
        invalidate();
    }

    public void setWidthRatio(float f10) {
        this.f41695k = f10;
    }

    private void a() {
        this.f41685a = new Camera();
        this.f41686b = new Matrix();
        setWillNotDraw(false);
    }

    private void a(Canvas canvas) {
        int width = getWidth() / 2;
        int i10 = ((this.f41691g * this.f41688d) / 2) / this.f41689e;
        b(canvas, i10, width, 0);
        b(canvas, i10, width, 1);
        if (Math.abs(this.f41691g) > this.f41689e / 2) {
            b(canvas, i10, width, 3);
            b(canvas, i10, width, 2);
        } else {
            b(canvas, i10, width, 2);
            b(canvas, i10, width, 3);
        }
    }

    private void b(int i10, int i11, int i12) {
        float f10 = (-i10) / 2.0f;
        if (i12 == 0) {
            this.f41685a.translate(0.0f, f10, 0.0f);
            float f11 = -i11;
            this.f41685a.rotateX(f11);
            this.f41685a.translate(0.0f, f10, 0.0f);
            this.f41685a.translate(0.0f, f10, 0.0f);
            this.f41685a.rotateX(f11);
            this.f41685a.translate(0.0f, f10, 0.0f);
            return;
        }
        if (i12 == 1) {
            this.f41685a.translate(0.0f, f10, 0.0f);
            this.f41685a.rotateX(i11);
            this.f41685a.translate(0.0f, f10, 0.0f);
        } else if (i12 != 2) {
            if (i12 != 3) {
                return;
            }
            this.f41685a.rotateX(0.0f);
        } else {
            this.f41685a.translate(0.0f, f10, 0.0f);
            this.f41685a.rotateX(-i11);
            this.f41685a.translate(0.0f, f10, 0.0f);
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41689e = 40;
        this.f41690f = 20;
        this.f41691g = 0;
        this.f41692h = 0;
        this.f41694j = 0;
        this.f41695k = 0.5f;
        this.f41696l = 0.9f;
        this.f41697m = true;
        this.f41698n = false;
        this.f41699o = false;
        this.f41700p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void a(Canvas canvas, int i10, int i11, int i12) {
        canvas.save();
        this.f41685a.save();
        this.f41686b.reset();
        float f10 = i10;
        this.f41685a.translate(0.0f, f10, 0.0f);
        this.f41685a.rotateX(this.f41691g);
        this.f41685a.translate(0.0f, f10, 0.0f);
        if (i10 == 0) {
            if (this.f41699o) {
                b(this.f41687c, this.f41689e, i12);
            } else {
                b(-this.f41687c, -this.f41689e, i12);
            }
        } else if (i10 > 0) {
            b(this.f41687c, this.f41689e, i12);
        } else if (i10 < 0) {
            b(-this.f41687c, -this.f41689e, i12);
        }
        this.f41685a.getMatrix(this.f41686b);
        this.f41685a.restore();
        this.f41686b.preTranslate((-getWidth()) / 2, -i11);
        this.f41686b.postTranslate(getWidth() / 2, i11);
        canvas.concat(this.f41686b);
        View childAt = getChildAt(c(i12));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (getChildCount() == 0) {
            return;
        }
        int i10 = this.f41691g - 1;
        this.f41691g = i10;
        this.f41693i = this.f41692h;
        a(i10);
        if (this.f41697m) {
            postDelayed(this.f41700p, 1000 / this.f41690f);
        }
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41689e = 40;
        this.f41690f = 20;
        this.f41691g = 0;
        this.f41692h = 0;
        this.f41694j = 0;
        this.f41695k = 0.5f;
        this.f41696l = 0.9f;
        this.f41697m = true;
        this.f41698n = false;
        this.f41699o = false;
        this.f41700p = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.this.b();
            }
        };
        a();
    }

    private void b(Canvas canvas, int i10, int i11, int i12) {
        canvas.save();
        this.f41685a.save();
        this.f41686b.reset();
        float f10 = i10;
        this.f41685a.translate(f10, 0.0f, 0.0f);
        this.f41685a.rotateY(this.f41691g);
        this.f41685a.translate(f10, 0.0f, 0.0f);
        if (i10 == 0) {
            if (this.f41699o) {
                a(this.f41688d, this.f41689e, i12);
            } else {
                a(-this.f41688d, -this.f41689e, i12);
            }
        } else if (i10 > 0) {
            a(this.f41688d, this.f41689e, i12);
        } else if (i10 < 0) {
            a(-this.f41688d, -this.f41689e, i12);
        }
        this.f41685a.getMatrix(this.f41686b);
        this.f41685a.restore();
        this.f41686b.preTranslate(-i11, (-getHeight()) / 2);
        this.f41686b.postTranslate(i11, getHeight() / 2);
        canvas.concat(this.f41686b);
        View childAt = getChildAt(c(i12));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    private void a(int i10) {
        int i11 = this.f41689e;
        int i12 = this.f41693i - (i10 / i11);
        this.f41691g = i10 % i11;
        b(i12);
        invalidate();
    }

    private void a(int i10, int i11, int i12) {
        if (i12 == 0) {
            float f10 = (-i10) / 2;
            this.f41685a.translate(f10, 0.0f, 0.0f);
            float f11 = -i11;
            this.f41685a.rotateY(f11);
            this.f41685a.translate(f10, 0.0f, 0.0f);
            this.f41685a.translate(f10, 0.0f, 0.0f);
            this.f41685a.rotateY(f11);
            this.f41685a.translate(f10, 0.0f, 0.0f);
            return;
        }
        if (i12 == 1) {
            float f12 = i10 / 2;
            this.f41685a.translate(f12, 0.0f, 0.0f);
            this.f41685a.rotateY(i11);
            this.f41685a.translate(f12, 0.0f, 0.0f);
            return;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                return;
            }
            this.f41685a.rotateY(0.0f);
        } else {
            float f13 = (-i10) / 2;
            this.f41685a.translate(f13, 0.0f, 0.0f);
            this.f41685a.rotateY(-i11);
            this.f41685a.translate(f13, 0.0f, 0.0f);
        }
    }

    private void b(int i10) {
        int iC;
        this.f41692h = i10;
        if (Math.abs(this.f41691g) > this.f41689e / 2) {
            iC = c(2);
        } else {
            iC = c(3);
        }
        if (this.f41694j != iC) {
            this.f41694j = iC;
        }
    }
}
