package androidx.graphics.shapes;

import androidx.graphics.shapes.Feature;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class FeatureMappingKt {

    @NotNull
    private static final String LOG_TAG = "FeatureMapping";

    @NotNull
    public static final List<ProgressableFeature> doMapping(@NotNull List<ProgressableFeature> f12, @NotNull List<ProgressableFeature> f22) {
        Intrinsics.checkNotNullParameter(f12, "f1");
        Intrinsics.checkNotNullParameter(f22, "f2");
        Iterator it = b0.getIndices(f22).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        k0 k0Var = (k0) it;
        int iNextInt = k0Var.nextInt();
        if (it.hasNext()) {
            float fFeatureDistSquared = featureDistSquared(f12.get(0).getFeature(), f22.get(iNextInt).getFeature());
            do {
                int iNextInt2 = k0Var.nextInt();
                float fFeatureDistSquared2 = featureDistSquared(f12.get(0).getFeature(), f22.get(iNextInt2).getFeature());
                if (Float.compare(fFeatureDistSquared, fFeatureDistSquared2) > 0) {
                    iNextInt = iNextInt2;
                    fFeatureDistSquared = fFeatureDistSquared2;
                }
            } while (it.hasNext());
        }
        int size = f12.size();
        int size2 = f22.size();
        List<ProgressableFeature> listMutableListOf = b0.mutableListOf(f22.get(iNextInt));
        int i10 = iNextInt;
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = iNextInt - (size - i11);
            if (i12 <= i10) {
                i12 += size2;
            }
            Iterator it2 = new IntRange(i10 + 1, i12).iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            k0 k0Var2 = (k0) it2;
            int iNextInt3 = k0Var2.nextInt();
            if (it2.hasNext()) {
                float fFeatureDistSquared3 = featureDistSquared(f12.get(i11).getFeature(), f22.get(iNextInt3 % size2).getFeature());
                do {
                    int iNextInt4 = k0Var2.nextInt();
                    float fFeatureDistSquared4 = featureDistSquared(f12.get(i11).getFeature(), f22.get(iNextInt4 % size2).getFeature());
                    if (Float.compare(fFeatureDistSquared3, fFeatureDistSquared4) > 0) {
                        iNextInt3 = iNextInt4;
                        fFeatureDistSquared3 = fFeatureDistSquared4;
                    }
                } while (it2.hasNext());
            }
            i10 = iNextInt3;
            listMutableListOf.add(f22.get(i10 % size2));
        }
        return listMutableListOf;
    }

    public static final float featureDistSquared(@NotNull Feature f12, @NotNull Feature f22) {
        Intrinsics.checkNotNullParameter(f12, "f1");
        Intrinsics.checkNotNullParameter(f22, "f2");
        if ((f12 instanceof Feature.Corner) && (f22 instanceof Feature.Corner) && ((Feature.Corner) f12).getConvex() != ((Feature.Corner) f22).getConvex()) {
            return Float.MAX_VALUE;
        }
        float anchor0X = (((Cubic) b0.first((List) f12.getCubics())).getAnchor0X() + ((Cubic) b0.last((List) f12.getCubics())).getAnchor1X()) / 2.0f;
        float anchor0Y = (((Cubic) b0.first((List) f12.getCubics())).getAnchor0Y() + ((Cubic) b0.last((List) f12.getCubics())).getAnchor1Y()) / 2.0f;
        float anchor0X2 = anchor0X - ((((Cubic) b0.first((List) f22.getCubics())).getAnchor0X() + ((Cubic) b0.last((List) f22.getCubics())).getAnchor1X()) / 2.0f);
        float anchor0Y2 = anchor0Y - ((((Cubic) b0.first((List) f22.getCubics())).getAnchor0Y() + ((Cubic) b0.last((List) f22.getCubics())).getAnchor1Y()) / 2.0f);
        return (anchor0X2 * anchor0X2) + (anchor0Y2 * anchor0Y2);
    }

    @NotNull
    public static final DoubleMapper featureMapper(@NotNull List<ProgressableFeature> features1, @NotNull List<ProgressableFeature> features2) {
        Intrinsics.checkNotNullParameter(features1, "features1");
        Intrinsics.checkNotNullParameter(features2, "features2");
        List listCreateListBuilder = b0.createListBuilder();
        int size = features1.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (features1.get(i10).getFeature() instanceof Feature.Corner) {
                listCreateListBuilder.add(features1.get(i10));
            }
        }
        List listBuild = b0.build(listCreateListBuilder);
        List listCreateListBuilder2 = b0.createListBuilder();
        int size2 = features2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (features2.get(i11).getFeature() instanceof Feature.Corner) {
                listCreateListBuilder2.add(features2.get(i11));
            }
        }
        List listBuild2 = b0.build(listCreateListBuilder2);
        Pair pair = listBuild.size() > listBuild2.size() ? TuplesKt.to(doMapping(listBuild2, listBuild), listBuild2) : TuplesKt.to(listBuild, doMapping(listBuild, listBuild2));
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        List listCreateListBuilder3 = b0.createListBuilder();
        int size3 = list.size();
        for (int i12 = 0; i12 < size3 && i12 != list2.size(); i12++) {
            listCreateListBuilder3.add(TuplesKt.to(Float.valueOf(((ProgressableFeature) list.get(i12)).getProgress()), Float.valueOf(((ProgressableFeature) list2.get(i12)).getProgress())));
        }
        Pair[] pairArr = (Pair[]) b0.build(listCreateListBuilder3).toArray(new Pair[0]);
        return new DoubleMapper((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
