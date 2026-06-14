package androidx.graphics.shapes;

import androidx.collection.MutableFloatList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DoubleMapper {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final DoubleMapper Identity;

    @NotNull
    private final MutableFloatList sourceValues;

    @NotNull
    private final MutableFloatList targetValues;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = TuplesKt.to(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        Identity = new DoubleMapper(pair, TuplesKt.to(fValueOf2, fValueOf2));
    }

    public DoubleMapper(@NotNull Pair<Float, Float>... mappings) {
        Intrinsics.checkNotNullParameter(mappings, "mappings");
        this.sourceValues = new MutableFloatList(mappings.length);
        this.targetValues = new MutableFloatList(mappings.length);
        int length = mappings.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.sourceValues.add(mappings[i10].getFirst().floatValue());
            this.targetValues.add(mappings[i10].getSecond().floatValue());
        }
        FloatMappingKt.validateProgress(this.sourceValues);
        FloatMappingKt.validateProgress(this.targetValues);
    }

    public final float map(float f10) {
        return FloatMappingKt.linearMap(this.sourceValues, this.targetValues, f10);
    }

    public final float mapBack(float f10) {
        return FloatMappingKt.linearMap(this.targetValues, this.sourceValues, f10);
    }
}
