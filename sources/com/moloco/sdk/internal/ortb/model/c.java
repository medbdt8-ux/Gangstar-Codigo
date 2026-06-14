package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.ironsource.C3595m2;
import com.moloco.sdk.internal.ortb.model.d;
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
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class c {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48241f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f48243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f48245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48246e;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48249c;

        static {
            a aVar = new a();
            f48247a = aVar;
            f48249c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Bid", aVar, 5);
            pluginGeneratedSerialDescriptor.addElement("adm", false);
            pluginGeneratedSerialDescriptor.addElement("price", false);
            pluginGeneratedSerialDescriptor.addElement(C3595m2.f37663y, true);
            pluginGeneratedSerialDescriptor.addElement("ext", false);
            pluginGeneratedSerialDescriptor.addElement("crid", true);
            f48248b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c deserialize(@NotNull Decoder decoder) {
            float f10;
            int i10;
            String str;
            String str2;
            d dVar;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48248b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                float fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 1);
                d2 d2Var = d2.f79301a;
                String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2Var, null);
                str = strDecodeStringElement;
                dVar = (d) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, d.a.f48256a, null);
                str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2Var, null);
                str2 = str4;
                f10 = fDecodeFloatElement;
                i10 = 31;
            } else {
                float fDecodeFloatElement2 = 0.0f;
                boolean z10 = true;
                String strDecodeStringElement2 = null;
                String str5 = null;
                d dVar2 = null;
                String str6 = null;
                int i11 = 0;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 1);
                        i11 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str5);
                        i11 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        dVar2 = (d) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, d.a.f48256a, dVar2);
                        i11 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2.f79301a, str6);
                        i11 |= 16;
                    }
                }
                f10 = fDecodeFloatElement2;
                i10 = i11;
                str = strDecodeStringElement2;
                str2 = str5;
                dVar = dVar2;
                str3 = str6;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new c(i10, str, f10, str2, dVar, str3, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{d2Var, g0.f79317a, BuiltinSerializersKt.getNullable(d2Var), d.a.f48256a, BuiltinSerializersKt.getNullable(d2Var)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48248b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull c value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48248b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            c.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48247a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ c(int i10, String str, float f10, String str2, d dVar, String str3, z1 z1Var) {
        if (11 != (i10 & 11)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 11, a.f48247a.getDescriptor());
        }
        this.f48242a = str;
        this.f48243b = f10;
        if ((i10 & 4) == 0) {
            this.f48244c = null;
        } else {
            this.f48244c = str2;
        }
        this.f48245d = dVar;
        if ((i10 & 16) == 0) {
            this.f48246e = null;
        } else {
            this.f48246e = str3;
        }
    }

    public static final /* synthetic */ void a(c cVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.encodeStringElement(serialDescriptor, 0, cVar.f48242a);
        compositeEncoder.encodeFloatElement(serialDescriptor, 1, cVar.f48243b);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || cVar.f48244c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, cVar.f48244c);
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, d.a.f48256a, cVar.f48245d);
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) && cVar.f48246e == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, d2.f79301a, cVar.f48246e);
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

    @Nullable
    public final String c() {
        return this.f48244c;
    }

    @Nullable
    public final String e() {
        return this.f48246e;
    }

    @NotNull
    public final d g() {
        return this.f48245d;
    }

    public final float i() {
        return this.f48243b;
    }

    @NotNull
    public final String a() {
        return this.f48242a;
    }

    public c(@NotNull String adm, float f10, @Nullable String str, @NotNull d ext, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.f48242a = adm;
        this.f48243b = f10;
        this.f48244c = str;
        this.f48245d = ext;
        this.f48246e = str2;
    }

    public /* synthetic */ c(String str, float f10, String str2, d dVar, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this(str, f10, (i10 & 4) != 0 ? null : str2, dVar, (i10 & 16) != 0 ? null : str3);
    }
}
