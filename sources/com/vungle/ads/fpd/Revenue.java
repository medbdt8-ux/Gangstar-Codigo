package com.vungle.ads.fpd;

import com.vungle.ads.internal.util.RangeUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@n
public final class Revenue {

    @NotNull
    public static final b Companion = new b(null);

    @Nullable
    private Float iaaRevenueUSD;

    @Nullable
    private Float iapRevenueUSD;

    @Nullable
    private Boolean isUserAPurchaser;

    @Nullable
    private Float totalRevenueUSD;

    public static final class a implements GeneratedSerializer {

        @NotNull
        public static final a INSTANCE;
        public static final /* synthetic */ SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Revenue", aVar, 4);
            pluginGeneratedSerialDescriptor.addElement("iaa_revenue_usd", true);
            pluginGeneratedSerialDescriptor.addElement("iap_revenue_usd", true);
            pluginGeneratedSerialDescriptor.addElement("total_revenue_usd", true);
            pluginGeneratedSerialDescriptor.addElement("is_user_a_purchaser", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] childSerializers() {
            g0 g0Var = g0.f79317a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(g0Var), BuiltinSerializersKt.getNullable(g0Var), BuiltinSerializersKt.getNullable(g0Var), BuiltinSerializersKt.getNullable(f.f79309a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public Revenue deserialize(@NotNull Decoder decoder) {
            Object objDecodeNullableSerializableElement;
            int i10;
            Object objDecodeNullableSerializableElement2;
            Object objDecodeNullableSerializableElement3;
            Object objDecodeNullableSerializableElement4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
            Object objDecodeNullableSerializableElement5 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                g0 g0Var = g0.f79317a;
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, g0Var, null);
                Object objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, g0Var, null);
                objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, g0Var, null);
                objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, f.f79309a, null);
                objDecodeNullableSerializableElement = objDecodeNullableSerializableElement6;
                i10 = 15;
            } else {
                boolean z10 = true;
                int i11 = 0;
                objDecodeNullableSerializableElement = null;
                Object objDecodeNullableSerializableElement7 = null;
                Object objDecodeNullableSerializableElement8 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, g0.f79317a, objDecodeNullableSerializableElement5);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, g0.f79317a, objDecodeNullableSerializableElement);
                        i11 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, g0.f79317a, objDecodeNullableSerializableElement7);
                        i11 |= 4;
                    } else {
                        if (iDecodeElementIndex != 3) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, f.f79309a, objDecodeNullableSerializableElement8);
                        i11 |= 8;
                    }
                }
                i10 = i11;
                objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement5;
                objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement7;
                objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement8;
            }
            compositeDecoderBeginStructure.endStructure(descriptor2);
            return new Revenue(i10, (Float) objDecodeNullableSerializableElement2, (Float) objDecodeNullableSerializableElement, (Float) objDecodeNullableSerializableElement3, (Boolean) objDecodeNullableSerializableElement4, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public void serialize(@NotNull Encoder encoder, @NotNull Revenue value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
            Revenue.write$Self(value, compositeEncoderBeginStructure, descriptor2);
            compositeEncoderBeginStructure.endStructure(descriptor2);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private b() {
        }
    }

    public Revenue() {
    }

    private static /* synthetic */ void getIaaRevenueUSD$annotations() {
    }

    private static /* synthetic */ void getIapRevenueUSD$annotations() {
    }

    private static /* synthetic */ void getTotalRevenueUSD$annotations() {
    }

    private static /* synthetic */ void isUserAPurchaser$annotations() {
    }

    public static final void write$Self(@NotNull Revenue self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.iaaRevenueUSD != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, g0.f79317a, self.iaaRevenueUSD);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.iapRevenueUSD != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, g0.f79317a, self.iapRevenueUSD);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.totalRevenueUSD != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, g0.f79317a, self.totalRevenueUSD);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.isUserAPurchaser == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, f.f79309a, self.isUserAPurchaser);
    }

    @NotNull
    public final Revenue setEarningsByPlacement(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setIAARevenueUSD(float f10) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.iaaRevenueUSD = Float.valueOf(f10);
        }
        return this;
    }

    @NotNull
    public final Revenue setIAPRevenueUSD(float f10) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.iapRevenueUSD = Float.valueOf(f10);
        }
        return this;
    }

    @NotNull
    public final Revenue setIsUserAPurchaser(boolean z10) {
        this.isUserAPurchaser = Boolean.valueOf(z10);
        return this;
    }

    @NotNull
    public final Revenue setIsUserASubscriber(boolean z10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysMeanSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysMedianSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysPlacementFillRate(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysTotalSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysUserLtvUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast30DaysUserPltvUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysMeanSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysMedianSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysPlacementFillRate(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysTotalSpendUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysUserLtvUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setLast7DaysUserPltvUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setTopNAdomain(@Nullable List<String> list) {
        return this;
    }

    @NotNull
    public final Revenue setTotalEarningsUsd(float f10) {
        return this;
    }

    @NotNull
    public final Revenue setTotalRevenueUSD(float f10) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.totalRevenueUSD = Float.valueOf(f10);
        }
        return this;
    }

    public /* synthetic */ Revenue(int i10, Float f10, Float f11, Float f12, Boolean bool, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.iaaRevenueUSD = null;
        } else {
            this.iaaRevenueUSD = f10;
        }
        if ((i10 & 2) == 0) {
            this.iapRevenueUSD = null;
        } else {
            this.iapRevenueUSD = f11;
        }
        if ((i10 & 4) == 0) {
            this.totalRevenueUSD = null;
        } else {
            this.totalRevenueUSD = f12;
        }
        if ((i10 & 8) == 0) {
            this.isUserAPurchaser = null;
        } else {
            this.isUserAPurchaser = bool;
        }
    }
}
