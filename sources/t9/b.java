package t9;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.internal.l;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class b extends View implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Paint f82630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Paint f82631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Paint f82632c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f82633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f82634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f82635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f82636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f82637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f82638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f82639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f82640l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f82641m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f82642n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f82643o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte f82644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f82645q;

    /* JADX INFO: renamed from: t9.b$b, reason: collision with other inner class name */
    private class C1119b implements t {
        private C1119b() {
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public void onRun() {
            boolean z10 = !b.this.c() || b.this.isShown();
            if (z10) {
                b.this.f82635g.j();
            } else {
                b.this.f82635g.i();
            }
            long jB = b.this.f82635g.b();
            long jC = b.this.f82635g.c();
            if (z10) {
                b.this.a((jC * 100.0f) / jB, (int) Math.ceil((jB - jC) / 1000.0d));
            }
            if (b.this.f82635g.e()) {
                b.this.i();
            } else {
                UiUtils.onUiThread(this, 16L);
            }
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public interface d {
        void a();
    }

    public b(Context context) {
        super(context);
        this.f82633e = new RectF();
        this.f82634f = new RectF();
        this.f82635g = new c();
        this.f82636h = new AtomicBoolean(false);
        this.f82642n = 100.0f;
        this.f82644p = (byte) -1;
        this.f82645q = false;
        Paint paint = new Paint(1);
        this.f82630a = paint;
        paint.setColor(io.bidmachine.rendering.internal.h.f63988d);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.f82631b = paint2;
        int i10 = io.bidmachine.rendering.internal.h.f63987c;
        paint2.setColor(i10);
        paint2.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint(1);
        this.f82632c = paint3;
        paint3.setColor(i10);
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        e(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        d dVar;
        if (this.f82636h.compareAndSet(false, true) && (dVar = this.f82637i) != null) {
            dVar.a();
        }
    }

    @Override // io.bidmachine.rendering.internal.l
    public void a(AppearanceParams appearanceParams) {
        FontStyleType fontStyleType = appearanceParams.getFontStyleType();
        if (fontStyleType != null) {
            this.f82632c.setTypeface(Typeface.create(Typeface.DEFAULT, fontStyleType.getTypeface()));
        }
        Integer fillColor = appearanceParams.getFillColor();
        if (fillColor != null) {
            this.f82630a.setColor(fillColor.intValue());
        }
        Integer strokeWidthPx = appearanceParams.getStrokeWidthPx(getContext());
        if (strokeWidthPx != null) {
            float fIntValue = strokeWidthPx.intValue();
            this.f82641m = fIntValue;
            this.f82631b.setStrokeWidth(fIntValue);
        }
        Integer strokeColor = appearanceParams.getStrokeColor();
        if (strokeColor != null) {
            this.f82631b.setColor(strokeColor.intValue());
        }
        d();
    }

    public boolean c() {
        return this.f82645q;
    }

    void d() {
        float width = (getWidth() - r0) / 2.0f;
        float height = (getHeight() - r0) / 2.0f;
        float fMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        this.f82633e.set(width, height, width + fMin, fMin + height);
        this.f82639k = this.f82633e.centerX();
        this.f82640l = this.f82633e.centerY();
        float f10 = this.f82641m / 2.0f;
        RectF rectF = this.f82634f;
        RectF rectF2 = this.f82633e;
        rectF.set(rectF2.left + f10, rectF2.top + f10, rectF2.right - f10, rectF2.bottom - f10);
        this.f82632c.setTextSize(a(this.f82633e, true));
    }

    public void e() {
        g();
        if (this.f82636h.get()) {
            return;
        }
        this.f82635g.h();
        C1119b c1119b = new C1119b();
        this.f82638j = c1119b;
        UiUtils.onUiThread(c1119b, 16L);
    }

    public void f() {
        this.f82636h.set(false);
        this.f82635g.g();
        e();
    }

    public void g() {
        this.f82635g.f();
        Runnable runnable = this.f82638j;
        if (runnable == null) {
            return;
        }
        UiUtils.cancelOnUiThread(runnable);
        this.f82638j = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0 || this.f82643o == 0) {
            return;
        }
        f(canvas);
        g(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        d();
    }

    public void setClockwise(boolean z10) {
        if (z10) {
            this.f82644p = (byte) -1;
        } else {
            this.f82644p = (byte) 1;
        }
    }

    public void setDuration(long j10) {
        this.f82635g.a(j10);
    }

    public void setListener(@Nullable d dVar) {
        this.f82637i = dVar;
    }

    public void setOnlyVisibleWork(boolean z10) {
        this.f82645q = z10;
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f82647a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f82648b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f82649c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f82650d = 0;

        c() {
        }

        public void a(long j10) {
            this.f82648b = j10;
            g();
        }

        public long b() {
            return this.f82648b;
        }

        public long c() {
            return this.f82649c;
        }

        public boolean d() {
            return this.f82647a;
        }

        public boolean e() {
            return this.f82649c >= this.f82648b;
        }

        public void f() {
            this.f82647a = false;
        }

        public void g() {
            this.f82649c = 0L;
            this.f82650d = a();
        }

        public void h() {
            this.f82647a = true;
            this.f82650d = a();
        }

        public void i() {
            this.f82650d = a();
        }

        public void j() {
            if (d()) {
                long jA = a();
                this.f82649c = Math.min(this.f82648b, this.f82649c + (jA - this.f82650d));
                this.f82650d = jA;
            }
        }

        long a() {
            return SystemClock.elapsedRealtime();
        }
    }

    public void b() {
        g();
        this.f82637i = null;
    }

    private void f(Canvas canvas) {
        float f10 = this.f82644p * (360.0f - ((this.f82642n * 360.0f) * 0.01f));
        canvas.drawArc(this.f82633e, 0.0f, 360.0f, false, this.f82630a);
        canvas.drawArc(this.f82634f, 270.0f, f10, false, this.f82631b);
    }

    private void g(Canvas canvas) {
        canvas.drawText(String.valueOf(this.f82643o), this.f82639k, this.f82640l - ((this.f82632c.descent() + this.f82632c.ascent()) / 2.0f), this.f82632c);
    }

    private void e(Context context) {
        setLayerType(1, null);
        this.f82639k = Utils.dpToPx(context, 54.0f);
        this.f82640l = Utils.dpToPx(context, 54.0f);
        float fDpToPx = Utils.dpToPx(context, 3.0f);
        this.f82641m = fDpToPx;
        this.f82631b.setStrokeWidth(fDpToPx);
        d();
    }

    public void a(float f10, int i10) {
        if (f10 >= 0.0f || f10 <= 100.0f) {
            this.f82642n = f10;
        }
        this.f82643o = i10;
        postInvalidate();
    }

    float a(RectF rectF, boolean z10) {
        float fWidth = rectF.width();
        if (z10) {
            fWidth -= this.f82641m * 2.0f;
        }
        return fWidth * 0.70710677f * 0.9f;
    }
}
