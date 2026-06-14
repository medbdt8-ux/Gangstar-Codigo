package com.vungle.ads.internal.signals;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.vungle.ads.internal.model.UnclosedAd;
import com.vungle.ads.internal.signals.SignaledAd;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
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
import kotlinx.serialization.internal.c;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@n
public final class SessionData {

    @NotNull
    public static final b Companion = new b(null);
    private int httpProxyEnabled;
    private int isDevice;
    private int isVPNConnected;
    private int overlayGranted;
    private int sensorCount;
    private final int sessionCount;
    private long sessionCreationTime;
    private int sessionDepthCounter;
    private long sessionDuration;

    @NotNull
    private final String sessionId;

    @NotNull
    private List<SignaledAd> signaledAd;

    @NotNull
    private List<UnclosedAd> unclosedAd;

    public static final class a implements GeneratedSerializer {

        @NotNull
        public static final a INSTANCE;
        public static final /* synthetic */ SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SessionData", aVar, 12);
            pluginGeneratedSerialDescriptor.addElement("103", false);
            pluginGeneratedSerialDescriptor.addElement(StatisticData.ERROR_CODE_IO_ERROR, true);
            pluginGeneratedSerialDescriptor.addElement(StatisticData.ERROR_CODE_NOT_FOUND, true);
            pluginGeneratedSerialDescriptor.addElement("106", true);
            pluginGeneratedSerialDescriptor.addElement("102", true);
            pluginGeneratedSerialDescriptor.addElement("104", true);
            pluginGeneratedSerialDescriptor.addElement("105", true);
            pluginGeneratedSerialDescriptor.addElement("112", true);
            pluginGeneratedSerialDescriptor.addElement("113", true);
            pluginGeneratedSerialDescriptor.addElement("114", true);
            pluginGeneratedSerialDescriptor.addElement("115", true);
            pluginGeneratedSerialDescriptor.addElement("116", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] childSerializers() {
            c cVar = new c(SignaledAd.a.INSTANCE);
            c cVar2 = new c(UnclosedAd.a.INSTANCE);
            o0 o0Var = o0.f79366a;
            y0 y0Var = y0.f79425a;
            return new KSerializer[]{o0Var, d2.f79301a, y0Var, cVar, y0Var, o0Var, cVar2, o0Var, o0Var, o0Var, o0Var, o0Var};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public SessionData deserialize(@NotNull Decoder decoder) {
            int i10;
            Object objDecodeSerializableElement;
            Object objDecodeSerializableElement2;
            int i11;
            int iDecodeIntElement;
            int i12;
            int i13;
            int i14;
            int i15;
            int iDecodeIntElement2;
            long j10;
            String str;
            long j11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
            int i16 = 0;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 0);
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(descriptor2, 2);
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, new c(SignaledAd.a.INSTANCE), null);
                long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(descriptor2, 4);
                int iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 6, new c(UnclosedAd.a.INSTANCE), null);
                int iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 7);
                int iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 8);
                int iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 9);
                i10 = iDecodeIntElement3;
                iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 10);
                i12 = iDecodeIntElement7;
                i13 = iDecodeIntElement5;
                i14 = iDecodeIntElement6;
                i15 = iDecodeIntElement4;
                iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 11);
                j10 = jDecodeLongElement2;
                str = strDecodeStringElement;
                i11 = 4095;
                j11 = jDecodeLongElement;
            } else {
                int i17 = 11;
                boolean z10 = true;
                int iDecodeIntElement8 = 0;
                int iDecodeIntElement9 = 0;
                int iDecodeIntElement10 = 0;
                int iDecodeIntElement11 = 0;
                Object objDecodeSerializableElement3 = null;
                Object objDecodeSerializableElement4 = null;
                String strDecodeStringElement2 = null;
                long jDecodeLongElement3 = 0;
                long jDecodeLongElement4 = 0;
                int iDecodeIntElement12 = 0;
                int iDecodeIntElement13 = 0;
                int iDecodeIntElement14 = 0;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i17 = 11;
                            break;
                        case 0:
                            i16 |= 1;
                            iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 0);
                            i17 = 11;
                            break;
                        case 1:
                            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                            i16 |= 2;
                            i17 = 11;
                            break;
                        case 2:
                            jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(descriptor2, 2);
                            i16 |= 4;
                            i17 = 11;
                            break;
                        case 3:
                            objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, new c(SignaledAd.a.INSTANCE), objDecodeSerializableElement4);
                            i16 |= 8;
                            i17 = 11;
                            break;
                        case 4:
                            jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(descriptor2, 4);
                            i16 |= 16;
                            i17 = 11;
                            break;
                        case 5:
                            iDecodeIntElement10 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                            i16 |= 32;
                            i17 = 11;
                            break;
                        case 6:
                            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 6, new c(UnclosedAd.a.INSTANCE), objDecodeSerializableElement3);
                            i16 |= 64;
                            i17 = 11;
                            break;
                        case 7:
                            iDecodeIntElement14 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 7);
                            i16 |= 128;
                            break;
                        case 8:
                            iDecodeIntElement9 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 8);
                            i16 |= 256;
                            break;
                        case 9:
                            iDecodeIntElement13 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 9);
                            i16 |= 512;
                            break;
                        case 10:
                            iDecodeIntElement12 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 10);
                            i16 |= 1024;
                            break;
                        case 11:
                            iDecodeIntElement11 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, i17);
                            i16 |= 2048;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = iDecodeIntElement8;
                objDecodeSerializableElement = objDecodeSerializableElement3;
                objDecodeSerializableElement2 = objDecodeSerializableElement4;
                i11 = i16;
                iDecodeIntElement = iDecodeIntElement12;
                i12 = iDecodeIntElement13;
                i13 = iDecodeIntElement14;
                i14 = iDecodeIntElement9;
                i15 = iDecodeIntElement10;
                iDecodeIntElement2 = iDecodeIntElement11;
                j10 = jDecodeLongElement3;
                str = strDecodeStringElement2;
                j11 = jDecodeLongElement4;
            }
            compositeDecoderBeginStructure.endStructure(descriptor2);
            return new SessionData(i11, i10, str, j11, (List) objDecodeSerializableElement2, j10, i15, (List) objDecodeSerializableElement, i13, i14, i12, iDecodeIntElement, iDecodeIntElement2, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public void serialize(@NotNull Encoder encoder, @NotNull SessionData value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
            SessionData.write$Self(value, compositeEncoderBeginStructure, descriptor2);
            compositeEncoderBeginStructure.endStructure(descriptor2);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private b() {
        }
    }

    public SessionData(int i10) {
        this.sessionCount = i10;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.sessionId = string;
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
        this.signaledAd = new ArrayList();
        this.unclosedAd = new ArrayList();
    }

    public static /* synthetic */ SessionData copy$default(SessionData sessionData, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = sessionData.sessionCount;
        }
        return sessionData.copy(i10);
    }

    public static /* synthetic */ void getHttpProxyEnabled$annotations() {
    }

    public static /* synthetic */ void getOverlayGranted$annotations() {
    }

    public static /* synthetic */ void getSensorCount$annotations() {
    }

    public static /* synthetic */ void getSessionCount$annotations() {
    }

    public static /* synthetic */ void getSessionCreationTime$annotations() {
    }

    public static /* synthetic */ void getSessionDepthCounter$annotations() {
    }

    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public static /* synthetic */ void getSignaledAd$annotations() {
    }

    public static /* synthetic */ void getUnclosedAd$annotations() {
    }

    public static /* synthetic */ void isDevice$annotations() {
    }

    public static /* synthetic */ void isVPNConnected$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void write$Self(@org.jetbrains.annotations.NotNull com.vungle.ads.internal.signals.SessionData r7, @org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.CompositeEncoder r8, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r9) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.signals.SessionData.write$Self(com.vungle.ads.internal.signals.SessionData, kotlinx.serialization.encoding.CompositeEncoder, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    public final int component1() {
        return this.sessionCount;
    }

    @NotNull
    public final SessionData copy(int i10) {
        return new SessionData(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SessionData) && this.sessionCount == ((SessionData) obj).sessionCount;
    }

    public final int getHttpProxyEnabled() {
        return this.httpProxyEnabled;
    }

    public final int getOverlayGranted() {
        return this.overlayGranted;
    }

    public final int getSensorCount() {
        return this.sensorCount;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionCreationTime() {
        return this.sessionCreationTime;
    }

    public final int getSessionDepthCounter() {
        return this.sessionDepthCounter;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final List<SignaledAd> getSignaledAd() {
        return this.signaledAd;
    }

    @NotNull
    public final List<UnclosedAd> getUnclosedAd() {
        return this.unclosedAd;
    }

    public int hashCode() {
        return Integer.hashCode(this.sessionCount);
    }

    public final int isDevice() {
        return this.isDevice;
    }

    public final int isVPNConnected() {
        return this.isVPNConnected;
    }

    public final void setDevice(int i10) {
        this.isDevice = i10;
    }

    public final void setHttpProxyEnabled(int i10) {
        this.httpProxyEnabled = i10;
    }

    public final void setOverlayGranted(int i10) {
        this.overlayGranted = i10;
    }

    public final void setSensorCount(int i10) {
        this.sensorCount = i10;
    }

    public final void setSessionCreationTime(long j10) {
        this.sessionCreationTime = j10;
    }

    public final void setSessionDepthCounter(int i10) {
        this.sessionDepthCounter = i10;
    }

    public final void setSessionDuration(long j10) {
        this.sessionDuration = j10;
    }

    public final void setSignaledAd(@NotNull List<SignaledAd> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.signaledAd = list;
    }

    public final void setUnclosedAd(@NotNull List<UnclosedAd> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unclosedAd = list;
    }

    public final void setVPNConnected(int i10) {
        this.isVPNConnected = i10;
    }

    @NotNull
    public String toString() {
        return "SessionData(sessionCount=" + this.sessionCount + ')';
    }

    public /* synthetic */ SessionData(int i10, int i11, String str, long j10, List list, long j11, int i12, List list2, int i13, int i14, int i15, int i16, int i17, z1 z1Var) {
        String string;
        if (1 != (i10 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 1, a.INSTANCE.getDescriptor());
        }
        this.sessionCount = i11;
        if ((i10 & 2) == 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        } else {
            string = str;
        }
        this.sessionId = string;
        this.sessionCreationTime = (i10 & 4) == 0 ? System.currentTimeMillis() / 1000 : j10;
        this.signaledAd = (i10 & 8) == 0 ? new ArrayList() : list;
        this.sessionDuration = (i10 & 16) == 0 ? 0L : j11;
        if ((i10 & 32) == 0) {
            this.sessionDepthCounter = 0;
        } else {
            this.sessionDepthCounter = i12;
        }
        this.unclosedAd = (i10 & 64) == 0 ? new ArrayList() : list2;
        if ((i10 & 128) == 0) {
            this.isDevice = 0;
        } else {
            this.isDevice = i13;
        }
        if ((i10 & 256) == 0) {
            this.isVPNConnected = 0;
        } else {
            this.isVPNConnected = i14;
        }
        if ((i10 & 512) == 0) {
            this.overlayGranted = 0;
        } else {
            this.overlayGranted = i15;
        }
        if ((i10 & 1024) == 0) {
            this.sensorCount = 0;
        } else {
            this.sensorCount = i16;
        }
        if ((i10 & 2048) == 0) {
            this.httpProxyEnabled = 0;
        } else {
            this.httpProxyEnabled = i17;
        }
    }
}
