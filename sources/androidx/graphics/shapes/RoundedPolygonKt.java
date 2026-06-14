package androidx.graphics.shapes;

import androidx.annotation.IntRange;
import androidx.collection.FloatFloatPair;
import androidx.collection.MutableFloatList;
import androidx.graphics.shapes.Feature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RoundedPolygonKt {
    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10) {
        return RoundedPolygon$default(i10, 0.0f, 0.0f, 0.0f, null, null, 62, null);
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(int i10, float f10, float f11, float f12, CornerRounding cornerRounding, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        float f13 = (i11 & 4) != 0 ? 0.0f : f11;
        float f14 = (i11 & 8) == 0 ? f12 : 0.0f;
        if ((i11 & 16) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        CornerRounding cornerRounding2 = cornerRounding;
        if ((i11 & 32) != 0) {
            list = null;
        }
        return RoundedPolygon(i10, f10, f13, f14, cornerRounding2, list);
    }

    private static final long calculateCenter(float[] fArr) {
        float f10 = 0.0f;
        int i10 = 0;
        float f11 = 0.0f;
        while (i10 < fArr.length) {
            int i11 = i10 + 1;
            f10 += fArr[i10];
            i10 += 2;
            f11 += fArr[i11];
        }
        float f12 = 2;
        return FloatFloatPair.m14constructorimpl((f10 / fArr.length) / f12, (f11 / fArr.length) / f12);
    }

    private static final float[] verticesFromNumVerts(int i10, float f10, float f11, float f12) {
        float[] fArr = new float[i10 * 2];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            long jM4349plusybeJwSQ = PointKt.m4349plusybeJwSQ(Utils.m4365radialToCartesianL6JJ3z0$default(f10, (Utils.getFloatPi() / i10) * 2 * i12, 0L, 4, null), FloatFloatPair.m14constructorimpl(f11, f12));
            int i13 = i11 + 1;
            fArr[i11] = PointKt.m4345getXDnnuFBc(jM4349plusybeJwSQ);
            i11 += 2;
            fArr[i13] = PointKt.m4346getYDnnuFBc(jM4349plusybeJwSQ);
        }
        return fArr;
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f10) {
        return RoundedPolygon$default(i10, f10, 0.0f, 0.0f, null, null, 60, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f10, float f11) {
        return RoundedPolygon$default(i10, f10, f11, 0.0f, null, null, 56, null);
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(float[] fArr, CornerRounding cornerRounding, List list, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            f11 = Float.MIN_VALUE;
        }
        return RoundedPolygon(fArr, cornerRounding, (List<CornerRounding>) list, f10, f11);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f10, float f11, float f12) {
        return RoundedPolygon$default(i10, f10, f11, f12, null, null, 48, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f10, float f11, float f12, @NotNull CornerRounding rounding) {
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return RoundedPolygon$default(i10, f10, f11, f12, rounding, null, 32, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull float[] vertices) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        return RoundedPolygon$default(vertices, null, null, 0.0f, 0.0f, 30, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull float[] vertices, @NotNull CornerRounding rounding) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, null, 0.0f, 0.0f, 28, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull float[] vertices, @NotNull CornerRounding rounding, @Nullable List<CornerRounding> list) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, list, 0.0f, 0.0f, 24, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull float[] vertices, @NotNull CornerRounding rounding, @Nullable List<CornerRounding> list, float f10) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, list, f10, 0.0f, 16, null);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f10, float f11, float f12, @NotNull CornerRounding rounding, @Nullable List<CornerRounding> list) {
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        return RoundedPolygon(verticesFromNumVerts(i10, f10, f11, f12), rounding, list, f11, f12);
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull RoundedPolygon source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new RoundedPolygon(source.getFeatures$graphics_shapes_release(), source.getCenterX(), source.getCenterY());
    }

    @NotNull
    public static final RoundedPolygon RoundedPolygon(@NotNull float[] vertices, @NotNull CornerRounding rounding, @Nullable List<CornerRounding> list, float f10, float f11) {
        long jCalculateCenter;
        Pair pair;
        CornerRounding cornerRounding;
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        if (vertices.length >= 6) {
            int i10 = 2;
            int i11 = 1;
            if (vertices.length % 2 != 1) {
                if (list != null && list.size() * 2 != vertices.length) {
                    throw new IllegalArgumentException("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
                }
                ArrayList arrayList = new ArrayList();
                int length = vertices.length / 2;
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                while (i13 < length) {
                    CornerRounding cornerRounding2 = (list == null || (cornerRounding = list.get(i13)) == null) ? rounding : cornerRounding;
                    int i14 = (((i13 + length) - i11) % length) * 2;
                    int i15 = i13 + 1;
                    int i16 = (i15 % length) * 2;
                    int i17 = i13 * 2;
                    arrayList2.add(new RoundedCorner(FloatFloatPair.m14constructorimpl(vertices[i14], vertices[i14 + i11]), FloatFloatPair.m14constructorimpl(vertices[i17], vertices[i17 + i11]), FloatFloatPair.m14constructorimpl(vertices[i16], vertices[i16 + i11]), cornerRounding2, null));
                    i13 = i15;
                    i11 = 1;
                }
                kotlin.ranges.IntRange intRangeUntil = m.until(0, length);
                ArrayList arrayList3 = new ArrayList(b0.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((k0) it).nextInt();
                    int i18 = (iNextInt + 1) % length;
                    float expectedRoundCut = ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedRoundCut() + ((RoundedCorner) arrayList2.get(i18)).getExpectedRoundCut();
                    float expectedCut = ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedCut() + ((RoundedCorner) arrayList2.get(i18)).getExpectedCut();
                    int i19 = iNextInt * 2;
                    int i20 = i18 * 2;
                    float fDistance = Utils.distance(vertices[i19] - vertices[i20], vertices[i19 + 1] - vertices[i20 + 1]);
                    if (expectedRoundCut > fDistance) {
                        pair = TuplesKt.to(Float.valueOf(fDistance / expectedRoundCut), Float.valueOf(0.0f));
                    } else if (expectedCut > fDistance) {
                        pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf((fDistance - expectedRoundCut) / (expectedCut - expectedRoundCut)));
                    } else {
                        pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.0f));
                    }
                    arrayList3.add(pair);
                }
                for (int i21 = 0; i21 < length; i21++) {
                    MutableFloatList mutableFloatList = new MutableFloatList(2);
                    for (int i22 = 0; i22 < 2; i22++) {
                        Pair pair2 = (Pair) arrayList3.get((((i21 + length) - 1) + i22) % length);
                        mutableFloatList.add((((RoundedCorner) arrayList2.get(i21)).getExpectedRoundCut() * ((Number) pair2.component1()).floatValue()) + ((((RoundedCorner) arrayList2.get(i21)).getExpectedCut() - ((RoundedCorner) arrayList2.get(i21)).getExpectedRoundCut()) * ((Number) pair2.component2()).floatValue()));
                    }
                    arrayList.add(((RoundedCorner) arrayList2.get(i21)).getCubics(mutableFloatList.get(0), mutableFloatList.get(1)));
                }
                ArrayList arrayList4 = new ArrayList();
                while (i12 < length) {
                    int i23 = i12 + 1;
                    int i24 = i23 % length;
                    int i25 = i12 * 2;
                    long jM14constructorimpl = FloatFloatPair.m14constructorimpl(vertices[i25], vertices[i25 + 1]);
                    int i26 = (((i12 + length) - 1) % length) * i10;
                    long jM14constructorimpl2 = FloatFloatPair.m14constructorimpl(vertices[i26], vertices[i26 + 1]);
                    int i27 = i24 * 2;
                    arrayList4.add(new Feature.Corner((List) arrayList.get(i12), jM14constructorimpl, ((RoundedCorner) arrayList2.get(i12)).m4357getCenter1ufDz9w(), PointKt.m4336clockwiseybeJwSQ(PointKt.m4348minusybeJwSQ(jM14constructorimpl, jM14constructorimpl2), PointKt.m4348minusybeJwSQ(FloatFloatPair.m14constructorimpl(vertices[i27], vertices[i27 + 1]), jM14constructorimpl)), null));
                    arrayList4.add(new Feature.Edge(b0.listOf(Cubic.Companion.straightLine(((Cubic) b0.last((List) arrayList.get(i12))).getAnchor1X(), ((Cubic) b0.last((List) arrayList.get(i12))).getAnchor1Y(), ((Cubic) b0.first((List) arrayList.get(i24))).getAnchor0X(), ((Cubic) b0.first((List) arrayList.get(i24))).getAnchor0Y()))));
                    i12 = i23;
                    i10 = 2;
                }
                if (f10 == Float.MIN_VALUE || f11 == Float.MIN_VALUE) {
                    jCalculateCenter = calculateCenter(vertices);
                } else {
                    jCalculateCenter = FloatFloatPair.m14constructorimpl(f10, f11);
                }
                return new RoundedPolygon(arrayList4, Float.intBitsToFloat((int) (jCalculateCenter >> 32)), Float.intBitsToFloat((int) (jCalculateCenter & 4294967295L)));
            }
            throw new IllegalArgumentException("The vertices array should have even size");
        }
        throw new IllegalArgumentException("Polygons must have at least 3 vertices");
    }
}
