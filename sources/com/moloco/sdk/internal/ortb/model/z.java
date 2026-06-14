package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.p2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class z {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f48415h = {null, null, null, r.Companion.serializer(), B.Companion.serializer(), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f48419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f48420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f48421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Color f48422g;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48425c;

        static {
            a aVar = new a();
            f48423a = aVar;
            f48425c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.SkipClose", aVar, 7);
            pluginGeneratedSerialDescriptor.addElement("delay_seconds", false);
            pluginGeneratedSerialDescriptor.addElement("padding", false);
            pluginGeneratedSerialDescriptor.addElement("control_size", false);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", false);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", false);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            f48424b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z deserialize(@NotNull Decoder decoder) {
            int i10;
            Color color;
            Color color2;
            UInt uInt;
            UInt uInt2;
            UInt uInt3;
            r rVar;
            B b10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48424b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = z.f48415h;
            int i11 = 6;
            UInt uInt4 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                p2 p2Var = p2.f79376a;
                UInt uInt5 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, p2Var, null);
                UInt uInt6 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, p2Var, null);
                UInt uInt7 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2Var, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
                B b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], null);
                a0 a0Var = a0.f48234a;
                Color color3 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, a0Var, null);
                b10 = b11;
                uInt3 = uInt7;
                color = (Color) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, a0Var, null);
                color2 = color3;
                rVar = rVar2;
                i10 = 127;
                uInt2 = uInt6;
                uInt = uInt5;
            } else {
                boolean z10 = true;
                int i12 = 0;
                Color color4 = null;
                Color color5 = null;
                UInt uInt8 = null;
                UInt uInt9 = null;
                r rVar3 = null;
                B b12 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i11 = 6;
                            break;
                        case 0:
                            uInt4 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, p2.f79376a, uInt4);
                            i12 |= 1;
                            i11 = 6;
                            break;
                        case 1:
                            uInt8 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, p2.f79376a, uInt8);
                            i12 |= 2;
                            i11 = 6;
                            break;
                        case 2:
                            uInt9 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, p2.f79376a, uInt9);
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
                uInt = uInt4;
                uInt2 = uInt8;
                uInt3 = uInt9;
                rVar = rVar3;
                b10 = b12;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new z(i10, uInt, uInt2, uInt3, rVar, b10, color2, color, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = z.f48415h;
            KSerializer kSerializer = kSerializerArr[3];
            KSerializer kSerializer2 = kSerializerArr[4];
            a0 a0Var = a0.f48234a;
            KSerializer nullable = BuiltinSerializersKt.getNullable(a0Var);
            p2 p2Var = p2.f79376a;
            return new KSerializer[]{p2Var, p2Var, p2Var, kSerializer, kSerializer2, a0Var, nullable};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48424b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull z value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48424b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            z.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48423a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ z(int i10, int i11, int i12, r rVar, B b10, long j10, Color color, kotlin.jvm.internal.l lVar) {
        this(i10, i11, i12, rVar, b10, j10, color);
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

    @Nullable
    public final Color b() {
        return this.f48422g;
    }

    public final int d() {
        return this.f48418c;
    }

    public final int f() {
        return this.f48416a;
    }

    public final long h() {
        return this.f48421f;
    }

    @NotNull
    public final r j() {
        return this.f48419d;
    }

    public final int l() {
        return this.f48417b;
    }

    @NotNull
    public final B n() {
        return this.f48420e;
    }

    public /* synthetic */ z(int i10, UInt uInt, UInt uInt2, UInt uInt3, r rVar, B b10, Color color, Color color2, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, uInt, uInt2, uInt3, rVar, b10, color, color2, z1Var);
    }

    public static final /* synthetic */ void a(z zVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48415h;
        p2 p2Var = p2.f79376a;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 0, p2Var, UInt.m8265boximpl(zVar.f48416a));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, p2Var, UInt.m8265boximpl(zVar.f48417b));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, p2Var, UInt.m8265boximpl(zVar.f48418c));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], zVar.f48419d);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], zVar.f48420e);
        a0 a0Var = a0.f48234a;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 5, a0Var, Color.m1821boximpl(zVar.f48421f));
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) && zVar.f48422g == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, a0Var, zVar.f48422g);
    }

    public /* synthetic */ z(int i10, UInt uInt, UInt uInt2, UInt uInt3, r rVar, B b10, Color color, Color color2, z1 z1Var) {
        if (63 != (i10 & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 63, a.f48423a.getDescriptor());
        }
        this.f48416a = uInt.m8271unboximpl();
        this.f48417b = uInt2.m8271unboximpl();
        this.f48418c = uInt3.m8271unboximpl();
        this.f48419d = rVar;
        this.f48420e = b10;
        this.f48421f = color.m1841unboximpl();
        if ((i10 & 64) == 0) {
            this.f48422g = null;
        } else {
            this.f48422g = color2;
        }
    }

    public z(int i10, int i11, int i12, r horizontalAlignment, B verticalAlignment, long j10, Color color) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48416a = i10;
        this.f48417b = i11;
        this.f48418c = i12;
        this.f48419d = horizontalAlignment;
        this.f48420e = verticalAlignment;
        this.f48421f = j10;
        this.f48422g = color;
    }

    public /* synthetic */ z(int i10, int i11, int i12, r rVar, B b10, long j10, Color color, int i13, kotlin.jvm.internal.l lVar) {
        this(i10, i11, i12, rVar, b10, j10, (i13 & 64) != 0 ? null : color, null);
    }
}
