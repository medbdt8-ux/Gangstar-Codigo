package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticSessionData_AppData extends StaticSessionData.AppData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f29438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DevelopmentPlatformProvider f29440f;

    AutoValue_StaticSessionData_AppData(String str, String str2, String str3, String str4, int i10, DevelopmentPlatformProvider developmentPlatformProvider) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f29435a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f29436b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f29437c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f29438d = str4;
        this.f29439e = i10;
        if (developmentPlatformProvider == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f29440f = developmentPlatformProvider;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String appIdentifier() {
        return this.f29435a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public int deliveryMechanism() {
        return this.f29439e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public DevelopmentPlatformProvider developmentPlatformProvider() {
        return this.f29440f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.AppData)) {
            return false;
        }
        StaticSessionData.AppData appData = (StaticSessionData.AppData) obj;
        return this.f29435a.equals(appData.appIdentifier()) && this.f29436b.equals(appData.versionCode()) && this.f29437c.equals(appData.versionName()) && this.f29438d.equals(appData.installUuid()) && this.f29439e == appData.deliveryMechanism() && this.f29440f.equals(appData.developmentPlatformProvider());
    }

    public int hashCode() {
        return ((((((((((this.f29435a.hashCode() ^ 1000003) * 1000003) ^ this.f29436b.hashCode()) * 1000003) ^ this.f29437c.hashCode()) * 1000003) ^ this.f29438d.hashCode()) * 1000003) ^ this.f29439e) * 1000003) ^ this.f29440f.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String installUuid() {
        return this.f29438d;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f29435a + ", versionCode=" + this.f29436b + ", versionName=" + this.f29437c + ", installUuid=" + this.f29438d + ", deliveryMechanism=" + this.f29439e + ", developmentPlatformProvider=" + this.f29440f + "}";
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String versionCode() {
        return this.f29436b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String versionName() {
        return this.f29437c;
    }
}
