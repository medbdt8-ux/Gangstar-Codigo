package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class RoundedCorner {
    private long center;
    private final float cornerRadius;
    private final float cosAngle;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final long f3753d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private final long f3754d2;
    private final float expectedRoundCut;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final long f3755p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final long f3756p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final long f3757p2;

    @Nullable
    private final CornerRounding rounding;
    private final float sinAngle;
    private final float smoothing;

    public /* synthetic */ RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding, l lVar) {
        this(j10, j11, j12, cornerRounding);
    }

    private final float calculateActualSmoothingValue(float f10) {
        if (f10 > getExpectedCut()) {
            return this.smoothing;
        }
        float f11 = this.expectedRoundCut;
        if (f10 > f11) {
            return (this.smoothing * (f10 - f11)) / (getExpectedCut() - this.expectedRoundCut);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: computeFlankingCurve-oAJzIJU, reason: not valid java name */
    private final Cubic m4355computeFlankingCurveoAJzIJU(float f10, float f11, long j10, long j11, long j12, long j13, long j14, float f12) {
        long jM4342getDirectionDnnuFBc = PointKt.m4342getDirectionDnnuFBc(PointKt.m4348minusybeJwSQ(j11, j10));
        long jM4349plusybeJwSQ = PointKt.m4349plusybeJwSQ(j10, PointKt.m4351timesso9K2fw(PointKt.m4351timesso9K2fw(jM4342getDirectionDnnuFBc, f10), 1 + f11));
        long jM22unboximpl = j12;
        long jM4347interpolatedLqxh1s = PointKt.m4347interpolatedLqxh1s(jM22unboximpl, PointKt.m4339divso9K2fw(PointKt.m4349plusybeJwSQ(j12, j13), 2.0f), f11);
        long jM4349plusybeJwSQ2 = PointKt.m4349plusybeJwSQ(j14, PointKt.m4351timesso9K2fw(Utils.directionVector(PointKt.m4345getXDnnuFBc(jM4347interpolatedLqxh1s) - PointKt.m4345getXDnnuFBc(j14), PointKt.m4346getYDnnuFBc(jM4347interpolatedLqxh1s) - PointKt.m4346getYDnnuFBc(j14)), f12));
        FloatFloatPair floatFloatPairM4356lineIntersectionCBFvKDc = m4356lineIntersectionCBFvKDc(j11, jM4342getDirectionDnnuFBc, jM4349plusybeJwSQ2, Utils.m4366rotate90DnnuFBc(PointKt.m4348minusybeJwSQ(jM4349plusybeJwSQ2, j14)));
        if (floatFloatPairM4356lineIntersectionCBFvKDc != null) {
            jM22unboximpl = floatFloatPairM4356lineIntersectionCBFvKDc.m22unboximpl();
        }
        return new Cubic(jM4349plusybeJwSQ, PointKt.m4339divso9K2fw(PointKt.m4349plusybeJwSQ(jM4349plusybeJwSQ, PointKt.m4351timesso9K2fw(jM22unboximpl, 2.0f)), 3.0f), jM22unboximpl, jM4349plusybeJwSQ2, null);
    }

    public static /* synthetic */ List getCubics$default(RoundedCorner roundedCorner, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        return roundedCorner.getCubics(f10, f11);
    }

    /* JADX INFO: renamed from: lineIntersection-CBFvKDc, reason: not valid java name */
    private final FloatFloatPair m4356lineIntersectionCBFvKDc(long j10, long j11, long j12, long j13) {
        long jM4366rotate90DnnuFBc = Utils.m4366rotate90DnnuFBc(j13);
        float fM4341dotProductybeJwSQ = PointKt.m4341dotProductybeJwSQ(j11, jM4366rotate90DnnuFBc);
        if (Math.abs(fM4341dotProductybeJwSQ) < 1.0E-4f) {
            return null;
        }
        float fM4341dotProductybeJwSQ2 = PointKt.m4341dotProductybeJwSQ(PointKt.m4348minusybeJwSQ(j12, j10), jM4366rotate90DnnuFBc);
        if (Math.abs(fM4341dotProductybeJwSQ) < Math.abs(fM4341dotProductybeJwSQ2) * 1.0E-4f) {
            return null;
        }
        return FloatFloatPair.m11boximpl(PointKt.m4349plusybeJwSQ(j10, PointKt.m4351timesso9K2fw(j11, fM4341dotProductybeJwSQ2 / fM4341dotProductybeJwSQ)));
    }

    /* JADX INFO: renamed from: getCenter-1ufDz9w, reason: not valid java name */
    public final long m4357getCenter1ufDz9w() {
        return this.center;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getCosAngle() {
        return this.cosAngle;
    }

    @NotNull
    public final List<Cubic> getCubics(float f10) {
        return getCubics$default(this, f10, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: getD1-1ufDz9w, reason: not valid java name */
    public final long m4358getD11ufDz9w() {
        return this.f3753d1;
    }

    /* JADX INFO: renamed from: getD2-1ufDz9w, reason: not valid java name */
    public final long m4359getD21ufDz9w() {
        return this.f3754d2;
    }

    public final float getExpectedCut() {
        return (1 + this.smoothing) * this.expectedRoundCut;
    }

    public final float getExpectedRoundCut() {
        return this.expectedRoundCut;
    }

    /* JADX INFO: renamed from: getP0-1ufDz9w, reason: not valid java name */
    public final long m4360getP01ufDz9w() {
        return this.f3755p0;
    }

    /* JADX INFO: renamed from: getP1-1ufDz9w, reason: not valid java name */
    public final long m4361getP11ufDz9w() {
        return this.f3756p1;
    }

    /* JADX INFO: renamed from: getP2-1ufDz9w, reason: not valid java name */
    public final long m4362getP21ufDz9w() {
        return this.f3757p2;
    }

    @Nullable
    public final CornerRounding getRounding() {
        return this.rounding;
    }

    public final float getSinAngle() {
        return this.sinAngle;
    }

    public final float getSmoothing() {
        return this.smoothing;
    }

    /* JADX INFO: renamed from: setCenter-DnnuFBc, reason: not valid java name */
    public final void m4363setCenterDnnuFBc(long j10) {
        this.center = j10;
    }

    private RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding) {
        this.f3755p0 = j10;
        this.f3756p1 = j11;
        this.f3757p2 = j12;
        this.rounding = cornerRounding;
        long jM4342getDirectionDnnuFBc = PointKt.m4342getDirectionDnnuFBc(PointKt.m4348minusybeJwSQ(j10, j11));
        this.f3753d1 = jM4342getDirectionDnnuFBc;
        long jM4342getDirectionDnnuFBc2 = PointKt.m4342getDirectionDnnuFBc(PointKt.m4348minusybeJwSQ(j12, j11));
        this.f3754d2 = jM4342getDirectionDnnuFBc2;
        float radius = cornerRounding != null ? cornerRounding.getRadius() : 0.0f;
        this.cornerRadius = radius;
        this.smoothing = cornerRounding != null ? cornerRounding.getSmoothing() : 0.0f;
        float fM4341dotProductybeJwSQ = PointKt.m4341dotProductybeJwSQ(jM4342getDirectionDnnuFBc, jM4342getDirectionDnnuFBc2);
        this.cosAngle = fM4341dotProductybeJwSQ;
        float f10 = 1;
        float fSqrt = (float) Math.sqrt(f10 - Utils.square(fM4341dotProductybeJwSQ));
        this.sinAngle = fSqrt;
        this.expectedRoundCut = ((double) fSqrt) > 0.001d ? (radius * (fM4341dotProductybeJwSQ + f10)) / fSqrt : 0.0f;
        this.center = FloatFloatPair.m14constructorimpl(0.0f, 0.0f);
    }

    @NotNull
    public final List<Cubic> getCubics(float f10, float f11) {
        float fMin = Math.min(f10, f11);
        float f12 = this.expectedRoundCut;
        if (f12 < 1.0E-4f || fMin < 1.0E-4f || this.cornerRadius < 1.0E-4f) {
            long j10 = this.f3756p1;
            this.center = j10;
            return b0.listOf(Cubic.Companion.straightLine(PointKt.m4345getXDnnuFBc(j10), PointKt.m4346getYDnnuFBc(this.f3756p1), PointKt.m4345getXDnnuFBc(this.f3756p1), PointKt.m4346getYDnnuFBc(this.f3756p1)));
        }
        float fMin2 = Math.min(fMin, f12);
        float fCalculateActualSmoothingValue = calculateActualSmoothingValue(f10);
        float fCalculateActualSmoothingValue2 = calculateActualSmoothingValue(f11);
        float f13 = (this.cornerRadius * fMin2) / this.expectedRoundCut;
        this.center = PointKt.m4349plusybeJwSQ(this.f3756p1, PointKt.m4351timesso9K2fw(PointKt.m4342getDirectionDnnuFBc(PointKt.m4339divso9K2fw(PointKt.m4349plusybeJwSQ(this.f3753d1, this.f3754d2), 2.0f)), (float) Math.sqrt(Utils.square(f13) + Utils.square(fMin2))));
        long jM4349plusybeJwSQ = PointKt.m4349plusybeJwSQ(this.f3756p1, PointKt.m4351timesso9K2fw(this.f3753d1, fMin2));
        long jM4349plusybeJwSQ2 = PointKt.m4349plusybeJwSQ(this.f3756p1, PointKt.m4351timesso9K2fw(this.f3754d2, fMin2));
        Cubic cubicM4355computeFlankingCurveoAJzIJU = m4355computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue, this.f3756p1, this.f3755p0, jM4349plusybeJwSQ, jM4349plusybeJwSQ2, this.center, f13);
        Cubic cubicReverse = m4355computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue2, this.f3756p1, this.f3757p2, jM4349plusybeJwSQ2, jM4349plusybeJwSQ, this.center, f13).reverse();
        return b0.listOf((Object[]) new Cubic[]{cubicM4355computeFlankingCurveoAJzIJU, Cubic.Companion.circularArc(PointKt.m4345getXDnnuFBc(this.center), PointKt.m4346getYDnnuFBc(this.center), cubicM4355computeFlankingCurveoAJzIJU.getAnchor1X(), cubicM4355computeFlankingCurveoAJzIJU.getAnchor1Y(), cubicReverse.getAnchor0X(), cubicReverse.getAnchor0Y()), cubicReverse});
    }

    public /* synthetic */ RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding, int i10, l lVar) {
        this(j10, j11, j12, (i10 & 8) != 0 ? null : cornerRounding, null);
    }
}
