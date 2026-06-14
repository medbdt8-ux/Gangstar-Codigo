package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap f7308a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7309b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f7310c = new Handler();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7311d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f7312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f7313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f7314g;

    public interface a {
        void a(int i10, int i11);
    }

    public e5(View view) {
        this.f7312e = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            this.f7313f = null;
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.ba
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f6997a.b();
            }
        };
        this.f7313f = onPreDrawListener;
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        synchronized (this.f7309b) {
            try {
                this.f7311d = false;
                int iMin = -1;
                int iMax = -1;
                for (Map.Entry entry : this.f7308a.entrySet()) {
                    if (a((View) entry.getKey())) {
                        Integer num = (Integer) entry.getValue();
                        if (iMin == -1 && iMax == -1) {
                            iMin = num.intValue();
                            iMax = num.intValue();
                        } else {
                            iMin = Math.min(iMin, ((Integer) entry.getValue()).intValue());
                            iMax = Math.max(iMax, ((Integer) entry.getValue()).intValue());
                        }
                    }
                }
                a aVar = this.f7314g;
                if (aVar != null) {
                    aVar.a(iMin, iMax);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        if (this.f7311d) {
            return;
        }
        this.f7311d = true;
        this.f7310c.postDelayed(new Runnable() { // from class: com.applovin.impl.ca
            @Override // java.lang.Runnable
            public final void run() {
                this.f7053a.c();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b() {
        d();
        return true;
    }

    public void a() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.f7314g = null;
        View view = (View) this.f7312e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f7313f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.f7312e.clear();
        }
    }

    public void b(View view) {
        synchronized (this.f7309b) {
            this.f7308a.remove(view);
        }
    }

    public void a(a aVar) {
        this.f7314g = aVar;
    }

    public void a(View view, int i10) {
        synchronized (this.f7309b) {
            this.f7308a.put(view, Integer.valueOf(i10));
            d();
        }
    }

    private boolean a(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
