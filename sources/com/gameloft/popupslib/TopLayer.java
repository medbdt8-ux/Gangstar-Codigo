package com.gameloft.popupslib;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class TopLayer {
    private static ViewGroup s_container;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f20478a;

        a(View view) {
            this.f20478a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20478a.bringToFront();
            } catch (Exception unused) {
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < TopLayer.s_container.getChildCount(); i10++) {
                    View childAt = TopLayer.s_container.getChildAt(i10);
                    if (childAt.getTag() instanceof c) {
                        arrayList.add(childAt);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).bringToFront();
                }
            } catch (Exception unused) {
            }
        }
    }

    private static class c {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private static class d implements ViewGroup.OnHierarchyChangeListener {
        private d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            TopLayer.Refresh();
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    static void Dismiss(View view) {
        if (s_container == null) {
            return;
        }
        view.setTag(null);
        Refresh();
    }

    static void Present(View view) {
        if (s_container == null) {
            return;
        }
        view.setTag(new c(null));
        Refresh();
        s_container.post(new a(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Refresh() {
        ViewGroup viewGroup = s_container;
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new b());
    }

    static void SetContainer(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = s_container;
        a aVar = null;
        if (viewGroup2 != null) {
            viewGroup2.setOnHierarchyChangeListener(null);
            s_container = null;
        }
        if (viewGroup != null) {
            s_container = viewGroup;
            viewGroup.setOnHierarchyChangeListener(new d(aVar));
        }
    }
}
