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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class C3834a {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f48228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f48229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48230c;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.a$b */
    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return c.f48231a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.a$c */
    public /* synthetic */ class c implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f48231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48233c;

        static {
            c cVar = new c();
            f48231a = cVar;
            f48233c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.AutoStore", cVar, 3);
            pluginGeneratedSerialDescriptor.addElement("enabled", false);
            pluginGeneratedSerialDescriptor.addElement("on_skip", true);
            pluginGeneratedSerialDescriptor.addElement("event_link", true);
            f48232b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3834a deserialize(@NotNull Decoder decoder) {
            boolean z10;
            boolean z11;
            int i10;
            String str;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48232b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                z10 = zDecodeBooleanElement;
                str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, null);
                z11 = zDecodeBooleanElement2;
                i10 = 7;
            } else {
                boolean z12 = true;
                boolean zDecodeBooleanElement3 = false;
                int i11 = 0;
                String str2 = null;
                boolean zDecodeBooleanElement4 = false;
                while (z12) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z12 = false;
                    } else if (iDecodeElementIndex == 0) {
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i11 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str2);
                        i11 |= 4;
                    }
                }
                z10 = zDecodeBooleanElement3;
                z11 = zDecodeBooleanElement4;
                i10 = i11;
                str = str2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new C3834a(i10, z10, z11, str, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer nullable = BuiltinSerializersKt.getNullable(d2.f79301a);
            kotlinx.serialization.internal.f fVar = kotlinx.serialization.internal.f.f79309a;
            return new KSerializer[]{fVar, fVar, nullable};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48232b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull C3834a value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48232b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            C3834a.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public /* synthetic */ C3834a(int i10, boolean z10, boolean z11, String str, z1 z1Var) {
        if (1 != (i10 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 1, c.f48231a.getDescriptor());
        }
        this.f48228a = z10;
        if ((i10 & 2) == 0) {
            this.f48229b = true;
        } else {
            this.f48229b = z11;
        }
        if ((i10 & 4) == 0) {
            this.f48230c = null;
        } else {
            this.f48230c = str;
        }
    }

    public static final /* synthetic */ void a(C3834a c3834a, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.encodeBooleanElement(serialDescriptor, 0, c3834a.f48228a);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || !c3834a.f48229b) {
            compositeEncoder.encodeBooleanElement(serialDescriptor, 1, c3834a.f48229b);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) && c3834a.f48230c == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, c3834a.f48230c);
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    @Nullable
    public final String c() {
        return this.f48230c;
    }

    public final boolean e() {
        return this.f48229b;
    }

    public final boolean a() {
        return this.f48228a;
    }

    public C3834a(boolean z10, boolean z11, @Nullable String str) {
        this.f48228a = z10;
        this.f48229b = z11;
        this.f48230c = str;
    }

    public /* synthetic */ C3834a(boolean z10, boolean z11, String str, int i10, kotlin.jvm.internal.l lVar) {
        this(z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? null : str);
    }
}
