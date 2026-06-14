package com.google.zxing;

import com.google.zxing.common.detector.MathUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ResultPoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f30445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f30446b;

    public ResultPoint(float f10, float f11) {
        this.f30445a = f10;
        this.f30446b = f11;
    }

    private static float a(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        float f10 = resultPoint2.f30445a;
        float f11 = resultPoint2.f30446b;
        return ((resultPoint3.f30445a - f10) * (resultPoint.f30446b - f11)) - ((resultPoint3.f30446b - f11) * (resultPoint.f30445a - f10));
    }

    public static float distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.distance(resultPoint.f30445a, resultPoint.f30446b, resultPoint2.f30445a, resultPoint2.f30446b);
    }

    public static void orderBestPatterns(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float fDistance = distance(resultPointArr[0], resultPointArr[1]);
        float fDistance2 = distance(resultPointArr[1], resultPointArr[2]);
        float fDistance3 = distance(resultPointArr[0], resultPointArr[2]);
        if (fDistance2 >= fDistance && fDistance2 >= fDistance3) {
            resultPoint = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint3 = resultPointArr[2];
        } else if (fDistance3 < fDistance2 || fDistance3 < fDistance) {
            resultPoint = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[1];
        } else {
            resultPoint = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[2];
        }
        if (a(resultPoint2, resultPoint, resultPoint3) < 0.0f) {
            ResultPoint resultPoint4 = resultPoint3;
            resultPoint3 = resultPoint2;
            resultPoint2 = resultPoint4;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint;
        resultPointArr[2] = resultPoint3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ResultPoint)) {
            return false;
        }
        ResultPoint resultPoint = (ResultPoint) obj;
        return this.f30445a == resultPoint.f30445a && this.f30446b == resultPoint.f30446b;
    }

    public final float getX() {
        return this.f30445a;
    }

    public final float getY() {
        return this.f30446b;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f30445a) * 31) + Float.floatToIntBits(this.f30446b);
    }

    public final String toString() {
        return "(" + this.f30445a + ',' + this.f30446b + ')';
    }
}
