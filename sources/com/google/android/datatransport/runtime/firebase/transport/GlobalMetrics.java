package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalMetrics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GlobalMetrics f20848b = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageMetrics f20849a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StorageMetrics f20850a = null;

        a() {
        }

        public GlobalMetrics build() {
            return new GlobalMetrics(this.f20850a);
        }

        public a setStorageMetrics(StorageMetrics storageMetrics) {
            this.f20850a = storageMetrics;
            return this;
        }
    }

    GlobalMetrics(StorageMetrics storageMetrics) {
        this.f20849a = storageMetrics;
    }

    public static GlobalMetrics getDefaultInstance() {
        return f20848b;
    }

    public static a newBuilder() {
        return new a();
    }

    @Encodable.Ignore
    public StorageMetrics getStorageMetrics() {
        StorageMetrics storageMetrics = this.f20849a;
        return storageMetrics == null ? StorageMetrics.getDefaultInstance() : storageMetrics;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "storageMetrics")
    public StorageMetrics getStorageMetricsInternal() {
        return this.f20849a;
    }
}
