package io.bidmachine.ads.networks.adaptiverendering;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.core.UtilsKt;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdaptiveRenderingAdapterKt {
    @NotNull
    public static final BMError toBMError(@NotNull Error error, @NotNull BMError baseBMError) {
        Intrinsics.checkNotNullParameter(error, "<this>");
        Intrinsics.checkNotNullParameter(baseBMError, "baseBMError");
        return new BMError(baseBMError, -1, error.getMessage());
    }

    @Nullable
    public static final Map<String, Object> toEventParams(@NotNull BrokenCreativeEvent brokenCreativeEvent) {
        Intrinsics.checkNotNullParameter(brokenCreativeEvent, "<this>");
        try {
            ListValue listValueMapNotNullToProtoListValue = ProtoUtilsKt.mapNotNullToProtoListValue(brokenCreativeEvent.getAlgorithmResults(), new oc.l() { // from class: io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingAdapterKt$toEventParams$algorithmsListValue$1
                @Override // oc.l
                @Nullable
                public final Value invoke(@NotNull v9.h brokenCreativeAlgorithmResult) {
                    Intrinsics.checkNotNullParameter(brokenCreativeAlgorithmResult, "brokenCreativeAlgorithmResult");
                    v9.g algorithmParams = brokenCreativeAlgorithmResult.getAlgorithmParams();
                    Struct.Builder builderNewBuilder = Struct.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
                    Struct structBuild = ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder, "name", algorithmParams.getType().getKey()), TJAdUnitConstants.String.WEIGHT, Float.valueOf(algorithmParams.getWeight())), "threshold", Float.valueOf(algorithmParams.getThreshold())).build();
                    Intrinsics.checkNotNullExpressionValue(structBuild, "brokenCreativeAlgorithmR…build()\n                }");
                    Struct.Builder builderNewBuilder2 = Struct.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
                    return ProtoUtilsKt.toProtoValue(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder2, "algorithm", structBuild), "result", Integer.valueOf(UtilsKt.convertToInt(brokenCreativeAlgorithmResult.isBroken()))), "duration", Long.valueOf(brokenCreativeAlgorithmResult.getDurationMs())));
                }
            });
            Struct.Builder builderNewBuilder = Struct.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            Value protoValue = ProtoUtilsKt.toProtoValue(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder, "result", Double.valueOf(brokenCreativeEvent.isBroken())), TypedValues.CycleType.S_WAVE_PHASE, Integer.valueOf(brokenCreativeEvent.getAdPhaseSequence())), "component", brokenCreativeEvent.getAdElementName()), "duration", Long.valueOf(brokenCreativeEvent.getDurationMs())), "algorithms", listValueMapNotNullToProtoListValue));
            HashMap map = new HashMap();
            map.put("adaptive_rendering_context", protoValue);
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }
}
