package com.moloco.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class IlrdRequest {

    public static final class ImpressionLevelRevenue extends GeneratedMessageLite<ImpressionLevelRevenue, a> implements b {
        private static final ImpressionLevelRevenue DEFAULT_INSTANCE;
        public static final int EVENT_ID_FIELD_NUMBER = 2;
        public static final int LEVELPLAY_FIELD_NUMBER = 4;
        public static final int MAX_FIELD_NUMBER = 3;
        private static volatile Parser<ImpressionLevelRevenue> PARSER = null;
        public static final int SESSION_ID_FIELD_NUMBER = 1;
        private Object platform_;
        private int platformCase_ = 0;
        private String sessionId_ = "";
        private String eventId_ = "";

        public enum PlatformCase {
            MAX(3),
            LEVELPLAY(4),
            PLATFORM_NOT_SET(0);

            private final int value;

            PlatformCase(int i10) {
                this.value = i10;
            }

            public static PlatformCase forNumber(int i10) {
                if (i10 == 0) {
                    return PLATFORM_NOT_SET;
                }
                if (i10 == 3) {
                    return MAX;
                }
                if (i10 != 4) {
                    return null;
                }
                return LEVELPLAY;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PlatformCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder implements b {
            public a clearEventId() {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).clearEventId();
                return this;
            }

            public a clearLevelplay() {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).o();
                return this;
            }

            public a clearMax() {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).p();
                return this;
            }

            public a clearPlatform() {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).clearPlatform();
                return this;
            }

            public a clearSessionId() {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).clearSessionId();
                return this;
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public String getEventId() {
                return ((ImpressionLevelRevenue) this.instance).getEventId();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public ByteString getEventIdBytes() {
                return ((ImpressionLevelRevenue) this.instance).getEventIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public LevelPlayImpression getLevelplay() {
                return ((ImpressionLevelRevenue) this.instance).getLevelplay();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public MaxImpression getMax() {
                return ((ImpressionLevelRevenue) this.instance).getMax();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public PlatformCase getPlatformCase() {
                return ((ImpressionLevelRevenue) this.instance).getPlatformCase();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public String getSessionId() {
                return ((ImpressionLevelRevenue) this.instance).getSessionId();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public ByteString getSessionIdBytes() {
                return ((ImpressionLevelRevenue) this.instance).getSessionIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public boolean hasLevelplay() {
                return ((ImpressionLevelRevenue) this.instance).hasLevelplay();
            }

            @Override // com.moloco.sdk.IlrdRequest.b
            public boolean hasMax() {
                return ((ImpressionLevelRevenue) this.instance).hasMax();
            }

            public a mergeLevelplay(LevelPlayImpression levelPlayImpression) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).q(levelPlayImpression);
                return this;
            }

            public a mergeMax(MaxImpression maxImpression) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).r(maxImpression);
                return this;
            }

            public a setEventId(String str) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).setEventId(str);
                return this;
            }

            public a setEventIdBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).setEventIdBytes(byteString);
                return this;
            }

            public a setLevelplay(LevelPlayImpression levelPlayImpression) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).s(levelPlayImpression);
                return this;
            }

            public a setMax(MaxImpression maxImpression) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).t(maxImpression);
                return this;
            }

            public a setSessionId(String str) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).setSessionId(str);
                return this;
            }

            public a setSessionIdBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).setSessionIdBytes(byteString);
                return this;
            }

            private a() {
                super(ImpressionLevelRevenue.DEFAULT_INSTANCE);
            }

            public a setLevelplay(LevelPlayImpression.a aVar) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).s((LevelPlayImpression) aVar.build());
                return this;
            }

            public a setMax(MaxImpression.a aVar) {
                copyOnWrite();
                ((ImpressionLevelRevenue) this.instance).t((MaxImpression) aVar.build());
                return this;
            }
        }

        static {
            ImpressionLevelRevenue impressionLevelRevenue = new ImpressionLevelRevenue();
            DEFAULT_INSTANCE = impressionLevelRevenue;
            GeneratedMessageLite.registerDefaultInstance(ImpressionLevelRevenue.class, impressionLevelRevenue);
        }

        private ImpressionLevelRevenue() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPlatform() {
            this.platformCase_ = 0;
            this.platform_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        public static ImpressionLevelRevenue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o() {
            if (this.platformCase_ == 4) {
                this.platformCase_ = 0;
                this.platform_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p() {
            if (this.platformCase_ == 3) {
                this.platformCase_ = 0;
                this.platform_ = null;
            }
        }

        public static ImpressionLevelRevenue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpressionLevelRevenue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ImpressionLevelRevenue> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(LevelPlayImpression levelPlayImpression) {
            levelPlayImpression.getClass();
            if (this.platformCase_ != 4 || this.platform_ == LevelPlayImpression.getDefaultInstance()) {
                this.platform_ = levelPlayImpression;
            } else {
                this.platform_ = ((LevelPlayImpression.a) LevelPlayImpression.newBuilder((LevelPlayImpression) this.platform_).mergeFrom(levelPlayImpression)).buildPartial();
            }
            this.platformCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(MaxImpression maxImpression) {
            maxImpression.getClass();
            if (this.platformCase_ != 3 || this.platform_ == MaxImpression.getDefaultInstance()) {
                this.platform_ = maxImpression;
            } else {
                this.platform_ = ((MaxImpression.a) MaxImpression.newBuilder((MaxImpression) this.platform_).mergeFrom(maxImpression)).buildPartial();
            }
            this.platformCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(LevelPlayImpression levelPlayImpression) {
            levelPlayImpression.getClass();
            this.platform_ = levelPlayImpression;
            this.platformCase_ = 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventId(String str) {
            str.getClass();
            this.eventId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEventIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.eventId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionId(String str) {
            str.getClass();
            this.sessionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSessionIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sessionId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(MaxImpression maxImpression) {
            maxImpression.getClass();
            this.platform_ = maxImpression;
            this.platformCase_ = 3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47557a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ImpressionLevelRevenue();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003<\u0000\u0004<\u0000", new Object[]{"platform_", "platformCase_", "sessionId_", "eventId_", MaxImpression.class, LevelPlayImpression.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ImpressionLevelRevenue> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (ImpressionLevelRevenue.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8(this.eventId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public LevelPlayImpression getLevelplay() {
            return this.platformCase_ == 4 ? (LevelPlayImpression) this.platform_ : LevelPlayImpression.getDefaultInstance();
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public MaxImpression getMax() {
            return this.platformCase_ == 3 ? (MaxImpression) this.platform_ : MaxImpression.getDefaultInstance();
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public PlatformCase getPlatformCase() {
            return PlatformCase.forNumber(this.platformCase_);
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public boolean hasLevelplay() {
            return this.platformCase_ == 4;
        }

        @Override // com.moloco.sdk.IlrdRequest.b
        public boolean hasMax() {
            return this.platformCase_ == 3;
        }

        public static a newBuilder(ImpressionLevelRevenue impressionLevelRevenue) {
            return DEFAULT_INSTANCE.createBuilder(impressionLevelRevenue);
        }

        public static ImpressionLevelRevenue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpressionLevelRevenue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ImpressionLevelRevenue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ImpressionLevelRevenue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ImpressionLevelRevenue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ImpressionLevelRevenue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ImpressionLevelRevenue parseFrom(InputStream inputStream) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpressionLevelRevenue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpressionLevelRevenue parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ImpressionLevelRevenue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionLevelRevenue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class ImpressionRevenueRequest extends GeneratedMessageLite<ImpressionRevenueRequest, a> implements c {
        private static final ImpressionRevenueRequest DEFAULT_INSTANCE;
        public static final int DEVICE_ID_FIELD_NUMBER = 1;
        public static final int EVENTS_FIELD_NUMBER = 6;
        public static final int IDFV_FIELD_NUMBER = 2;
        public static final int OS_FIELD_NUMBER = 3;
        private static volatile Parser<ImpressionRevenueRequest> PARSER = null;
        public static final int PUBLISHER_APP_ID_FIELD_NUMBER = 5;
        public static final int PUBLISHER_ID_FIELD_NUMBER = 4;
        private String deviceId_ = "";
        private String idfv_ = "";
        private String os_ = "";
        private String publisherId_ = "";
        private String publisherAppId_ = "";
        private Internal.ProtobufList<ImpressionLevelRevenue> events_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.Builder implements c {
            public a addAllEvents(Iterable<? extends ImpressionLevelRevenue> iterable) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).w(iterable);
                return this;
            }

            public a addEvents(ImpressionLevelRevenue impressionLevelRevenue) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).y(impressionLevelRevenue);
                return this;
            }

            public a clearDeviceId() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).z();
                return this;
            }

            public a clearEvents() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).A();
                return this;
            }

            public a clearIdfv() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).clearIdfv();
                return this;
            }

            public a clearOs() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).clearOs();
                return this;
            }

            public a clearPublisherAppId() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).B();
                return this;
            }

            public a clearPublisherId() {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).C();
                return this;
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public String getDeviceId() {
                return ((ImpressionRevenueRequest) this.instance).getDeviceId();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ByteString getDeviceIdBytes() {
                return ((ImpressionRevenueRequest) this.instance).getDeviceIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ImpressionLevelRevenue getEvents(int i10) {
                return ((ImpressionRevenueRequest) this.instance).getEvents(i10);
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public int getEventsCount() {
                return ((ImpressionRevenueRequest) this.instance).getEventsCount();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public List<ImpressionLevelRevenue> getEventsList() {
                return Collections.unmodifiableList(((ImpressionRevenueRequest) this.instance).getEventsList());
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public String getIdfv() {
                return ((ImpressionRevenueRequest) this.instance).getIdfv();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ByteString getIdfvBytes() {
                return ((ImpressionRevenueRequest) this.instance).getIdfvBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public String getOs() {
                return ((ImpressionRevenueRequest) this.instance).getOs();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ByteString getOsBytes() {
                return ((ImpressionRevenueRequest) this.instance).getOsBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public String getPublisherAppId() {
                return ((ImpressionRevenueRequest) this.instance).getPublisherAppId();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ByteString getPublisherAppIdBytes() {
                return ((ImpressionRevenueRequest) this.instance).getPublisherAppIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public String getPublisherId() {
                return ((ImpressionRevenueRequest) this.instance).getPublisherId();
            }

            @Override // com.moloco.sdk.IlrdRequest.c
            public ByteString getPublisherIdBytes() {
                return ((ImpressionRevenueRequest) this.instance).getPublisherIdBytes();
            }

            public a removeEvents(int i10) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).E(i10);
                return this;
            }

            public a setDeviceId(String str) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).F(str);
                return this;
            }

            public a setDeviceIdBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).G(byteString);
                return this;
            }

            public a setEvents(int i10, ImpressionLevelRevenue impressionLevelRevenue) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).H(i10, impressionLevelRevenue);
                return this;
            }

            public a setIdfv(String str) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).I(str);
                return this;
            }

            public a setIdfvBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).J(byteString);
                return this;
            }

            public a setOs(String str) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).setOs(str);
                return this;
            }

            public a setOsBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).setOsBytes(byteString);
                return this;
            }

            public a setPublisherAppId(String str) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).K(str);
                return this;
            }

            public a setPublisherAppIdBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).L(byteString);
                return this;
            }

            public a setPublisherId(String str) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).M(str);
                return this;
            }

            public a setPublisherIdBytes(ByteString byteString) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).N(byteString);
                return this;
            }

            private a() {
                super(ImpressionRevenueRequest.DEFAULT_INSTANCE);
            }

            public a addEvents(int i10, ImpressionLevelRevenue impressionLevelRevenue) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).x(i10, impressionLevelRevenue);
                return this;
            }

            public a setEvents(int i10, ImpressionLevelRevenue.a aVar) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).H(i10, (ImpressionLevelRevenue) aVar.build());
                return this;
            }

            public a addEvents(ImpressionLevelRevenue.a aVar) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).y((ImpressionLevelRevenue) aVar.build());
                return this;
            }

            public a addEvents(int i10, ImpressionLevelRevenue.a aVar) {
                copyOnWrite();
                ((ImpressionRevenueRequest) this.instance).x(i10, (ImpressionLevelRevenue) aVar.build());
                return this;
            }
        }

        static {
            ImpressionRevenueRequest impressionRevenueRequest = new ImpressionRevenueRequest();
            DEFAULT_INSTANCE = impressionRevenueRequest;
            GeneratedMessageLite.registerDefaultInstance(ImpressionRevenueRequest.class, impressionRevenueRequest);
        }

        private ImpressionRevenueRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A() {
            this.events_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B() {
            this.publisherAppId_ = getDefaultInstance().getPublisherAppId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C() {
            this.publisherId_ = getDefaultInstance().getPublisherId();
        }

        private void D() {
            Internal.ProtobufList<ImpressionLevelRevenue> protobufList = this.events_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.events_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(int i10) {
            D();
            this.events_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(String str) {
            str.getClass();
            this.deviceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void H(int i10, ImpressionLevelRevenue impressionLevelRevenue) {
            impressionLevelRevenue.getClass();
            D();
            this.events_.set(i10, impressionLevelRevenue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I(String str) {
            str.getClass();
            this.idfv_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.idfv_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K(String str) {
            str.getClass();
            this.publisherAppId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void L(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.publisherAppId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void M(String str) {
            str.getClass();
            this.publisherId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void N(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.publisherId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIdfv() {
            this.idfv_ = getDefaultInstance().getIdfv();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        public static ImpressionRevenueRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ImpressionRevenueRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpressionRevenueRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ImpressionRevenueRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOs(String str) {
            str.getClass();
            this.os_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.os_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(Iterable iterable) {
            D();
            AbstractMessageLite.addAll(iterable, (List) this.events_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(int i10, ImpressionLevelRevenue impressionLevelRevenue) {
            impressionLevelRevenue.getClass();
            D();
            this.events_.add(i10, impressionLevelRevenue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(ImpressionLevelRevenue impressionLevelRevenue) {
            impressionLevelRevenue.getClass();
            D();
            this.events_.add(impressionLevelRevenue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z() {
            this.deviceId_ = getDefaultInstance().getDeviceId();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47557a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ImpressionRevenueRequest();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"deviceId_", "idfv_", "os_", "publisherId_", "publisherAppId_", "events_", ImpressionLevelRevenue.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ImpressionRevenueRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (ImpressionRevenueRequest.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public String getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ByteString getDeviceIdBytes() {
            return ByteString.copyFromUtf8(this.deviceId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ImpressionLevelRevenue getEvents(int i10) {
            return this.events_.get(i10);
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public int getEventsCount() {
            return this.events_.size();
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public List<ImpressionLevelRevenue> getEventsList() {
            return this.events_;
        }

        public b getEventsOrBuilder(int i10) {
            return this.events_.get(i10);
        }

        public List<? extends b> getEventsOrBuilderList() {
            return this.events_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public String getIdfv() {
            return this.idfv_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ByteString getIdfvBytes() {
            return ByteString.copyFromUtf8(this.idfv_);
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public String getOs() {
            return this.os_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8(this.os_);
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public String getPublisherAppId() {
            return this.publisherAppId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ByteString getPublisherAppIdBytes() {
            return ByteString.copyFromUtf8(this.publisherAppId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public String getPublisherId() {
            return this.publisherId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.c
        public ByteString getPublisherIdBytes() {
            return ByteString.copyFromUtf8(this.publisherId_);
        }

        public static a newBuilder(ImpressionRevenueRequest impressionRevenueRequest) {
            return DEFAULT_INSTANCE.createBuilder(impressionRevenueRequest);
        }

        public static ImpressionRevenueRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpressionRevenueRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ImpressionRevenueRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ImpressionRevenueRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ImpressionRevenueRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ImpressionRevenueRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ImpressionRevenueRequest parseFrom(InputStream inputStream) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpressionRevenueRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpressionRevenueRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ImpressionRevenueRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpressionRevenueRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class LevelPlayImpression extends GeneratedMessageLite<LevelPlayImpression, a> implements d {
        public static final int AB_FIELD_NUMBER = 10;
        public static final int AD_FORMAT_FIELD_NUMBER = 2;
        public static final int AUCTION_ID_FIELD_NUMBER = 1;
        public static final int COUNTRY_CODE_FIELD_NUMBER = 6;
        public static final int CREATIVE_ID_FIELD_NUMBER = 14;
        private static final LevelPlayImpression DEFAULT_INSTANCE;
        public static final int ENCRYPTED_CPM_FIELD_NUMBER = 13;
        public static final int INSTANCE_ID_FIELD_NUMBER = 5;
        public static final int INSTANCE_NAME_FIELD_NUMBER = 4;
        public static final int LIFETIME_REVENUE_FIELD_NUMBER = 12;
        public static final int NETWORK_NAME_FIELD_NUMBER = 3;
        private static volatile Parser<LevelPlayImpression> PARSER = null;
        public static final int PLACEMENT_FIELD_NUMBER = 7;
        public static final int PRECISION_FIELD_NUMBER = 9;
        public static final int REVENUE_FIELD_NUMBER = 8;
        public static final int SEGMENT_NAME_FIELD_NUMBER = 11;
        private double lifetimeRevenue_;
        private double revenue_;
        private String auctionId_ = "";
        private String adFormat_ = "";
        private String networkName_ = "";
        private String instanceName_ = "";
        private String instanceId_ = "";
        private String countryCode_ = "";
        private String placement_ = "";
        private String precision_ = "";
        private String ab_ = "";
        private String segmentName_ = "";
        private String encryptedCpm_ = "";
        private String creativeId_ = "";

        public static final class a extends GeneratedMessageLite.Builder implements d {
            public a clearAb() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).P();
                return this;
            }

            public a clearAdFormat() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).clearAdFormat();
                return this;
            }

            public a clearAuctionId() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).Q();
                return this;
            }

            public a clearCountryCode() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).R();
                return this;
            }

            public a clearCreativeId() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).clearCreativeId();
                return this;
            }

            public a clearEncryptedCpm() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).S();
                return this;
            }

            public a clearInstanceId() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).T();
                return this;
            }

            public a clearInstanceName() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).U();
                return this;
            }

            public a clearLifetimeRevenue() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).V();
                return this;
            }

            public a clearNetworkName() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).W();
                return this;
            }

            public a clearPlacement() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).X();
                return this;
            }

            public a clearPrecision() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).Y();
                return this;
            }

            public a clearRevenue() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).Z();
                return this;
            }

            public a clearSegmentName() {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).a0();
                return this;
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getAb() {
                return ((LevelPlayImpression) this.instance).getAb();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getAbBytes() {
                return ((LevelPlayImpression) this.instance).getAbBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getAdFormat() {
                return ((LevelPlayImpression) this.instance).getAdFormat();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getAdFormatBytes() {
                return ((LevelPlayImpression) this.instance).getAdFormatBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getAuctionId() {
                return ((LevelPlayImpression) this.instance).getAuctionId();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getAuctionIdBytes() {
                return ((LevelPlayImpression) this.instance).getAuctionIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getCountryCode() {
                return ((LevelPlayImpression) this.instance).getCountryCode();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getCountryCodeBytes() {
                return ((LevelPlayImpression) this.instance).getCountryCodeBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getCreativeId() {
                return ((LevelPlayImpression) this.instance).getCreativeId();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getCreativeIdBytes() {
                return ((LevelPlayImpression) this.instance).getCreativeIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getEncryptedCpm() {
                return ((LevelPlayImpression) this.instance).getEncryptedCpm();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getEncryptedCpmBytes() {
                return ((LevelPlayImpression) this.instance).getEncryptedCpmBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getInstanceId() {
                return ((LevelPlayImpression) this.instance).getInstanceId();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getInstanceIdBytes() {
                return ((LevelPlayImpression) this.instance).getInstanceIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getInstanceName() {
                return ((LevelPlayImpression) this.instance).getInstanceName();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getInstanceNameBytes() {
                return ((LevelPlayImpression) this.instance).getInstanceNameBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public double getLifetimeRevenue() {
                return ((LevelPlayImpression) this.instance).getLifetimeRevenue();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getNetworkName() {
                return ((LevelPlayImpression) this.instance).getNetworkName();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getNetworkNameBytes() {
                return ((LevelPlayImpression) this.instance).getNetworkNameBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getPlacement() {
                return ((LevelPlayImpression) this.instance).getPlacement();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getPlacementBytes() {
                return ((LevelPlayImpression) this.instance).getPlacementBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getPrecision() {
                return ((LevelPlayImpression) this.instance).getPrecision();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getPrecisionBytes() {
                return ((LevelPlayImpression) this.instance).getPrecisionBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public double getRevenue() {
                return ((LevelPlayImpression) this.instance).getRevenue();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public String getSegmentName() {
                return ((LevelPlayImpression) this.instance).getSegmentName();
            }

            @Override // com.moloco.sdk.IlrdRequest.d
            public ByteString getSegmentNameBytes() {
                return ((LevelPlayImpression) this.instance).getSegmentNameBytes();
            }

            public a setAb(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).b0(str);
                return this;
            }

            public a setAbBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).c0(byteString);
                return this;
            }

            public a setAdFormat(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).d0(str);
                return this;
            }

            public a setAdFormatBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).e0(byteString);
                return this;
            }

            public a setAuctionId(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).f0(str);
                return this;
            }

            public a setAuctionIdBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).g0(byteString);
                return this;
            }

            public a setCountryCode(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).h0(str);
                return this;
            }

            public a setCountryCodeBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).i0(byteString);
                return this;
            }

            public a setCreativeId(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).setCreativeId(str);
                return this;
            }

            public a setCreativeIdBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).setCreativeIdBytes(byteString);
                return this;
            }

            public a setEncryptedCpm(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).j0(str);
                return this;
            }

            public a setEncryptedCpmBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).k0(byteString);
                return this;
            }

            public a setInstanceId(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).l0(str);
                return this;
            }

            public a setInstanceIdBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).m0(byteString);
                return this;
            }

            public a setInstanceName(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).n0(str);
                return this;
            }

            public a setInstanceNameBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).o0(byteString);
                return this;
            }

            public a setLifetimeRevenue(double d10) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).p0(d10);
                return this;
            }

            public a setNetworkName(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).q0(str);
                return this;
            }

            public a setNetworkNameBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).r0(byteString);
                return this;
            }

            public a setPlacement(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).s0(str);
                return this;
            }

            public a setPlacementBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).t0(byteString);
                return this;
            }

            public a setPrecision(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).u0(str);
                return this;
            }

            public a setPrecisionBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).v0(byteString);
                return this;
            }

            public a setRevenue(double d10) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).w0(d10);
                return this;
            }

            public a setSegmentName(String str) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).x0(str);
                return this;
            }

            public a setSegmentNameBytes(ByteString byteString) {
                copyOnWrite();
                ((LevelPlayImpression) this.instance).y0(byteString);
                return this;
            }

            private a() {
                super(LevelPlayImpression.DEFAULT_INSTANCE);
            }
        }

        static {
            LevelPlayImpression levelPlayImpression = new LevelPlayImpression();
            DEFAULT_INSTANCE = levelPlayImpression;
            GeneratedMessageLite.registerDefaultInstance(LevelPlayImpression.class, levelPlayImpression);
        }

        private LevelPlayImpression() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void P() {
            this.ab_ = getDefaultInstance().getAb();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q() {
            this.auctionId_ = getDefaultInstance().getAuctionId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R() {
            this.countryCode_ = getDefaultInstance().getCountryCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void S() {
            this.encryptedCpm_ = getDefaultInstance().getEncryptedCpm();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T() {
            this.instanceId_ = getDefaultInstance().getInstanceId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U() {
            this.instanceName_ = getDefaultInstance().getInstanceName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V() {
            this.lifetimeRevenue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W() {
            this.networkName_ = getDefaultInstance().getNetworkName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X() {
            this.placement_ = getDefaultInstance().getPlacement();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y() {
            this.precision_ = getDefaultInstance().getPrecision();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z() {
            this.revenue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0() {
            this.segmentName_ = getDefaultInstance().getSegmentName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b0(String str) {
            str.getClass();
            this.ab_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.ab_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdFormat() {
            this.adFormat_ = getDefaultInstance().getAdFormat();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d0(String str) {
            str.getClass();
            this.adFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adFormat_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f0(String str) {
            str.getClass();
            this.auctionId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.auctionId_ = byteString.toStringUtf8();
        }

        public static LevelPlayImpression getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h0(String str) {
            str.getClass();
            this.countryCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.countryCode_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j0(String str) {
            str.getClass();
            this.encryptedCpm_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.encryptedCpm_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l0(String str) {
            str.getClass();
            this.instanceId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.instanceId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n0(String str) {
            str.getClass();
            this.instanceName_ = str;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.instanceName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p0(double d10) {
            this.lifetimeRevenue_ = d10;
        }

        public static LevelPlayImpression parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LevelPlayImpression parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<LevelPlayImpression> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q0(String str) {
            str.getClass();
            this.networkName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.networkName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s0(String str) {
            str.getClass();
            this.placement_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeId(String str) {
            str.getClass();
            this.creativeId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCreativeIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.creativeId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.placement_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u0(String str) {
            str.getClass();
            this.precision_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.precision_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w0(double d10) {
            this.revenue_ = d10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x0(String str) {
            str.getClass();
            this.segmentName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.segmentName_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47557a[methodToInvoke.ordinal()]) {
                case 1:
                    return new LevelPlayImpression();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0000\tȈ\nȈ\u000bȈ\f\u0000\rȈ\u000eȈ", new Object[]{"auctionId_", "adFormat_", "networkName_", "instanceName_", "instanceId_", "countryCode_", "placement_", "revenue_", "precision_", "ab_", "segmentName_", "lifetimeRevenue_", "encryptedCpm_", "creativeId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LevelPlayImpression> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (LevelPlayImpression.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getAb() {
            return this.ab_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getAbBytes() {
            return ByteString.copyFromUtf8(this.ab_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getAdFormat() {
            return this.adFormat_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adFormat_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getAuctionId() {
            return this.auctionId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getAuctionIdBytes() {
            return ByteString.copyFromUtf8(this.auctionId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getCountryCode() {
            return this.countryCode_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getCountryCodeBytes() {
            return ByteString.copyFromUtf8(this.countryCode_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8(this.creativeId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getEncryptedCpm() {
            return this.encryptedCpm_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getEncryptedCpmBytes() {
            return ByteString.copyFromUtf8(this.encryptedCpm_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getInstanceId() {
            return this.instanceId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getInstanceIdBytes() {
            return ByteString.copyFromUtf8(this.instanceId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getInstanceName() {
            return this.instanceName_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getInstanceNameBytes() {
            return ByteString.copyFromUtf8(this.instanceName_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public double getLifetimeRevenue() {
            return this.lifetimeRevenue_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getNetworkName() {
            return this.networkName_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getNetworkNameBytes() {
            return ByteString.copyFromUtf8(this.networkName_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getPlacement() {
            return this.placement_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getPlacementBytes() {
            return ByteString.copyFromUtf8(this.placement_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getPrecision() {
            return this.precision_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getPrecisionBytes() {
            return ByteString.copyFromUtf8(this.precision_);
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public double getRevenue() {
            return this.revenue_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public String getSegmentName() {
            return this.segmentName_;
        }

        @Override // com.moloco.sdk.IlrdRequest.d
        public ByteString getSegmentNameBytes() {
            return ByteString.copyFromUtf8(this.segmentName_);
        }

        public static a newBuilder(LevelPlayImpression levelPlayImpression) {
            return DEFAULT_INSTANCE.createBuilder(levelPlayImpression);
        }

        public static LevelPlayImpression parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LevelPlayImpression parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LevelPlayImpression parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LevelPlayImpression parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LevelPlayImpression parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LevelPlayImpression parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LevelPlayImpression parseFrom(InputStream inputStream) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LevelPlayImpression parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LevelPlayImpression parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LevelPlayImpression parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LevelPlayImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class MaxImpression extends GeneratedMessageLite<MaxImpression, a> implements e {
        public static final int AD_FORMAT_FIELD_NUMBER = 1;
        public static final int COUNTRY_CODE_FIELD_NUMBER = 2;
        private static final MaxImpression DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 3;
        public static final int MAX_AD_UNIT_ID_FIELD_NUMBER = 4;
        public static final int NETWORK_NAME_FIELD_NUMBER = 5;
        private static volatile Parser<MaxImpression> PARSER = null;
        public static final int REVENUE_FIELD_NUMBER = 6;
        public static final int THIRD_PARTY_AD_PLACEMENT_ID_FIELD_NUMBER = 7;
        public static final int USER_SEGMENT_FIELD_NUMBER = 8;
        private double revenue_;
        private String adFormat_ = "";
        private String countryCode_ = "";
        private String id_ = "";
        private String maxAdUnitId_ = "";
        private String networkName_ = "";
        private String thirdPartyAdPlacementId_ = "";
        private String userSegment_ = "";

        public static final class a extends GeneratedMessageLite.Builder implements e {
            public a clearAdFormat() {
                copyOnWrite();
                ((MaxImpression) this.instance).clearAdFormat();
                return this;
            }

            public a clearCountryCode() {
                copyOnWrite();
                ((MaxImpression) this.instance).y();
                return this;
            }

            public a clearId() {
                copyOnWrite();
                ((MaxImpression) this.instance).z();
                return this;
            }

            public a clearMaxAdUnitId() {
                copyOnWrite();
                ((MaxImpression) this.instance).A();
                return this;
            }

            public a clearNetworkName() {
                copyOnWrite();
                ((MaxImpression) this.instance).B();
                return this;
            }

            public a clearRevenue() {
                copyOnWrite();
                ((MaxImpression) this.instance).C();
                return this;
            }

            public a clearThirdPartyAdPlacementId() {
                copyOnWrite();
                ((MaxImpression) this.instance).D();
                return this;
            }

            public a clearUserSegment() {
                copyOnWrite();
                ((MaxImpression) this.instance).E();
                return this;
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getAdFormat() {
                return ((MaxImpression) this.instance).getAdFormat();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getAdFormatBytes() {
                return ((MaxImpression) this.instance).getAdFormatBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getCountryCode() {
                return ((MaxImpression) this.instance).getCountryCode();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getCountryCodeBytes() {
                return ((MaxImpression) this.instance).getCountryCodeBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getId() {
                return ((MaxImpression) this.instance).getId();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getIdBytes() {
                return ((MaxImpression) this.instance).getIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getMaxAdUnitId() {
                return ((MaxImpression) this.instance).getMaxAdUnitId();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getMaxAdUnitIdBytes() {
                return ((MaxImpression) this.instance).getMaxAdUnitIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getNetworkName() {
                return ((MaxImpression) this.instance).getNetworkName();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getNetworkNameBytes() {
                return ((MaxImpression) this.instance).getNetworkNameBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public double getRevenue() {
                return ((MaxImpression) this.instance).getRevenue();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getThirdPartyAdPlacementId() {
                return ((MaxImpression) this.instance).getThirdPartyAdPlacementId();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getThirdPartyAdPlacementIdBytes() {
                return ((MaxImpression) this.instance).getThirdPartyAdPlacementIdBytes();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public String getUserSegment() {
                return ((MaxImpression) this.instance).getUserSegment();
            }

            @Override // com.moloco.sdk.IlrdRequest.e
            public ByteString getUserSegmentBytes() {
                return ((MaxImpression) this.instance).getUserSegmentBytes();
            }

            public a setAdFormat(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).F(str);
                return this;
            }

            public a setAdFormatBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).G(byteString);
                return this;
            }

            public a setCountryCode(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).H(str);
                return this;
            }

            public a setCountryCodeBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).I(byteString);
                return this;
            }

            public a setId(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).J(str);
                return this;
            }

            public a setIdBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).K(byteString);
                return this;
            }

            public a setMaxAdUnitId(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).L(str);
                return this;
            }

            public a setMaxAdUnitIdBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).M(byteString);
                return this;
            }

            public a setNetworkName(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).N(str);
                return this;
            }

            public a setNetworkNameBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).O(byteString);
                return this;
            }

            public a setRevenue(double d10) {
                copyOnWrite();
                ((MaxImpression) this.instance).P(d10);
                return this;
            }

            public a setThirdPartyAdPlacementId(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).Q(str);
                return this;
            }

            public a setThirdPartyAdPlacementIdBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).R(byteString);
                return this;
            }

            public a setUserSegment(String str) {
                copyOnWrite();
                ((MaxImpression) this.instance).S(str);
                return this;
            }

            public a setUserSegmentBytes(ByteString byteString) {
                copyOnWrite();
                ((MaxImpression) this.instance).T(byteString);
                return this;
            }

            private a() {
                super(MaxImpression.DEFAULT_INSTANCE);
            }
        }

        static {
            MaxImpression maxImpression = new MaxImpression();
            DEFAULT_INSTANCE = maxImpression;
            GeneratedMessageLite.registerDefaultInstance(MaxImpression.class, maxImpression);
        }

        private MaxImpression() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A() {
            this.maxAdUnitId_ = getDefaultInstance().getMaxAdUnitId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B() {
            this.networkName_ = getDefaultInstance().getNetworkName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C() {
            this.revenue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D() {
            this.thirdPartyAdPlacementId_ = getDefaultInstance().getThirdPartyAdPlacementId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E() {
            this.userSegment_ = getDefaultInstance().getUserSegment();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(String str) {
            str.getClass();
            this.adFormat_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adFormat_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void H(String str) {
            str.getClass();
            this.countryCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.countryCode_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J(String str) {
            str.getClass();
            this.id_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.id_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void L(String str) {
            str.getClass();
            this.maxAdUnitId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void M(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.maxAdUnitId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void N(String str) {
            str.getClass();
            this.networkName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void O(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.networkName_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void P(double d10) {
            this.revenue_ = d10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q(String str) {
            str.getClass();
            this.thirdPartyAdPlacementId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.thirdPartyAdPlacementId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void S(String str) {
            str.getClass();
            this.userSegment_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.userSegment_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdFormat() {
            this.adFormat_ = getDefaultInstance().getAdFormat();
        }

        public static MaxImpression getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MaxImpression parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MaxImpression parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<MaxImpression> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y() {
            this.countryCode_ = getDefaultInstance().getCountryCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z() {
            this.id_ = getDefaultInstance().getId();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47557a[methodToInvoke.ordinal()]) {
                case 1:
                    return new MaxImpression();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0000\u0007Ȉ\bȈ", new Object[]{"adFormat_", "countryCode_", "id_", "maxAdUnitId_", "networkName_", "revenue_", "thirdPartyAdPlacementId_", "userSegment_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MaxImpression> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (MaxImpression.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getAdFormat() {
            return this.adFormat_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adFormat_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getCountryCode() {
            return this.countryCode_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getCountryCodeBytes() {
            return ByteString.copyFromUtf8(this.countryCode_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getId() {
            return this.id_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getIdBytes() {
            return ByteString.copyFromUtf8(this.id_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getMaxAdUnitId() {
            return this.maxAdUnitId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getMaxAdUnitIdBytes() {
            return ByteString.copyFromUtf8(this.maxAdUnitId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getNetworkName() {
            return this.networkName_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getNetworkNameBytes() {
            return ByteString.copyFromUtf8(this.networkName_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public double getRevenue() {
            return this.revenue_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getThirdPartyAdPlacementId() {
            return this.thirdPartyAdPlacementId_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getThirdPartyAdPlacementIdBytes() {
            return ByteString.copyFromUtf8(this.thirdPartyAdPlacementId_);
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public String getUserSegment() {
            return this.userSegment_;
        }

        @Override // com.moloco.sdk.IlrdRequest.e
        public ByteString getUserSegmentBytes() {
            return ByteString.copyFromUtf8(this.userSegment_);
        }

        public static a newBuilder(MaxImpression maxImpression) {
            return DEFAULT_INSTANCE.createBuilder(maxImpression);
        }

        public static MaxImpression parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MaxImpression parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static MaxImpression parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static MaxImpression parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static MaxImpression parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MaxImpression parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static MaxImpression parseFrom(InputStream inputStream) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MaxImpression parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static MaxImpression parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static MaxImpression parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MaxImpression) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47557a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f47557a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47557a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b extends MessageLiteOrBuilder {
        String getEventId();

        ByteString getEventIdBytes();

        LevelPlayImpression getLevelplay();

        MaxImpression getMax();

        ImpressionLevelRevenue.PlatformCase getPlatformCase();

        String getSessionId();

        ByteString getSessionIdBytes();

        boolean hasLevelplay();

        boolean hasMax();
    }

    public interface c extends MessageLiteOrBuilder {
        String getDeviceId();

        ByteString getDeviceIdBytes();

        ImpressionLevelRevenue getEvents(int i10);

        int getEventsCount();

        List<ImpressionLevelRevenue> getEventsList();

        String getIdfv();

        ByteString getIdfvBytes();

        String getOs();

        ByteString getOsBytes();

        String getPublisherAppId();

        ByteString getPublisherAppIdBytes();

        String getPublisherId();

        ByteString getPublisherIdBytes();
    }

    public interface d extends MessageLiteOrBuilder {
        String getAb();

        ByteString getAbBytes();

        String getAdFormat();

        ByteString getAdFormatBytes();

        String getAuctionId();

        ByteString getAuctionIdBytes();

        String getCountryCode();

        ByteString getCountryCodeBytes();

        String getCreativeId();

        ByteString getCreativeIdBytes();

        String getEncryptedCpm();

        ByteString getEncryptedCpmBytes();

        String getInstanceId();

        ByteString getInstanceIdBytes();

        String getInstanceName();

        ByteString getInstanceNameBytes();

        double getLifetimeRevenue();

        String getNetworkName();

        ByteString getNetworkNameBytes();

        String getPlacement();

        ByteString getPlacementBytes();

        String getPrecision();

        ByteString getPrecisionBytes();

        double getRevenue();

        String getSegmentName();

        ByteString getSegmentNameBytes();
    }

    public interface e extends MessageLiteOrBuilder {
        String getAdFormat();

        ByteString getAdFormatBytes();

        String getCountryCode();

        ByteString getCountryCodeBytes();

        String getId();

        ByteString getIdBytes();

        String getMaxAdUnitId();

        ByteString getMaxAdUnitIdBytes();

        String getNetworkName();

        ByteString getNetworkNameBytes();

        double getRevenue();

        String getThirdPartyAdPlacementId();

        ByteString getThirdPartyAdPlacementIdBytes();

        String getUserSegment();

        ByteString getUserSegmentBytes();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
