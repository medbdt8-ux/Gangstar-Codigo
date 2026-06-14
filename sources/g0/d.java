package g0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.R$id;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f54823g = R$id.f10396a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f54825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f54826c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f54827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f54828f;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            d.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            d.this.f();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f54830e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f54831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f54832b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f54833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a f54834d;

        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f54835a;

            a(b bVar) {
                this.f54835a = new WeakReference(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = (b) this.f54835a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(View view) {
            this.f54831a = view;
        }

        private static int c(Context context) {
            if (f54830e == null) {
                Display defaultDisplay = ((WindowManager) Preconditions.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f54830e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f54830e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f54833c && this.f54831a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f54831a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f54831a.getContext());
        }

        private int f() {
            int paddingTop = this.f54831a.getPaddingTop() + this.f54831a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f54831a.getLayoutParams();
            return e(this.f54831a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f54831a.getPaddingLeft() + this.f54831a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f54831a.getLayoutParams();
            return e(this.f54831a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f54832b).iterator();
            while (it.hasNext()) {
                ((h) it.next()).onSizeReady(i10, i11);
            }
        }

        void a() {
            if (this.f54832b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f54831a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f54834d);
            }
            this.f54834d = null;
            this.f54832b.clear();
        }

        void d(h hVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                hVar.onSizeReady(iG, iF);
                return;
            }
            if (!this.f54832b.contains(hVar)) {
                this.f54832b.add(hVar);
            }
            if (this.f54834d == null) {
                ViewTreeObserver viewTreeObserver = this.f54831a.getViewTreeObserver();
                a aVar = new a(this);
                this.f54834d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        void k(h hVar) {
            this.f54832b.remove(hVar);
        }
    }

    public d(@NonNull View view) {
        this.f54825b = (View) Preconditions.checkNotNull(view);
        this.f54824a = new b(view);
    }

    private Object a() {
        return this.f54825b.getTag(f54823g);
    }

    private void b() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f54826c;
        if (onAttachStateChangeListener == null || this.f54828f) {
            return;
        }
        this.f54825b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f54828f = true;
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f54826c;
        if (onAttachStateChangeListener == null || !this.f54828f) {
            return;
        }
        this.f54825b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f54828f = false;
    }

    private void h(Object obj) {
        this.f54825b.setTag(f54823g, obj);
    }

    @NonNull
    public final d clearOnDetach() {
        if (this.f54826c != null) {
            return this;
        }
        this.f54826c = new a();
        b();
        return this;
    }

    protected abstract void d(Drawable drawable);

    final void f() {
        com.bumptech.glide.request.e request = getRequest();
        if (request != null) {
            this.f54827e = true;
            request.clear();
            this.f54827e = false;
        }
    }

    final void g() {
        com.bumptech.glide.request.e request = getRequest();
        if (request == null || !request.isCleared()) {
            return;
        }
        request.begin();
    }

    @Override // g0.i
    @Nullable
    public final com.bumptech.glide.request.e getRequest() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof com.bumptech.glide.request.e) {
            return (com.bumptech.glide.request.e) objA;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // g0.i
    public final void getSize(@NonNull h hVar) {
        this.f54824a.d(hVar);
    }

    @NonNull
    public final View getView() {
        return this.f54825b;
    }

    @Override // g0.i
    public final void onLoadCleared(@Nullable Drawable drawable) {
        this.f54824a.b();
        d(drawable);
        if (this.f54827e) {
            return;
        }
        c();
    }

    @Override // g0.i
    public abstract /* synthetic */ void onLoadFailed(@Nullable Drawable drawable);

    @Override // g0.i
    public final void onLoadStarted(@Nullable Drawable drawable) {
        b();
        e(drawable);
    }

    @Override // g0.i
    public abstract /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar);

    @Override // g0.i
    public final void removeCallback(@NonNull h hVar) {
        this.f54824a.k(hVar);
    }

    @Override // g0.i
    public final void setRequest(@Nullable com.bumptech.glide.request.e eVar) {
        h(eVar);
    }

    public String toString() {
        return "Target for: " + this.f54825b;
    }

    @NonNull
    public final d waitForLayout() {
        this.f54824a.f54833c = true;
        return this;
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onStop() {
    }

    protected void e(Drawable drawable) {
    }

    @Deprecated
    public final d useTagId(@IdRes int i10) {
        return this;
    }
}
