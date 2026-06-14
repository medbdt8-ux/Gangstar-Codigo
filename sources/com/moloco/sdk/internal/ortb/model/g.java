package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.UInt;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.p2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class g {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f48265h = {null, null, null, r.Companion.serializer(), B.Companion.serializer(), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f48269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f48270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f48271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Color f48272g;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48275c;

        static {
            a aVar = new a();
            f48273a = aVar;
            f48275c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.CTA", aVar, 7);
            pluginGeneratedSerialDescriptor.addElement("text", false);
            pluginGeneratedSerialDescriptor.addElement(CampaignEx.JSON_KEY_IMAGE_URL, true);
            pluginGeneratedSerialDescriptor.addElement("padding", false);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", false);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", false);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            f48274b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g deserialize(@NotNull Decoder decoder) {
            int i10;
            Color color;
            Color color2;
            String str;
            String str2;
            UInt uInt;
            r rVar;
            B b10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48274b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = g.f48265h;
            int i11 = 6;
            String strDecodeStringElement = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, null);
                UInt uInt2 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2.f79376a, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
                B b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], null);
                a0 a0Var = a0.f48234a;
                Color color3 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, a0Var, null);
                b10 = b11;
                str = strDecodeStringElement2;
                color = (Color) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, a0Var, null);
                color2 = color3;
                uInt = uInt2;
                rVar = rVar2;
                i10 = 127;
                str2 = str3;
            } else {
                boolean z10 = true;
                int i12 = 0;
                Color color4 = null;
                Color color5 = null;
                String str4 = null;
                UInt uInt3 = null;
                r rVar3 = null;
                B b12 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            break;
                        case 0:
                            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                            i12 |= 1;
                            i11 = 6;
                            break;
                        case 1:
                            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str4);
                            i12 |= 2;
                            i11 = 6;
                            break;
                        case 2:
                            uInt3 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2.f79376a, uInt3);
                            i12 |= 4;
                            i11 = 6;
                            break;
                        case 3:
                            rVar3 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], rVar3);
                            i12 |= 8;
                            break;
                        case 4:
                            b12 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], b12);
                            i12 |= 16;
                            break;
                        case 5:
                            color5 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, a0.f48234a, color5);
                            i12 |= 32;
                            break;
                        case 6:
                            color4 = (Color) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, a0.f48234a, color4);
                            i12 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i12;
                color = color4;
                color2 = color5;
                str = strDecodeStringElement;
                str2 = str4;
                uInt = uInt3;
                rVar = rVar3;
                b10 = b12;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new g(i10, str, str2, uInt, rVar, b10, color2, color, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = g.f48265h;
            d2 d2Var = d2.f79301a;
            KSerializer nullable = BuiltinSerializersKt.getNullable(d2Var);
            KSerializer kSerializer = kSerializerArr[3];
            KSerializer kSerializer2 = kSerializerArr[4];
            a0 a0Var = a0.f48234a;
            return new KSerializer[]{d2Var, nullable, p2.f79376a, kSerializer, kSerializer2, a0Var, BuiltinSerializersKt.getNullable(a0Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48274b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull g value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48274b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            g.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48273a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ g(int i10, String str, String str2, UInt uInt, r rVar, B b10, Color color, Color color2, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, str, str2, uInt, rVar, b10, color, color2, z1Var);
    }

    @kotlinx.serialization.n(with = a0.class)
    public static /* synthetic */ void c() {
    }

    @kotlinx.serialization.n(with = a0.class)
    public static /* synthetic */ void e() {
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
    public final Color b() {
        return this.f48272g;
    }

    public final long d() {
        return this.f48271f;
    }

    @NotNull
    public final r f() {
        return this.f48269d;
    }

    @Nullable
    public final String h() {
        return this.f48267b;
    }

    public final int j() {
        return this.f48268c;
    }

    @NotNull
    public final String l() {
        return this.f48266a;
    }

    @NotNull
    public final B n() {
        return this.f48270e;
    }

    public /* synthetic */ g(String str, String str2, int i10, r rVar, B b10, long j10, Color color, kotlin.jvm.internal.l lVar) {
        this(str, str2, i10, rVar, b10, j10, color);
    }

    public static final /* synthetic */ void a(g gVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48265h;
        compositeEncoder.encodeStringElement(serialDescriptor, 0, gVar.f48266a);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || gVar.f48267b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, gVar.f48267b);
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, p2.f79376a, UInt.m8265boximpl(gVar.f48268c));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], gVar.f48269d);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], gVar.f48270e);
        a0 a0Var = a0.f48234a;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 5, a0Var, Color.m1821boximpl(gVar.f48271f));
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) && gVar.f48272g == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, a0Var, gVar.f48272g);
    }

    public /* synthetic */ g(int i10, String str, String str2, UInt uInt, r rVar, B b10, Color color, Color color2, z1 z1Var) {
        if (61 != (i10 & 61)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 61, a.f48273a.getDescriptor());
        }
        this.f48266a = str;
        if ((i10 & 2) == 0) {
            this.f48267b = null;
        } else {
            this.f48267b = str2;
        }
        this.f48268c = uInt.m8271unboximpl();
        this.f48269d = rVar;
        this.f48270e = b10;
        this.f48271f = color.m1841unboximpl();
        if ((i10 & 64) == 0) {
            this.f48272g = null;
        } else {
            this.f48272g = color2;
        }
    }

    public g(String text, String str, int i10, r horizontalAlignment, B verticalAlignment, long j10, Color color) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48266a = text;
        this.f48267b = str;
        this.f48268c = i10;
        this.f48269d = horizontalAlignment;
        this.f48270e = verticalAlignment;
        this.f48271f = j10;
        this.f48272g = color;
    }

    public /* synthetic */ g(String str, String str2, int i10, r rVar, B b10, long j10, Color color, int i11, kotlin.jvm.internal.l lVar) {
        this(str, (i11 & 2) != 0 ? null : str2, i10, rVar, b10, j10, (i11 & 64) != 0 ? null : color, null);
    }
}
