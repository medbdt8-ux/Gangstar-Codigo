package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import com.facebook.internal.AnalyticsEvents;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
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

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class w {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f48388e = {null, r.Companion.serializer(), B.Companion.serializer(), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f48390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f48391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f48392d;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48395c;

        static {
            a aVar = new a();
            f48393a = aVar;
            f48395c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.ProgressBar", aVar, 4);
            pluginGeneratedSerialDescriptor.addElement("padding", false);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", false);
            pluginGeneratedSerialDescriptor.addElement("foreground_color", false);
            f48394b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w deserialize(@NotNull Decoder decoder) {
            int i10;
            UInt uInt;
            r rVar;
            B b10;
            Color color;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48394b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = w.f48388e;
            UInt uInt2 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                UInt uInt3 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, p2.f79376a, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
                b10 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
                uInt = uInt3;
                color = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, a0.f48234a, null);
                i10 = 15;
                rVar = rVar2;
            } else {
                boolean z10 = true;
                int i11 = 0;
                r rVar3 = null;
                B b11 = null;
                Color color2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        uInt2 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, p2.f79376a, uInt2);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        rVar3 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], rVar3);
                        i11 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], b11);
                        i11 |= 4;
                    } else {
                        if (iDecodeElementIndex != 3) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        color2 = (Color) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, a0.f48234a, color2);
                        i11 |= 8;
                    }
                }
                i10 = i11;
                uInt = uInt2;
                rVar = rVar3;
                b10 = b11;
                color = color2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new w(i10, uInt, rVar, b10, color, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = w.f48388e;
            return new KSerializer[]{p2.f79376a, kSerializerArr[1], kSerializerArr[2], a0.f48234a};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48394b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull w value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48394b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            w.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48393a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ w(int i10, r rVar, B b10, long j10, kotlin.jvm.internal.l lVar) {
        this(i10, rVar, b10, j10);
    }

    @kotlinx.serialization.n(with = a0.class)
    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public final long b() {
        return this.f48392d;
    }

    @NotNull
    public final r d() {
        return this.f48390b;
    }

    public final int f() {
        return this.f48389a;
    }

    @NotNull
    public final B h() {
        return this.f48391c;
    }

    public /* synthetic */ w(int i10, UInt uInt, r rVar, B b10, Color color, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, uInt, rVar, b10, color, z1Var);
    }

    public static final /* synthetic */ void a(w wVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48388e;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 0, p2.f79376a, UInt.m8265boximpl(wVar.f48389a));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], wVar.f48390b);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], wVar.f48391c);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, a0.f48234a, Color.m1821boximpl(wVar.f48392d));
    }

    public /* synthetic */ w(int i10, UInt uInt, r rVar, B b10, Color color, z1 z1Var) {
        if (15 != (i10 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 15, a.f48393a.getDescriptor());
        }
        this.f48389a = uInt.m8271unboximpl();
        this.f48390b = rVar;
        this.f48391c = b10;
        this.f48392d = color.m1841unboximpl();
    }

    public w(int i10, r horizontalAlignment, B verticalAlignment, long j10) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48389a = i10;
        this.f48390b = horizontalAlignment;
        this.f48391c = verticalAlignment;
        this.f48392d = j10;
    }
}
