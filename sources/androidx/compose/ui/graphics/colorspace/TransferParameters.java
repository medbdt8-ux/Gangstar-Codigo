package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class TransferParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f3543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f3544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f3545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f3546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f3547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f3548f;
    private final double gamma;

    public TransferParameters(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.gamma = d10;
        this.f3543a = d11;
        this.f3544b = d12;
        this.f3545c = d13;
        this.f3546d = d14;
        this.f3547e = d15;
        this.f3548f = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final double component1() {
        return this.gamma;
    }

    public final double component2() {
        return this.f3543a;
    }

    public final double component3() {
        return this.f3544b;
    }

    public final double component4() {
        return this.f3545c;
    }

    public final double component5() {
        return this.f3546d;
    }

    public final double component6() {
        return this.f3547e;
    }

    public final double component7() {
        return this.f3548f;
    }

    @NotNull
    public final TransferParameters copy(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return new TransferParameters(d10, d11, d12, d13, d14, d15, d16);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferParameters)) {
            return false;
        }
        TransferParameters transferParameters = (TransferParameters) obj;
        return Intrinsics.areEqual((Object) Double.valueOf(this.gamma), (Object) Double.valueOf(transferParameters.gamma)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3543a), (Object) Double.valueOf(transferParameters.f3543a)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3544b), (Object) Double.valueOf(transferParameters.f3544b)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3545c), (Object) Double.valueOf(transferParameters.f3545c)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3546d), (Object) Double.valueOf(transferParameters.f3546d)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3547e), (Object) Double.valueOf(transferParameters.f3547e)) && Intrinsics.areEqual((Object) Double.valueOf(this.f3548f), (Object) Double.valueOf(transferParameters.f3548f));
    }

    public final double getA() {
        return this.f3543a;
    }

    public final double getB() {
        return this.f3544b;
    }

    public final double getC() {
        return this.f3545c;
    }

    public final double getD() {
        return this.f3546d;
    }

    public final double getE() {
        return this.f3547e;
    }

    public final double getF() {
        return this.f3548f;
    }

    public final double getGamma() {
        return this.gamma;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.gamma) * 31) + Double.hashCode(this.f3543a)) * 31) + Double.hashCode(this.f3544b)) * 31) + Double.hashCode(this.f3545c)) * 31) + Double.hashCode(this.f3546d)) * 31) + Double.hashCode(this.f3547e)) * 31) + Double.hashCode(this.f3548f);
    }

    @NotNull
    public String toString() {
        return "TransferParameters(gamma=" + this.gamma + ", a=" + this.f3543a + ", b=" + this.f3544b + ", c=" + this.f3545c + ", d=" + this.f3546d + ", e=" + this.f3547e + ", f=" + this.f3548f + ')';
    }

    public /* synthetic */ TransferParameters(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, l lVar) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}
