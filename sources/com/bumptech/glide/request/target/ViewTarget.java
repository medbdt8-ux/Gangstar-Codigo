package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.R$id;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.transition.c;
import com.bumptech.glide.util.Preconditions;
import g0.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ViewTarget<T extends View, Z> extends g0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f11214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f11215i = R$id.f10396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f11216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f11217c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnAttachStateChangeListener f11218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11220g;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ViewTarget.this.e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTarget.this.d();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f11222e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f11223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f11224b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a f11226d;

        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f11227a;

            a(b bVar) {
                this.f11227a = new WeakReference(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = (b) this.f11227a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(View view) {
            this.f11223a = view;
        }

        private static int c(Context context) {
            if (f11222e == null) {
                Display defaultDisplay = ((WindowManager) Preconditions.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f11222e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f11222e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f11225c && this.f11223a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f11223a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f11223a.getContext());
        }

        private int f() {
            int paddingTop = this.f11223a.getPaddingTop() + this.f11223a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f11223a.getLayoutParams();
            return e(this.f11223a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f11223a.getPaddingLeft() + this.f11223a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f11223a.getLayoutParams();
            return e(this.f11223a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f11224b).iterator();
            while (it.hasNext()) {
                ((h) it.next()).onSizeReady(i10, i11);
            }
        }

        void a() {
            if (this.f11224b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f11223a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f11226d);
            }
            this.f11226d = null;
            this.f11224b.clear();
        }

        void d(h hVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                hVar.onSizeReady(iG, iF);
                return;
            }
            if (!this.f11224b.contains(hVar)) {
                this.f11224b.add(hVar);
            }
            if (this.f11226d == null) {
                ViewTreeObserver viewTreeObserver = this.f11223a.getViewTreeObserver();
                a aVar = new a(this);
                this.f11226d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        void k(h hVar) {
            this.f11224b.remove(hVar);
        }
    }

    public ViewTarget(@NonNull T t10) {
        this.f11216b = (View) Preconditions.checkNotNull(t10);
        this.f11217c = new b(t10);
    }

    private Object a() {
        return this.f11216b.getTag(f11215i);
    }

    private void b() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f11218e;
        if (onAttachStateChangeListener == null || this.f11220g) {
            return;
        }
        this.f11216b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f11220g = true;
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f11218e;
        if (onAttachStateChangeListener == null || !this.f11220g) {
            return;
        }
        this.f11216b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f11220g = false;
    }

    private void f(Object obj) {
        f11214h = true;
        this.f11216b.setTag(f11215i, obj);
    }

    @Deprecated
    public static void setTagId(int i10) {
        if (f11214h) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        f11215i = i10;
    }

    @NonNull
    public final ViewTarget<T, Z> clearOnDetach() {
        if (this.f11218e != null) {
            return this;
        }
        this.f11218e = new a();
        b();
        return this;
    }

    void d() {
        e request = getRequest();
        if (request != null) {
            this.f11219f = true;
            request.clear();
            this.f11219f = false;
        }
    }

    void e() {
        e request = getRequest();
        if (request == null || !request.isCleared()) {
            return;
        }
        request.begin();
    }

    @Override // g0.a, g0.i
    @Nullable
    public e getRequest() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof e) {
            return (e) objA;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // g0.a, g0.i
    @CallSuper
    public void getSize(@NonNull h hVar) {
        this.f11217c.d(hVar);
    }

    @NonNull
    public T getView() {
        return (T) this.f11216b;
    }

    @Override // g0.a, g0.i
    @CallSuper
    public void onLoadCleared(@Nullable Drawable drawable) {
        super.onLoadCleared(drawable);
        this.f11217c.b();
        if (this.f11219f) {
            return;
        }
        c();
    }

    @Override // g0.a, g0.i
    @CallSuper
    public void onLoadStarted(@Nullable Drawable drawable) {
        super.onLoadStarted(drawable);
        b();
    }

    @Override // g0.a, g0.i
    public abstract /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable c cVar);

    @Override // g0.a, g0.i
    @CallSuper
    public void removeCallback(@NonNull h hVar) {
        this.f11217c.k(hVar);
    }

    @Override // g0.a, g0.i
    public void setRequest(@Nullable e eVar) {
        f(eVar);
    }

    public String toString() {
        return "Target for: " + this.f11216b;
    }

    @NonNull
    public final ViewTarget<T, Z> waitForLayout() {
        this.f11217c.f11225c = true;
        return this;
    }

    @Deprecated
    public ViewTarget(@NonNull T t10, boolean z10) {
        this(t10);
        if (z10) {
            waitForLayout();
        }
    }
}
