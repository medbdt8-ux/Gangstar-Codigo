package io.bidmachine.analytics;

/* JADX INFO: loaded from: classes9.dex */
public final class MonitorConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f55843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f55844e;

    public MonitorConfig(String str, String str2, int i10, long j10, boolean z10) {
        this.f55840a = str;
        this.f55841b = str2;
        this.f55842c = i10;
        this.f55843d = j10;
        this.f55844e = z10;
    }

    public final int getBatchSize() {
        return this.f55842c;
    }

    public final long getInterval() {
        return this.f55843d;
    }

    public final String getName() {
        return this.f55840a;
    }

    public final String getUrl() {
        return this.f55841b;
    }

    public final boolean isReportEnabled() {
        return this.f55844e;
    }
}
