package com.instagram.common.viewpoint.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC3175ns {
    public static final AbstractC3175ns A00 = new C1719Be();
    public static final AbstractC3175ns A02 = new C1717Bc(-1);
    public static final AbstractC3175ns A01 = new C1717Bc(1);

    public abstract int A05();

    public abstract AbstractC3175ns A06(int left, int right);

    public abstract AbstractC3175ns A07(long left, long right);

    public abstract <T> AbstractC3175ns A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract AbstractC3175ns A09(boolean left, boolean right);

    public abstract AbstractC3175ns A0A(boolean left, boolean right);

    public AbstractC3175ns() {
    }

    public /* synthetic */ AbstractC3175ns(C1719Be c1719Be) {
        this();
    }

    public static AbstractC3175ns A01() {
        return A00;
    }
}
