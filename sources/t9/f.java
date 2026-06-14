package t9;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import io.bidmachine.rendering.model.SideType;
import java.util.Iterator;
import java.util.List;
import v9.d0;
import v9.n;

/* JADX INFO: loaded from: classes9.dex */
public class f extends RelativeLayout {

    public static class a extends RelativeLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f82657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f82658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f82659d;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f82658c = 1.0f;
            this.f82659d = 1.0f;
            this.f82656a = i10;
            this.f82657b = i11;
        }

        private void c(d0 d0Var, SideType sideType, int i10, int i11, int i12, List list) {
            if (d0Var == null) {
                return;
            }
            View viewB = b(list, d0Var.getTargetName());
            if (viewB == null) {
                addRule(i12);
                return;
            }
            if (d0Var.getTargetSideType() != sideType) {
                i10 = i11;
            }
            addRule(i10, viewB.getId());
        }

        private void d(d0 d0Var, d0 d0Var2, List list) {
            c(d0Var, SideType.Left, 5, 1, 9, list);
            c(d0Var2, SideType.Right, 7, 0, 11, list);
        }

        private boolean e(d0 d0Var, d0 d0Var2, int i10, int i11) {
            if (i11 <= 0 || d0Var == null || d0Var2 == null) {
                return false;
            }
            addRule(i10);
            return true;
        }

        private void g(d0 d0Var, d0 d0Var2, List list) {
            c(d0Var, SideType.Top, 6, 3, 10, list);
            c(d0Var2, SideType.Bottom, 8, 2, 12, list);
        }

        public void b(float f10) {
            this.f82658c = f10;
        }

        private View b(List list, String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                io.bidmachine.rendering.internal.f fVar = (io.bidmachine.rendering.internal.f) it.next();
                if (fVar.h().getName().equals(str)) {
                    return fVar.j();
                }
            }
            return null;
        }

        public void a(float f10) {
            this.f82659d = f10;
        }

        public void a(Context context, n nVar, List list) {
            b(nVar.getWidthPercent());
            a(nVar.getHeightPercent());
            setMargins(nVar.getMarginLeftPx(context), nVar.getMarginTopPx(context), -nVar.getMarginRightPx(context), -nVar.getMarginBottomPx(context));
            d0 topSideBindParams = nVar.getTopSideBindParams();
            d0 bottomSideBindParams = nVar.getBottomSideBindParams();
            if (!e(topSideBindParams, bottomSideBindParams, 15, nVar.getWidthPx(context))) {
                g(topSideBindParams, bottomSideBindParams, list);
            }
            d0 leftSideBindParams = nVar.getLeftSideBindParams();
            d0 rightSideBindParams = nVar.getRightSideBindParams();
            if (e(leftSideBindParams, rightSideBindParams, 14, nVar.getHeightPx(context))) {
                return;
            }
            d(leftSideBindParams, rightSideBindParams, list);
        }
    }

    public f(Context context) {
        super(context);
    }

    private void c(int i10, int i11, View view, a aVar) {
        Integer numA;
        Integer numA2;
        float f10 = aVar.f82658c;
        if (f10 > 0.0f && f10 < 1.0f && (numA2 = a(aVar.f82656a, i10, view.getMeasuredWidth(), f10)) != null) {
            ((RelativeLayout.LayoutParams) aVar).width = numA2.intValue();
        }
        float f11 = aVar.f82659d;
        if (f11 <= 0.0f || f11 >= 1.0f || (numA = a(aVar.f82657b, i11, view.getMeasuredHeight(), f11)) == null) {
            return;
        }
        ((RelativeLayout.LayoutParams) aVar).height = numA.intValue();
    }

    Integer a(int i10, int i11, int i12, float f10) {
        if (i10 <= 0) {
            if (i10 == -1) {
                i10 = i11;
            } else {
                if (i10 != -2 || i12 == 0) {
                    return null;
                }
                i10 = i12;
            }
        }
        if (i10 == 0) {
            return null;
        }
        return Integer.valueOf(Math.round(i10 * f10));
    }

    void b(int i10, int i11) {
        int size = (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom();
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams instanceof a) {
                c(size, size2, childAt, (a) layoutParams);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        b(i10, i11);
        super.onMeasure(i10, i11);
    }
}
