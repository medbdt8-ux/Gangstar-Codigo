package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class LogSourceMetrics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogSourceMetrics f20864c = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f20866b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20867a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f20868b = new ArrayList();

        a() {
        }

        public a addLogEventDropped(LogEventDropped logEventDropped) {
            this.f20868b.add(logEventDropped);
            return this;
        }

        public LogSourceMetrics build() {
            return new LogSourceMetrics(this.f20867a, Collections.unmodifiableList(this.f20868b));
        }

        public a setLogEventDroppedList(List<LogEventDropped> list) {
            this.f20868b = list;
            return this;
        }

        public a setLogSource(String str) {
            this.f20867a = str;
            return this;
        }
    }

    LogSourceMetrics(String str, List list) {
        this.f20865a = str;
        this.f20866b = list;
    }

    public static LogSourceMetrics getDefaultInstance() {
        return f20864c;
    }

    public static a newBuilder() {
        return new a();
    }

    @Protobuf(tag = 2)
    @Encodable.Field(name = "logEventDropped")
    public List<LogEventDropped> getLogEventDroppedList() {
        return this.f20866b;
    }

    @Protobuf(tag = 1)
    public String getLogSource() {
        return this.f20865a;
    }
}
