package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class Cubic {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final float[] points;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final Cubic circularArc(float f10, float f11, float f12, float f13, float f14, float f15) {
            float f16 = f12 - f10;
            float f17 = f13 - f11;
            long jDirectionVector = Utils.directionVector(f16, f17);
            float f18 = f14 - f10;
            float f19 = f15 - f11;
            long jDirectionVector2 = Utils.directionVector(f18, f19);
            long jM4366rotate90DnnuFBc = Utils.m4366rotate90DnnuFBc(jDirectionVector);
            long jM4366rotate90DnnuFBc2 = Utils.m4366rotate90DnnuFBc(jDirectionVector2);
            boolean z10 = PointKt.m4340dotProduct5P9i7ZU(jM4366rotate90DnnuFBc, f18, f19) >= 0.0f;
            float fM4341dotProductybeJwSQ = PointKt.m4341dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
            if (fM4341dotProductybeJwSQ > 0.999f) {
                return straightLine(f12, f13, f14, f15);
            }
            float fDistance = ((((Utils.distance(f16, f17) * 4.0f) / 3.0f) * (((float) Math.sqrt(2 * r9)) - ((float) Math.sqrt(r5 - (fM4341dotProductybeJwSQ * fM4341dotProductybeJwSQ))))) / (1 - fM4341dotProductybeJwSQ)) * (z10 ? 1.0f : -1.0f);
            return CubicKt.Cubic(f12, f13, (PointKt.m4345getXDnnuFBc(jM4366rotate90DnnuFBc) * fDistance) + f12, (PointKt.m4346getYDnnuFBc(jM4366rotate90DnnuFBc) * fDistance) + f13, f14 - (PointKt.m4345getXDnnuFBc(jM4366rotate90DnnuFBc2) * fDistance), f15 - (PointKt.m4346getYDnnuFBc(jM4366rotate90DnnuFBc2) * fDistance), f14, f15);
        }

        @NotNull
        public final Cubic straightLine(float f10, float f11, float f12, float f13) {
            return CubicKt.Cubic(f10, f11, Utils.interpolate(f10, f12, 0.33333334f), Utils.interpolate(f11, f13, 0.33333334f), Utils.interpolate(f10, f12, 0.6666667f), Utils.interpolate(f11, f13, 0.6666667f), f12, f13);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Cubic() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void calculateBounds$graphics_shapes_release$default(Cubic cubic, float[] fArr, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBounds");
        }
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        cubic.calculateBounds$graphics_shapes_release(fArr, z10);
    }

    @NotNull
    public static final Cubic circularArc(float f10, float f11, float f12, float f13, float f14, float f15) {
        return Companion.circularArc(f10, f11, f12, f13, f14, f15);
    }

    @NotNull
    public static final Cubic straightLine(float f10, float f11, float f12, float f13) {
        return Companion.straightLine(f10, f11, f12, f13);
    }

    private final boolean zeroIsh(float f10) {
        return Math.abs(f10) < 1.0E-4f;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bb A[PHI: r3 r7
      0x01bb: PHI (r3v22 float) = (r3v18 float), (r3v29 float) binds: [B:87:0x020d, B:62:0x01b9] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r7v22 float) = (r7v14 float), (r7v24 float) binds: [B:87:0x020d, B:62:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void calculateBounds$graphics_shapes_release(@org.jetbrains.annotations.NotNull float[] r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.Cubic.calculateBounds$graphics_shapes_release(float[], boolean):void");
    }

    @NotNull
    public final Cubic div(float f10) {
        return times(1.0f / f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Cubic) {
            return Arrays.equals(this.points, ((Cubic) obj).points);
        }
        return false;
    }

    public final float getAnchor0X() {
        return this.points[0];
    }

    public final float getAnchor0Y() {
        return this.points[1];
    }

    public final float getAnchor1X() {
        return this.points[6];
    }

    public final float getAnchor1Y() {
        return this.points[7];
    }

    public final float getControl0X() {
        return this.points[2];
    }

    public final float getControl0Y() {
        return this.points[3];
    }

    public final float getControl1X() {
        return this.points[4];
    }

    public final float getControl1Y() {
        return this.points[5];
    }

    @NotNull
    public final float[] getPoints$graphics_shapes_release() {
        return this.points;
    }

    public int hashCode() {
        return Arrays.hashCode(this.points);
    }

    @NotNull
    public final Cubic plus(@NotNull Cubic o10) {
        Intrinsics.checkNotNullParameter(o10, "o");
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.points[i10] + o10.points[i10];
        }
        return new Cubic(fArr);
    }

    /* JADX INFO: renamed from: pointOnCurve-OOQOV4g$graphics_shapes_release, reason: not valid java name */
    public final long m4333pointOnCurveOOQOV4g$graphics_shapes_release(float f10) {
        float f11 = 1 - f10;
        float f12 = f11 * f11 * f11;
        float f13 = 3 * f10;
        float f14 = f13 * f11 * f11;
        float f15 = f13 * f10 * f11;
        float f16 = f10 * f10 * f10;
        return FloatFloatPair.m14constructorimpl((getAnchor0X() * f12) + (getControl0X() * f14) + (getControl1X() * f15) + (getAnchor1X() * f16), (getAnchor0Y() * f12) + (getControl0Y() * f14) + (getControl1Y() * f15) + (getAnchor1Y() * f16));
    }

    @NotNull
    public final Cubic reverse() {
        return CubicKt.Cubic(getAnchor1X(), getAnchor1Y(), getControl1X(), getControl1Y(), getControl0X(), getControl0Y(), getAnchor0X(), getAnchor0Y());
    }

    @NotNull
    public final Pair<Cubic, Cubic> split(float f10) {
        float f11 = 1 - f10;
        long jM4333pointOnCurveOOQOV4g$graphics_shapes_release = m4333pointOnCurveOOQOV4g$graphics_shapes_release(f10);
        float f12 = f11 * f11;
        float f13 = 2 * f11 * f10;
        float f14 = f10 * f10;
        return TuplesKt.to(CubicKt.Cubic(getAnchor0X(), getAnchor0Y(), (getAnchor0X() * f11) + (getControl0X() * f10), (getAnchor0Y() * f11) + (getControl0Y() * f10), (getAnchor0X() * f12) + (getControl0X() * f13) + (getControl1X() * f14), (getAnchor0Y() * f12) + (getControl0Y() * f13) + (getControl1Y() * f14), PointKt.m4345getXDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m4346getYDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release)), CubicKt.Cubic(PointKt.m4345getXDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m4346getYDnnuFBc(jM4333pointOnCurveOOQOV4g$graphics_shapes_release), (getControl0X() * f12) + (getControl1X() * f13) + (getAnchor1X() * f14), (getControl0Y() * f12) + (getControl1Y() * f13) + (getAnchor1Y() * f14), (getControl1X() * f11) + (getAnchor1X() * f10), (getControl1Y() * f11) + (getAnchor1Y() * f10), getAnchor1X(), getAnchor1Y()));
    }

    @NotNull
    public final Cubic times(float f10) {
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.points[i10] * f10;
        }
        return new Cubic(fArr);
    }

    @NotNull
    public String toString() {
        return "anchor0: (" + getAnchor0X() + ", " + getAnchor0Y() + ") control0: (" + getControl0X() + ", " + getControl0Y() + "), control1: (" + getControl1X() + ", " + getControl1Y() + "), anchor1: (" + getAnchor1X() + ", " + getAnchor1Y() + ')';
    }

    @NotNull
    public final Cubic transformed(@NotNull PointTransformer f10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        MutableCubic mutableCubic = new MutableCubic();
        n.copyInto$default(this.points, mutableCubic.getPoints$graphics_shapes_release(), 0, 0, 0, 14, (Object) null);
        mutableCubic.transform(f10);
        return mutableCubic;
    }

    public final boolean zeroLength$graphics_shapes_release() {
        return Math.abs(getAnchor0X() - getAnchor1X()) < 1.0E-4f && Math.abs(getAnchor0Y() - getAnchor1Y()) < 1.0E-4f;
    }

    public /* synthetic */ Cubic(long j10, long j11, long j12, long j13, l lVar) {
        this(j10, j11, j12, j13);
    }

    @NotNull
    public final Cubic div(int i10) {
        return div(i10);
    }

    @NotNull
    public final Cubic times(int i10) {
        return times(i10);
    }

    public Cubic(@NotNull float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.points = points;
        if (points.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public /* synthetic */ Cubic(float[] fArr, int i10, l lVar) {
        this((i10 & 1) != 0 ? new float[8] : fArr);
    }

    private Cubic(long j10, long j11, long j12, long j13) {
        this(new float[]{PointKt.m4345getXDnnuFBc(j10), PointKt.m4346getYDnnuFBc(j10), PointKt.m4345getXDnnuFBc(j11), PointKt.m4346getYDnnuFBc(j11), PointKt.m4345getXDnnuFBc(j12), PointKt.m4346getYDnnuFBc(j12), PointKt.m4345getXDnnuFBc(j13), PointKt.m4346getYDnnuFBc(j13)});
    }
}
