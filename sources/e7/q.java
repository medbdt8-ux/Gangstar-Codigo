package e7;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.mraid.MraidUtils;
import io.bidmachine.iab.utils.Utils;

/* JADX INFO: loaded from: classes9.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f54565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f54566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f54567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f54568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f54569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f54570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f54571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnAttachStateChangeListener f54572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f54573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f54575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f54576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f54577n;

    public interface a {
        void onVisibilityChanged(boolean z10);
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.a();
            q.this.f54575l = false;
        }
    }

    class c implements ViewTreeObserver.OnPreDrawListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            q.this.g();
            return true;
        }
    }

    class d implements View.OnAttachStateChangeListener {
        d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            q.this.a();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            q.this.a();
        }
    }

    public q(@NonNull Context context, @NonNull View view, @NonNull a aVar) {
        this(context, view, aVar, 0.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (this.f54565b.getVisibility() != 0) {
            c(this.f54565b, "Visibility != View.VISIBLE");
            return;
        }
        if (this.f54565b.getParent() == null) {
            c(this.f54565b, "No parent");
            return;
        }
        if (!this.f54565b.getGlobalVisibleRect(this.f54568e)) {
            c(this.f54565b, "Can't get global visible rect");
            return;
        }
        if (Utils.isViewTransparent(this.f54565b)) {
            c(this.f54565b, "View is transparent (alpha = 0)");
            return;
        }
        float width = this.f54565b.getWidth() * this.f54565b.getHeight();
        if (width <= 0.0f) {
            c(this.f54565b, "Ad View width or height is zero, show wasn't tracked");
            return;
        }
        float fWidth = (this.f54568e.width() * this.f54568e.height()) / width;
        if (fWidth < this.f54567d) {
            c(this.f54565b, "Ad View is not completely visible (" + fWidth + "), show wasn't tracked");
            return;
        }
        View topmostView = MraidUtils.getTopmostView(this.f54564a, this.f54565b);
        if (topmostView == null) {
            c(this.f54565b, "Can't obtain root view");
            return;
        }
        topmostView.getGlobalVisibleRect(this.f54569f);
        if (!Rect.intersects(this.f54568e, this.f54569f)) {
            c(this.f54565b, "Ad View is out of current window, show wasn't tracked");
            return;
        }
        b(this.f54565b);
    }

    private void b(View view) {
        this.f54574k = false;
        e(true);
    }

    private void c(View view, String str) {
        if (!this.f54574k) {
            this.f54574k = true;
            MraidLog.d("VisibilityTracker", str, new Object[0]);
        }
        e(false);
    }

    private void e(boolean z10) {
        if (this.f54573j != z10) {
            this.f54573j = z10;
            this.f54566c.onVisibilityChanged(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f54575l) {
            return;
        }
        this.f54575l = true;
        Utils.onUiThread(this.f54570g, 100L);
    }

    public boolean isVisible() {
        return this.f54573j;
    }

    public void release() {
        this.f54577n = true;
        this.f54576m = false;
        this.f54575l = false;
        this.f54565b.getViewTreeObserver().removeOnPreDrawListener(this.f54571h);
        this.f54565b.removeOnAttachStateChangeListener(this.f54572i);
        Utils.cancelOnUiThread(this.f54570g);
    }

    public void start() {
        if (this.f54577n || this.f54576m) {
            return;
        }
        this.f54576m = true;
        if (this.f54571h == null) {
            this.f54571h = new c();
        }
        if (this.f54572i == null) {
            this.f54572i = new d();
        }
        this.f54565b.getViewTreeObserver().addOnPreDrawListener(this.f54571h);
        this.f54565b.addOnAttachStateChangeListener(this.f54572i);
        a();
    }

    public q(@NonNull Context context, @NonNull View view, @NonNull a aVar, float f10) {
        this.f54573j = false;
        this.f54574k = false;
        this.f54575l = false;
        this.f54576m = false;
        this.f54577n = false;
        this.f54564a = context;
        this.f54565b = view;
        this.f54566c = aVar;
        this.f54567d = f10;
        this.f54568e = new Rect();
        this.f54569f = new Rect();
        this.f54570g = new b();
    }
}
