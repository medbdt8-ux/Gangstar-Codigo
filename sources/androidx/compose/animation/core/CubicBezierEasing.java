package androidx.compose.animation.core;

import androidx.compose.runtime.Immutable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class CubicBezierEasing implements Easing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f3526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f3527d;

    public CubicBezierEasing(float f10, float f11, float f12, float f13) {
        this.f3524a = f10;
        this.f3525b = f11;
        this.f3526c = f12;
        this.f3527d = f13;
    }

    private final float evaluateCubic(float f10, float f11, float f12) {
        float f13 = 3;
        float f14 = 1 - f12;
        return (f10 * f13 * f14 * f14 * f12) + (f13 * f11 * f14 * f12 * f12) + (f12 * f12 * f12);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof CubicBezierEasing) {
            CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) obj;
            if (this.f3524a == cubicBezierEasing.f3524a && this.f3525b == cubicBezierEasing.f3525b && this.f3526c == cubicBezierEasing.f3526c && this.f3527d == cubicBezierEasing.f3527d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f3524a) * 31) + Float.hashCode(this.f3525b)) * 31) + Float.hashCode(this.f3526c)) * 31) + Float.hashCode(this.f3527d);
    }

    @Override // androidx.compose.animation.core.Easing
    public float transform(float f10) {
        float f11 = 0.0f;
        if (f10 > 0.0f) {
            float f12 = 1.0f;
            if (f10 < 1.0f) {
                while (true) {
                    float f13 = (f11 + f12) / 2;
                    float fEvaluateCubic = evaluateCubic(this.f3524a, this.f3526c, f13);
                    if (Math.abs(f10 - fEvaluateCubic) < 0.001f) {
                        return evaluateCubic(this.f3525b, this.f3527d, f13);
                    }
                    if (fEvaluateCubic < f10) {
                        f11 = f13;
                    } else {
                        f12 = f13;
                    }
                }
            }
        }
        return f10;
    }
}
