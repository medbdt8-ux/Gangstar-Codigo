package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.facebook.internal.AnalyticsEvents;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.p2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class i {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final KSerializer[] f48276i = {null, null, null, null, r.Companion.serializer(), B.Companion.serializer(), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f48278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f48280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f48281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f48282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f48283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f48284h;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48287c;

        static {
            a aVar = new a();
            f48285a = aVar;
            f48287c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.CountDownTimer", aVar, 8);
            pluginGeneratedSerialDescriptor.addElement("custom_timer_desc", true);
            pluginGeneratedSerialDescriptor.addElement("is_default_timer", true);
            pluginGeneratedSerialDescriptor.addElement("control_size", true);
            pluginGeneratedSerialDescriptor.addElement("padding", true);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, true);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", true);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", true);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            f48286b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i deserialize(@NotNull Decoder decoder) {
            int i10;
            Color color;
            Color color2;
            B b10;
            r rVar;
            boolean z10;
            String str;
            UInt uInt;
            Integer num;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48286b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = i.f48276i;
            int i11 = 7;
            int i12 = 6;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, null);
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                UInt uInt2 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2.f79376a, null);
                Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], null);
                B b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], null);
                a0 a0Var = a0.f48234a;
                Color color3 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, a0Var, null);
                b10 = b11;
                str = str2;
                color = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, a0Var, null);
                color2 = color3;
                num = num2;
                uInt = uInt2;
                i10 = 255;
                rVar = rVar2;
                z10 = zDecodeBooleanElement;
            } else {
                boolean z11 = true;
                int i13 = 0;
                Color color4 = null;
                Color color5 = null;
                B b12 = null;
                String str3 = null;
                UInt uInt3 = null;
                Integer num3 = null;
                r rVar3 = null;
                boolean zDecodeBooleanElement2 = false;
                while (z11) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z11 = false;
                            i12 = 6;
                            break;
                        case 0:
                            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, str3);
                            i13 |= 1;
                            i11 = 7;
                            i12 = 6;
                            break;
                        case 1:
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                            i13 |= 2;
                            i11 = 7;
                            i12 = 6;
                            break;
                        case 2:
                            uInt3 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2.f79376a, uInt3);
                            i13 |= 4;
                            i11 = 7;
                            i12 = 6;
                            break;
                        case 3:
                            num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, num3);
                            i13 |= 8;
                            i11 = 7;
                            i12 = 6;
                            break;
                        case 4:
                            rVar3 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], rVar3);
                            i13 |= 16;
                            i11 = 7;
                            break;
                        case 5:
                            b12 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], b12);
                            i13 |= 32;
                            break;
                        case 6:
                            color5 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i12, a0.f48234a, color5);
                            i13 |= 64;
                            break;
                        case 7:
                            color4 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, a0.f48234a, color4);
                            i13 |= 128;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i13;
                color = color4;
                color2 = color5;
                b10 = b12;
                rVar = rVar3;
                z10 = zDecodeBooleanElement2;
                str = str3;
                uInt = uInt3;
                num = num3;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new i(i10, str, z10, uInt, num, rVar, b10, color2, color, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = i.f48276i;
            KSerializer nullable = BuiltinSerializersKt.getNullable(d2.f79301a);
            KSerializer nullable2 = BuiltinSerializersKt.getNullable(o0.f79366a);
            KSerializer kSerializer = kSerializerArr[4];
            KSerializer kSerializer2 = kSerializerArr[5];
            a0 a0Var = a0.f48234a;
            return new KSerializer[]{nullable, kotlinx.serialization.internal.f.f79309a, p2.f79376a, nullable2, kSerializer, kSerializer2, a0Var, a0Var};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48286b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull i value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48286b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            i.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48285a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ i(int i10, String str, boolean z10, UInt uInt, Integer num, r rVar, B b10, Color color, Color color2, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, str, z10, uInt, num, rVar, b10, color, color2, z1Var);
    }

    @kotlinx.serialization.n(with = a0.class)
    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    @kotlinx.serialization.n(with = a0.class)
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

    public final long b() {
        return this.f48284h;
    }

    public final int d() {
        return this.f48279c;
    }

    @Nullable
    public final String f() {
        return this.f48277a;
    }

    public final long h() {
        return this.f48283g;
    }

    @NotNull
    public final r j() {
        return this.f48281e;
    }

    @Nullable
    public final Integer l() {
        return this.f48280d;
    }

    @NotNull
    public final B n() {
        return this.f48282f;
    }

    public final boolean p() {
        return this.f48278b;
    }

    public /* synthetic */ i(String str, boolean z10, int i10, Integer num, r rVar, B b10, long j10, long j11, kotlin.jvm.internal.l lVar) {
        this(str, z10, i10, num, rVar, b10, j10, j11);
    }

    public static final /* synthetic */ void a(i iVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48276i;
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || iVar.f48277a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, iVar.f48277a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !iVar.f48278b) {
            compositeEncoder.encodeBooleanElement(serialDescriptor, 1, iVar.f48278b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || iVar.f48279c != 30) {
            compositeEncoder.encodeSerializableElement(serialDescriptor, 2, p2.f79376a, UInt.m8265boximpl(iVar.f48279c));
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || iVar.f48280d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, iVar.f48280d);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || iVar.f48281e != r.f48352g) {
            compositeEncoder.encodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], iVar.f48281e);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || iVar.f48282f != B.f48223b) {
            compositeEncoder.encodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], iVar.f48282f);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || !Color.m1832equalsimpl0(iVar.f48283g, ColorKt.Color(android.graphics.Color.parseColor("#FF4285f4")))) {
            compositeEncoder.encodeSerializableElement(serialDescriptor, 6, a0.f48234a, Color.m1821boximpl(iVar.f48283g));
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) && Color.m1832equalsimpl0(iVar.f48284h, ColorKt.Color(android.graphics.Color.parseColor("#FFFFFFFF")))) {
            return;
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 7, a0.f48234a, Color.m1821boximpl(iVar.f48284h));
    }

    public /* synthetic */ i(int i10, String str, boolean z10, UInt uInt, Integer num, r rVar, B b10, Color color, Color color2, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48277a = null;
        } else {
            this.f48277a = str;
        }
        if ((i10 & 2) == 0) {
            this.f48278b = true;
        } else {
            this.f48278b = z10;
        }
        this.f48279c = (i10 & 4) == 0 ? 30 : uInt.m8271unboximpl();
        if ((i10 & 8) == 0) {
            this.f48280d = null;
        } else {
            this.f48280d = num;
        }
        if ((i10 & 16) == 0) {
            this.f48281e = r.f48352g;
        } else {
            this.f48281e = rVar;
        }
        if ((i10 & 32) == 0) {
            this.f48282f = B.f48223b;
        } else {
            this.f48282f = b10;
        }
        this.f48283g = (i10 & 64) == 0 ? ColorKt.Color(android.graphics.Color.parseColor("#FF4285f4")) : color.m1841unboximpl();
        this.f48284h = (i10 & 128) == 0 ? ColorKt.Color(android.graphics.Color.parseColor("#FFFFFFFF")) : color2.m1841unboximpl();
    }

    public i(String str, boolean z10, int i10, Integer num, r horizontalAlignment, B verticalAlignment, long j10, long j11) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48277a = str;
        this.f48278b = z10;
        this.f48279c = i10;
        this.f48280d = num;
        this.f48281e = horizontalAlignment;
        this.f48282f = verticalAlignment;
        this.f48283g = j10;
        this.f48284h = j11;
    }

    public /* synthetic */ i(String str, boolean z10, int i10, Integer num, r rVar, B b10, long j10, long j11, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? 30 : i10, (i11 & 8) == 0 ? num : null, (i11 & 16) != 0 ? r.f48352g : rVar, (i11 & 32) != 0 ? B.f48223b : b10, (i11 & 64) != 0 ? ColorKt.Color(android.graphics.Color.parseColor("#FF4285f4")) : j10, (i11 & 128) != 0 ? ColorKt.Color(android.graphics.Color.parseColor("#FFFFFFFF")) : j11, null);
    }
}
