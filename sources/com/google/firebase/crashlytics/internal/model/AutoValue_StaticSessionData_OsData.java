package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticSessionData_OsData extends StaticSessionData.OsData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29452c;

    AutoValue_StaticSessionData_OsData(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f29450a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f29451b = str2;
        this.f29452c = z10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.OsData)) {
            return false;
        }
        StaticSessionData.OsData osData = (StaticSessionData.OsData) obj;
        return this.f29450a.equals(osData.osRelease()) && this.f29451b.equals(osData.osCodeName()) && this.f29452c == osData.isRooted();
    }

    public int hashCode() {
        return ((((this.f29450a.hashCode() ^ 1000003) * 1000003) ^ this.f29451b.hashCode()) * 1000003) ^ (this.f29452c ? 1231 : 1237);
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public boolean isRooted() {
        return this.f29452c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public String osCodeName() {
        return this.f29451b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public String osRelease() {
        return this.f29450a;
    }

    public String toString() {
        return "OsData{osRelease=" + this.f29450a + ", osCodeName=" + this.f29451b + ", isRooted=" + this.f29452c + "}";
    }
}
