package io.odeeo.internal.t1;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import io.odeeo.internal.k2.b0;
import io.odeeo.internal.l2.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.t1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f75243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f75244b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75245a;

        static {
            int[] iArr = new int[b.values().length];
            iArr[b.LOW.ordinal()] = 1;
            iArr[b.MEDIUM.ordinal()] = 2;
            iArr[b.HIGH.ordinal()] = 3;
            iArr[b.ENHANCED.ordinal()] = 4;
            f75245a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(0.0f, null, 3, 0 == true ? 1 : 0);
    }

    public final List<Point> a(Rect rect, b bVar) {
        ArrayList arrayList = new ArrayList();
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i10 = rect.left + 5;
        int i11 = rect.right - 5;
        int i12 = rect.top + 5;
        int i13 = rect.bottom - 5;
        int i14 = a.f75245a[bVar.ordinal()];
        if (i14 == 1) {
            arrayList.add(new Point(iCenterX, iCenterY));
        } else if (i14 == 2) {
            arrayList.add(new Point(iCenterX, iCenterY));
            arrayList.add(new Point(i10, i12));
            arrayList.add(new Point(i11, i12));
            arrayList.add(new Point(i10, i13));
            arrayList.add(new Point(i11, i13));
        } else if (i14 == 3) {
            arrayList.add(new Point(iCenterX, iCenterY));
            arrayList.add(new Point(i10, i12));
            arrayList.add(new Point(i11, i12));
            arrayList.add(new Point(i10, i13));
            arrayList.add(new Point(i11, i13));
            arrayList.add(new Point(iCenterX, i12));
            arrayList.add(new Point(iCenterX, i13));
            arrayList.add(new Point(i10, iCenterY));
            arrayList.add(new Point(i11, iCenterY));
        } else if (i14 == 4) {
            arrayList.add(new Point(iCenterX, iCenterY));
            arrayList.add(new Point(i10, i12));
            arrayList.add(new Point(i11, i12));
            arrayList.add(new Point(i10, i13));
            arrayList.add(new Point(i11, i13));
            arrayList.add(new Point(iCenterX, i12));
            arrayList.add(new Point(iCenterX, i13));
            arrayList.add(new Point(i10, iCenterY));
            arrayList.add(new Point(i11, iCenterY));
            int i15 = (i10 + iCenterX) / 2;
            int i16 = (i12 + iCenterY) / 2;
            arrayList.add(new Point(i15, i16));
            int i17 = (iCenterX + i11) / 2;
            arrayList.add(new Point(i17, i16));
            int i18 = (iCenterY + i13) / 2;
            arrayList.add(new Point(i15, i18));
            arrayList.add(new Point(i17, i18));
        }
        return arrayList;
    }

    @Override // io.odeeo.internal.t1.a
    public boolean isObstructed(@NotNull View view) {
        String[] rootViewNames;
        Float fValueOf;
        View rootView;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!ViewCompat.isAttachedToWindow(view)) {
            return true;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect) || rect.width() <= 0 || rect.height() <= 0) {
            return true;
        }
        try {
            rootViewNames = p.f73298a.getRootViewNames();
        } catch (Throwable unused) {
            rootViewNames = new String[0];
        }
        if (!(rootViewNames.length == 0)) {
            ArrayList arrayList = new ArrayList();
            for (String str : rootViewNames) {
                try {
                    rootView = p.f73298a.getRootView(str);
                } catch (Throwable unused2) {
                    rootView = null;
                }
                if (rootView != null) {
                    arrayList.add(rootView);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!Intrinsics.areEqual(((View) obj).getWindowToken(), view.getWindowToken())) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    float coveragePercentage = b0.f72863a.getCoveragePercentage(view, (View) it.next());
                    while (it.hasNext()) {
                        coveragePercentage = Math.max(coveragePercentage, b0.f72863a.getCoveragePercentage(view, (View) it.next()));
                    }
                    fValueOf = Float.valueOf(coveragePercentage);
                } else {
                    fValueOf = null;
                }
                if ((fValueOf == null ? 0.0f : fValueOf.floatValue()) / 100.0f > this.f75243a) {
                    return true;
                }
            }
        }
        View rootView2 = view.getRootView();
        ViewGroup viewGroup = rootView2 instanceof ViewGroup ? (ViewGroup) rootView2 : null;
        if (viewGroup == null) {
            return false;
        }
        List<Point> listA = a(rect, this.f75244b);
        int i10 = 0;
        for (Point point : listA) {
            View viewA = a(viewGroup, point.x, point.y);
            if (viewA == null || !a(viewA, view)) {
                if ((viewA != null && !isTransparentClickthroughView$odeeoSdk_release(viewA)) || viewA == null) {
                    i10++;
                }
            }
        }
        return ((float) i10) / ((float) listA.size()) > this.f75243a;
    }

    public final boolean isTransparentClickthroughView$odeeoSdk_release(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getAlpha() == 0.0f) {
            return true;
        }
        if (!view.isClickable() && !view.isLongClickable() && !view.hasOnClickListeners()) {
            Drawable background = view.getBackground();
            z = background == null || background.getAlpha() == 0;
            if ((view instanceof ViewGroup) && z && ((ViewGroup) view).getChildCount() == 0) {
                return true;
            }
        }
        return z;
    }

    public c(float f10, @NotNull b density) {
        Intrinsics.checkNotNullParameter(density, "density");
        this.f75243a = f10;
        this.f75244b = density;
    }

    public /* synthetic */ c(float f10, b bVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? 0.5f : f10, (i10 & 2) != 0 ? b.ENHANCED : bVar);
    }

    public final View a(ViewGroup viewGroup, int i10, int i11) {
        View viewA;
        int childCount = viewGroup.getChildCount() - 1;
        if (childCount >= 0) {
            while (true) {
                int i12 = childCount - 1;
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0) {
                    Rect rect = new Rect();
                    childAt.getGlobalVisibleRect(rect);
                    if (rect.contains(i10, i11)) {
                        return (!(childAt instanceof ViewGroup) || (viewA = a((ViewGroup) childAt, i10, i11)) == null) ? childAt : viewA;
                    }
                }
                if (i12 < 0) {
                    break;
                }
                childCount = i12;
            }
        }
        Rect rect2 = new Rect();
        viewGroup.getGlobalVisibleRect(rect2);
        if (rect2.contains(i10, i11)) {
            return viewGroup;
        }
        return null;
    }

    public final boolean a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        View view3 = view2;
        while (view3 != null) {
            Object parent = view3.getParent();
            view3 = parent instanceof View ? (View) parent : null;
            if (view3 == view) {
                return true;
            }
        }
        while (view != null) {
            Object parent2 = view.getParent();
            view = parent2 instanceof View ? (View) parent2 : null;
            if (view == view2) {
                return true;
            }
        }
        return false;
    }
}
