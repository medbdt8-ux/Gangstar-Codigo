package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f29180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f29181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f29182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f29184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f29185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CrashlyticsReport.Session f29186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final CrashlyticsReport.FilesPayload f29187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CrashlyticsReport.ApplicationExitInfo f29188m;

    static final class Builder extends CrashlyticsReport.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f29192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f29193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f29194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f29195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f29196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f29197i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CrashlyticsReport.Session f29198j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CrashlyticsReport.FilesPayload f29199k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CrashlyticsReport.ApplicationExitInfo f29200l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f29201m;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport build() {
            if (this.f29201m == 1 && this.f29189a != null && this.f29190b != null && this.f29192d != null && this.f29196h != null && this.f29197i != null) {
                return new AutoValue_CrashlyticsReport(this.f29189a, this.f29190b, this.f29191c, this.f29192d, this.f29193e, this.f29194f, this.f29195g, this.f29196h, this.f29197i, this.f29198j, this.f29199k, this.f29200l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f29189a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f29190b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f29201m) == 0) {
                sb2.append(" platform");
            }
            if (this.f29192d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f29196h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f29197i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setAppExitInfo(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
            this.f29200l = applicationExitInfo;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setAppQualitySessionId(@Nullable String str) {
            this.f29195g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setBuildVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f29196h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setDisplayVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f29197i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setFirebaseAuthenticationToken(@Nullable String str) {
            this.f29194f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setFirebaseInstallationId(@Nullable String str) {
            this.f29193e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setGmpAppId(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f29190b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setInstallationUuid(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f29192d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setNdkPayload(CrashlyticsReport.FilesPayload filesPayload) {
            this.f29199k = filesPayload;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setPlatform(int i10) {
            this.f29191c = i10;
            this.f29201m = (byte) (this.f29201m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setSdkVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f29189a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setSession(CrashlyticsReport.Session session) {
            this.f29198j = session;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport crashlyticsReport) {
            this.f29189a = crashlyticsReport.getSdkVersion();
            this.f29190b = crashlyticsReport.getGmpAppId();
            this.f29191c = crashlyticsReport.getPlatform();
            this.f29192d = crashlyticsReport.getInstallationUuid();
            this.f29193e = crashlyticsReport.getFirebaseInstallationId();
            this.f29194f = crashlyticsReport.getFirebaseAuthenticationToken();
            this.f29195g = crashlyticsReport.getAppQualitySessionId();
            this.f29196h = crashlyticsReport.getBuildVersion();
            this.f29197i = crashlyticsReport.getDisplayVersion();
            this.f29198j = crashlyticsReport.getSession();
            this.f29199k = crashlyticsReport.getNdkPayload();
            this.f29200l = crashlyticsReport.getAppExitInfo();
            this.f29201m = (byte) 1;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    protected CrashlyticsReport.Builder b() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        CrashlyticsReport.Session session;
        CrashlyticsReport.FilesPayload filesPayload;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
        if (this.f29177b.equals(crashlyticsReport.getSdkVersion()) && this.f29178c.equals(crashlyticsReport.getGmpAppId()) && this.f29179d == crashlyticsReport.getPlatform() && this.f29180e.equals(crashlyticsReport.getInstallationUuid()) && ((str = this.f29181f) != null ? str.equals(crashlyticsReport.getFirebaseInstallationId()) : crashlyticsReport.getFirebaseInstallationId() == null) && ((str2 = this.f29182g) != null ? str2.equals(crashlyticsReport.getFirebaseAuthenticationToken()) : crashlyticsReport.getFirebaseAuthenticationToken() == null) && ((str3 = this.f29183h) != null ? str3.equals(crashlyticsReport.getAppQualitySessionId()) : crashlyticsReport.getAppQualitySessionId() == null) && this.f29184i.equals(crashlyticsReport.getBuildVersion()) && this.f29185j.equals(crashlyticsReport.getDisplayVersion()) && ((session = this.f29186k) != null ? session.equals(crashlyticsReport.getSession()) : crashlyticsReport.getSession() == null) && ((filesPayload = this.f29187l) != null ? filesPayload.equals(crashlyticsReport.getNdkPayload()) : crashlyticsReport.getNdkPayload() == null)) {
            CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f29188m;
            if (applicationExitInfo == null) {
                if (crashlyticsReport.getAppExitInfo() == null) {
                    return true;
                }
            } else if (applicationExitInfo.equals(crashlyticsReport.getAppExitInfo())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public CrashlyticsReport.ApplicationExitInfo getAppExitInfo() {
        return this.f29188m;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public String getAppQualitySessionId() {
        return this.f29183h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public String getBuildVersion() {
        return this.f29184i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public String getDisplayVersion() {
        return this.f29185j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public String getFirebaseAuthenticationToken() {
        return this.f29182g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public String getFirebaseInstallationId() {
        return this.f29181f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public String getGmpAppId() {
        return this.f29178c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public String getInstallationUuid() {
        return this.f29180e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public CrashlyticsReport.FilesPayload getNdkPayload() {
        return this.f29187l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public int getPlatform() {
        return this.f29179d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @NonNull
    public String getSdkVersion() {
        return this.f29177b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    @Nullable
    public CrashlyticsReport.Session getSession() {
        return this.f29186k;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f29177b.hashCode() ^ 1000003) * 1000003) ^ this.f29178c.hashCode()) * 1000003) ^ this.f29179d) * 1000003) ^ this.f29180e.hashCode()) * 1000003;
        String str = this.f29181f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f29182g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f29183h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f29184i.hashCode()) * 1000003) ^ this.f29185j.hashCode()) * 1000003;
        CrashlyticsReport.Session session = this.f29186k;
        int iHashCode5 = (iHashCode4 ^ (session == null ? 0 : session.hashCode())) * 1000003;
        CrashlyticsReport.FilesPayload filesPayload = this.f29187l;
        int iHashCode6 = (iHashCode5 ^ (filesPayload == null ? 0 : filesPayload.hashCode())) * 1000003;
        CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f29188m;
        return iHashCode6 ^ (applicationExitInfo != null ? applicationExitInfo.hashCode() : 0);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f29177b + ", gmpAppId=" + this.f29178c + ", platform=" + this.f29179d + ", installationUuid=" + this.f29180e + ", firebaseInstallationId=" + this.f29181f + ", firebaseAuthenticationToken=" + this.f29182g + ", appQualitySessionId=" + this.f29183h + ", buildVersion=" + this.f29184i + ", displayVersion=" + this.f29185j + ", session=" + this.f29186k + ", ndkPayload=" + this.f29187l + ", appExitInfo=" + this.f29188m + "}";
    }

    private AutoValue_CrashlyticsReport(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, CrashlyticsReport.Session session, CrashlyticsReport.FilesPayload filesPayload, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        this.f29177b = str;
        this.f29178c = str2;
        this.f29179d = i10;
        this.f29180e = str3;
        this.f29181f = str4;
        this.f29182g = str5;
        this.f29183h = str6;
        this.f29184i = str7;
        this.f29185j = str8;
        this.f29186k = session;
        this.f29187l = filesPayload;
        this.f29188m = applicationExitInfo;
    }
}
