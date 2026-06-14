package com.moloco.sdk.internal.ilrd;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.services.l;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0593a f48081g = new C0593a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f48082h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f48083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f48084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f48085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f48086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f48087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48088f;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.a$a, reason: collision with other inner class name */
    public static final class C0593a {
        public /* synthetic */ C0593a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public C0593a() {
        }
    }

    @StabilityInferred(parameters = 1)
    @n
    public static final class b {

        @NotNull
        public static final C0595b Companion = new C0595b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f48089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f48090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f48091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f48092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f48093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f48094f;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.a$b$a, reason: collision with other inner class name */
        public /* synthetic */ class C0594a implements GeneratedSerializer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0594a f48095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final SerialDescriptor f48096b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f48097c;

            static {
                C0594a c0594a = new C0594a();
                f48095a = c0594a;
                f48097c = 8;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ilrd.IlrdActiveSession.ImpressionCounts", c0594a, 6);
                pluginGeneratedSerialDescriptor.addElement("lastEventReceivedTs", false);
                pluginGeneratedSerialDescriptor.addElement("banner", false);
                pluginGeneratedSerialDescriptor.addElement("mrec", false);
                pluginGeneratedSerialDescriptor.addElement("native", false);
                pluginGeneratedSerialDescriptor.addElement("interstitial", false);
                pluginGeneratedSerialDescriptor.addElement("rewarded", false);
                f48096b = pluginGeneratedSerialDescriptor;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b deserialize(@NotNull Decoder decoder) {
                int i10;
                int iDecodeIntElement;
                int i11;
                int i12;
                int i13;
                int i14;
                long j10;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                SerialDescriptor serialDescriptor = f48096b;
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
                if (compositeDecoderBeginStructure.decodeSequentially()) {
                    long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                    int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                    int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
                    int iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 3);
                    int iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                    i10 = iDecodeIntElement2;
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                    i11 = iDecodeIntElement4;
                    i12 = iDecodeIntElement5;
                    i13 = iDecodeIntElement3;
                    i14 = 63;
                    j10 = jDecodeLongElement;
                } else {
                    boolean z10 = true;
                    int iDecodeIntElement6 = 0;
                    int iDecodeIntElement7 = 0;
                    int iDecodeIntElement8 = 0;
                    int i15 = 0;
                    long jDecodeLongElement2 = 0;
                    int iDecodeIntElement9 = 0;
                    int iDecodeIntElement10 = 0;
                    while (z10) {
                        int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                        switch (iDecodeElementIndex) {
                            case -1:
                                z10 = false;
                                continue;
                            case 0:
                                jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                                i15 |= 1;
                                continue;
                            case 1:
                                iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                                i15 |= 2;
                                break;
                            case 2:
                                iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
                                i15 |= 4;
                                break;
                            case 3:
                                iDecodeIntElement10 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 3);
                                i15 |= 8;
                                break;
                            case 4:
                                iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                                i15 |= 16;
                                break;
                            case 5:
                                iDecodeIntElement9 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                                i15 |= 32;
                                break;
                            default:
                                throw new UnknownFieldException(iDecodeElementIndex);
                        }
                    }
                    i10 = iDecodeIntElement6;
                    iDecodeIntElement = iDecodeIntElement9;
                    i11 = iDecodeIntElement10;
                    i12 = iDecodeIntElement7;
                    i13 = iDecodeIntElement8;
                    i14 = i15;
                    j10 = jDecodeLongElement2;
                }
                compositeDecoderBeginStructure.endStructure(serialDescriptor);
                return new b(i14, j10, i10, i13, i11, i12, iDecodeIntElement, null);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer[] childSerializers() {
                o0 o0Var = o0.f79366a;
                return new KSerializer[]{y0.f79425a, o0Var, o0Var, o0Var, o0Var, o0Var};
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
            @NotNull
            public final SerialDescriptor getDescriptor() {
                return f48096b;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
                return super.typeParametersSerializers();
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void serialize(@NotNull Encoder encoder, @NotNull b value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                SerialDescriptor serialDescriptor = f48096b;
                CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
                b.a(value, compositeEncoderBeginStructure, serialDescriptor);
                compositeEncoderBeginStructure.endStructure(serialDescriptor);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.a$b$b, reason: collision with other inner class name */
        public static final class C0595b {
            public C0595b() {
            }

            @NotNull
            public final KSerializer serializer() {
                return C0594a.f48095a;
            }

            public /* synthetic */ C0595b(kotlin.jvm.internal.l lVar) {
                this();
            }
        }

        public /* synthetic */ b(int i10, long j10, int i11, int i12, int i13, int i14, int i15, z1 z1Var) {
            if (63 != (i10 & 63)) {
                PluginExceptionsKt.throwMissingFieldException(i10, 63, C0594a.f48095a.getDescriptor());
            }
            this.f48089a = j10;
            this.f48090b = i11;
            this.f48091c = i12;
            this.f48092d = i13;
            this.f48093e = i14;
            this.f48094f = i15;
        }

        public final long a() {
            return this.f48089a;
        }

        public final int b() {
            return this.f48090b;
        }

        public final int c() {
            return this.f48091c;
        }

        public final int d() {
            return this.f48092d;
        }

        public final int e() {
            return this.f48093e;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f48089a == bVar.f48089a && this.f48090b == bVar.f48090b && this.f48091c == bVar.f48091c && this.f48092d == bVar.f48092d && this.f48093e == bVar.f48093e && this.f48094f == bVar.f48094f;
        }

        public final int f() {
            return this.f48094f;
        }

        public final int g() {
            return this.f48090b;
        }

        public final int h() {
            return this.f48093e;
        }

        public int hashCode() {
            return (((((((((Long.hashCode(this.f48089a) * 31) + Integer.hashCode(this.f48090b)) * 31) + Integer.hashCode(this.f48091c)) * 31) + Integer.hashCode(this.f48092d)) * 31) + Integer.hashCode(this.f48093e)) * 31) + Integer.hashCode(this.f48094f);
        }

        public final long i() {
            return this.f48089a;
        }

        public final int j() {
            return this.f48091c;
        }

        public final int k() {
            return this.f48092d;
        }

        public final int l() {
            return this.f48094f;
        }

        @NotNull
        public String toString() {
            return "ImpressionCounts(lastEventReceivedTs=" + this.f48089a + ", banner=" + this.f48090b + ", mrec=" + this.f48091c + ", native=" + this.f48092d + ", interstitial=" + this.f48093e + ", rewarded=" + this.f48094f + ')';
        }

        public b(long j10, int i10, int i11, int i12, int i13, int i14) {
            this.f48089a = j10;
            this.f48090b = i10;
            this.f48091c = i11;
            this.f48092d = i12;
            this.f48093e = i13;
            this.f48094f = i14;
        }

        @NotNull
        public final b a(long j10, int i10, int i11, int i12, int i13, int i14) {
            return new b(j10, i10, i11, i12, i13, i14);
        }

        public static /* synthetic */ b a(b bVar, long j10, int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
            return bVar.a((i15 & 1) != 0 ? bVar.f48089a : j10, (i15 & 2) != 0 ? bVar.f48090b : i10, (i15 & 4) != 0 ? bVar.f48091c : i11, (i15 & 8) != 0 ? bVar.f48092d : i12, (i15 & 16) != 0 ? bVar.f48093e : i13, (i15 & 32) != 0 ? bVar.f48094f : i14);
        }

        public static final /* synthetic */ void a(b bVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            compositeEncoder.encodeLongElement(serialDescriptor, 0, bVar.f48089a);
            compositeEncoder.encodeIntElement(serialDescriptor, 1, bVar.f48090b);
            compositeEncoder.encodeIntElement(serialDescriptor, 2, bVar.f48091c);
            compositeEncoder.encodeIntElement(serialDescriptor, 3, bVar.f48092d);
            compositeEncoder.encodeIntElement(serialDescriptor, 4, bVar.f48093e);
            compositeEncoder.encodeIntElement(serialDescriptor, 5, bVar.f48094f);
        }
    }

    @StabilityInferred(parameters = 1)
    @n
    @VisibleForTesting
    public static final class c {

        @NotNull
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f48099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f48100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f48101d;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.a$c$a, reason: collision with other inner class name */
        public /* synthetic */ class C0596a implements GeneratedSerializer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0596a f48102a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final SerialDescriptor f48103b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f48104c;

            static {
                C0596a c0596a = new C0596a();
                f48102a = c0596a;
                f48104c = 8;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moloco.sdk.internal.ilrd.IlrdActiveSession.SessionData", c0596a, 4);
                pluginGeneratedSerialDescriptor.addElement(JsonStorageKeyNames.SESSION_ID_KEY, false);
                pluginGeneratedSerialDescriptor.addElement("impressionCounts", false);
                pluginGeneratedSerialDescriptor.addElement("isExpired", false);
                pluginGeneratedSerialDescriptor.addElement("sessionStartTs", false);
                f48103b = pluginGeneratedSerialDescriptor;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c deserialize(@NotNull Decoder decoder) {
                int i10;
                boolean zDecodeBooleanElement;
                long jDecodeLongElement;
                String str;
                b bVar;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                SerialDescriptor serialDescriptor = f48103b;
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
                if (compositeDecoderBeginStructure.decodeSequentially()) {
                    String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                    b bVar2 = (b) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, b.C0594a.f48095a, null);
                    str = strDecodeStringElement;
                    i10 = 15;
                    zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                    bVar = bVar2;
                    jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                } else {
                    long jDecodeLongElement2 = 0;
                    boolean z10 = true;
                    int i11 = 0;
                    String strDecodeStringElement2 = null;
                    b bVar3 = null;
                    boolean zDecodeBooleanElement2 = false;
                    while (z10) {
                        int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                        if (iDecodeElementIndex == -1) {
                            z10 = false;
                        } else if (iDecodeElementIndex == 0) {
                            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                            i11 |= 1;
                        } else if (iDecodeElementIndex == 1) {
                            bVar3 = (b) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, b.C0594a.f48095a, bVar3);
                            i11 |= 2;
                        } else if (iDecodeElementIndex == 2) {
                            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                            i11 |= 4;
                        } else {
                            if (iDecodeElementIndex != 3) {
                                throw new UnknownFieldException(iDecodeElementIndex);
                            }
                            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                            i11 |= 8;
                        }
                    }
                    i10 = i11;
                    zDecodeBooleanElement = zDecodeBooleanElement2;
                    jDecodeLongElement = jDecodeLongElement2;
                    str = strDecodeStringElement2;
                    bVar = bVar3;
                }
                compositeDecoderBeginStructure.endStructure(serialDescriptor);
                return new c(i10, str, bVar, zDecodeBooleanElement, jDecodeLongElement, null);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{d2.f79301a, b.C0594a.f48095a, kotlinx.serialization.internal.f.f79309a, y0.f79425a};
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
            @NotNull
            public final SerialDescriptor getDescriptor() {
                return f48103b;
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
                SerialDescriptor serialDescriptor = f48103b;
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
                return C0596a.f48102a;
            }

            public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
                this();
            }
        }

        public /* synthetic */ c(int i10, String str, b bVar, boolean z10, long j10, z1 z1Var) {
            if (15 != (i10 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i10, 15, C0596a.f48102a.getDescriptor());
            }
            this.f48098a = str;
            this.f48099b = bVar;
            this.f48100c = z10;
            this.f48101d = j10;
        }

        @NotNull
        public final String a() {
            return this.f48098a;
        }

        @NotNull
        public final b b() {
            return this.f48099b;
        }

        public final boolean c() {
            return this.f48100c;
        }

        public final long d() {
            return this.f48101d;
        }

        @NotNull
        public final b e() {
            return this.f48099b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f48098a, cVar.f48098a) && Intrinsics.areEqual(this.f48099b, cVar.f48099b) && this.f48100c == cVar.f48100c && this.f48101d == cVar.f48101d;
        }

        @NotNull
        public final String f() {
            return this.f48098a;
        }

        public final long g() {
            return this.f48101d;
        }

        public final boolean h() {
            return this.f48100c;
        }

        public int hashCode() {
            return (((((this.f48098a.hashCode() * 31) + this.f48099b.hashCode()) * 31) + Boolean.hashCode(this.f48100c)) * 31) + Long.hashCode(this.f48101d);
        }

        @NotNull
        public String toString() {
            return "SessionData(sessionId=" + this.f48098a + ", impressionCounts=" + this.f48099b + ", isExpired=" + this.f48100c + ", sessionStartTs=" + this.f48101d + ')';
        }

        public c(@NotNull String sessionId, @NotNull b impressionCounts, boolean z10, long j10) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(impressionCounts, "impressionCounts");
            this.f48098a = sessionId;
            this.f48099b = impressionCounts;
            this.f48100c = z10;
            this.f48101d = j10;
        }

        @NotNull
        public final c a(@NotNull String sessionId, @NotNull b impressionCounts, boolean z10, long j10) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(impressionCounts, "impressionCounts");
            return new c(sessionId, impressionCounts, z10, j10);
        }

        public static /* synthetic */ c a(c cVar, String str, b bVar, boolean z10, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f48098a;
            }
            if ((i10 & 2) != 0) {
                bVar = cVar.f48099b;
            }
            b bVar2 = bVar;
            if ((i10 & 4) != 0) {
                z10 = cVar.f48100c;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                j10 = cVar.f48101d;
            }
            return cVar.a(str, bVar2, z11, j10);
        }

        public static final /* synthetic */ void a(c cVar, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            compositeEncoder.encodeStringElement(serialDescriptor, 0, cVar.f48098a);
            compositeEncoder.encodeSerializableElement(serialDescriptor, 1, b.C0594a.f48095a, cVar.f48099b);
            compositeEncoder.encodeBooleanElement(serialDescriptor, 2, cVar.f48100c);
            compositeEncoder.encodeLongElement(serialDescriptor, 3, cVar.f48101d);
        }
    }

    public a(@NotNull l timeProvider, @Nullable String str) {
        b bVarE;
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f48083a = timeProvider;
        c cVar = null;
        if (str != null) {
            try {
                Json.a aVar = Json.f79449d;
                aVar.getSerializersModule();
                cVar = (c) aVar.decodeFromString(c.Companion.serializer(), str);
            } catch (Exception e10) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdActiveSession", "Error deserializing session data", e10, false, 8, null);
            }
        }
        this.f48084b = cVar;
        this.f48085c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.b
            @Override // oc.a
            public final Object invoke() {
                return a.a(this.f48105a);
            }
        });
        this.f48086d = cVar != null ? cVar.g() : this.f48083a.a();
        this.f48087e = new AtomicReference((cVar == null || (bVarE = cVar.e()) == null) ? new b(-1L, 0, 0, 0, 0, 0) : bVarE);
        this.f48088f = cVar != null ? cVar.h() : false;
    }

    public static final String a(a aVar) {
        String strF;
        c cVar = aVar.f48084b;
        if (cVar != null && (strF = cVar.f()) != null) {
            return strF;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final b b() {
        Object obj = this.f48087e.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (b) obj;
    }

    @NotNull
    public final String c() {
        return (String) this.f48085c.getValue();
    }

    public final long d() {
        return this.f48086d;
    }

    public final boolean e() {
        return this.f48088f;
    }

    @NotNull
    public final String f() {
        return Json.f79449d.encodeToString(c.Companion.serializer(), new c(c(), b(), e(), this.f48086d));
    }

    @NotNull
    public String toString() {
        b bVarB = b();
        return "IlrdActiveSession(id=" + c() + ", startTs=" + this.f48086d + ", expired=" + e() + ", impressions=" + (bVarB.g() + bVarB.j() + bVarB.k() + bVarB.h() + bVarB.l()) + " [banner=" + bVarB.g() + ", mrec=" + bVarB.j() + ", native=" + bVarB.k() + ", interstitial=" + bVarB.h() + ", rewarded=" + bVarB.l() + "])";
    }

    public final void a(@NotNull c.a ilrdData) {
        Intrinsics.checkNotNullParameter(ilrdData, "ilrdData");
        if (ilrdData instanceof c.a.b) {
            String adFormat = ((c.a.b) ilrdData).b().getAdFormat();
            Intrinsics.checkNotNullExpressionValue(adFormat, "getAdFormat(...)");
            String upperCase = adFormat.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            a(upperCase, "Applovin");
            return;
        }
        if (!(ilrdData instanceof c.a.C0597a)) {
            throw new NoWhenBranchMatchedException();
        }
        String adFormat2 = ((c.a.C0597a) ilrdData).b().getAdFormat();
        Intrinsics.checkNotNullExpressionValue(adFormat2, "getAdFormat(...)");
        String upperCase2 = adFormat2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        a(upperCase2, "Ironsource");
    }

    public final boolean a(String str, String str2) {
        b bVarA;
        long jA = this.f48083a.a();
        b bVar = (b) this.f48087e.get();
        if (j.contains$default((CharSequence) str, (CharSequence) com.ironsource.mediationsdk.l.f38098a, false, 2, (Object) null)) {
            bVarA = b.a(bVar, jA, bVar.g() + 1, 0, 0, 0, 0, 60, null);
        } else if (j.contains$default((CharSequence) str, (CharSequence) "MREC", false, 2, (Object) null)) {
            bVarA = b.a(bVar, jA, 0, bVar.j() + 1, 0, 0, 0, 58, null);
        } else if (j.contains$default((CharSequence) str, (CharSequence) "NATIVE", false, 2, (Object) null)) {
            bVarA = b.a(bVar, jA, 0, 0, bVar.k() + 1, 0, 0, 54, null);
        } else if (j.contains$default((CharSequence) str, (CharSequence) "INTER", false, 2, (Object) null)) {
            bVarA = b.a(bVar, jA, 0, 0, 0, bVar.h() + 1, 0, 46, null);
        } else if (j.contains$default((CharSequence) str, (CharSequence) "REWARD", false, 2, (Object) null)) {
            bVarA = b.a(bVar, jA, 0, 0, 0, 0, bVar.l() + 1, 30, null);
        } else {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdActiveSession", "Unknown ad format for " + str2 + ": " + str, null, false, 12, null);
            return false;
        }
        this.f48087e.set(bVarA);
        return true;
    }

    public /* synthetic */ a(l lVar, String str, int i10, kotlin.jvm.internal.l lVar2) {
        this(lVar, (i10 & 2) != 0 ? null : str);
    }

    public final void a() {
        this.f48088f = true;
    }
}
