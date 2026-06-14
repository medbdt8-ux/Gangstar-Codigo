package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f43463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<View> f43464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f43465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f43466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f43467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f43468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f43469g;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            c.this.b();
            return true;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.c$c, reason: collision with other inner class name */
    class RunnableC0519c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43472a;

        RunnableC0519c(View view) {
            this.f43472a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewTreeObserver viewTreeObserver = this.f43472a.getViewTreeObserver();
            if (viewTreeObserver == null || viewTreeObserver.isAlive()) {
                c.this.f43463a = new WeakReference(viewTreeObserver);
                if (c.this.f43465c != null) {
                    viewTreeObserver.addOnPreDrawListener(c.this.f43465c);
                }
            }
        }
    }

    public interface d {
        void a(ArrayList<View> arrayList, ArrayList<View> arrayList2);
    }

    public c(List<View> list, d dVar, Handler handler, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f43464b = arrayList;
        this.f43465c = null;
        this.f43466d = dVar;
        this.f43467e = handler;
        this.f43469g = i10;
        if (list != null) {
            this.f43464b = list;
        } else {
            arrayList.clear();
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f43468f = false;
            List<View> list = this.f43464b;
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            for (int i10 = 0; i10 < this.f43464b.size(); i10++) {
                View view = this.f43464b.get(i10);
                if (b(view)) {
                    arrayList.add(view);
                } else {
                    arrayList2.add(view);
                }
            }
            d dVar = this.f43466d;
            if (dVar != null) {
                dVar.a(arrayList, arrayList2);
            }
            if (arrayList.size() > 0) {
                a();
            }
            arrayList.clear();
            arrayList2.clear();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f43468f) {
            return;
        }
        Handler handler = this.f43467e;
        if (handler != null) {
            if (this.f43469g == 1) {
                d();
            } else {
                handler.postDelayed(new b(), 100L);
            }
        }
        this.f43468f = true;
    }

    private void c() {
        try {
            b();
        } catch (Throwable th) {
            q0.b("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.f43465c = new a();
        } catch (Throwable th2) {
            q0.b("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    public void a(View view) {
        View viewA;
        View view2;
        if (view != null) {
            viewA = f.a(view.getContext(), view);
            this.f43464b.add(view);
        } else {
            List<View> list = this.f43464b;
            viewA = null;
            if (list != null && list.size() > 0) {
                for (int i10 = 0; i10 < this.f43464b.size() && ((view2 = this.f43464b.get(i10)) == null || (viewA = f.a(view2.getContext(), view2)) == null); i10++) {
                }
            }
        }
        if (viewA == null) {
            return;
        }
        viewA.post(new RunnableC0519c(viewA));
    }

    private boolean b(View view) {
        return !e1.a(view, this.f43469g);
    }

    public void a() {
        try {
            this.f43468f = false;
            WeakReference<ViewTreeObserver> weakReference = this.f43463a;
            if (weakReference != null && weakReference.get() != null) {
                ViewTreeObserver viewTreeObserver = this.f43463a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f43465c);
                }
                this.f43463a.clear();
            }
            this.f43466d = null;
            this.f43465c = null;
            List<View> list = this.f43464b;
            if (list != null) {
                list.clear();
            }
            this.f43464b = null;
        } catch (Throwable unused) {
        }
    }
}
