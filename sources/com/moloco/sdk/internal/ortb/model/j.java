package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.ortb.model.k;
import com.moloco.sdk.internal.ortb.model.l;
import com.moloco.sdk.internal.ortb.model.n;
import com.moloco.sdk.internal.ortb.model.o;
import com.moloco.sdk.internal.ortb.model.p;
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
public final class j {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f48288j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f48293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f48294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f48295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f48296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f48297i;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48300c;

        static {
            a aVar = new a();
            f48298a = aVar;
            f48300c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.DEC", aVar, 9);
            pluginGeneratedSerialDescriptor.addElement("imp_link", true);
            pluginGeneratedSerialDescriptor.addElement("click_through", true);
            pluginGeneratedSerialDescriptor.addElement("click_tracking", true);
            pluginGeneratedSerialDescriptor.addElement("skip_event", true);
            pluginGeneratedSerialDescriptor.addElement("close", true);
            pluginGeneratedSerialDescriptor.addElement("cta", true);
            pluginGeneratedSerialDescriptor.addElement("app_icon", true);
            pluginGeneratedSerialDescriptor.addElement(CampaignEx.JSON_KEY_STAR, true);
            pluginGeneratedSerialDescriptor.addElement(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, true);
            f48299b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j deserialize(@NotNull Decoder decoder) {
            int i10;
            o oVar;
            l lVar;
            k kVar;
            n nVar;
            p pVar;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48299b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            int i11 = 7;
            String str5 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                d2 d2Var = d2.f79301a;
                String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2Var, null);
                String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2Var, null);
                String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2Var, null);
                String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, d2Var, null);
                p pVar2 = (p) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, p.a.f48340a, null);
                n nVar2 = (n) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, n.a.f48328a, null);
                k kVar2 = (k) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, k.a.f48305a, null);
                str4 = str9;
                oVar = (o) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, o.a.f48336a, null);
                kVar = kVar2;
                nVar = nVar2;
                pVar = pVar2;
                lVar = (l) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, l.a.f48310a, null);
                i10 = 511;
                str3 = str8;
                str2 = str7;
                str = str6;
            } else {
                boolean z10 = true;
                int i12 = 0;
                o oVar2 = null;
                l lVar2 = null;
                k kVar3 = null;
                n nVar3 = null;
                p pVar3 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i11 = 7;
                            break;
                        case 0:
                            str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, str5);
                            i12 |= 1;
                            i11 = 7;
                            break;
                        case 1:
                            str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, str10);
                            i12 |= 2;
                            i11 = 7;
                            break;
                        case 2:
                            str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str11);
                            i12 |= 4;
                            i11 = 7;
                            break;
                        case 3:
                            str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, d2.f79301a, str12);
                            i12 |= 8;
                            i11 = 7;
                            break;
                        case 4:
                            pVar3 = (p) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, p.a.f48340a, pVar3);
                            i12 |= 16;
                            i11 = 7;
                            break;
                        case 5:
                            nVar3 = (n) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, n.a.f48328a, nVar3);
                            i12 |= 32;
                            i11 = 7;
                            break;
                        case 6:
                            kVar3 = (k) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, k.a.f48305a, kVar3);
                            i12 |= 64;
                            break;
                        case 7:
                            oVar2 = (o) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, o.a.f48336a, oVar2);
                            i12 |= 128;
                            break;
                        case 8:
                            lVar2 = (l) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, l.a.f48310a, lVar2);
                            i12 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i12;
                oVar = oVar2;
                lVar = lVar2;
                kVar = kVar3;
                nVar = nVar3;
                pVar = pVar3;
                str = str5;
                str2 = str10;
                str3 = str11;
                str4 = str12;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new j(i10, str, str2, str3, str4, pVar, nVar, kVar, oVar, lVar, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(p.a.f48340a), BuiltinSerializersKt.getNullable(n.a.f48328a), BuiltinSerializersKt.getNullable(k.a.f48305a), BuiltinSerializersKt.getNullable(o.a.f48336a), BuiltinSerializersKt.getNullable(l.a.f48310a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48299b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull j value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48299b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            j.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48298a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public j() {
        this((String) null, (String) null, (String) null, (String) null, (p) null, (n) null, (k) null, (o) null, (l) null, 511, (kotlin.jvm.internal.l) null);
    }

    public static final /* synthetic */ void a(j jVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || jVar.f48289a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, d2.f79301a, jVar.f48289a);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || jVar.f48290b != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, d2.f79301a, jVar.f48290b);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || jVar.f48291c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, jVar.f48291c);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || jVar.f48292d != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, d2.f79301a, jVar.f48292d);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || jVar.f48293e != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, p.a.f48340a, jVar.f48293e);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || jVar.f48294f != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, n.a.f48328a, jVar.f48294f);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || jVar.f48295g != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, k.a.f48305a, jVar.f48295g);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || jVar.f48296h != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 7, o.a.f48336a, jVar.f48296h);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) && jVar.f48297i == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 8, l.a.f48310a, jVar.f48297i);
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

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    @Nullable
    public final p c() {
        return this.f48293e;
    }

    @Nullable
    public final String e() {
        return this.f48291c;
    }

    @Nullable
    public final String g() {
        return this.f48290b;
    }

    @Nullable
    public final k i() {
        return this.f48295g;
    }

    @Nullable
    public final n k() {
        return this.f48294f;
    }

    @Nullable
    public final o m() {
        return this.f48296h;
    }

    @Nullable
    public final String o() {
        return this.f48289a;
    }

    @Nullable
    public final String q() {
        return this.f48292d;
    }

    public /* synthetic */ j(int i10, String str, String str2, String str3, String str4, p pVar, n nVar, k kVar, o oVar, l lVar, z1 z1Var) {
        if ((i10 & 1) == 0) {
            this.f48289a = null;
        } else {
            this.f48289a = str;
        }
        if ((i10 & 2) == 0) {
            this.f48290b = null;
        } else {
            this.f48290b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f48291c = null;
        } else {
            this.f48291c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f48292d = null;
        } else {
            this.f48292d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f48293e = null;
        } else {
            this.f48293e = pVar;
        }
        if ((i10 & 32) == 0) {
            this.f48294f = null;
        } else {
            this.f48294f = nVar;
        }
        if ((i10 & 64) == 0) {
            this.f48295g = null;
        } else {
            this.f48295g = kVar;
        }
        if ((i10 & 128) == 0) {
            this.f48296h = null;
        } else {
            this.f48296h = oVar;
        }
        if ((i10 & 256) == 0) {
            this.f48297i = null;
        } else {
            this.f48297i = lVar;
        }
    }

    @Nullable
    public final l a() {
        return this.f48297i;
    }

    public j(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable p pVar, @Nullable n nVar, @Nullable k kVar, @Nullable o oVar, @Nullable l lVar) {
        this.f48289a = str;
        this.f48290b = str2;
        this.f48291c = str3;
        this.f48292d = str4;
        this.f48293e = pVar;
        this.f48294f = nVar;
        this.f48295g = kVar;
        this.f48296h = oVar;
        this.f48297i = lVar;
    }

    public /* synthetic */ j(String str, String str2, String str3, String str4, p pVar, n nVar, k kVar, o oVar, l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : pVar, (i10 & 32) != 0 ? null : nVar, (i10 & 64) != 0 ? null : kVar, (i10 & 128) != 0 ? null : oVar, (i10 & 256) == 0 ? lVar : null);
    }
}
