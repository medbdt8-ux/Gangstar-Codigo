package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class x {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f48403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f48404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f48405j;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48408c;

        static {
            a aVar = new a();
            f48406a = aVar;
            f48408c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.SdkEvents", aVar, 10);
            pluginGeneratedSerialDescriptor.addElement("on_ad_load_start", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_load_failed", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_load_success", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_show_failed", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_show_success", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_clicked", true);
            pluginGeneratedSerialDescriptor.addElement("on_ad_hidden", true);
            pluginGeneratedSerialDescriptor.addElement("on_user_rewarded", true);
            pluginGeneratedSerialDescriptor.addElement("on_rewarded_video_started", true);
            pluginGeneratedSerialDescriptor.addElement("on_rewarded_video_completed", true);
            f48407b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x deserialize(@NotNull Decoder decoder) {
            int i10;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48407b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            int i11 = 9;
            String str11 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                d2 d2Var = d2.f79301a;
                String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2Var, null);
                String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2Var, null);
                String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2Var, null);
                String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, d2Var, null);
                String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2Var, null);
                String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2Var, null);
                String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, d2Var, null);
                String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, d2Var, null);
                String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, d2Var, null);
                str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, d2Var, null);
                i10 = 1023;
                str4 = str19;
                str3 = str18;
                str5 = str17;
                str7 = str15;
                str2 = str20;
                str6 = str16;
                str10 = str14;
                str9 = str13;
                str8 = str12;
            } else {
                boolean z10 = true;
                int i12 = 0;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i11 = 9;
                            break;
                        case 0:
                            str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, str11);
                            i12 |= 1;
                            i11 = 9;
                            break;
                        case 1:
                            str28 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str28);
                            i12 |= 2;
                            i11 = 9;
                            break;
                        case 2:
                            str29 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str29);
                            i12 |= 4;
                            i11 = 9;
                            break;
                        case 3:
                            str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, d2.f79301a, str27);
                            i12 |= 8;
                            i11 = 9;
                            break;
                        case 4:
                            str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2.f79301a, str26);
                            i12 |= 16;
                            i11 = 9;
                            break;
                        case 5:
                            str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, str25);
                            i12 |= 32;
                            i11 = 9;
                            break;
                        case 6:
                            str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, d2.f79301a, str23);
                            i12 |= 64;
                            i11 = 9;
                            break;
                        case 7:
                            str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, d2.f79301a, str24);
                            i12 |= 128;
                            i11 = 9;
                            break;
                        case 8:
                            str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, d2.f79301a, str22);
                            i12 |= 256;
                            break;
                        case 9:
                            str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, d2.f79301a, str21);
                            i12 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i12;
                str = str21;
                str2 = str22;
                str3 = str23;
                str4 = str24;
                str5 = str25;
                str6 = str26;
                str7 = str27;
                str8 = str11;
                str9 = str28;
                str10 = str29;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new x(i10, str8, str9, str10, str7, str6, str5, str3, str4, str2, str, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48407b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull x value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48407b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            x.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48406a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public x() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 1023, (kotlin.jvm.internal.l) null);
    }

    public static final /* synthetic */ void a(x xVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || xVar.f48396a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, xVar.f48396a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || xVar.f48397b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, xVar.f48397b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || xVar.f48398c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, xVar.f48398c);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || xVar.f48399d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, d2.f79301a, xVar.f48399d);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || xVar.f48400e != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, d2.f79301a, xVar.f48400e);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || xVar.f48401f != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, xVar.f48401f);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || xVar.f48402g != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, d2.f79301a, xVar.f48402g);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || xVar.f48403h != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 7, d2.f79301a, xVar.f48403h);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || xVar.f48404i != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 8, d2.f79301a, xVar.f48404i);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9) && xVar.f48405j == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 9, d2.f79301a, xVar.f48405j);
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void t() {
    }

    @Nullable
    public final String c() {
        return this.f48402g;
    }

    @Nullable
    public final String e() {
        return this.f48397b;
    }

    @Nullable
    public final String g() {
        return this.f48396a;
    }

    @Nullable
    public final String i() {
        return this.f48398c;
    }

    @Nullable
    public final String k() {
        return this.f48399d;
    }

    @Nullable
    public final String m() {
        return this.f48400e;
    }

    @Nullable
    public final String o() {
        return this.f48405j;
    }

    @Nullable
    public final String q() {
        return this.f48404i;
    }

    @Nullable
    public final String s() {
        return this.f48403h;
    }

    public /* synthetic */ x(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48396a = null;
        } else {
            this.f48396a = str;
        }
        if ((i10 & 2) == 0) {
            this.f48397b = null;
        } else {
            this.f48397b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f48398c = null;
        } else {
            this.f48398c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f48399d = null;
        } else {
            this.f48399d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f48400e = null;
        } else {
            this.f48400e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f48401f = null;
        } else {
            this.f48401f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f48402g = null;
        } else {
            this.f48402g = str7;
        }
        if ((i10 & 128) == 0) {
            this.f48403h = null;
        } else {
            this.f48403h = str8;
        }
        if ((i10 & 256) == 0) {
            this.f48404i = null;
        } else {
            this.f48404i = str9;
        }
        if ((i10 & 512) == 0) {
            this.f48405j = null;
        } else {
            this.f48405j = str10;
        }
    }

    @Nullable
    public final String a() {
        return this.f48401f;
    }

    public x(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.f48396a = str;
        this.f48397b = str2;
        this.f48398c = str3;
        this.f48399d = str4;
        this.f48400e = str5;
        this.f48401f = str6;
        this.f48402g = str7;
        this.f48403h = str8;
        this.f48404i = str9;
        this.f48405j = str10;
    }

    public /* synthetic */ x(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) == 0 ? str10 : null);
    }
}
