package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class StorageMetrics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final StorageMetrics f20869c = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20871b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20872a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f20873b = 0;

        a() {
        }

        public StorageMetrics build() {
            return new StorageMetrics(this.f20872a, this.f20873b);
        }

        public a setCurrentCacheSizeBytes(long j10) {
            this.f20872a = j10;
            return this;
        }

        public a setMaxCacheSizeBytes(long j10) {
            this.f20873b = j10;
            return this;
        }
    }

    StorageMetrics(long j10, long j11) {
        this.f20870a = j10;
        this.f20871b = j11;
    }

    public static StorageMetrics getDefaultInstance() {
        return f20869c;
    }

    public static a newBuilder() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long getCurrentCacheSizeBytes() {
        return this.f20870a;
    }

    @Protobuf(tag = 2)
    public long getMaxCacheSizeBytes() {
        return this.f20871b;
    }
}
