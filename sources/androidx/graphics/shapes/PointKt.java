package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class PointKt {
    /* JADX INFO: renamed from: clockwise-ybeJwSQ, reason: not valid java name */
    public static final boolean m4336clockwiseybeJwSQ(long j10, long j11) {
        return (m4345getXDnnuFBc(j10) * m4346getYDnnuFBc(j11)) - (m4346getYDnnuFBc(j10) * m4345getXDnnuFBc(j11)) > 0.0f;
    }

    /* JADX INFO: renamed from: copy-5P9i7ZU, reason: not valid java name */
    public static final long m4337copy5P9i7ZU(long j10, float f10, float f11) {
        return FloatFloatPair.m14constructorimpl(f10, f11);
    }

    /* JADX INFO: renamed from: copy-5P9i7ZU$default, reason: not valid java name */
    public static /* synthetic */ long m4338copy5P9i7ZU$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if ((i10 & 2) != 0) {
            f11 = Float.intBitsToFloat((int) (4294967295L & j10));
        }
        return m4337copy5P9i7ZU(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-so9K2fw, reason: not valid java name */
    public static final long m4339divso9K2fw(long j10, float f10) {
        return FloatFloatPair.m14constructorimpl(m4345getXDnnuFBc(j10) / f10, m4346getYDnnuFBc(j10) / f10);
    }

    /* JADX INFO: renamed from: dotProduct-5P9i7ZU, reason: not valid java name */
    public static final float m4340dotProduct5P9i7ZU(long j10, float f10, float f11) {
        return (m4345getXDnnuFBc(j10) * f10) + (m4346getYDnnuFBc(j10) * f11);
    }

    /* JADX INFO: renamed from: dotProduct-ybeJwSQ, reason: not valid java name */
    public static final float m4341dotProductybeJwSQ(long j10, long j11) {
        return (m4345getXDnnuFBc(j10) * m4345getXDnnuFBc(j11)) + (m4346getYDnnuFBc(j10) * m4346getYDnnuFBc(j11));
    }

    /* JADX INFO: renamed from: getDirection-DnnuFBc, reason: not valid java name */
    public static final long m4342getDirectionDnnuFBc(long j10) {
        float fM4343getDistanceDnnuFBc = m4343getDistanceDnnuFBc(j10);
        if (fM4343getDistanceDnnuFBc > 0.0f) {
            return m4339divso9K2fw(j10, fM4343getDistanceDnnuFBc);
        }
        throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
    }

    /* JADX INFO: renamed from: getDistance-DnnuFBc, reason: not valid java name */
    public static final float m4343getDistanceDnnuFBc(long j10) {
        return (float) Math.sqrt((m4345getXDnnuFBc(j10) * m4345getXDnnuFBc(j10)) + (m4346getYDnnuFBc(j10) * m4346getYDnnuFBc(j10)));
    }

    /* JADX INFO: renamed from: getDistanceSquared-DnnuFBc, reason: not valid java name */
    public static final float m4344getDistanceSquaredDnnuFBc(long j10) {
        return (m4345getXDnnuFBc(j10) * m4345getXDnnuFBc(j10)) + (m4346getYDnnuFBc(j10) * m4346getYDnnuFBc(j10));
    }

    /* JADX INFO: renamed from: getX-DnnuFBc, reason: not valid java name */
    public static final float m4345getXDnnuFBc(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getY-DnnuFBc, reason: not valid java name */
    public static final float m4346getYDnnuFBc(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: interpolate-dLqxh1s, reason: not valid java name */
    public static final long m4347interpolatedLqxh1s(long j10, long j11, float f10) {
        return FloatFloatPair.m14constructorimpl(Utils.interpolate(m4345getXDnnuFBc(j10), m4345getXDnnuFBc(j11), f10), Utils.interpolate(m4346getYDnnuFBc(j10), m4346getYDnnuFBc(j11), f10));
    }

    /* JADX INFO: renamed from: minus-ybeJwSQ, reason: not valid java name */
    public static final long m4348minusybeJwSQ(long j10, long j11) {
        return FloatFloatPair.m14constructorimpl(m4345getXDnnuFBc(j10) - m4345getXDnnuFBc(j11), m4346getYDnnuFBc(j10) - m4346getYDnnuFBc(j11));
    }

    /* JADX INFO: renamed from: plus-ybeJwSQ, reason: not valid java name */
    public static final long m4349plusybeJwSQ(long j10, long j11) {
        return FloatFloatPair.m14constructorimpl(m4345getXDnnuFBc(j10) + m4345getXDnnuFBc(j11), m4346getYDnnuFBc(j10) + m4346getYDnnuFBc(j11));
    }

    /* JADX INFO: renamed from: rem-so9K2fw, reason: not valid java name */
    public static final long m4350remso9K2fw(long j10, float f10) {
        return FloatFloatPair.m14constructorimpl(m4345getXDnnuFBc(j10) % f10, m4346getYDnnuFBc(j10) % f10);
    }

    /* JADX INFO: renamed from: times-so9K2fw, reason: not valid java name */
    public static final long m4351timesso9K2fw(long j10, float f10) {
        return FloatFloatPair.m14constructorimpl(m4345getXDnnuFBc(j10) * f10, m4346getYDnnuFBc(j10) * f10);
    }

    /* JADX INFO: renamed from: transformed-so9K2fw, reason: not valid java name */
    public static final long m4352transformedso9K2fw(long j10, @NotNull PointTransformer f10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        long jMo4354transformXgqJiTY = f10.mo4354transformXgqJiTY(m4345getXDnnuFBc(j10), m4346getYDnnuFBc(j10));
        return FloatFloatPair.m14constructorimpl(Float.intBitsToFloat((int) (jMo4354transformXgqJiTY >> 32)), Float.intBitsToFloat((int) (jMo4354transformXgqJiTY & 4294967295L)));
    }

    /* JADX INFO: renamed from: unaryMinus-DnnuFBc, reason: not valid java name */
    public static final long m4353unaryMinusDnnuFBc(long j10) {
        return FloatFloatPair.m14constructorimpl(-m4345getXDnnuFBc(j10), -m4346getYDnnuFBc(j10));
    }
}
