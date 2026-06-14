package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.ortb.model.s;
import com.moloco.sdk.internal.ortb.model.t;
import com.moloco.sdk.internal.ortb.model.v;
import com.moloco.sdk.internal.ortb.model.x;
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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class d {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48250f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f48251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f48253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f48254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f48255e;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48258c;

        static {
            a aVar = new a();
            f48256a = aVar;
            f48258c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.BidExt", aVar, 5);
            pluginGeneratedSerialDescriptor.addElement("player", true);
            pluginGeneratedSerialDescriptor.addElement("mtid", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_configs", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_events", true);
            pluginGeneratedSerialDescriptor.addElement("moloco_sdk_click_metadata", true);
            f48257b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d deserialize(@NotNull Decoder decoder) {
            int i10;
            v vVar;
            String str;
            t tVar;
            x xVar;
            s sVar;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48257b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            v vVar2 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                v vVar3 = (v) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, v.a.f48385a, null);
                String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, null);
                t tVar2 = (t) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, t.a.f48360a, null);
                vVar = vVar3;
                xVar = (x) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, x.a.f48406a, null);
                sVar = (s) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, s.a.f48356a, null);
                tVar = tVar2;
                str = str2;
                i10 = 31;
            } else {
                boolean z10 = true;
                int i11 = 0;
                String str3 = null;
                t tVar3 = null;
                x xVar2 = null;
                s sVar2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        vVar2 = (v) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, v.a.f48385a, vVar2);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str3);
                        i11 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        tVar3 = (t) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, t.a.f48360a, tVar3);
                        i11 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        xVar2 = (x) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, x.a.f48406a, xVar2);
                        i11 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        sVar2 = (s) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, s.a.f48356a, sVar2);
                        i11 |= 16;
                    }
                }
                i10 = i11;
                vVar = vVar2;
                str = str3;
                tVar = tVar3;
                xVar = xVar2;
                sVar = sVar2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new d(i10, vVar, str, tVar, xVar, sVar, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.getNullable(v.a.f48385a), BuiltinSerializersKt.getNullable(d2.f79301a), BuiltinSerializersKt.getNullable(t.a.f48360a), BuiltinSerializersKt.getNullable(x.a.f48406a), BuiltinSerializersKt.getNullable(s.a.f48356a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48257b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull d value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48257b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            d.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48256a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public d() {
        this((v) null, (String) null, (t) null, (x) null, (s) null, 31, (kotlin.jvm.internal.l) null);
    }

    public static final /* synthetic */ void a(d dVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || dVar.f48251a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, v.a.f48385a, dVar.f48251a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || dVar.f48252b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, dVar.f48252b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || dVar.f48253c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, t.a.f48360a, dVar.f48253c);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || dVar.f48254d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, x.a.f48406a, dVar.f48254d);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) && dVar.f48255e == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, s.a.f48356a, dVar.f48255e);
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
    public final s c() {
        return this.f48255e;
    }

    @Nullable
    public final String e() {
        return this.f48252b;
    }

    @Nullable
    public final v g() {
        return this.f48251a;
    }

    @Nullable
    public final x i() {
        return this.f48254d;
    }

    public /* synthetic */ d(int i10, v vVar, String str, t tVar, x xVar, s sVar, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48251a = null;
        } else {
            this.f48251a = vVar;
        }
        if ((i10 & 2) == 0) {
            this.f48252b = null;
        } else {
            this.f48252b = str;
        }
        if ((i10 & 4) == 0) {
            this.f48253c = null;
        } else {
            this.f48253c = tVar;
        }
        if ((i10 & 8) == 0) {
            this.f48254d = null;
        } else {
            this.f48254d = xVar;
        }
        if ((i10 & 16) == 0) {
            this.f48255e = null;
        } else {
            this.f48255e = sVar;
        }
    }

    @Nullable
    public final t a() {
        return this.f48253c;
    }

    public d(@Nullable v vVar, @Nullable String str, @Nullable t tVar, @Nullable x xVar, @Nullable s sVar) {
        this.f48251a = vVar;
        this.f48252b = str;
        this.f48253c = tVar;
        this.f48254d = xVar;
        this.f48255e = sVar;
    }

    public /* synthetic */ d(v vVar, String str, t tVar, x xVar, s sVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : vVar, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : tVar, (i10 & 8) != 0 ? null : xVar, (i10 & 16) != 0 ? null : sVar);
    }
}
