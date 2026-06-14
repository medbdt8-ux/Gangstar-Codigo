package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.Session.Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Application.Organization f29267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f29268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f29269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f29270g;

    static final class Builder extends CrashlyticsReport.Session.Application.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Application.Organization f29274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f29275e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f29276f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f29277g;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application build() {
            String str;
            String str2 = this.f29271a;
            if (str2 != null && (str = this.f29272b) != null) {
                return new AutoValue_CrashlyticsReport_Session_Application(str2, str, this.f29273c, this.f29274d, this.f29275e, this.f29276f, this.f29277g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f29271a == null) {
                sb2.append(" identifier");
            }
            if (this.f29272b == null) {
                sb2.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setDevelopmentPlatform(@Nullable String str) {
            this.f29276f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setDevelopmentPlatformVersion(@Nullable String str) {
            this.f29277g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setDisplayVersion(String str) {
            this.f29273c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f29271a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setInstallationUuid(String str) {
            this.f29275e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setOrganization(CrashlyticsReport.Session.Application.Organization organization) {
            this.f29274d = organization;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f29272b = str;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Application application) {
            this.f29271a = application.getIdentifier();
            this.f29272b = application.getVersion();
            this.f29273c = application.getDisplayVersion();
            this.f29274d = application.getOrganization();
            this.f29275e = application.getInstallationUuid();
            this.f29276f = application.getDevelopmentPlatform();
            this.f29277g = application.getDevelopmentPlatformVersion();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    protected CrashlyticsReport.Session.Application.Builder a() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Application.Organization organization;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Application application = (CrashlyticsReport.Session.Application) obj;
        if (this.f29264a.equals(application.getIdentifier()) && this.f29265b.equals(application.getVersion()) && ((str = this.f29266c) != null ? str.equals(application.getDisplayVersion()) : application.getDisplayVersion() == null) && ((organization = this.f29267d) != null ? organization.equals(application.getOrganization()) : application.getOrganization() == null) && ((str2 = this.f29268e) != null ? str2.equals(application.getInstallationUuid()) : application.getInstallationUuid() == null) && ((str3 = this.f29269f) != null ? str3.equals(application.getDevelopmentPlatform()) : application.getDevelopmentPlatform() == null)) {
            String str4 = this.f29270g;
            if (str4 == null) {
                if (application.getDevelopmentPlatformVersion() == null) {
                    return true;
                }
            } else if (str4.equals(application.getDevelopmentPlatformVersion())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    public String getDevelopmentPlatform() {
        return this.f29269f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    public String getDevelopmentPlatformVersion() {
        return this.f29270g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    public String getDisplayVersion() {
        return this.f29266c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @NonNull
    public String getIdentifier() {
        return this.f29264a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    public String getInstallationUuid() {
        return this.f29268e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @Nullable
    public CrashlyticsReport.Session.Application.Organization getOrganization() {
        return this.f29267d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    @NonNull
    public String getVersion() {
        return this.f29265b;
    }

    public int hashCode() {
        int iHashCode = (((this.f29264a.hashCode() ^ 1000003) * 1000003) ^ this.f29265b.hashCode()) * 1000003;
        String str = this.f29266c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        CrashlyticsReport.Session.Application.Organization organization = this.f29267d;
        int iHashCode3 = (iHashCode2 ^ (organization == null ? 0 : organization.hashCode())) * 1000003;
        String str2 = this.f29268e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f29269f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f29270g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f29264a + ", version=" + this.f29265b + ", displayVersion=" + this.f29266c + ", organization=" + this.f29267d + ", installationUuid=" + this.f29268e + ", developmentPlatform=" + this.f29269f + ", developmentPlatformVersion=" + this.f29270g + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Application(String str, String str2, String str3, CrashlyticsReport.Session.Application.Organization organization, String str4, String str5, String str6) {
        this.f29264a = str;
        this.f29265b = str2;
        this.f29266c = str3;
        this.f29267d = organization;
        this.f29268e = str4;
        this.f29269f = str5;
        this.f29270g = str6;
    }
}
