package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.ortb.model.q;
import java.util.List;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class m {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48313c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f48314d = {null, new kotlinx.serialization.internal.c(q.a.f48344a)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f48315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f48316b;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48319c;

        static {
            a aVar = new a();
            f48317a = aVar;
            f48319c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DECBorderSerializable", aVar, 2);
            pluginGeneratedSerialDescriptor.addElement("border_width", true);
            pluginGeneratedSerialDescriptor.addElement("gradient", true);
            f48318b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m deserialize(@NotNull Decoder decoder) {
            List list;
            Integer num;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48318b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = m.f48314d;
            z1 z1Var = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, null);
                list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                List list2 = null;
                Integer num2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, num2);
                        i11 |= 1;
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, kSerializerArr[1], list2);
                        i11 |= 2;
                    }
                }
                list = list2;
                num = num2;
                i10 = i11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new m(i10, num, list, z1Var);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.getNullable(o0.f79366a), BuiltinSerializersKt.getNullable(m.f48314d[1])};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48318b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull m value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48318b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            m.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48317a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m() {
        this((Integer) null, (List) (0 == true ? 1 : 0), 3, (kotlin.jvm.internal.l) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    @NotNull
    public final m a(@Nullable Integer num, @Nullable List<q> list) {
        return new m(num, list);
    }

    @Nullable
    public final Integer b() {
        return this.f48315a;
    }

    @Nullable
    public final List<q> c() {
        return this.f48316b;
    }

    @Nullable
    public final Integer d() {
        return this.f48315a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f48315a, mVar.f48315a) && Intrinsics.areEqual(this.f48316b, mVar.f48316b);
    }

    @Nullable
    public final List<q> f() {
        return this.f48316b;
    }

    public int hashCode() {
        Integer num = this.f48315a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.f48316b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DECBorderSerializable(borderWidth=" + this.f48315a + ", gradient=" + this.f48316b + ')';
    }

    public /* synthetic */ m(int i10, Integer num, List list, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48315a = null;
        } else {
            this.f48315a = num;
        }
        if ((i10 & 2) == 0) {
            this.f48316b = null;
        } else {
            this.f48316b = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ m a(m mVar, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = mVar.f48315a;
        }
        if ((i10 & 2) != 0) {
            list = mVar.f48316b;
        }
        return mVar.a(num, list);
    }

    public static final /* synthetic */ void a(m mVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f48314d;
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || mVar.f48315a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, o0.f79366a, mVar.f48315a);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) && mVar.f48316b == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, kSerializerArr[1], mVar.f48316b);
    }

    public m(@Nullable Integer num, @Nullable List<q> list) {
        this.f48315a = num;
        this.f48316b = list;
    }

    public /* synthetic */ m(Integer num, List list, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : list);
    }
}
