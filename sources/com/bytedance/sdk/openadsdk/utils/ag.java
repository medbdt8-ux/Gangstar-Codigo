package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ag {

    class qdl implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean lnr;
        View qdl = null;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        final /* synthetic */ ViewGroup f13438ud;

        qdl(ViewGroup viewGroup, boolean z10) {
            this.f13438ud = viewGroup;
            this.lnr = z10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                ud udVar = (ud) this.f13438ud.getTag(520093765);
                if (this.qdl == null) {
                    ViewGroup viewGroup = this.f13438ud;
                    ag.ud(viewGroup, udVar, (Integer) viewGroup.getTag(520093766), this.lnr);
                    return;
                }
                Rect rect = new Rect();
                this.qdl.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                this.f13438ud.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (udVar != null) {
                        udVar.qdl(this.f13438ud, false);
                    }
                    this.f13438ud.setTag(520093763, Boolean.FALSE);
                } else {
                    if (udVar != null) {
                        udVar.qdl(this.f13438ud, true);
                    }
                    this.f13438ud.setTag(520093763, Boolean.TRUE);
                }
            } catch (Exception e10) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.f13438ud.getTag(520093765), "ViewUtils", e10);
            }
        }
    }

    public interface ud {
        void qdl();

        void qdl(View view, boolean z10);

        void qdl(boolean z10);

        void ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ud(View view, ud udVar, Integer num, boolean z10) {
        if (udVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        udVar.qdl(view, qdl(view, num.intValue(), z10));
    }

    public static void qdl(final ViewGroup viewGroup, boolean z10, int i10, final boolean z11, ud udVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, udVar);
        viewGroup.setTag(520093766, Integer.valueOf(i10));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final qdl qdlVar = new qdl(viewGroup, z11);
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                list.get(i11).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ag.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        qdlVar.qdl = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        qdlVar.qdl = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(qdlVar);
        if (z10) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.ag.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        ud udVar2 = (ud) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        ag.ud(viewGroup2, udVar2, (Integer) viewGroup2.getTag(520093766), z11);
                    } catch (Exception e10) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e10);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ag.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z12) {
                try {
                    ud udVar2 = (ud) viewGroup.getTag(520093765);
                    if (udVar2 != null) {
                        udVar2.qdl(z12);
                        ViewGroup viewGroup2 = viewGroup;
                        ag.ud(viewGroup2, udVar2, (Integer) viewGroup2.getTag(520093766), z11);
                    }
                } catch (Exception e10) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e10);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.ag.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                ud udVar2 = (ud) viewGroup.getTag(520093765);
                if (udVar2 != null) {
                    udVar2.qdl();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ud udVar2 = (ud) viewGroup.getTag(520093765);
                if (udVar2 != null) {
                    udVar2.ud();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean qdl(View view, int i10, boolean z10) {
        return com.bytedance.sdk.openadsdk.core.hzv.qdl(view, 20, i10, z10);
    }

    public static ArrayList<View> qdl(View view, int i10) {
        ArrayList<View> arrayList = new ArrayList<>();
        if (view != null && i10 > 0) {
            Object parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
                    arrayList.add(viewGroup.getChildAt(iIndexOfChild));
                }
            }
            if (i10 > 1 && parent != null) {
                arrayList.addAll(qdl((View) parent, i10 - 1));
            }
        }
        return arrayList;
    }

    public static View qdl(View view, Class<? extends View> cls) {
        Object parent;
        if (view == null || cls == null || (parent = view.getParent()) == null) {
            return null;
        }
        if (cls.isInstance(parent)) {
            return (View) parent;
        }
        return qdl((View) parent, cls);
    }
}
