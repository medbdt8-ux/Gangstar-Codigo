package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.ProtoEncoderDoNotUse;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ClientMetrics {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ClientMetrics f20839e = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeWindow f20840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f20841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GlobalMetrics f20842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20843d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TimeWindow f20844a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f20845b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private GlobalMetrics f20846c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f20847d = "";

        a() {
        }

        public a addLogSourceMetrics(LogSourceMetrics logSourceMetrics) {
            this.f20845b.add(logSourceMetrics);
            return this;
        }

        public ClientMetrics build() {
            return new ClientMetrics(this.f20844a, Collections.unmodifiableList(this.f20845b), this.f20846c, this.f20847d);
        }

        public a setAppNamespace(String str) {
            this.f20847d = str;
            return this;
        }

        public a setGlobalMetrics(GlobalMetrics globalMetrics) {
            this.f20846c = globalMetrics;
            return this;
        }

        public a setLogSourceMetricsList(List<LogSourceMetrics> list) {
            this.f20845b = list;
            return this;
        }

        public a setWindow(TimeWindow timeWindow) {
            this.f20844a = timeWindow;
            return this;
        }
    }

    ClientMetrics(TimeWindow timeWindow, List list, GlobalMetrics globalMetrics, String str) {
        this.f20840a = timeWindow;
        this.f20841b = list;
        this.f20842c = globalMetrics;
        this.f20843d = str;
    }

    public static ClientMetrics getDefaultInstance() {
        return f20839e;
    }

    public static a newBuilder() {
        return new a();
    }

    @Protobuf(tag = 4)
    public String getAppNamespace() {
        return this.f20843d;
    }

    @Encodable.Ignore
    public GlobalMetrics getGlobalMetrics() {
        GlobalMetrics globalMetrics = this.f20842c;
        return globalMetrics == null ? GlobalMetrics.getDefaultInstance() : globalMetrics;
    }

    @Protobuf(tag = 3)
    @Encodable.Field(name = "globalMetrics")
    public GlobalMetrics getGlobalMetricsInternal() {
        return this.f20842c;
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logSourceMetrics")
    public List<LogSourceMetrics> getLogSourceMetricsList() {
        return this.f20841b;
    }

    @Encodable.Ignore
    public TimeWindow getWindow() {
        TimeWindow timeWindow = this.f20840a;
        return timeWindow == null ? TimeWindow.getDefaultInstance() : timeWindow;
    }

    @Protobuf(tag = 1)
    @Encodable.Field(name = "window")
    public TimeWindow getWindowInternal() {
        return this.f20840a;
    }

    public byte[] toByteArray() {
        return ProtoEncoderDoNotUse.encode(this);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        ProtoEncoderDoNotUse.encode(this, outputStream);
    }
}
