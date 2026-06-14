package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticSessionData extends StaticSessionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StaticSessionData.AppData f29432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StaticSessionData.OsData f29433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StaticSessionData.DeviceData f29434c;

    AutoValue_StaticSessionData(StaticSessionData.AppData appData, StaticSessionData.OsData osData, StaticSessionData.DeviceData deviceData) {
        if (appData == null) {
            throw new NullPointerException("Null appData");
        }
        this.f29432a = appData;
        if (osData == null) {
            throw new NullPointerException("Null osData");
        }
        this.f29433b = osData;
        if (deviceData == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f29434c = deviceData;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.AppData appData() {
        return this.f29432a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.DeviceData deviceData() {
        return this.f29434c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData)) {
            return false;
        }
        StaticSessionData staticSessionData = (StaticSessionData) obj;
        return this.f29432a.equals(staticSessionData.appData()) && this.f29433b.equals(staticSessionData.osData()) && this.f29434c.equals(staticSessionData.deviceData());
    }

    public int hashCode() {
        return ((((this.f29432a.hashCode() ^ 1000003) * 1000003) ^ this.f29433b.hashCode()) * 1000003) ^ this.f29434c.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.OsData osData() {
        return this.f29433b;
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f29432a + ", osData=" + this.f29433b + ", deviceData=" + this.f29434c + "}";
    }
}
