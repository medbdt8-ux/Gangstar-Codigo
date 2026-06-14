package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class TopLayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ViewGroup f19246a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f19247a;

        a(View view) {
            this.f19247a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19247a.bringToFront();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < TopLayer.f19246a.getChildCount(); i10++) {
                View childAt = TopLayer.f19246a.getChildAt(i10);
                if (childAt.getTag() instanceof d) {
                    arrayList.add(childAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).bringToFront();
            }
        }
    }

    private static class c implements ViewGroup.OnHierarchyChangeListener {
        private c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            TopLayer.Refresh();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private static class d {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static void Dismiss(View view) {
        view.setTag(null);
        Refresh();
    }

    public static void Present(View view) {
        view.setTag(new d(null));
        Refresh();
        f19246a.post(new a(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Refresh() {
        ViewGroup viewGroup = f19246a;
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new b());
    }

    public static void SetContainer(ViewGroup viewGroup) {
        f19246a = viewGroup;
        viewGroup.setOnHierarchyChangeListener(new c(null));
    }
}
