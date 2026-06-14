package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Application_Organization extends CrashlyticsReport.Session.Application.Organization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29278a;

    static final class Builder extends CrashlyticsReport.Session.Application.Organization.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29279a;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder
        public CrashlyticsReport.Session.Application.Organization build() {
            String str = this.f29279a;
            if (str != null) {
                return new AutoValue_CrashlyticsReport_Session_Application_Organization(str);
            }
            throw new IllegalStateException("Missing required properties: clsId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder
        public CrashlyticsReport.Session.Application.Organization.Builder setClsId(String str) {
            if (str == null) {
                throw new NullPointerException("Null clsId");
            }
            this.f29279a = str;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Application.Organization organization) {
            this.f29279a = organization.getClsId();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization
    protected CrashlyticsReport.Session.Application.Organization.Builder a() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Application.Organization) {
            return this.f29278a.equals(((CrashlyticsReport.Session.Application.Organization) obj).getClsId());
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization
    @NonNull
    public String getClsId() {
        return this.f29278a;
    }

    public int hashCode() {
        return this.f29278a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f29278a + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Application_Organization(String str) {
        this.f29278a = str;
    }
}
