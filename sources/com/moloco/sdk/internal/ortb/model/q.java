package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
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
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class q {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48343a;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48346c;

        static {
            a aVar = new a();
            f48344a = aVar;
            f48346c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.GradientColor", aVar, 1);
            pluginGeneratedSerialDescriptor.addElement("color", false);
            f48345b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q deserialize(@NotNull Decoder decoder) {
            String strDecodeStringElement;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48345b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            int i10 = 1;
            z1 z1Var = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            } else {
                boolean z10 = true;
                int i11 = 0;
                strDecodeStringElement = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else {
                        if (iDecodeElementIndex != 0) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i11 = 1;
                    }
                }
                i10 = i11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new q(i10, strDecodeStringElement, z1Var);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{d2.f79301a};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48345b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull q value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48345b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            q.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48344a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ q(int i10, String str, z1 z1Var) {
        if (1 != (i10 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 1, a.f48344a.getDescriptor());
        }
        this.f48343a = str;
    }

    public static /* synthetic */ void c() {
    }

    @NotNull
    public final String a() {
        return this.f48343a;
    }

    @NotNull
    public final String b() {
        return this.f48343a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f48343a, ((q) obj).f48343a);
    }

    public int hashCode() {
        return this.f48343a.hashCode();
    }

    @NotNull
    public String toString() {
        return "GradientColor(color=" + this.f48343a + ')';
    }

    public q(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.f48343a = color;
    }

    @NotNull
    public final q a(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new q(color);
    }

    public static /* synthetic */ q a(q qVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = qVar.f48343a;
        }
        return qVar.a(str);
    }

    public static final /* synthetic */ void a(q qVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.encodeStringElement(serialDescriptor, 0, qVar.f48343a);
    }
}
