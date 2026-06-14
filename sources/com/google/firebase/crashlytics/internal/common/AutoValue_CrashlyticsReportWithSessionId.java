package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport f28755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f28757c;

    AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport == null) {
            throw new NullPointerException("Null report");
        }
        this.f28755a = crashlyticsReport;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f28756b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f28757c = file;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReportWithSessionId)) {
            return false;
        }
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) obj;
        return this.f28755a.equals(crashlyticsReportWithSessionId.getReport()) && this.f28756b.equals(crashlyticsReportWithSessionId.getSessionId()) && this.f28757c.equals(crashlyticsReportWithSessionId.getReportFile());
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public CrashlyticsReport getReport() {
        return this.f28755a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public File getReportFile() {
        return this.f28757c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public String getSessionId() {
        return this.f28756b;
    }

    public int hashCode() {
        return ((((this.f28755a.hashCode() ^ 1000003) * 1000003) ^ this.f28756b.hashCode()) * 1000003) ^ this.f28757c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f28755a + ", sessionId=" + this.f28756b + ", reportFile=" + this.f28757c + "}";
    }
}
