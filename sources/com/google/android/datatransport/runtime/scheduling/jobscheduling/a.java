package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.a f20920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f20921b;

    a(h2.a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f20920a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f20921b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    h2.a c() {
        return this.f20920a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map d() {
        return this.f20921b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f20920a.equals(schedulerConfig.c()) && this.f20921b.equals(schedulerConfig.d());
    }

    public int hashCode() {
        return ((this.f20920a.hashCode() ^ 1000003) * 1000003) ^ this.f20921b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f20920a + ", values=" + this.f20921b + "}";
    }
}
