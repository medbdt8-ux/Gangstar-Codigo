package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.Session.OperatingSystem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f29424d;

    static final class Builder extends CrashlyticsReport.Session.OperatingSystem.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f29428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f29429e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem build() {
            String str;
            String str2;
            if (this.f29429e == 3 && (str = this.f29426b) != null && (str2 = this.f29427c) != null) {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem(this.f29425a, str, str2, this.f29428d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f29429e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f29426b == null) {
                sb2.append(" version");
            }
            if (this.f29427c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f29429e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setBuildVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f29427c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setJailbroken(boolean z10) {
            this.f29428d = z10;
            this.f29429e = (byte) (this.f29429e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setPlatform(int i10) {
            this.f29425a = i10;
            this.f29429e = (byte) (this.f29429e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f29426b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.OperatingSystem)) {
            return false;
        }
        CrashlyticsReport.Session.OperatingSystem operatingSystem = (CrashlyticsReport.Session.OperatingSystem) obj;
        return this.f29421a == operatingSystem.getPlatform() && this.f29422b.equals(operatingSystem.getVersion()) && this.f29423c.equals(operatingSystem.getBuildVersion()) && this.f29424d == operatingSystem.isJailbroken();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    @NonNull
    public String getBuildVersion() {
        return this.f29423c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public int getPlatform() {
        return this.f29421a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    @NonNull
    public String getVersion() {
        return this.f29422b;
    }

    public int hashCode() {
        return ((((((this.f29421a ^ 1000003) * 1000003) ^ this.f29422b.hashCode()) * 1000003) ^ this.f29423c.hashCode()) * 1000003) ^ (this.f29424d ? 1231 : 1237);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public boolean isJailbroken() {
        return this.f29424d;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f29421a + ", version=" + this.f29422b + ", buildVersion=" + this.f29423c + ", jailbroken=" + this.f29424d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_OperatingSystem(int i10, String str, String str2, boolean z10) {
        this.f29421a = i10;
        this.f29422b = str;
        this.f29423c = str2;
        this.f29424d = z10;
    }
}
