package com.moloco.sdk.internal.ortb.model;

import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.ortb.model.m;
import com.tapjoy.TJAdUnitConstants;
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
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class k {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48301d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f48302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f48304c;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48307c;

        static {
            a aVar = new a();
            f48305a = aVar;
            f48307c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DECAppIconSerializable", aVar, 3);
            pluginGeneratedSerialDescriptor.addElement(TJAdUnitConstants.String.SIZE, true);
            pluginGeneratedSerialDescriptor.addElement("app_icon_url", true);
            pluginGeneratedSerialDescriptor.addElement(OutlinedTextFieldKt.BorderId, true);
            f48306b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k deserialize(@NotNull Decoder decoder) {
            int i10;
            Integer num;
            String str;
            m mVar;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48306b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            Integer num2 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, null);
                String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, null);
                num = num3;
                mVar = (m) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, m.a.f48317a, null);
                str = str2;
                i10 = 7;
            } else {
                boolean z10 = true;
                int i11 = 0;
                String str3 = null;
                m mVar2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, num2);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str3);
                        i11 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        mVar2 = (m) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, m.a.f48317a, mVar2);
                        i11 |= 4;
                    }
                }
                i10 = i11;
                num = num2;
                str = str3;
                mVar = mVar2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new k(i10, num, str, mVar, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.getNullable(o0.f79366a), BuiltinSerializersKt.getNullable(d2.f79301a), BuiltinSerializersKt.getNullable(m.a.f48317a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48306b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull k value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48306b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            k.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48305a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public k() {
        this((Integer) null, (String) null, (m) null, 7, (kotlin.jvm.internal.l) null);
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    @Nullable
    public final Integer a() {
        return this.f48302a;
    }

    @Nullable
    public final String b() {
        return this.f48303b;
    }

    @Nullable
    public final m c() {
        return this.f48304c;
    }

    @Nullable
    public final String d() {
        return this.f48303b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f48302a, kVar.f48302a) && Intrinsics.areEqual(this.f48303b, kVar.f48303b) && Intrinsics.areEqual(this.f48304c, kVar.f48304c);
    }

    @Nullable
    public final m f() {
        return this.f48304c;
    }

    @Nullable
    public final Integer h() {
        return this.f48302a;
    }

    public int hashCode() {
        Integer num = this.f48302a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f48303b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        m mVar = this.f48304c;
        return iHashCode2 + (mVar != null ? mVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DECAppIconSerializable(size=" + this.f48302a + ", appIconUri=" + this.f48303b + ", border=" + this.f48304c + ')';
    }

    public /* synthetic */ k(int i10, Integer num, String str, m mVar, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48302a = null;
        } else {
            this.f48302a = num;
        }
        if ((i10 & 2) == 0) {
            this.f48303b = null;
        } else {
            this.f48303b = str;
        }
        if ((i10 & 4) == 0) {
            this.f48304c = null;
        } else {
            this.f48304c = mVar;
        }
    }

    @NotNull
    public final k a(@Nullable Integer num, @Nullable String str, @Nullable m mVar) {
        return new k(num, str, mVar);
    }

    public static /* synthetic */ k a(k kVar, Integer num, String str, m mVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = kVar.f48302a;
        }
        if ((i10 & 2) != 0) {
            str = kVar.f48303b;
        }
        if ((i10 & 4) != 0) {
            mVar = kVar.f48304c;
        }
        return kVar.a(num, str, mVar);
    }

    public static final /* synthetic */ void a(k kVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || kVar.f48302a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, kVar.f48302a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || kVar.f48303b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, kVar.f48303b);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) && kVar.f48304c == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, m.a.f48317a, kVar.f48304c);
    }

    public k(@Nullable Integer num, @Nullable String str, @Nullable m mVar) {
        this.f48302a = num;
        this.f48303b = str;
        this.f48304c = mVar;
    }

    public /* synthetic */ k(Integer num, String str, m mVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : mVar);
    }
}
