package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.appevents.internal.ViewHierarchyConstants;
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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@kotlinx.serialization.n
public final class l {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f48309b;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48312c;

        static {
            a aVar = new a();
            f48310a = aVar;
            f48312c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DECAppNameSerializable", aVar, 2);
            pluginGeneratedSerialDescriptor.addElement("text", true);
            pluginGeneratedSerialDescriptor.addElement(ViewHierarchyConstants.TEXT_SIZE, true);
            f48311b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l deserialize(@NotNull Decoder decoder) {
            String str;
            Integer num;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48311b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            z1 z1Var = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, null);
                num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, o0.f79366a, null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                str = null;
                Integer num2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, str);
                        i11 |= 1;
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, o0.f79366a, num2);
                        i11 |= 2;
                    }
                }
                num = num2;
                i10 = i11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new l(i10, str, num, z1Var);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.getNullable(d2.f79301a), BuiltinSerializersKt.getNullable(o0.f79366a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48311b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull l value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48311b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            l.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48310a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l() {
        this((String) null, (Integer) (0 == true ? 1 : 0), 3, (kotlin.jvm.internal.l) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    @Nullable
    public final String a() {
        return this.f48308a;
    }

    @Nullable
    public final Integer b() {
        return this.f48309b;
    }

    @Nullable
    public final Integer c() {
        return this.f48309b;
    }

    @Nullable
    public final String e() {
        return this.f48308a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f48308a, lVar.f48308a) && Intrinsics.areEqual(this.f48309b, lVar.f48309b);
    }

    public int hashCode() {
        String str = this.f48308a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f48309b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DECAppNameSerializable(text=" + this.f48308a + ", fontSize=" + this.f48309b + ')';
    }

    public /* synthetic */ l(int i10, String str, Integer num, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48308a = null;
        } else {
            this.f48308a = str;
        }
        if ((i10 & 2) == 0) {
            this.f48309b = null;
        } else {
            this.f48309b = num;
        }
    }

    @NotNull
    public final l a(@Nullable String str, @Nullable Integer num) {
        return new l(str, num);
    }

    public static /* synthetic */ l a(l lVar, String str, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lVar.f48308a;
        }
        if ((i10 & 2) != 0) {
            num = lVar.f48309b;
        }
        return lVar.a(str, num);
    }

    public static final /* synthetic */ void a(l lVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || lVar.f48308a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, lVar.f48308a);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) && lVar.f48309b == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, o0.f79366a, lVar.f48309b);
    }

    public l(@Nullable String str, @Nullable Integer num) {
        this.f48308a = str;
        this.f48309b = num;
    }

    public /* synthetic */ l(String str, Integer num, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num);
    }
}
