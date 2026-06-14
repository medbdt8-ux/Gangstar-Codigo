package io.bidmachine.rendering.internal;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import io.bidmachine.rendering.internal.c;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import io.bidmachine.util.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class d implements io.bidmachine.rendering.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f63905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v9.f0 f63906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f63907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f63908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f63909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f63910f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f63911g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f63912h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f63913i = new AtomicBoolean(false);

    private class b implements t {
        private b() {
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public void onRun() {
            if (d.this.f()) {
                return;
            }
            d.this.g();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public void onThrows(Throwable th) {
            super.onThrows(th);
            d.this.g();
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    private class c implements ViewTreeObserver.OnPreDrawListener {
        private c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            d.this.j();
            return true;
        }
    }

    public d(View view, v9.f0 f0Var, c.a aVar) {
        this.f63905a = new WeakReference(view);
        this.f63906b = f0Var;
        this.f63907c = aVar;
        this.f63908d = new b();
        this.f63909e = new c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.view.View, java.lang.Object] */
    private boolean c(View view, float f10, boolean z10, boolean z11) {
        try {
        } catch (Exception e10) {
            n.b(e10);
        }
        if (!view.isShown()) {
            n.b("VisibilityTracker", "Show wasn't tracked: view visibility verification failed - %s", view);
            return false;
        }
        if (ViewUtils.isViewTransparent(view)) {
            n.b("VisibilityTracker", "Show wasn't tracked: view transparent verification failed - %s", view);
            return false;
        }
        if (!z10 && !view.hasWindowFocus()) {
            n.b("VisibilityTracker", "Show wasn't tracked: window focus verification failed - %s", view);
            return false;
        }
        float width = view.getWidth() * view.getHeight();
        if (width == 0.0f) {
            n.b("VisibilityTracker", "Show wasn't tracked: view size verification failed - %s", view);
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            n.b("VisibilityTracker", "Show wasn't tracked: global visibility verification failed - %s", view);
            return false;
        }
        float fWidth = (rect.width() * rect.height()) / width;
        if (fWidth < f10) {
            n.b("VisibilityTracker", "Show wasn't tracked: ad view not completely visible (%s / %s) - %s", Float.valueOf(fWidth), Float.valueOf(f10), view);
            return false;
        }
        View viewA = a(view);
        if (viewA == null) {
            n.b("VisibilityTracker", "Show wasn't tracked: content or root layout not found - %s", view);
            return false;
        }
        Rect rect2 = new Rect();
        viewA.getGlobalVisibleRect(rect2);
        if (!Rect.intersects(rect, rect2)) {
            n.b("VisibilityTracker", "Show wasn't tracked: ad view is out of current window - %s", view);
            return false;
        }
        if (!z11) {
            ViewGroup viewGroup = (ViewGroup) view.getRootView();
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            int i10 = 0;
            ?? r11 = view;
            loop0: while (true) {
                ViewGroup viewGroup3 = viewGroup2;
                ?? r14 = r11;
                ?? r112 = viewGroup3;
                while (r112 != 0) {
                    for (int iIndexOfChild = r112.indexOfChild(r14) + 1; iIndexOfChild < r112.getChildCount(); iIndexOfChild++) {
                        View childAt = r112.getChildAt(iIndexOfChild);
                        if (ViewUtils.isViewVisible(childAt)) {
                            Rect locationInWindow = ViewUtils.getLocationInWindow(childAt);
                            if (Rect.intersects(rect, locationInWindow)) {
                                float notOverlappedAreaPercent = Utils.getNotOverlappedAreaPercent(rect, locationInWindow);
                                if (notOverlappedAreaPercent < f10) {
                                    n.b("VisibilityTracker", "Show wasn't tracked: ad view is covered by another view (visible percent - %s / %s, ad view - %s, overlapping view - %s)", Float.valueOf(notOverlappedAreaPercent), Float.valueOf(f10), r14, childAt);
                                    return false;
                                }
                                i10++;
                                if (i10 >= 3) {
                                    n.b("VisibilityTracker", "Show wasn't tracked: ad view is covered by too many views (overlapping views count - %s, ad view - %s)", Integer.valueOf(i10), r14);
                                    return false;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (r112 != viewGroup) {
                        break;
                    }
                    r112 = 0;
                }
                viewGroup2 = (ViewGroup) r112.getParent();
                r11 = r112;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        View viewE = e();
        if (viewE == null) {
            stop();
            return true;
        }
        if (c(viewE, this.f63906b.getVisibilityPercent(), this.f63906b.isIgnoreWindowFocus(), this.f63906b.isIgnoreOverlap())) {
            h();
            return false;
        }
        i();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f63912h.set(false);
        j();
    }

    private void h() {
        if (this.f63913i.compareAndSet(false, true)) {
            this.f63907c.a();
        }
    }

    private void i() {
        if (this.f63913i.compareAndSet(true, false)) {
            this.f63907c.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f63912h.compareAndSet(false, true)) {
            UiUtils.cancelOnUiThread(this.f63908d);
            UiUtils.onUiThread(this.f63908d, 100L);
        }
    }

    @Override // io.bidmachine.rendering.internal.c
    public void a() {
        stop();
        this.f63905a.clear();
    }

    @Override // io.bidmachine.rendering.internal.c
    public void start() {
        synchronized (this.f63910f) {
            try {
                if (this.f63911g.compareAndSet(false, true)) {
                    View viewE = e();
                    if (viewE == null) {
                        stop();
                        return;
                    }
                    n.b("VisibilityTracker", "Start tracking - %s", viewE);
                    ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(this.f63909e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.c
    public void stop() {
        synchronized (this.f63910f) {
            try {
                this.f63911g.set(false);
                View viewE = e();
                if (viewE != null) {
                    n.b("VisibilityTracker", "Stop tracking - %s", viewE);
                    ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(this.f63909e);
                    }
                }
                UiUtils.cancelOnUiThread(this.f63908d);
                this.f63912h.set(false);
                this.f63913i.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.c
    public boolean b() {
        return this.f63913i.get();
    }

    public View e() {
        return (View) this.f63905a.get();
    }

    private View a(View view) {
        View view2 = null;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
        }
        return view2;
    }
}
