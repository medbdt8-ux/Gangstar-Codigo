package io.bidmachine.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.media3.ui.DefaultTimeBar;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.ui.u0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
public class e extends View implements u0 {
    private final float A;
    private int B;
    private long C;
    private int D;
    private Rect E;
    private ValueAnimator F;
    private float G;
    private boolean H;
    private boolean I;
    private long J;
    private long K;
    private long L;
    private long M;
    private int N;
    private long[] O;
    private boolean[] P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f63184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f63185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f63186c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f63187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f63188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f63189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f63190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f63191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f63192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f63193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Drawable f63194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f63195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f63196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f63197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f63198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f63199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f63200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f63201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f63202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f63203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final StringBuilder f63204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Formatter f63205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f63206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArraySet f63207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Point f63208z;

    public e(Context context) {
        this(context, null);
    }

    private static int c(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void d(Canvas canvas) {
        if (this.K <= 0) {
            return;
        }
        Rect rect = this.f63187e;
        int iConstrainValue = Util.constrainValue(rect.right, rect.left, this.f63185b.right);
        int iCenterY = this.f63187e.centerY();
        if (this.f63194l == null) {
            canvas.drawCircle(iConstrainValue, iCenterY, (int) ((((this.I || isFocused()) ? this.f63201s : isEnabled() ? this.f63199q : this.f63200r) * this.G) / 2.0f), this.f63193k);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.G)) / 2;
        int intrinsicHeight = ((int) (this.f63194l.getIntrinsicHeight() * this.G)) / 2;
        this.f63194l.setBounds(iConstrainValue - intrinsicWidth, iCenterY - intrinsicHeight, iConstrainValue + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f63194l.draw(canvas);
    }

    private void e(Canvas canvas) {
        int iHeight = this.f63185b.height();
        int iCenterY = this.f63185b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.K <= 0) {
            Rect rect = this.f63185b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f63190h);
            return;
        }
        Rect rect2 = this.f63186c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f63185b.left, i12), this.f63187e.right);
        int i13 = this.f63185b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f63190h);
        }
        int iMax2 = Math.max(i11, this.f63187e.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f63189g);
        }
        if (this.f63187e.width() > 0) {
            Rect rect3 = this.f63187e;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f63188f);
        }
        if (this.N == 0) {
            return;
        }
        long[] jArr = (long[]) Assertions.checkNotNull(this.O);
        boolean[] zArr = (boolean[]) Assertions.checkNotNull(this.P);
        int i14 = this.f63198p / 2;
        for (int i15 = 0; i15 < this.N; i15++) {
            int iWidth = ((int) ((((long) this.f63185b.width()) * Util.constrainValue(jArr[i15], 0L, this.K)) / this.K)) - i14;
            Rect rect4 = this.f63185b;
            canvas.drawRect(rect4.left + Math.min(rect4.width() - this.f63198p, Math.max(0, iWidth)), iCenterY, r10 + this.f63198p, i10, zArr[i15] ? this.f63192j : this.f63191i);
        }
    }

    private boolean f(float f10, float f11) {
        return this.f63184a.contains((int) f10, (int) f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        q(false);
    }

    private long getPositionIncrement() {
        long j10 = this.C;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.K;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.B);
    }

    private String getProgressText() {
        return Util.getStringForTime(this.f63204v, this.f63205w, this.L);
    }

    private long getScrubberPosition() {
        if (this.f63185b.width() <= 0 || this.K == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f63187e.width()) * this.K) / ((long) this.f63185b.width());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(ValueAnimator valueAnimator) {
        this.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f63184a);
    }

    private void i(float f10) {
        Rect rect = this.f63187e;
        Rect rect2 = this.f63185b;
        rect.right = Util.constrainValue((int) f10, rect2.left, rect2.right);
    }

    private static int j(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point k(MotionEvent motionEvent) {
        this.f63208z.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f63208z;
    }

    private boolean l(long j10) {
        long j11 = this.K;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.I ? this.J : this.L;
        long jConstrainValue = Util.constrainValue(j12 + j10, 0L, j11);
        if (jConstrainValue == j12) {
            return false;
        }
        if (this.I) {
            t(jConstrainValue);
        } else {
            p(jConstrainValue);
        }
        r();
        return true;
    }

    private boolean m(Drawable drawable) {
        return Util.f58026a >= 23 && n(drawable, getLayoutDirection());
    }

    private static boolean n(Drawable drawable, int i10) {
        return Util.f58026a >= 23 && drawable.setLayoutDirection(i10);
    }

    private void o(int i10, int i11) {
        Rect rect = this.E;
        if (rect != null && rect.width() == i10 && this.E.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.E = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void p(long j10) {
        this.J = j10;
        this.I = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f63207y.iterator();
        while (it.hasNext()) {
            ((u0.a) it.next()).onScrubStart(this, j10);
        }
    }

    private void q(boolean z10) {
        removeCallbacks(this.f63206x);
        this.I = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f63207y.iterator();
        while (it.hasNext()) {
            ((u0.a) it.next()).onScrubStop(this, this.J, z10);
        }
    }

    private void r() {
        this.f63186c.set(this.f63185b);
        this.f63187e.set(this.f63185b);
        long j10 = this.I ? this.J : this.L;
        if (this.K > 0) {
            int iWidth = (int) ((((long) this.f63185b.width()) * this.M) / this.K);
            Rect rect = this.f63186c;
            Rect rect2 = this.f63185b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f63185b.width()) * j10) / this.K);
            Rect rect3 = this.f63187e;
            Rect rect4 = this.f63185b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f63186c;
            int i10 = this.f63185b.left;
            rect5.right = i10;
            this.f63187e.right = i10;
        }
        invalidate(this.f63184a);
    }

    private void s() {
        Drawable drawable = this.f63194l;
        if (drawable != null && drawable.isStateful() && this.f63194l.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void t(long j10) {
        if (this.J == j10) {
            return;
        }
        this.J = j10;
        Iterator it = this.f63207y.iterator();
        while (it.hasNext()) {
            ((u0.a) it.next()).onScrubMove(this, j10);
        }
    }

    @Override // io.bidmachine.media3.ui.u0
    public void addListener(u0.a aVar) {
        Assertions.checkNotNull(aVar);
        this.f63207y.add(aVar);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        s();
    }

    @Override // io.bidmachine.media3.ui.u0
    public long getPreferredUpdateDelay() {
        int iJ = j(this.A, this.f63185b.width());
        if (iJ != 0) {
            long j10 = this.K;
            if (j10 != 0 && j10 != -9223372036854775807L) {
                return j10 / ((long) iJ);
            }
        }
        return Long.MAX_VALUE;
    }

    public void hideScrubber(boolean z10) {
        if (this.F.isStarted()) {
            this.F.cancel();
        }
        this.H = z10;
        this.G = 0.0f;
        invalidate(this.f63184a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f63194l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        e(canvas);
        d(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.I || z10) {
            return;
        }
        q(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.K <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.l(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.f63206x
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f63206x
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.I
            if (r0 == 0) goto L30
            r5 = 0
            r4.q(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.e.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.H ? 0 : this.f63202t;
        if (this.f63197o == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f63196n;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f63195m;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f63196n) / 2;
            iMax = (i15 - this.f63195m) / 2;
        }
        this.f63184a.set(paddingLeft, paddingBottom, paddingRight, this.f63196n + paddingBottom);
        Rect rect = this.f63185b;
        Rect rect2 = this.f63184a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f63195m + iMax);
        if (Util.f58026a >= 29) {
            o(i14, i15);
        }
        r();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f63196n;
        } else if (mode != 1073741824) {
            size = Math.min(this.f63196n, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        s();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f63194l;
        if (drawable == null || !n(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.K
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.k(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.I
            if (r8 == 0) goto L76
            int r8 = r7.f63203u
            if (r0 >= r8) goto L3a
            int r8 = r7.D
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.i(r8)
            goto L40
        L3a:
            r7.D = r2
            float r8 = (float) r2
            r7.i(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.t(r0)
            r7.r()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.I
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = r4
        L59:
            r7.q(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.f(r8, r0)
            if (r0 == 0) goto L76
            r7.i(r8)
            long r0 = r7.getScrubberPosition()
            r7.p(r0)
            r7.r()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.e.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.K <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (l(-getPositionIncrement())) {
                q(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (l(getPositionIncrement())) {
                q(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @Override // io.bidmachine.media3.ui.u0
    public void removeListener(u0.a aVar) {
        this.f63207y.remove(aVar);
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i10) {
        Assertions.checkArgument(i10 == 0 || !(jArr == null || zArr == null));
        this.N = i10;
        this.O = jArr;
        this.P = zArr;
        r();
    }

    public void setAdMarkerColor(@ColorInt int i10) {
        this.f63191i.setColor(i10);
        invalidate(this.f63184a);
    }

    public void setBufferedColor(@ColorInt int i10) {
        this.f63189g.setColor(i10);
        invalidate(this.f63184a);
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setBufferedPosition(long j10) {
        if (this.M == j10) {
            return;
        }
        this.M = j10;
        r();
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setDuration(long j10) {
        if (this.K == j10) {
            return;
        }
        this.K = j10;
        if (this.I && j10 == -9223372036854775807L) {
            q(true);
        }
        r();
    }

    @Override // android.view.View, io.bidmachine.media3.ui.u0
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.I || z10) {
            return;
        }
        q(true);
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setKeyCountIncrement(int i10) {
        Assertions.checkArgument(i10 > 0);
        this.B = i10;
        this.C = -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setKeyTimeIncrement(long j10) {
        Assertions.checkArgument(j10 > 0);
        this.B = -1;
        this.C = j10;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i10) {
        this.f63192j.setColor(i10);
        invalidate(this.f63184a);
    }

    public void setPlayedColor(@ColorInt int i10) {
        this.f63188f.setColor(i10);
        invalidate(this.f63184a);
    }

    @Override // io.bidmachine.media3.ui.u0
    public void setPosition(long j10) {
        if (this.L == j10) {
            return;
        }
        this.L = j10;
        setContentDescription(getProgressText());
        r();
    }

    public void setScrubberColor(@ColorInt int i10) {
        this.f63193k.setColor(i10);
        invalidate(this.f63184a);
    }

    public void setUnplayedColor(@ColorInt int i10) {
        this.f63190h.setColor(i10);
        invalidate(this.f63184a);
    }

    public void showScrubber() {
        if (this.F.isStarted()) {
            this.F.cancel();
        }
        this.H = false;
        this.G = 1.0f;
        invalidate(this.f63184a);
    }

    public e(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public e(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public e(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f63184a = new Rect();
        this.f63185b = new Rect();
        this.f63186c = new Rect();
        this.f63187e = new Rect();
        Paint paint = new Paint();
        this.f63188f = paint;
        Paint paint2 = new Paint();
        this.f63189g = paint2;
        Paint paint3 = new Paint();
        this.f63190h = paint3;
        Paint paint4 = new Paint();
        this.f63191i = paint4;
        Paint paint5 = new Paint();
        this.f63192j = paint5;
        Paint paint6 = new Paint();
        this.f63193k = paint6;
        paint6.setAntiAlias(true);
        this.f63207y = new CopyOnWriteArraySet();
        this.f63208z = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.A = f10;
        this.f63203u = c(f10, -50);
        int iC = c(f10, 4);
        int iC2 = c(f10, 26);
        int iC3 = c(f10, 4);
        int iC4 = c(f10, 12);
        int iC5 = c(f10, 0);
        int iC6 = c(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.f63062e, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.f63084p);
                this.f63194l = drawable;
                if (drawable != null) {
                    m(drawable);
                    iC2 = Math.max(drawable.getMinimumHeight(), iC2);
                }
                this.f63195m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63070i, iC);
                this.f63196n = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63088r, iC2);
                this.f63197o = typedArrayObtainStyledAttributes.getInt(R$styleable.f63068h, 0);
                this.f63198p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63066g, iC3);
                this.f63199q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63086q, iC4);
                this.f63200r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63080n, iC5);
                this.f63201s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f63082o, iC6);
                int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63076l, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63078m, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63072j, DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
                int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63090s, DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
                int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63064f, DefaultTimeBar.DEFAULT_AD_MARKER_COLOR);
                int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63074k, DefaultTimeBar.DEFAULT_PLAYED_AD_MARKER_COLOR);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f63195m = iC;
            this.f63196n = iC2;
            this.f63197o = 0;
            this.f63198p = iC3;
            this.f63199q = iC4;
            this.f63200r = iC5;
            this.f63201s = iC6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            paint3.setColor(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
            paint4.setColor(DefaultTimeBar.DEFAULT_AD_MARKER_COLOR);
            paint5.setColor(DefaultTimeBar.DEFAULT_PLAYED_AD_MARKER_COLOR);
            this.f63194l = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f63204v = sb2;
        this.f63205w = new Formatter(sb2, Locale.getDefault());
        this.f63206x = new Runnable() { // from class: io.bidmachine.media3.ui.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f63143a.g();
            }
        };
        Drawable drawable2 = this.f63194l;
        if (drawable2 != null) {
            this.f63202t = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f63202t = (Math.max(this.f63200r, Math.max(this.f63199q, this.f63201s)) + 1) / 2;
        }
        this.G = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.F = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.bidmachine.media3.ui.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f63182a.h(valueAnimator2);
            }
        });
        this.K = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.B = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public void hideScrubber(long j10) {
        if (this.F.isStarted()) {
            this.F.cancel();
        }
        this.F.setFloatValues(this.G, 0.0f);
        this.F.setDuration(j10);
        this.F.start();
    }

    public void showScrubber(long j10) {
        if (this.F.isStarted()) {
            this.F.cancel();
        }
        this.H = false;
        this.F.setFloatValues(this.G, 1.0f);
        this.F.setDuration(j10);
        this.F.start();
    }
}
