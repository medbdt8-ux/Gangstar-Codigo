package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeWindow {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeWindow f20874c = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20876b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20877a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f20878b = 0;

        a() {
        }

        public TimeWindow build() {
            return new TimeWindow(this.f20877a, this.f20878b);
        }

        public a setEndMs(long j10) {
            this.f20878b = j10;
            return this;
        }

        public a setStartMs(long j10) {
            this.f20877a = j10;
            return this;
        }
    }

    TimeWindow(long j10, long j11) {
        this.f20875a = j10;
        this.f20876b = j11;
    }

    public static TimeWindow getDefaultInstance() {
        return f20874c;
    }

    public static a newBuilder() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long getEndMs() {
        return this.f20876b;
    }

    @Protobuf(tag = 1)
    public long getStartMs() {
        return this.f20875a;
    }
}
