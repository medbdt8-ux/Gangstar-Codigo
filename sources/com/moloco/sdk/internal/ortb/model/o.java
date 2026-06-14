package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.jvm.internal.Intrinsics;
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
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class o {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f48331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f48334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f48335e;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48338c;

        static {
            a aVar = new a();
            f48336a = aVar;
            f48338c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DECRatingSerializable", aVar, 5);
            pluginGeneratedSerialDescriptor.addElement("rating_value", true);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", true);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            pluginGeneratedSerialDescriptor.addElement("rating_size", true);
            pluginGeneratedSerialDescriptor.addElement(ViewHierarchyConstants.TEXT_SIZE, true);
            f48337b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o deserialize(@NotNull Decoder decoder) {
            int i10;
            Float f10;
            String str;
            String str2;
            Integer num;
            Integer num2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48337b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            Float f11 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                Float f12 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, g0.f79317a, null);
                d2 d2Var = d2.f79301a;
                String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2Var, null);
                String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2Var, null);
                o0 o0Var = o0.f79366a;
                f10 = f12;
                num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0Var, null);
                num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, o0Var, null);
                str2 = str4;
                str = str3;
                i10 = 31;
            } else {
                boolean z10 = true;
                int i11 = 0;
                String str5 = null;
                String str6 = null;
                Integer num3 = null;
                Integer num4 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        f11 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, g0.f79317a, f11);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str5);
                        i11 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str6);
                        i11 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, num3);
                        i11 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, o0.f79366a, num4);
                        i11 |= 16;
                    }
                }
                i10 = i11;
                f10 = f11;
                str = str5;
                str2 = str6;
                num = num3;
                num2 = num4;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new o(i10, f10, str, str2, num, num2, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer nullable = BuiltinSerializersKt.getNullable(g0.f79317a);
            d2 d2Var = d2.f79301a;
            KSerializer nullable2 = BuiltinSerializersKt.getNullable(d2Var);
            KSerializer nullable3 = BuiltinSerializersKt.getNullable(d2Var);
            o0 o0Var = o0.f79366a;
            return new KSerializer[]{nullable, nullable2, nullable3, BuiltinSerializersKt.getNullable(o0Var), BuiltinSerializersKt.getNullable(o0Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48337b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull o value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48337b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            o.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48336a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public o() {
        this((Float) null, (String) null, (String) null, (Integer) null, (Integer) null, 31, (kotlin.jvm.internal.l) null);
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o() {
    }

    @Nullable
    public final Float a() {
        return this.f48331a;
    }

    @Nullable
    public final String b() {
        return this.f48332b;
    }

    @Nullable
    public final String c() {
        return this.f48333c;
    }

    @Nullable
    public final Integer d() {
        return this.f48334d;
    }

    @Nullable
    public final Integer e() {
        return this.f48335e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual((Object) this.f48331a, (Object) oVar.f48331a) && Intrinsics.areEqual(this.f48332b, oVar.f48332b) && Intrinsics.areEqual(this.f48333c, oVar.f48333c) && Intrinsics.areEqual(this.f48334d, oVar.f48334d) && Intrinsics.areEqual(this.f48335e, oVar.f48335e);
    }

    @Nullable
    public final String f() {
        return this.f48333c;
    }

    @Nullable
    public final Integer h() {
        return this.f48335e;
    }

    public int hashCode() {
        Float f10 = this.f48331a;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        String str = this.f48332b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f48333c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f48334d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f48335e;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    @Nullable
    public final String j() {
        return this.f48332b;
    }

    @Nullable
    public final Float l() {
        return this.f48331a;
    }

    @Nullable
    public final Integer n() {
        return this.f48334d;
    }

    @NotNull
    public String toString() {
        return "DECRatingSerializable(ratingValue=" + this.f48331a + ", foregroundColor=" + this.f48332b + ", backgroundColor=" + this.f48333c + ", size=" + this.f48334d + ", fontSize=" + this.f48335e + ')';
    }

    public /* synthetic */ o(int i10, Float f10, String str, String str2, Integer num, Integer num2, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48331a = null;
        } else {
            this.f48331a = f10;
        }
        if ((i10 & 2) == 0) {
            this.f48332b = null;
        } else {
            this.f48332b = str;
        }
        if ((i10 & 4) == 0) {
            this.f48333c = null;
        } else {
            this.f48333c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f48334d = null;
        } else {
            this.f48334d = num;
        }
        if ((i10 & 16) == 0) {
            this.f48335e = null;
        } else {
            this.f48335e = num2;
        }
    }

    @NotNull
    public final o a(@Nullable Float f10, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2) {
        return new o(f10, str, str2, num, num2);
    }

    public static /* synthetic */ o a(o oVar, Float f10, String str, String str2, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = oVar.f48331a;
        }
        if ((i10 & 2) != 0) {
            str = oVar.f48332b;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = oVar.f48333c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            num = oVar.f48334d;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            num2 = oVar.f48335e;
        }
        return oVar.a(f10, str3, str4, num3, num2);
    }

    public static final /* synthetic */ void a(o oVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || oVar.f48331a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, g0.f79317a, oVar.f48331a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || oVar.f48332b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, oVar.f48332b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || oVar.f48333c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, oVar.f48333c);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || oVar.f48334d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, oVar.f48334d);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) && oVar.f48335e == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, o0.f79366a, oVar.f48335e);
    }

    public o(@Nullable Float f10, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2) {
        this.f48331a = f10;
        this.f48332b = str;
        this.f48333c = str2;
        this.f48334d = num;
        this.f48335e = num2;
    }

    public /* synthetic */ o(Float f10, String str, String str2, Integer num, Integer num2, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : f10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2);
    }
}
