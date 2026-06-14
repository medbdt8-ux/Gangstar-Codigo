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
import kotlinx.serialization.internal.p2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class u {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f48363h = {null, null, r.Companion.serializer(), B.Companion.serializer(), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f48366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f48367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f48368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final UInt f48369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Color f48370g;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48373c;

        static {
            a aVar = new a();
            f48371a = aVar;
            f48373c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Mute", aVar, 7);
            pluginGeneratedSerialDescriptor.addElement(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
            pluginGeneratedSerialDescriptor.addElement("padding", false);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", false);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", false);
            pluginGeneratedSerialDescriptor.addElement("control_size", true);
            pluginGeneratedSerialDescriptor.addElement("background_color", true);
            f48372b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u deserialize(@NotNull Decoder decoder) {
            boolean z10;
            Color color;
            UInt uInt;
            int i10;
            UInt uInt2;
            r rVar;
            B b10;
            Color color2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48372b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = u.f48363h;
            int i11 = 6;
            int i12 = 5;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                p2 p2Var = p2.f79376a;
                UInt uInt3 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, p2Var, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
                B b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
                a0 a0Var = a0.f48234a;
                Color color3 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, a0Var, null);
                UInt uInt4 = (UInt) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, p2Var, null);
                b10 = b11;
                z10 = zDecodeBooleanElement;
                color = (Color) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, a0Var, null);
                uInt = uInt4;
                color2 = color3;
                i10 = 127;
                rVar = rVar2;
                uInt2 = uInt3;
            } else {
                boolean z11 = true;
                boolean zDecodeBooleanElement2 = false;
                Color color4 = null;
                UInt uInt5 = null;
                r rVar3 = null;
                B b12 = null;
                Color color5 = null;
                UInt uInt6 = null;
                int i13 = 0;
                while (z11) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z11 = false;
                            i11 = 6;
                            break;
                        case 0:
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                            i13 |= 1;
                            i11 = 6;
                            i12 = 5;
                            break;
                        case 1:
                            uInt5 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, p2.f79376a, uInt5);
                            i13 |= 2;
                            i11 = 6;
                            i12 = 5;
                            break;
                        case 2:
                            rVar3 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], rVar3);
                            i13 |= 4;
                            i11 = 6;
                            break;
                        case 3:
                            b12 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], b12);
                            i13 |= 8;
                            break;
                        case 4:
                            color5 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, a0.f48234a, color5);
                            i13 |= 16;
                            break;
                        case 5:
                            uInt6 = (UInt) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i12, p2.f79376a, uInt6);
                            i13 |= 32;
                            break;
                        case 6:
                            color4 = (Color) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, a0.f48234a, color4);
                            i13 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                z10 = zDecodeBooleanElement2;
                color = color4;
                uInt = uInt6;
                i10 = i13;
                uInt2 = uInt5;
                rVar = rVar3;
                b10 = b12;
                color2 = color5;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new u(i10, z10, uInt2, rVar, b10, color2, uInt, color, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = u.f48363h;
            p2 p2Var = p2.f79376a;
            KSerializer kSerializer = kSerializerArr[2];
            KSerializer kSerializer2 = kSerializerArr[3];
            a0 a0Var = a0.f48234a;
            return new KSerializer[]{kotlinx.serialization.internal.f.f79309a, p2Var, kSerializer, kSerializer2, a0Var, BuiltinSerializersKt.getNullable(p2Var), BuiltinSerializersKt.getNullable(a0Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48372b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull u value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48372b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            u.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48371a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ u(int i10, boolean z10, UInt uInt, r rVar, B b10, Color color, UInt uInt2, Color color2, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, z10, uInt, rVar, b10, color, uInt2, color2, z1Var);
    }

    @kotlinx.serialization.n(with = a0.class)
    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    @kotlinx.serialization.n(with = a0.class)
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
        return this.f48370g;
    }

    @Nullable
    public final UInt d() {
        return this.f48369f;
    }

    public final long f() {
        return this.f48368e;
    }

    @NotNull
    public final r h() {
        return this.f48366c;
    }

    public final boolean j() {
        return this.f48364a;
    }

    public final int l() {
        return this.f48365b;
    }

    @NotNull
    public final B n() {
        return this.f48367d;
    }

    public /* synthetic */ u(boolean z10, int i10, r rVar, B b10, long j10, UInt uInt, Color color, kotlin.jvm.internal.l lVar) {
        this(z10, i10, rVar, b10, j10, uInt, color);
    }

    public static final /* synthetic */ void a(u uVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48363h;
        compositeEncoder.encodeBooleanElement(serialDescriptor, 0, uVar.f48364a);
        p2 p2Var = p2.f79376a;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, p2Var, UInt.m8265boximpl(uVar.f48365b));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], uVar.f48366c);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], uVar.f48367d);
        a0 a0Var = a0.f48234a;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 4, a0Var, Color.m1821boximpl(uVar.f48368e));
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || uVar.f48369f != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, p2Var, uVar.f48369f);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) && uVar.f48370g == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, a0Var, uVar.f48370g);
    }

    public /* synthetic */ u(int i10, boolean z10, UInt uInt, r rVar, B b10, Color color, UInt uInt2, Color color2, z1 z1Var) {
        if (31 != (i10 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 31, a.f48371a.getDescriptor());
        }
        this.f48364a = z10;
        this.f48365b = uInt.m8271unboximpl();
        this.f48366c = rVar;
        this.f48367d = b10;
        this.f48368e = color.m1841unboximpl();
        if ((i10 & 32) == 0) {
            this.f48369f = null;
        } else {
            this.f48369f = uInt2;
        }
        if ((i10 & 64) == 0) {
            this.f48370g = null;
        } else {
            this.f48370g = color2;
        }
    }

    public u(boolean z10, int i10, r horizontalAlignment, B verticalAlignment, long j10, UInt uInt, Color color) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48364a = z10;
        this.f48365b = i10;
        this.f48366c = horizontalAlignment;
        this.f48367d = verticalAlignment;
        this.f48368e = j10;
        this.f48369f = uInt;
        this.f48370g = color;
    }

    public /* synthetic */ u(boolean z10, int i10, r rVar, B b10, long j10, UInt uInt, Color color, int i11, kotlin.jvm.internal.l lVar) {
        this(z10, i10, rVar, b10, j10, (i11 & 32) != 0 ? null : uInt, (i11 & 64) != 0 ? null : color, null);
    }
}
