package com.instagram.common.viewpoint.core;

import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1719Be extends AbstractC3175ns {
    public C1719Be() {
        super(null);
    }

    private final AbstractC3175ns A00(int result) {
        if (result < 0) {
            return AbstractC3175ns.A02;
        }
        if (result > 0) {
            return AbstractC3175ns.A01;
        }
        return AbstractC3175ns.A00;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final int A05() {
        return 0;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final AbstractC3175ns A06(int left, int right) {
        return A00(Integer.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final AbstractC3175ns A07(long left, long right) {
        return A00(Long.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final <T> AbstractC3175ns A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator) {
        return A00(comparator.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final AbstractC3175ns A09(boolean left, boolean right) {
        return A00(Boolean.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3175ns
    public final AbstractC3175ns A0A(boolean left, boolean right) {
        return A00(Boolean.compare(right, left));
    }
}
