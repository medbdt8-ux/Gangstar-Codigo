package com.moloco.sdk.internal.ortb.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.ortb.model.A;
import com.moloco.sdk.internal.ortb.model.C3834a;
import com.moloco.sdk.internal.ortb.model.g;
import com.moloco.sdk.internal.ortb.model.i;
import com.moloco.sdk.internal.ortb.model.j;
import com.moloco.sdk.internal.ortb.model.u;
import com.moloco.sdk.internal.ortb.model.w;
import com.moloco.sdk.internal.ortb.model.z;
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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@kotlinx.serialization.n
public final class v {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f48374k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f48375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f48376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f48377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f48378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f48379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f48380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3834a f48381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A f48382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f48383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f48384j;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f48385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final SerialDescriptor f48386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f48387c;

        static {
            a aVar = new a();
            f48385a = aVar;
            f48387c = 8;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ortb.model.Player", aVar, 10);
            pluginGeneratedSerialDescriptor.addElement("skip", true);
            pluginGeneratedSerialDescriptor.addElement("close", false);
            pluginGeneratedSerialDescriptor.addElement("progress_bar", true);
            pluginGeneratedSerialDescriptor.addElement(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false);
            pluginGeneratedSerialDescriptor.addElement("cta", true);
            pluginGeneratedSerialDescriptor.addElement("is_all_area_clickable", false);
            pluginGeneratedSerialDescriptor.addElement("auto_store", true);
            pluginGeneratedSerialDescriptor.addElement("vast_privacy_icon", true);
            pluginGeneratedSerialDescriptor.addElement("dec", true);
            pluginGeneratedSerialDescriptor.addElement("countdown_timer", true);
            f48386b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v deserialize(@NotNull Decoder decoder) {
            boolean z10;
            i iVar;
            j jVar;
            C3834a c3834a;
            A a10;
            g gVar;
            u uVar;
            w wVar;
            int i10;
            z zVar;
            z zVar2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = f48386b;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            int i11 = 9;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                z.a aVar = z.a.f48423a;
                z zVar3 = (z) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, aVar, null);
                z zVar4 = (z) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, aVar, null);
                w wVar2 = (w) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, w.a.f48393a, null);
                u uVar2 = (u) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, u.a.f48371a, null);
                g gVar2 = (g) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, g.a.f48273a, null);
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                C3834a c3834a2 = (C3834a) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, C3834a.c.f48231a, null);
                A a11 = (A) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, A.a.f48219a, null);
                j jVar2 = (j) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, j.a.f48298a, null);
                zVar2 = zVar4;
                iVar = (i) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, i.a.f48285a, null);
                a10 = a11;
                c3834a = c3834a2;
                z10 = zDecodeBooleanElement;
                uVar = uVar2;
                jVar = jVar2;
                gVar = gVar2;
                wVar = wVar2;
                i10 = 1023;
                zVar = zVar3;
            } else {
                boolean z11 = true;
                boolean zDecodeBooleanElement2 = false;
                i iVar2 = null;
                j jVar3 = null;
                C3834a c3834a3 = null;
                A a12 = null;
                g gVar3 = null;
                u uVar3 = null;
                z zVar5 = null;
                z zVar6 = null;
                w wVar3 = null;
                int i12 = 0;
                while (z11) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z11 = false;
                            break;
                        case 0:
                            zVar5 = (z) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, z.a.f48423a, zVar5);
                            i12 |= 1;
                            i11 = 9;
                            break;
                        case 1:
                            zVar6 = (z) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, z.a.f48423a, zVar6);
                            i12 |= 2;
                            i11 = 9;
                            break;
                        case 2:
                            wVar3 = (w) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, w.a.f48393a, wVar3);
                            i12 |= 4;
                            i11 = 9;
                            break;
                        case 3:
                            uVar3 = (u) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, u.a.f48371a, uVar3);
                            i12 |= 8;
                            i11 = 9;
                            break;
                        case 4:
                            gVar3 = (g) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, g.a.f48273a, gVar3);
                            i12 |= 16;
                            i11 = 9;
                            break;
                        case 5:
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                            i12 |= 32;
                            i11 = 9;
                            break;
                        case 6:
                            c3834a3 = (C3834a) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, C3834a.c.f48231a, c3834a3);
                            i12 |= 64;
                            i11 = 9;
                            break;
                        case 7:
                            a12 = (A) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, A.a.f48219a, a12);
                            i12 |= 128;
                            i11 = 9;
                            break;
                        case 8:
                            jVar3 = (j) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, j.a.f48298a, jVar3);
                            i12 |= 256;
                            break;
                        case 9:
                            iVar2 = (i) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, i.a.f48285a, iVar2);
                            i12 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                z10 = zDecodeBooleanElement2;
                iVar = iVar2;
                jVar = jVar3;
                c3834a = c3834a3;
                a10 = a12;
                gVar = gVar3;
                uVar = uVar3;
                wVar = wVar3;
                i10 = i12;
                zVar = zVar5;
                zVar2 = zVar6;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new v(i10, zVar, zVar2, wVar, uVar, gVar, z10, c3834a, a10, jVar, iVar, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            z.a aVar = z.a.f48423a;
            return new KSerializer[]{BuiltinSerializersKt.getNullable(aVar), aVar, BuiltinSerializersKt.getNullable(w.a.f48393a), u.a.f48371a, BuiltinSerializersKt.getNullable(g.a.f48273a), kotlinx.serialization.internal.f.f79309a, BuiltinSerializersKt.getNullable(C3834a.c.f48231a), BuiltinSerializersKt.getNullable(A.a.f48219a), BuiltinSerializersKt.getNullable(j.a.f48298a), BuiltinSerializersKt.getNullable(i.a.f48285a)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f48386b;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull Encoder encoder, @NotNull v value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = f48386b;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            v.a(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f48385a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ v(int i10, z zVar, z zVar2, w wVar, u uVar, g gVar, boolean z10, C3834a c3834a, A a10, j jVar, i iVar, z1 z1Var) {
        if (42 != (i10 & 42)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 42, a.f48385a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f48375a = null;
        } else {
            this.f48375a = zVar;
        }
        this.f48376b = zVar2;
        if ((i10 & 4) == 0) {
            this.f48377c = null;
        } else {
            this.f48377c = wVar;
        }
        this.f48378d = uVar;
        if ((i10 & 16) == 0) {
            this.f48379e = null;
        } else {
            this.f48379e = gVar;
        }
        this.f48380f = z10;
        if ((i10 & 64) == 0) {
            this.f48381g = null;
        } else {
            this.f48381g = c3834a;
        }
        if ((i10 & 128) == 0) {
            this.f48382h = null;
        } else {
            this.f48382h = a10;
        }
        if ((i10 & 256) == 0) {
            this.f48383i = null;
        } else {
            this.f48383i = jVar;
        }
        if ((i10 & 512) == 0) {
            this.f48384j = null;
        } else {
            this.f48384j = iVar;
        }
    }

    public static final /* synthetic */ void a(v vVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || vVar.f48375a != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 0, z.a.f48423a, vVar.f48375a);
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, z.a.f48423a, vVar.f48376b);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || vVar.f48377c != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, w.a.f48393a, vVar.f48377c);
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, u.a.f48371a, vVar.f48378d);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || vVar.f48379e != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, g.a.f48273a, vVar.f48379e);
        }
        compositeEncoder.encodeBooleanElement(serialDescriptor, 5, vVar.f48380f);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || vVar.f48381g != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, C3834a.c.f48231a, vVar.f48381g);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || vVar.f48382h != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 7, A.a.f48219a, vVar.f48382h);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || vVar.f48383i != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 8, j.a.f48298a, vVar.f48383i);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9) && vVar.f48384j == null) {
            return;
        }
        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 9, i.a.f48285a, vVar.f48384j);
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

    public static /* synthetic */ void t() {
    }

    @NotNull
    public final z c() {
        return this.f48376b;
    }

    @Nullable
    public final i e() {
        return this.f48384j;
    }

    @Nullable
    public final g g() {
        return this.f48379e;
    }

    @Nullable
    public final j i() {
        return this.f48383i;
    }

    @NotNull
    public final u k() {
        return this.f48378d;
    }

    @Nullable
    public final w m() {
        return this.f48377c;
    }

    @Nullable
    public final z o() {
        return this.f48375a;
    }

    @Nullable
    public final A q() {
        return this.f48382h;
    }

    public final boolean s() {
        return this.f48380f;
    }

    @Nullable
    public final C3834a a() {
        return this.f48381g;
    }

    public v(@Nullable z zVar, @NotNull z close, @Nullable w wVar, @NotNull u mute, @Nullable g gVar, boolean z10, @Nullable C3834a c3834a, @Nullable A a10, @Nullable j jVar, @Nullable i iVar) {
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(mute, "mute");
        this.f48375a = zVar;
        this.f48376b = close;
        this.f48377c = wVar;
        this.f48378d = mute;
        this.f48379e = gVar;
        this.f48380f = z10;
        this.f48381g = c3834a;
        this.f48382h = a10;
        this.f48383i = jVar;
        this.f48384j = iVar;
    }

    public /* synthetic */ v(z zVar, z zVar2, w wVar, u uVar, g gVar, boolean z10, C3834a c3834a, A a10, j jVar, i iVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : zVar, zVar2, (i10 & 4) != 0 ? null : wVar, uVar, (i10 & 16) != 0 ? null : gVar, z10, (i10 & 64) != 0 ? null : c3834a, (i10 & 128) != 0 ? null : a10, (i10 & 256) != 0 ? null : jVar, (i10 & 512) != 0 ? null : iVar);
    }
}
