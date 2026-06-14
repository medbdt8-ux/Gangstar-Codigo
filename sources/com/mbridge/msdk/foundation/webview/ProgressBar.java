package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public class ProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f42979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f42980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f42981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f42982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f42983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f42984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f42985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f42986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f42987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f42988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f42989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f42990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f42991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f42992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f42993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f42994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f42995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f42996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f42997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f42998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f42999u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43000v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f43001w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f43002x;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressBar.this.invalidate();
        }
    }

    public ProgressBar(Context context) {
        super(context);
        this.f42979a = new a();
        this.f42985g = 25L;
        this.f42986h = new Handler(Looper.getMainLooper());
        this.f42989k = false;
        this.f42992n = 0.95f;
        this.f42993o = false;
        this.f42995q = new Rect();
        a(context);
    }

    private void a(Context context) {
        setWillNotDraw(false);
    }

    private float getVelocity() {
        if (this.f42998t) {
            return this.f42990l ? 1.0f : 0.4f;
        }
        if (this.f43002x < 2000) {
            return this.f43000v == 1 ? this.f42990l ? 1.0f : 0.4f : this.f42999u == 1 ? this.f42990l ? 0.4f : 0.2f : this.f42990l ? 0.2f : 0.05f;
        }
        return 0.05f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.f42989k) {
            this.f42989k = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f42993o ? 0L : jCurrentTimeMillis - this.f42991m;
        this.f42982d = Math.abs(j10 / 1000.0f);
        this.f42991m = jCurrentTimeMillis;
        this.f43002x += j10;
        float velocity = getVelocity();
        this.f42981c = velocity;
        float f10 = this.f42980b + (velocity * this.f42982d);
        this.f42980b = f10;
        if (!this.f42998t) {
            float f11 = this.f42992n;
            if (f10 > f11) {
                this.f42980b = f11;
            }
        }
        this.f42995q.right = (int) (this.f42980b * this.f42997s);
        this.f42986h.removeCallbacksAndMessages(null);
        this.f42986h.postDelayed(this.f42979a, this.f42985g);
        super.draw(canvas);
        a(canvas, this.f42982d);
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z10) {
        return null;
    }

    public float getProgress() {
        return this.f42980b;
    }

    public void initResource(boolean z10) {
        if (z10 || (this.f42987i == null && this.f42994p == null && this.f42996r == null && this.f42983e == null)) {
            Drawable drawable = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
            this.f42987i = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f42987i.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
            this.f42994p = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f42994p.getIntrinsicHeight());
            }
            this.f42996r = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
            this.f42983e = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f42997s = getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.f42989k) {
            initResource(true);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        Drawable drawable = this.f42987i;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (((double) drawable.getIntrinsicWidth()) * 1.5d), getHeight());
        }
        Drawable drawable2 = this.f42994p;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    public void setPaused(boolean z10) {
        this.f42993o = z10;
        if (z10) {
            return;
        }
        this.f42991m = System.currentTimeMillis();
    }

    public void setProgress(float f10, boolean z10) {
        if (!z10 || f10 < 1.0f) {
            return;
        }
        startEndAnimation();
    }

    public void setProgressBarListener(c cVar) {
    }

    public void setProgressState(int i10) {
        if (i10 == 5) {
            this.f42999u = 1;
            this.f43000v = 0;
            this.f43001w = 0;
            this.f43002x = 0L;
            return;
        }
        if (i10 == 6) {
            this.f43000v = 1;
            if (this.f43001w == 1) {
                startEndAnimation();
            }
            this.f43002x = 0L;
            return;
        }
        if (i10 == 7) {
            startEndAnimation();
        } else {
            if (i10 != 8) {
                return;
            }
            this.f43001w = 1;
            if (this.f43000v == 1) {
                startEndAnimation();
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public void setVisible(boolean z10) {
        if (!z10) {
            setVisibility(4);
            return;
        }
        this.f42990l = true;
        this.f42991m = System.currentTimeMillis();
        this.f42982d = 0.0f;
        this.f43002x = 0L;
        this.f42998t = false;
        this.f42984f = 0.0f;
        this.f42980b = 0.0f;
        this.f42997s = getMeasuredWidth();
        this.f42993o = false;
        this.f42999u = 0;
        this.f43000v = 0;
        this.f43001w = 0;
        Drawable drawable = this.f42987i;
        if (drawable != null) {
            this.f42988j = -drawable.getIntrinsicWidth();
        } else {
            this.f42988j = 0;
        }
        Drawable drawable2 = this.f42996r;
        if (drawable2 != null) {
            drawable2.setAlpha(255);
        }
        Drawable drawable3 = this.f42983e;
        if (drawable3 != null) {
            drawable3.setAlpha(255);
        }
        Drawable drawable4 = this.f42994p;
        if (drawable4 != null) {
            drawable4.setAlpha(255);
        }
        setVisibility(0);
        invalidate();
    }

    public void startEndAnimation() {
        if (this.f42998t) {
            return;
        }
        this.f42998t = true;
        this.f42984f = 0.0f;
    }

    private void a(Canvas canvas, float f10) {
        Drawable drawable;
        Drawable drawable2;
        if (this.f42998t) {
            float f11 = this.f42984f;
            float f12 = this.f42997s * 0.5f;
            int i10 = (int) ((1.0f - (f11 / f12)) * 255.0f);
            if (i10 < 0) {
                i10 = 0;
            }
            if (f11 > f12) {
                setVisible(false);
            }
            Drawable drawable3 = this.f42996r;
            if (drawable3 != null) {
                drawable3.setAlpha(i10);
            }
            Drawable drawable4 = this.f42983e;
            if (drawable4 != null) {
                drawable4.setAlpha(i10);
            }
            Drawable drawable5 = this.f42994p;
            if (drawable5 != null) {
                drawable5.setAlpha(i10);
            }
            canvas.save();
            canvas.translate(this.f42984f, 0.0f);
        }
        if (this.f42996r != null && this.f42994p != null) {
            Drawable drawable6 = this.f42996r;
            drawable6.setBounds(0, 0, (int) (this.f42995q.width() - (this.f42994p.getIntrinsicWidth() * 0.05f)), drawable6.getIntrinsicHeight());
            this.f42996r.draw(canvas);
        }
        if (this.f42998t && (drawable2 = this.f42983e) != null && this.f42994p != null) {
            int intrinsicWidth = drawable2.getIntrinsicWidth();
            Drawable drawable7 = this.f42983e;
            drawable7.setBounds(0, 0, intrinsicWidth, drawable7.getIntrinsicHeight());
            canvas.save();
            canvas.translate(-intrinsicWidth, 0.0f);
            this.f42983e.draw(canvas);
            canvas.restore();
        }
        if (this.f42994p != null) {
            canvas.save();
            canvas.translate(this.f42995q.width() - getWidth(), 0.0f);
            this.f42994p.draw(canvas);
            canvas.restore();
        }
        if (!this.f42998t && Math.abs(this.f42980b - this.f42992n) < 1.0E-5f && (drawable = this.f42987i) != null) {
            int i11 = (int) (this.f42988j + (f10 * 0.2f * this.f42997s));
            this.f42988j = i11;
            if (i11 + drawable.getIntrinsicWidth() >= this.f42995q.width()) {
                this.f42988j = -this.f42987i.getIntrinsicWidth();
            }
            canvas.save();
            canvas.translate(this.f42988j, 0.0f);
            this.f42987i.draw(canvas);
            canvas.restore();
        }
        if (this.f42998t) {
            canvas.restore();
        }
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42979a = new a();
        this.f42985g = 25L;
        this.f42986h = new Handler(Looper.getMainLooper());
        this.f42989k = false;
        this.f42992n = 0.95f;
        this.f42993o = false;
        this.f42995q = new Rect();
        a(context);
    }
}
