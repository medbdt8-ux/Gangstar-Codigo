package com.vungle.ads.fpd;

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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@n
public final class Demographic {

    @NotNull
    public static final b Companion = new b(null);

    @Nullable
    private Integer ageRange;

    @Nullable
    private Integer gender;

    public static final class a implements GeneratedSerializer {

        @NotNull
        public static final a INSTANCE;
        public static final /* synthetic */ SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Demographic", aVar, 2);
            pluginGeneratedSerialDescriptor.addElement("age_range", true);
            pluginGeneratedSerialDescriptor.addElement("gender", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] childSerializers() {
            o0 o0Var = o0.f79366a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(o0Var), BuiltinSerializersKt.getNullable(o0Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public Demographic deserialize(@NotNull Decoder decoder) {
            Object objDecodeNullableSerializableElement;
            int i10;
            Object objDecodeNullableSerializableElement2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
            z1 z1Var = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                o0 o0Var = o0.f79366a;
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, o0Var, null);
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, o0Var, null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                objDecodeNullableSerializableElement = null;
                Object objDecodeNullableSerializableElement3 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, o0.f79366a, objDecodeNullableSerializableElement3);
                        i11 |= 1;
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, o0.f79366a, objDecodeNullableSerializableElement);
                        i11 |= 2;
                    }
                }
                i10 = i11;
                objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement3;
            }
            compositeDecoderBeginStructure.endStructure(descriptor2);
            return new Demographic(i10, (Integer) objDecodeNullableSerializableElement2, (Integer) objDecodeNullableSerializableElement, z1Var);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public void serialize(@NotNull Encoder encoder, @NotNull Demographic value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
            Demographic.write$Self(value, compositeEncoderBeginStructure, descriptor2);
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

    public Demographic() {
    }

    private static /* synthetic */ void getAgeRange$annotations() {
    }

    private static /* synthetic */ void getGender$annotations() {
    }

    public static final void write$Self(@NotNull Demographic self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ageRange != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, o0.f79366a, self.ageRange);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.gender == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, o0.f79366a, self.gender);
    }

    @NotNull
    public final Demographic setAgeRange(int i10) {
        this.ageRange = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(i10).getId());
        return this;
    }

    @NotNull
    public final Demographic setGender(@NotNull LiftoffGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.gender = Integer.valueOf(gender.getValue());
        return this;
    }

    @NotNull
    public final Demographic setLengthOfResidence(int i10) {
        return this;
    }

    @NotNull
    public final Demographic setMedianHomeValueUSD(int i10) {
        return this;
    }

    @NotNull
    public final Demographic setMonthlyHousingCosts(int i10) {
        return this;
    }

    public /* synthetic */ Demographic(int i10, Integer num, Integer num2, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.ageRange = null;
        } else {
            this.ageRange = num;
        }
        if ((i10 & 2) == 0) {
            this.gender = null;
        } else {
            this.gender = num2;
        }
    }
}
