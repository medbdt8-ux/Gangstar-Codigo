package k7;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class o implements k7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f77450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.core.e f77451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f77452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f77453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f77454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f77455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f77456g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f77457h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f77458i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f77459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f77460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f77461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f77462m;

    private class b implements j7.a {
        private b() {
        }

        @Override // j7.a, ea.a
        public void onRun() throws Throwable {
            if (o.this.p()) {
                return;
            }
            o.this.r();
        }

        @Override // j7.a, ea.a
        public void onThrows(@NonNull Throwable th) throws Throwable {
            super.onThrows(th);
            o.this.r();
        }

        @Override // j7.a, ea.a, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    private class c implements j7.a {
        private c() {
        }

        @Override // j7.a, ea.a
        public void onRun() throws Throwable {
            o.this.stop();
        }

        @Override // j7.a, ea.a
        @CallSuper
        public /* bridge */ /* synthetic */ void onThrows(@NonNull Throwable th) throws Throwable {
            super.onThrows(th);
        }

        @Override // j7.a, ea.a, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    private class d implements ViewTreeObserver.OnPreDrawListener {
        private d() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            o.this.G();
            return true;
        }
    }

    public o(@NonNull View view, @NonNull io.bidmachine.core.e eVar, @NonNull p pVar) {
        this.f77450a = new WeakReference(view);
        this.f77451b = eVar;
        this.f77452c = pVar;
        this.f77453d = new d();
        this.f77454e = new b();
        this.f77455f = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String A(String str) {
        return String.format("Show wasn't tracked: global visibility verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String B(float f10, float f11, String str) {
        return String.format("Show wasn't tracked: ad view not completely visible (%s / %s) - %s", Float.valueOf(f10), Float.valueOf(f11), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String C(String str) {
        return String.format("Show wasn't tracked: content or root layout not found - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String D(String str) {
        return String.format("Show wasn't tracked: ad view is out of current window - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String E(View view) {
        return String.format("Start tracking - %s", view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String F(View view) {
        return String.format("Stop tracking - %s", view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f77458i.compareAndSet(false, true)) {
            Utils.cancelUiThreadTask(this.f77454e);
            Utils.onUiThread(this.f77454e, 100L);
        }
    }

    private float H(Rect rect, Rect rect2) {
        int iWidth = rect.width() * rect.height();
        if (iWidth == 0) {
            return 0.0f;
        }
        return (iWidth - (Math.max(0, Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) * Math.max(0, Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top)))) / iWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        View viewS = s();
        if (viewS == null) {
            stop();
            return true;
        }
        if (this.f77459j && this.f77460k) {
            stop();
            return true;
        }
        long timeThresholdMs = this.f77451b.getTimeThresholdMs();
        if (t(viewS, this.f77451b.getPixelThreshold(), this.f77451b.isIgnoreWindowFocus(), this.f77451b.isIgnoreOverlap()) && this.f77452c.onViewShown()) {
            this.f77459j = true;
            if (!this.f77461l && !this.f77460k) {
                Utils.onUiThread(this.f77455f, timeThresholdMs);
                this.f77462m = System.currentTimeMillis();
                this.f77461l = true;
            }
        } else if (!this.f77460k) {
            Utils.cancelUiThreadTask(this.f77455f);
            this.f77462m = 0L;
            this.f77461l = false;
        }
        return false;
    }

    private View q(View view) {
        View view2 = null;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
        }
        return view2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.f77458i.set(false);
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r14v3, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    private boolean t(View view, final float f10, boolean z10, boolean z11) {
        final String string;
        try {
            string = view.toString();
        } catch (Exception e10) {
            Logger.w(e10);
        }
        if (!view.isShown()) {
            Logger.d(new ga.b() { // from class: k7.g
                @Override // ga.b
                public final Object get() {
                    return o.w(string);
                }
            });
            return false;
        }
        if (Utils.isViewTransparent(view)) {
            Logger.d(new ga.b() { // from class: k7.h
                @Override // ga.b
                public final Object get() {
                    return o.x(string);
                }
            });
            return false;
        }
        if (!z10 && !view.hasWindowFocus()) {
            Logger.d(new ga.b() { // from class: k7.i
                @Override // ga.b
                public final Object get() {
                    return o.y(string);
                }
            });
            return false;
        }
        float width = view.getWidth() * view.getHeight();
        if (width == 0.0f) {
            Logger.d(new ga.b() { // from class: k7.j
                @Override // ga.b
                public final Object get() {
                    return o.z(string);
                }
            });
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            Logger.d(new ga.b() { // from class: k7.k
                @Override // ga.b
                public final Object get() {
                    return o.A(string);
                }
            });
            return false;
        }
        final float fWidth = (rect.width() * rect.height()) / width;
        if (fWidth < f10) {
            Logger.d(new ga.b() { // from class: k7.l
                @Override // ga.b
                public final Object get() {
                    return o.B(fWidth, f10, string);
                }
            });
            return false;
        }
        View viewQ = q(view);
        if (viewQ == null) {
            Logger.d(new ga.b() { // from class: k7.m
                @Override // ga.b
                public final Object get() {
                    return o.C(string);
                }
            });
            return false;
        }
        Rect rect2 = new Rect();
        viewQ.getGlobalVisibleRect(rect2);
        if (!Rect.intersects(rect, rect2)) {
            Logger.d(new ga.b() { // from class: k7.n
                @Override // ga.b
                public final Object get() {
                    return o.D(string);
                }
            });
            return false;
        }
        if (!z11) {
            ViewGroup viewGroup = (ViewGroup) view.getRootView();
            ?? r14 = (ViewGroup) view.getParent();
            final int i10 = 0;
            while (r14 != 0) {
                for (int iIndexOfChild = r14.indexOfChild(view) + 1; iIndexOfChild < r14.getChildCount(); iIndexOfChild++) {
                    final View childAt = r14.getChildAt(iIndexOfChild);
                    if (childAt.getVisibility() == 0) {
                        Rect viewRectangle = Utils.getViewRectangle(childAt);
                        if (Rect.intersects(rect, viewRectangle)) {
                            final float fH = H(rect, viewRectangle);
                            if (fH < f10) {
                                Logger.d(new ga.b() { // from class: k7.d
                                    @Override // ga.b
                                    public final Object get() {
                                        return o.u(fH, f10, string, childAt);
                                    }
                                });
                                return false;
                            }
                            i10++;
                            if (i10 >= 3) {
                                Logger.d(new ga.b() { // from class: k7.e
                                    @Override // ga.b
                                    public final Object get() {
                                        return o.v(i10, string);
                                    }
                                });
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (r14 != viewGroup) {
                    ?? r92 = r14;
                    r14 = (ViewGroup) r14.getParent();
                    view = r92;
                } else {
                    r14 = 0;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String u(float f10, float f11, String str, View view) {
        return String.format("Show wasn't tracked: ad view is covered by another view (visible percent - %s / %s, ad view - %s, overlapping view - %s)", Float.valueOf(f10), Float.valueOf(f11), str, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String v(int i10, String str) {
        return String.format("Show wasn't tracked: ad view is covered by too many views (overlapping views count - %s, ad view - %s)", Integer.valueOf(i10), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String w(String str) {
        return String.format("Show wasn't tracked: view visibility verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String x(String str) {
        return String.format("Show wasn't tracked: view transparent verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String y(String str) {
        return String.format("Show wasn't tracked: window focus verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String z(String str) {
        return String.format("Show wasn't tracked: view size verification failed - %s", str);
    }

    View s() {
        return (View) this.f77450a.get();
    }

    @Override // k7.a
    public void start() {
        synchronized (this.f77456g) {
            try {
                if (this.f77457h.compareAndSet(false, true)) {
                    final View viewS = s();
                    if (viewS == null) {
                        stop();
                    } else {
                        Logger.d(new ga.b() { // from class: k7.c
                            @Override // ga.b
                            public final Object get() {
                                return o.E(viewS);
                            }
                        });
                        viewS.getViewTreeObserver().addOnPreDrawListener(this.f77453d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k7.a
    public void stop() {
        synchronized (this.f77456g) {
            try {
                this.f77457h.set(false);
                final View viewS = s();
                if (viewS != null) {
                    Logger.d(new ga.b() { // from class: k7.f
                        @Override // ga.b
                        public final Object get() {
                            return o.F(viewS);
                        }
                    });
                    long timeThresholdMs = this.f77451b.getTimeThresholdMs();
                    if (this.f77459j && !this.f77460k && timeThresholdMs > -1 && this.f77462m > 0 && System.currentTimeMillis() - this.f77462m >= timeThresholdMs) {
                        this.f77460k = true;
                        this.f77452c.onViewTrackingFinished();
                    }
                    ViewTreeObserver viewTreeObserver = viewS.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(this.f77453d);
                    }
                }
                Utils.cancelUiThreadTask(this.f77454e);
                Utils.cancelUiThreadTask(this.f77455f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
