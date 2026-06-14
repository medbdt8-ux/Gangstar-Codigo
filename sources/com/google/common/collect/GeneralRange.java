package com.google.common.collect;

import com.facebook.internal.security.CertificateUtil;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
final class GeneralRange<T> implements Serializable {
    private final Comparator<? super T> comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final BoundType lowerBoundType;
    private final T lowerEndpoint;
    private final BoundType upperBoundType;
    private final T upperEndpoint;

    /* JADX WARN: Multi-variable type inference failed */
    private GeneralRange(Comparator comparator, boolean z10, Object obj, BoundType boundType, boolean z11, Object obj2, BoundType boundType2) {
        this.comparator = (Comparator) Preconditions.checkNotNull(comparator);
        this.hasLowerBound = z10;
        this.hasUpperBound = z11;
        this.lowerEndpoint = obj;
        this.lowerBoundType = (BoundType) Preconditions.checkNotNull(boundType);
        this.upperEndpoint = obj2;
        this.upperBoundType = (BoundType) Preconditions.checkNotNull(boundType2);
        if (z10) {
            comparator.compare(r4.a(obj), r4.a(obj));
        }
        if (z11) {
            comparator.compare(r4.a(obj2), r4.a(obj2));
        }
        if (z10 && z11) {
            int iCompare = comparator.compare(r4.a(obj), r4.a(obj2));
            Preconditions.checkArgument(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", obj, obj2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                Preconditions.checkArgument((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    static GeneralRange a(Comparator comparator) {
        BoundType boundType = BoundType.OPEN;
        return new GeneralRange(comparator, false, null, boundType, false, null, boundType);
    }

    static GeneralRange f(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, true, obj, boundType, false, null, BoundType.OPEN);
    }

    static GeneralRange p(Comparator comparator, Object obj, BoundType boundType) {
        return new GeneralRange(comparator, false, null, BoundType.OPEN, true, obj, boundType);
    }

    Comparator d() {
        return this.comparator;
    }

    boolean e(Object obj) {
        return (o(obj) || n(obj)) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralRange)) {
            return false;
        }
        GeneralRange generalRange = (GeneralRange) obj;
        return this.comparator.equals(generalRange.comparator) && this.hasLowerBound == generalRange.hasLowerBound && this.hasUpperBound == generalRange.hasUpperBound && g().equals(generalRange.g()) && i().equals(generalRange.i()) && Objects.equal(h(), generalRange.h()) && Objects.equal(j(), generalRange.j());
    }

    BoundType g() {
        return this.lowerBoundType;
    }

    Object h() {
        return this.lowerEndpoint;
    }

    public int hashCode() {
        return Objects.hashCode(this.comparator, h(), g(), j(), i());
    }

    BoundType i() {
        return this.upperBoundType;
    }

    Object j() {
        return this.upperEndpoint;
    }

    boolean k() {
        return this.hasLowerBound;
    }

    boolean l() {
        return this.hasUpperBound;
    }

    GeneralRange m(GeneralRange generalRange) {
        int iCompare;
        int iCompare2;
        Object obj;
        BoundType boundType;
        BoundType boundType2;
        int iCompare3;
        BoundType boundType3;
        Preconditions.checkNotNull(generalRange);
        Preconditions.checkArgument(this.comparator.equals(generalRange.comparator));
        boolean z10 = this.hasLowerBound;
        Object objH = h();
        BoundType boundTypeG = g();
        if (!k()) {
            z10 = generalRange.hasLowerBound;
            objH = generalRange.h();
            boundTypeG = generalRange.g();
        } else if (generalRange.k() && ((iCompare = this.comparator.compare((Object) h(), generalRange.h())) < 0 || (iCompare == 0 && generalRange.g() == BoundType.OPEN))) {
            objH = generalRange.h();
            boundTypeG = generalRange.g();
        }
        boolean z11 = z10;
        boolean z12 = this.hasUpperBound;
        Object objJ = j();
        BoundType boundTypeI = i();
        if (!l()) {
            z12 = generalRange.hasUpperBound;
            objJ = generalRange.j();
            boundTypeI = generalRange.i();
        } else if (generalRange.l() && ((iCompare2 = this.comparator.compare((Object) j(), generalRange.j())) > 0 || (iCompare2 == 0 && generalRange.i() == BoundType.OPEN))) {
            objJ = generalRange.j();
            boundTypeI = generalRange.i();
        }
        boolean z13 = z12;
        Object obj2 = objJ;
        if (z11 && z13 && ((iCompare3 = this.comparator.compare(objH, obj2)) > 0 || (iCompare3 == 0 && boundTypeG == (boundType3 = BoundType.OPEN) && boundTypeI == boundType3))) {
            boundType = BoundType.OPEN;
            boundType2 = BoundType.CLOSED;
            obj = obj2;
        } else {
            obj = objH;
            boundType = boundTypeG;
            boundType2 = boundTypeI;
        }
        return new GeneralRange(this.comparator, z11, obj, boundType, z13, obj2, boundType2);
    }

    boolean n(Object obj) {
        if (!l()) {
            return false;
        }
        int iCompare = this.comparator.compare(obj, r4.a(j()));
        return ((iCompare == 0) & (i() == BoundType.OPEN)) | (iCompare > 0);
    }

    boolean o(Object obj) {
        if (!k()) {
            return false;
        }
        int iCompare = this.comparator.compare(obj, r4.a(h()));
        return ((iCompare == 0) & (g() == BoundType.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.comparator);
        sb2.append(CertificateUtil.DELIMITER);
        BoundType boundType = this.lowerBoundType;
        BoundType boundType2 = BoundType.CLOSED;
        sb2.append(boundType == boundType2 ? '[' : '(');
        sb2.append(this.hasLowerBound ? this.lowerEndpoint : "-∞");
        sb2.append(',');
        sb2.append(this.hasUpperBound ? this.upperEndpoint : "∞");
        sb2.append(this.upperBoundType == boundType2 ? ']' : ')');
        return sb2.toString();
    }
}
