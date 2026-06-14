package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails extends CrashlyticsReport.Session.Event.Application.ProcessDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f29385d;

    static final class Builder extends CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f29389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f29390e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails build() {
            String str;
            if (this.f29390e == 7 && (str = this.f29386a) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails(str, this.f29387b, this.f29388c, this.f29389d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f29386a == null) {
                sb2.append(" processName");
            }
            if ((this.f29390e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f29390e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f29390e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder setDefaultProcess(boolean z10) {
            this.f29389d = z10;
            this.f29390e = (byte) (this.f29390e | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder setImportance(int i10) {
            this.f29388c = i10;
            this.f29390e = (byte) (this.f29390e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder setPid(int i10) {
            this.f29387b = i10;
            this.f29390e = (byte) (this.f29390e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder setProcessName(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f29386a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.ProcessDetails)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails = (CrashlyticsReport.Session.Event.Application.ProcessDetails) obj;
        return this.f29382a.equals(processDetails.getProcessName()) && this.f29383b == processDetails.getPid() && this.f29384c == processDetails.getImportance() && this.f29385d == processDetails.isDefaultProcess();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public int getImportance() {
        return this.f29384c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public int getPid() {
        return this.f29383b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    @NonNull
    public String getProcessName() {
        return this.f29382a;
    }

    public int hashCode() {
        return ((((((this.f29382a.hashCode() ^ 1000003) * 1000003) ^ this.f29383b) * 1000003) ^ this.f29384c) * 1000003) ^ (this.f29385d ? 1231 : 1237);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public boolean isDefaultProcess() {
        return this.f29385d;
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f29382a + ", pid=" + this.f29383b + ", importance=" + this.f29384c + ", defaultProcess=" + this.f29385d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails(String str, int i10, int i11, boolean z10) {
        this.f29382a = str;
        this.f29383b = i10;
        this.f29384c = i11;
        this.f29385d = z10;
    }
}
