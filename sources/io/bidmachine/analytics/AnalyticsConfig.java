package io.bidmachine.analytics;

import com.explorestack.protobuf.Struct;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class AnalyticsConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f55826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f55827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f55828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Struct f55829e;

    public AnalyticsConfig(String str, List<MonitorConfig> list, List<ReaderConfig> list2, String str2, Struct struct) {
        this.f55825a = str;
        this.f55826b = list;
        this.f55827c = list2;
        this.f55828d = str2;
        this.f55829e = struct;
    }

    public final String getBpk() {
        return this.f55828d;
    }

    public final Struct getExtras() {
        return this.f55829e;
    }

    public final List<MonitorConfig> getMonitorConfigList() {
        return this.f55826b;
    }

    public final List<ReaderConfig> getReaderConfigList() {
        return this.f55827c;
    }

    public final String getSessionId() {
        return this.f55825a;
    }
}
