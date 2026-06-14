package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_ApplicationExitInfo extends CrashlyticsReport.ApplicationExitInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f29206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f29207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f29208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f29210i;

    static final class Builder extends CrashlyticsReport.ApplicationExitInfo.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f29214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f29215e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f29216f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f29217g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f29218h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f29219i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f29220j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo build() {
            String str;
            if (this.f29220j == 63 && (str = this.f29212b) != null) {
                return new AutoValue_CrashlyticsReport_ApplicationExitInfo(this.f29211a, str, this.f29213c, this.f29214d, this.f29215e, this.f29216f, this.f29217g, this.f29218h, this.f29219i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f29220j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f29212b == null) {
                sb2.append(" processName");
            }
            if ((this.f29220j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f29220j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f29220j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f29220j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f29220j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setBuildIdMappingForArch(@Nullable List<CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch> list) {
            this.f29219i = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setImportance(int i10) {
            this.f29214d = i10;
            this.f29220j = (byte) (this.f29220j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setPid(int i10) {
            this.f29211a = i10;
            this.f29220j = (byte) (this.f29220j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setProcessName(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f29212b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setPss(long j10) {
            this.f29215e = j10;
            this.f29220j = (byte) (this.f29220j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setReasonCode(int i10) {
            this.f29213c = i10;
            this.f29220j = (byte) (this.f29220j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setRss(long j10) {
            this.f29216f = j10;
            this.f29220j = (byte) (this.f29220j | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setTimestamp(long j10) {
            this.f29217g = j10;
            this.f29220j = (byte) (this.f29220j | 32);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder setTraceFile(@Nullable String str) {
            this.f29218h = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.ApplicationExitInfo)) {
            return false;
        }
        CrashlyticsReport.ApplicationExitInfo applicationExitInfo = (CrashlyticsReport.ApplicationExitInfo) obj;
        if (this.f29202a == applicationExitInfo.getPid() && this.f29203b.equals(applicationExitInfo.getProcessName()) && this.f29204c == applicationExitInfo.getReasonCode() && this.f29205d == applicationExitInfo.getImportance() && this.f29206e == applicationExitInfo.getPss() && this.f29207f == applicationExitInfo.getRss() && this.f29208g == applicationExitInfo.getTimestamp() && ((str = this.f29209h) != null ? str.equals(applicationExitInfo.getTraceFile()) : applicationExitInfo.getTraceFile() == null)) {
            List list = this.f29210i;
            if (list == null) {
                if (applicationExitInfo.getBuildIdMappingForArch() == null) {
                    return true;
                }
            } else if (list.equals(applicationExitInfo.getBuildIdMappingForArch())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @Nullable
    public List<CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch> getBuildIdMappingForArch() {
        return this.f29210i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public int getImportance() {
        return this.f29205d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public int getPid() {
        return this.f29202a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public String getProcessName() {
        return this.f29203b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public long getPss() {
        return this.f29206e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public int getReasonCode() {
        return this.f29204c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public long getRss() {
        return this.f29207f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @NonNull
    public long getTimestamp() {
        return this.f29208g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    @Nullable
    public String getTraceFile() {
        return this.f29209h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f29202a ^ 1000003) * 1000003) ^ this.f29203b.hashCode()) * 1000003) ^ this.f29204c) * 1000003) ^ this.f29205d) * 1000003;
        long j10 = this.f29206e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f29207f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f29208g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f29209h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f29210i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f29202a + ", processName=" + this.f29203b + ", reasonCode=" + this.f29204c + ", importance=" + this.f29205d + ", pss=" + this.f29206e + ", rss=" + this.f29207f + ", timestamp=" + this.f29208g + ", traceFile=" + this.f29209h + ", buildIdMappingForArch=" + this.f29210i + "}";
    }

    private AutoValue_CrashlyticsReport_ApplicationExitInfo(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.f29202a = i10;
        this.f29203b = str;
        this.f29204c = i11;
        this.f29205d = i12;
        this.f29206e = j10;
        this.f29207f = j11;
        this.f29208g = j12;
        this.f29209h = str2;
        this.f29210i = list;
    }
}
