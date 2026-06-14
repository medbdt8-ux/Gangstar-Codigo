package com.moloco.sdk.internal.ortb.model;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.moloco.sdk.internal.ortb.model.m;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class n {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f48320h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f48321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f48323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f48324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f48325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48327g;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48330c;

        static {
            a aVar = new a();
            f48328a = aVar;
            f48330c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DECCtaSerializable", aVar, 7);
            pluginGeneratedSerialDescriptor.addElement("vertical_spacing", true);
            pluginGeneratedSerialDescriptor.addElement("text", true);
            pluginGeneratedSerialDescriptor.addElement("button_width", true);
            pluginGeneratedSerialDescriptor.addElement(ViewHierarchyConstants.TEXT_SIZE, true);
            pluginGeneratedSerialDescriptor.addElement(OutlinedTextFieldKt.BorderId, true);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", true);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            f48329b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n deserialize(@NotNull Decoder decoder) {
            int i10;
            String str;
            Integer num;
            String str2;
            Integer num2;
            Integer num3;
            m mVar;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48329b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            int i11 = 6;
            Integer num4 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                o0 o0Var = o0.f79366a;
                Integer num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0Var, null);
                d2 d2Var = d2.f79301a;
                String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2Var, null);
                Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, o0Var, null);
                Integer num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0Var, null);
                m mVar2 = (m) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, m.a.f48317a, null);
                String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2Var, null);
                num3 = num7;
                str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, d2Var, null);
                str3 = str5;
                mVar = mVar2;
                i10 = 127;
                num2 = num6;
                str2 = str4;
                num = num5;
            } else {
                boolean z10 = true;
                int i12 = 0;
                String str6 = null;
                String str7 = null;
                Integer num8 = null;
                Integer num9 = null;
                m mVar3 = null;
                String str8 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i11 = 6;
                            break;
                        case 0:
                            num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, num4);
                            i12 |= 1;
                            i11 = 6;
                            break;
                        case 1:
                            str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str7);
                            i12 |= 2;
                            i11 = 6;
                            break;
                        case 2:
                            num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, o0.f79366a, num8);
                            i12 |= 4;
                            break;
                        case 3:
                            num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, num9);
                            i12 |= 8;
                            break;
                        case 4:
                            mVar3 = (m) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, m.a.f48317a, mVar3);
                            i12 |= 16;
                            break;
                        case 5:
                            str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, str8);
                            i12 |= 32;
                            break;
                        case 6:
                            str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, d2.f79301a, str6);
                            i12 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i12;
                str = str6;
                num = num4;
                str2 = str7;
                num2 = num8;
                num3 = num9;
                mVar = mVar3;
                str3 = str8;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new n(i10, num, str2, num2, num3, mVar, str3, str, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            o0 o0Var = o0.f79366a;
            KSerializer nullable = BuiltinSerializersKt.getNullable(o0Var);
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{nullable, BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(o0Var), BuiltinSerializersKt.getNullable(o0Var), BuiltinSerializersKt.getNullable(m.a.f48317a), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48329b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull n value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48329b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            n.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48328a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public n() {
        this((Integer) null, (String) null, (Integer) null, (Integer) null, (m) null, (String) null, (String) null, 127, (kotlin.jvm.internal.l) null);
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o() {
    }

    public static /* synthetic */ void q() {
    }

    public static /* synthetic */ void s() {
    }

    public static /* synthetic */ void u() {
    }

    @Nullable
    public final Integer a() {
        return this.f48321a;
    }

    @Nullable
    public final String b() {
        return this.f48322b;
    }

    @Nullable
    public final Integer c() {
        return this.f48323c;
    }

    @Nullable
    public final Integer d() {
        return this.f48324d;
    }

    @Nullable
    public final m e() {
        return this.f48325e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f48321a, nVar.f48321a) && Intrinsics.areEqual(this.f48322b, nVar.f48322b) && Intrinsics.areEqual(this.f48323c, nVar.f48323c) && Intrinsics.areEqual(this.f48324d, nVar.f48324d) && Intrinsics.areEqual(this.f48325e, nVar.f48325e) && Intrinsics.areEqual(this.f48326f, nVar.f48326f) && Intrinsics.areEqual(this.f48327g, nVar.f48327g);
    }

    @Nullable
    public final String f() {
        return this.f48326f;
    }

    @Nullable
    public final String g() {
        return this.f48327g;
    }

    @Nullable
    public final String h() {
        return this.f48327g;
    }

    public int hashCode() {
        Integer num = this.f48321a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f48322b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f48323c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f48324d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        m mVar = this.f48325e;
        int iHashCode5 = (iHashCode4 + (mVar == null ? 0 : mVar.hashCode())) * 31;
        String str2 = this.f48326f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f48327g;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final m j() {
        return this.f48325e;
    }

    @Nullable
    public final Integer l() {
        return this.f48323c;
    }

    @Nullable
    public final String n() {
        return this.f48322b;
    }

    @Nullable
    public final Integer p() {
        return this.f48324d;
    }

    @Nullable
    public final String r() {
        return this.f48326f;
    }

    @Nullable
    public final Integer t() {
        return this.f48321a;
    }

    @NotNull
    public String toString() {
        return "DECCtaSerializable(verticalSpacing=" + this.f48321a + ", ctaText=" + this.f48322b + ", buttonWidth=" + this.f48323c + ", fontSize=" + this.f48324d + ", border=" + this.f48325e + ", foregroundColor=" + this.f48326f + ", backgroundColor=" + this.f48327g + ')';
    }

    public /* synthetic */ n(int i10, Integer num, String str, Integer num2, Integer num3, m mVar, String str2, String str3, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48321a = null;
        } else {
            this.f48321a = num;
        }
        if ((i10 & 2) == 0) {
            this.f48322b = null;
        } else {
            this.f48322b = str;
        }
        if ((i10 & 4) == 0) {
            this.f48323c = null;
        } else {
            this.f48323c = num2;
        }
        if ((i10 & 8) == 0) {
            this.f48324d = null;
        } else {
            this.f48324d = num3;
        }
        if ((i10 & 16) == 0) {
            this.f48325e = null;
        } else {
            this.f48325e = mVar;
        }
        if ((i10 & 32) == 0) {
            this.f48326f = null;
        } else {
            this.f48326f = str2;
        }
        if ((i10 & 64) == 0) {
            this.f48327g = null;
        } else {
            this.f48327g = str3;
        }
    }

    @NotNull
    public final n a(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable m mVar, @Nullable String str2, @Nullable String str3) {
        return new n(num, str, num2, num3, mVar, str2, str3);
    }

    public static /* synthetic */ n a(n nVar, Integer num, String str, Integer num2, Integer num3, m mVar, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = nVar.f48321a;
        }
        if ((i10 & 2) != 0) {
            str = nVar.f48322b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            num2 = nVar.f48323c;
        }
        Integer num4 = num2;
        if ((i10 & 8) != 0) {
            num3 = nVar.f48324d;
        }
        Integer num5 = num3;
        if ((i10 & 16) != 0) {
            mVar = nVar.f48325e;
        }
        m mVar2 = mVar;
        if ((i10 & 32) != 0) {
            str2 = nVar.f48326f;
        }
        String str5 = str2;
        if ((i10 & 64) != 0) {
            str3 = nVar.f48327g;
        }
        return nVar.a(num, str4, num4, num5, mVar2, str5, str3);
    }

    public static final /* synthetic */ void a(n nVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || nVar.f48321a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, nVar.f48321a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || nVar.f48322b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, nVar.f48322b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || nVar.f48323c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, o0.f79366a, nVar.f48323c);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || nVar.f48324d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, nVar.f48324d);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || nVar.f48325e != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, m.a.f48317a, nVar.f48325e);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || nVar.f48326f != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, nVar.f48326f);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) && nVar.f48327g == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, d2.f79301a, nVar.f48327g);
    }

    public n(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable m mVar, @Nullable String str2, @Nullable String str3) {
        this.f48321a = num;
        this.f48322b = str;
        this.f48323c = num2;
        this.f48324d = num3;
        this.f48325e = mVar;
        this.f48326f = str2;
        this.f48327g = str3;
    }

    public /* synthetic */ n(Integer num, String str, Integer num2, Integer num3, m mVar, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : num3, (i10 & 16) != 0 ? null : mVar, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3);
    }
}
