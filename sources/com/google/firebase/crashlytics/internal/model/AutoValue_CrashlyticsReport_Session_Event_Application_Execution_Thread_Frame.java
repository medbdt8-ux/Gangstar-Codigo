package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29375e;

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f29376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f29379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f29380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f29381f;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame build() {
            String str;
            if (this.f29381f == 7 && (str = this.f29377b) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(this.f29376a, str, this.f29378c, this.f29379d, this.f29380e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f29381f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f29377b == null) {
                sb2.append(" symbol");
            }
            if ((this.f29381f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f29381f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setFile(String str) {
            this.f29378c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setImportance(int i10) {
            this.f29380e = i10;
            this.f29381f = (byte) (this.f29381f | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setOffset(long j10) {
            this.f29379d = j10;
            this.f29381f = (byte) (this.f29381f | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setPc(long j10) {
            this.f29376a = j10;
            this.f29381f = (byte) (this.f29381f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setSymbol(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f29377b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame = (CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) obj;
        return this.f29371a == frame.getPc() && this.f29372b.equals(frame.getSymbol()) && ((str = this.f29373c) != null ? str.equals(frame.getFile()) : frame.getFile() == null) && this.f29374d == frame.getOffset() && this.f29375e == frame.getImportance();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    @Nullable
    public String getFile() {
        return this.f29373c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public int getImportance() {
        return this.f29375e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long getOffset() {
        return this.f29374d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long getPc() {
        return this.f29371a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    @NonNull
    public String getSymbol() {
        return this.f29372b;
    }

    public int hashCode() {
        long j10 = this.f29371a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f29372b.hashCode()) * 1000003;
        String str = this.f29373c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f29374d;
        return ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f29375e;
    }

    public String toString() {
        return "Frame{pc=" + this.f29371a + ", symbol=" + this.f29372b + ", file=" + this.f29373c + ", offset=" + this.f29374d + ", importance=" + this.f29375e + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(long j10, String str, String str2, long j11, int i10) {
        this.f29371a = j10;
        this.f29372b = str;
        this.f29373c = str2;
        this.f29374d = j11;
        this.f29375e = i10;
    }
}
