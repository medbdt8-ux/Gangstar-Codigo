package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogEventDropped f20851c = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f20853b;

    public enum Reason implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20862a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f20863b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped build() {
            return new LogEventDropped(this.f20862a, this.f20863b);
        }

        public a setEventsDroppedCount(long j10) {
            this.f20862a = j10;
            return this;
        }

        public a setReason(Reason reason) {
            this.f20863b = reason;
            return this;
        }
    }

    LogEventDropped(long j10, Reason reason) {
        this.f20852a = j10;
        this.f20853b = reason;
    }

    public static LogEventDropped getDefaultInstance() {
        return f20851c;
    }

    public static a newBuilder() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long getEventsDroppedCount() {
        return this.f20852a;
    }

    @Protobuf(tag = 3)
    public Reason getReason() {
        return this.f20853b;
    }
}
