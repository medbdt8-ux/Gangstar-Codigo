package com.google.android.exoplayer2.ui;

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
import com.google.android.exoplayer2.ui.m0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
public class g extends View implements m0 {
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
    private final Rect f24728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f24729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f24730c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f24731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f24732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f24733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f24734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f24735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f24736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f24737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Drawable f24738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f24739m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f24740n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f24741o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f24742p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f24743q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f24744r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f24745s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f24746t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f24747u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final StringBuilder f24748v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Formatter f24749w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f24750x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArraySet f24751y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Point f24752z;

    public g(Context context) {
        this(context, null);
    }

    private static int c(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void d(Canvas canvas) {
        if (this.K <= 0) {
            return;
        }
        Rect rect = this.f24731e;
        int iConstrainValue = Util.constrainValue(rect.right, rect.left, this.f24729b.right);
        int iCenterY = this.f24731e.centerY();
        if (this.f24738l == null) {
            canvas.drawCircle(iConstrainValue, iCenterY, (int) ((((this.I || isFocused()) ? this.f24745s : isEnabled() ? this.f24743q : this.f24744r) * this.G) / 2.0f), this.f24737k);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.G)) / 2;
        int intrinsicHeight = ((int) (this.f24738l.getIntrinsicHeight() * this.G)) / 2;
        this.f24738l.setBounds(iConstrainValue - intrinsicWidth, iCenterY - intrinsicHeight, iConstrainValue + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f24738l.draw(canvas);
    }

    private void e(Canvas canvas) {
        int iHeight = this.f24729b.height();
        int iCenterY = this.f24729b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.K <= 0) {
            Rect rect = this.f24729b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f24734h);
            return;
        }
        Rect rect2 = this.f24730c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f24729b.left, i12), this.f24731e.right);
        int i13 = this.f24729b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f24734h);
        }
        int iMax2 = Math.max(i11, this.f24731e.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f24733g);
        }
        if (this.f24731e.width() > 0) {
            Rect rect3 = this.f24731e;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f24732f);
        }
        if (this.N == 0) {
            return;
        }
        long[] jArr = (long[]) Assertions.checkNotNull(this.O);
        boolean[] zArr = (boolean[]) Assertions.checkNotNull(this.P);
        int i14 = this.f24742p / 2;
        for (int i15 = 0; i15 < this.N; i15++) {
            int iWidth = ((int) ((((long) this.f24729b.width()) * Util.constrainValue(jArr[i15], 0L, this.K)) / this.K)) - i14;
            Rect rect4 = this.f24729b;
            canvas.drawRect(rect4.left + Math.min(rect4.width() - this.f24742p, Math.max(0, iWidth)), iCenterY, r10 + this.f24742p, i10, zArr[i15] ? this.f24736j : this.f24735i);
        }
    }

    private boolean f(float f10, float f11) {
        return this.f24728a.contains((int) f10, (int) f11);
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
        return Util.getStringForTime(this.f24748v, this.f24749w, this.L);
    }

    private long getScrubberPosition() {
        if (this.f24729b.width() <= 0 || this.K == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f24731e.width()) * this.K) / ((long) this.f24729b.width());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(ValueAnimator valueAnimator) {
        this.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.f24728a);
    }

    private void i(float f10) {
        Rect rect = this.f24731e;
        Rect rect2 = this.f24729b;
        rect.right = Util.constrainValue((int) f10, rect2.left, rect2.right);
    }

    private static int j(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point k(MotionEvent motionEvent) {
        this.f24752z.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f24752z;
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
        return Util.f25287a >= 23 && n(drawable, getLayoutDirection());
    }

    private static boolean n(Drawable drawable, int i10) {
        return Util.f25287a >= 23 && drawable.setLayoutDirection(i10);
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
        Iterator it = this.f24751y.iterator();
        while (it.hasNext()) {
            ((m0.a) it.next()).onScrubStart(this, j10);
        }
    }

    private void q(boolean z10) {
        removeCallbacks(this.f24750x);
        this.I = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f24751y.iterator();
        while (it.hasNext()) {
            ((m0.a) it.next()).onScrubStop(this, this.J, z10);
        }
    }

    private void r() {
        this.f24730c.set(this.f24729b);
        this.f24731e.set(this.f24729b);
        long j10 = this.I ? this.J : this.L;
        if (this.K > 0) {
            int iWidth = (int) ((((long) this.f24729b.width()) * this.M) / this.K);
            Rect rect = this.f24730c;
            Rect rect2 = this.f24729b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f24729b.width()) * j10) / this.K);
            Rect rect3 = this.f24731e;
            Rect rect4 = this.f24729b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f24730c;
            int i10 = this.f24729b.left;
            rect5.right = i10;
            this.f24731e.right = i10;
        }
        invalidate(this.f24728a);
    }

    private void s() {
        Drawable drawable = this.f24738l;
        if (drawable != null && drawable.isStateful() && this.f24738l.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void t(long j10) {
        if (this.J == j10) {
            return;
        }
        this.J = j10;
        Iterator it = this.f24751y.iterator();
        while (it.hasNext()) {
            ((m0.a) it.next()).onScrubMove(this, j10);
        }
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void addListener(m0.a aVar) {
        Assertions.checkNotNull(aVar);
        this.f24751y.add(aVar);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        s();
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public long getPreferredUpdateDelay() {
        int iJ = j(this.A, this.f24729b.width());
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
        invalidate(this.f24728a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f24738l;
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
        if (Util.f25287a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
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
            java.lang.Runnable r5 = r4.f24750x
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f24750x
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.g.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.H ? 0 : this.f24746t;
        if (this.f24741o == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f24740n;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f24739m;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f24740n) / 2;
            iMax = (i15 - this.f24739m) / 2;
        }
        this.f24728a.set(paddingLeft, paddingBottom, paddingRight, this.f24740n + paddingBottom);
        Rect rect = this.f24729b;
        Rect rect2 = this.f24728a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f24739m + iMax);
        if (Util.f25287a >= 29) {
            o(i14, i15);
        }
        r();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f24740n;
        } else if (mode != 1073741824) {
            size = Math.min(this.f24740n, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        s();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f24738l;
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
            int r8 = r7.f24747u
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.g.onTouchEvent(android.view.MotionEvent):boolean");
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

    @Override // com.google.android.exoplayer2.ui.m0
    public void removeListener(m0.a aVar) {
        this.f24751y.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i10) {
        Assertions.checkArgument(i10 == 0 || !(jArr == null || zArr == null));
        this.N = i10;
        this.O = jArr;
        this.P = zArr;
        r();
    }

    public void setAdMarkerColor(@ColorInt int i10) {
        this.f24735i.setColor(i10);
        invalidate(this.f24728a);
    }

    public void setBufferedColor(@ColorInt int i10) {
        this.f24733g.setColor(i10);
        invalidate(this.f24728a);
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void setBufferedPosition(long j10) {
        if (this.M == j10) {
            return;
        }
        this.M = j10;
        r();
    }

    @Override // com.google.android.exoplayer2.ui.m0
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

    @Override // android.view.View, com.google.android.exoplayer2.ui.m0
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.I || z10) {
            return;
        }
        q(true);
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void setKeyCountIncrement(int i10) {
        Assertions.checkArgument(i10 > 0);
        this.B = i10;
        this.C = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void setKeyTimeIncrement(long j10) {
        Assertions.checkArgument(j10 > 0);
        this.B = -1;
        this.C = j10;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i10) {
        this.f24736j.setColor(i10);
        invalidate(this.f24728a);
    }

    public void setPlayedColor(@ColorInt int i10) {
        this.f24732f.setColor(i10);
        invalidate(this.f24728a);
    }

    @Override // com.google.android.exoplayer2.ui.m0
    public void setPosition(long j10) {
        if (this.L == j10) {
            return;
        }
        this.L = j10;
        setContentDescription(getProgressText());
        r();
    }

    public void setScrubberColor(@ColorInt int i10) {
        this.f24737k.setColor(i10);
        invalidate(this.f24728a);
    }

    public void setUnplayedColor(@ColorInt int i10) {
        this.f24734h.setColor(i10);
        invalidate(this.f24728a);
    }

    public void showScrubber() {
        if (this.F.isStarted()) {
            this.F.cancel();
        }
        this.H = false;
        this.G = 1.0f;
        invalidate(this.f24728a);
    }

    public g(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public g(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public g(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public g(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f24728a = new Rect();
        this.f24729b = new Rect();
        this.f24730c = new Rect();
        this.f24731e = new Rect();
        Paint paint = new Paint();
        this.f24732f = paint;
        Paint paint2 = new Paint();
        this.f24733g = paint2;
        Paint paint3 = new Paint();
        this.f24734h = paint3;
        Paint paint4 = new Paint();
        this.f24735i = paint4;
        Paint paint5 = new Paint();
        this.f24736j = paint5;
        Paint paint6 = new Paint();
        this.f24737k = paint6;
        paint6.setAntiAlias(true);
        this.f24751y = new CopyOnWriteArraySet();
        this.f24752z = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.A = f10;
        this.f24747u = c(f10, -50);
        int iC = c(f10, 4);
        int iC2 = c(f10, 26);
        int iC3 = c(f10, 4);
        int iC4 = c(f10, 12);
        int iC5 = c(f10, 0);
        int iC6 = c(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.f24605e, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.f24627p);
                this.f24738l = drawable;
                if (drawable != null) {
                    m(drawable);
                    iC2 = Math.max(drawable.getMinimumHeight(), iC2);
                }
                this.f24739m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24613i, iC);
                this.f24740n = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24631r, iC2);
                this.f24741o = typedArrayObtainStyledAttributes.getInt(R$styleable.f24611h, 0);
                this.f24742p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24609g, iC3);
                this.f24743q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24629q, iC4);
                this.f24744r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24623n, iC5);
                this.f24745s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.f24625o, iC6);
                int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24619l, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24621m, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24615j, DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
                int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24633s, DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
                int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24607f, DefaultTimeBar.DEFAULT_AD_MARKER_COLOR);
                int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24617k, DefaultTimeBar.DEFAULT_PLAYED_AD_MARKER_COLOR);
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
            this.f24739m = iC;
            this.f24740n = iC2;
            this.f24741o = 0;
            this.f24742p = iC3;
            this.f24743q = iC4;
            this.f24744r = iC5;
            this.f24745s = iC6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            paint3.setColor(DefaultTimeBar.DEFAULT_UNPLAYED_COLOR);
            paint4.setColor(DefaultTimeBar.DEFAULT_AD_MARKER_COLOR);
            paint5.setColor(DefaultTimeBar.DEFAULT_PLAYED_AD_MARKER_COLOR);
            this.f24738l = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f24748v = sb2;
        this.f24749w = new Formatter(sb2, Locale.getDefault());
        this.f24750x = new Runnable() { // from class: com.google.android.exoplayer2.ui.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f24724a.g();
            }
        };
        Drawable drawable2 = this.f24738l;
        if (drawable2 != null) {
            this.f24746t = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f24746t = (Math.max(this.f24744r, Math.max(this.f24743q, this.f24745s)) + 1) / 2;
        }
        this.G = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.F = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f24726a.h(valueAnimator2);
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
