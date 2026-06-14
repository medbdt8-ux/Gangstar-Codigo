package com.instagram.common.viewpoint.core;

import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2094Py {
    public final Object A00;

    public C2094Py(Object obj) {
        this.A00 = obj;
    }

    public static C2094Py A00(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C2094Py(obj);
    }

    public static Object A01(C2094Py c2094Py) {
        if (c2094Py == null) {
            return null;
        }
        return c2094Py.A00;
    }

    public final int A02() {
        return ((WindowInsets) this.A00).getSystemWindowInsetBottom();
    }

    public final int A03() {
        return ((WindowInsets) this.A00).getSystemWindowInsetLeft();
    }

    public final int A04() {
        return ((WindowInsets) this.A00).getSystemWindowInsetRight();
    }

    public final int A05() {
        return ((WindowInsets) this.A00).getSystemWindowInsetTop();
    }

    public final C2094Py A06(int i10, int i11, int i12, int i13) {
        return new C2094Py(((WindowInsets) this.A00).replaceSystemWindowInsets(i10, i11, i12, i13));
    }

    public final boolean A07() {
        return ((WindowInsets) this.A00).isConsumed();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2094Py c2094Py = (C2094Py) obj;
        return this.A00 == null ? c2094Py.A00 == null : this.A00.equals(c2094Py.A00);
    }

    public final int hashCode() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.hashCode();
    }
}
