package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class MessagingClientEvent {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final MessagingClientEvent f30056p = new Builder().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f30057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MessageType f30060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SDKPlatform f30061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f30062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f30066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f30067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Event f30068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f30069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f30070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f30071o;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f30072a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f30073b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f30074c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private MessageType f30075d = MessageType.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SDKPlatform f30076e = SDKPlatform.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f30077f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f30078g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f30079h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f30080i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f30081j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f30082k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Event f30083l = Event.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f30084m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f30085n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f30086o = "";

        Builder() {
        }

        public MessagingClientEvent build() {
            return new MessagingClientEvent(this.f30072a, this.f30073b, this.f30074c, this.f30075d, this.f30076e, this.f30077f, this.f30078g, this.f30079h, this.f30080i, this.f30081j, this.f30082k, this.f30083l, this.f30084m, this.f30085n, this.f30086o);
        }

        public Builder setAnalyticsLabel(String str) {
            this.f30084m = str;
            return this;
        }

        public Builder setBulkId(long j10) {
            this.f30082k = j10;
            return this;
        }

        public Builder setCampaignId(long j10) {
            this.f30085n = j10;
            return this;
        }

        public Builder setCollapseKey(String str) {
            this.f30078g = str;
            return this;
        }

        public Builder setComposerLabel(String str) {
            this.f30086o = str;
            return this;
        }

        public Builder setEvent(Event event) {
            this.f30083l = event;
            return this;
        }

        public Builder setInstanceId(String str) {
            this.f30074c = str;
            return this;
        }

        public Builder setMessageId(String str) {
            this.f30073b = str;
            return this;
        }

        public Builder setMessageType(MessageType messageType) {
            this.f30075d = messageType;
            return this;
        }

        public Builder setPackageName(String str) {
            this.f30077f = str;
            return this;
        }

        public Builder setPriority(int i10) {
            this.f30079h = i10;
            return this;
        }

        public Builder setProjectNumber(long j10) {
            this.f30072a = j10;
            return this;
        }

        public Builder setSdkPlatform(SDKPlatform sDKPlatform) {
            this.f30076e = sDKPlatform;
            return this;
        }

        public Builder setTopic(String str) {
            this.f30081j = str;
            return this;
        }

        public Builder setTtl(int i10) {
            this.f30080i = i10;
            return this;
        }
    }

    public enum Event implements ProtoEnum {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        Event(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public enum MessageType implements ProtoEnum {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        MessageType(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public enum SDKPlatform implements ProtoEnum {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        SDKPlatform(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    MessagingClientEvent(long j10, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i10, int i11, String str5, long j11, Event event, String str6, long j12, String str7) {
        this.f30057a = j10;
        this.f30058b = str;
        this.f30059c = str2;
        this.f30060d = messageType;
        this.f30061e = sDKPlatform;
        this.f30062f = str3;
        this.f30063g = str4;
        this.f30064h = i10;
        this.f30065i = i11;
        this.f30066j = str5;
        this.f30067k = j11;
        this.f30068l = event;
        this.f30069m = str6;
        this.f30070n = j12;
        this.f30071o = str7;
    }

    public static MessagingClientEvent getDefaultInstance() {
        return f30056p;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Protobuf(tag = 13)
    public String getAnalyticsLabel() {
        return this.f30069m;
    }

    @Protobuf(tag = 11)
    public long getBulkId() {
        return this.f30067k;
    }

    @Protobuf(tag = 14)
    public long getCampaignId() {
        return this.f30070n;
    }

    @Protobuf(tag = 7)
    public String getCollapseKey() {
        return this.f30063g;
    }

    @Protobuf(tag = 15)
    public String getComposerLabel() {
        return this.f30071o;
    }

    @Protobuf(tag = 12)
    public Event getEvent() {
        return this.f30068l;
    }

    @Protobuf(tag = 3)
    public String getInstanceId() {
        return this.f30059c;
    }

    @Protobuf(tag = 2)
    public String getMessageId() {
        return this.f30058b;
    }

    @Protobuf(tag = 4)
    public MessageType getMessageType() {
        return this.f30060d;
    }

    @Protobuf(tag = 6)
    public String getPackageName() {
        return this.f30062f;
    }

    @Protobuf(tag = 8)
    public int getPriority() {
        return this.f30064h;
    }

    @Protobuf(tag = 1)
    public long getProjectNumber() {
        return this.f30057a;
    }

    @Protobuf(tag = 5)
    public SDKPlatform getSdkPlatform() {
        return this.f30061e;
    }

    @Protobuf(tag = 10)
    public String getTopic() {
        return this.f30066j;
    }

    @Protobuf(tag = 9)
    public int getTtl() {
        return this.f30065i;
    }
}
