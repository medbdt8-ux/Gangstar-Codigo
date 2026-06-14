package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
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
public final class A {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f48215d = {null, r.Companion.serializer(), B.Companion.serializer()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f48217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f48218c;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48221c;

        static {
            a aVar = new a();
            f48219a = aVar;
            f48221c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.VastPrivacyIcon", aVar, 3);
            pluginGeneratedSerialDescriptor.addElement("padding", false);
            pluginGeneratedSerialDescriptor.addElement(AnalyticsEvents.PARAMETER_LIKE_VIEW_HORIZONTAL_ALIGNMENT, false);
            pluginGeneratedSerialDescriptor.addElement("vertical_alignment", false);
            f48220b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final A deserialize(@NotNull Decoder decoder) {
            int i10;
            UInt uInt;
            r rVar;
            B b10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48220b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = A.f48215d;
            UInt uInt2 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                UInt uInt3 = (UInt) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, p2.f79376a, null);
                r rVar2 = (r) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
                b10 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
                uInt = uInt3;
                i10 = 7;
                rVar = rVar2;
            } else {
                boolean z10 = true;
                int i11 = 0;
                r rVar3 = null;
                B b11 = null;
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
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        b11 = (B) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], b11);
                        i11 |= 4;
                    }
                }
                i10 = i11;
                uInt = uInt2;
                rVar = rVar3;
                b10 = b11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new A(i10, uInt, rVar, b10, null, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = A.f48215d;
            return new KSerializer[]{p2.f79376a, kSerializerArr[1], kSerializerArr[2]};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48220b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull A value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48220b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            A.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48219a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ A(int i10, r rVar, B b10, kotlin.jvm.internal.l lVar) {
        this(i10, rVar, b10);
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    @NotNull
    public final r b() {
        return this.f48217b;
    }

    public final int d() {
        return this.f48216a;
    }

    @NotNull
    public final B f() {
        return this.f48218c;
    }

    public /* synthetic */ A(int i10, UInt uInt, r rVar, B b10, z1 z1Var, kotlin.jvm.internal.l lVar) {
        this(i10, uInt, rVar, b10, z1Var);
    }

    public static final /* synthetic */ void a(A a10, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48215d;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 0, p2.f79376a, UInt.m8265boximpl(a10.f48216a));
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], a10.f48217b);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], a10.f48218c);
    }

    public /* synthetic */ A(int i10, UInt uInt, r rVar, B b10, z1 z1Var) {
        if (7 != (i10 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 7, a.f48219a.getDescriptor());
        }
        this.f48216a = uInt.m8271unboximpl();
        this.f48217b = rVar;
        this.f48218c = b10;
    }

    public A(int i10, r horizontalAlignment, B verticalAlignment) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.f48216a = i10;
        this.f48217b = horizontalAlignment;
        this.f48218c = verticalAlignment;
    }
}
