package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.LogEvent;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class i extends LogEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f20685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComplianceData f20686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f20687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f20688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f20689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f20690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final NetworkConnectionInfo f20691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExperimentIds f20692i;

    static final class b extends LogEvent.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f20693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f20694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ComplianceData f20695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f20696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f20697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f20698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f20699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private NetworkConnectionInfo f20700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExperimentIds f20701i;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        LogEvent.a a(byte[] bArr) {
            this.f20697e = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        LogEvent.a b(String str) {
            this.f20698f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent build() {
            String str = "";
            if (this.f20693a == null) {
                str = " eventTimeMs";
            }
            if (this.f20696d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f20699g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new i(this.f20693a.longValue(), this.f20694b, this.f20695c, this.f20696d.longValue(), this.f20697e, this.f20698f, this.f20699g.longValue(), this.f20700h, this.f20701i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setComplianceData(@Nullable ComplianceData complianceData) {
            this.f20695c = complianceData;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setEventCode(@Nullable Integer num) {
            this.f20694b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setEventTimeMs(long j10) {
            this.f20693a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setEventUptimeMs(long j10) {
            this.f20696d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setExperimentIds(@Nullable ExperimentIds experimentIds) {
            this.f20701i = experimentIds;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setNetworkConnectionInfo(@Nullable NetworkConnectionInfo networkConnectionInfo) {
            this.f20700h = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.a
        public LogEvent.a setTimezoneOffsetSeconds(long j10) {
            this.f20699g = Long.valueOf(j10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogEvent)) {
            return false;
        }
        LogEvent logEvent = (LogEvent) obj;
        if (this.f20684a == logEvent.getEventTimeMs() && ((num = this.f20685b) != null ? num.equals(logEvent.getEventCode()) : logEvent.getEventCode() == null) && ((complianceData = this.f20686c) != null ? complianceData.equals(logEvent.getComplianceData()) : logEvent.getComplianceData() == null) && this.f20687d == logEvent.getEventUptimeMs()) {
            if (Arrays.equals(this.f20688e, logEvent instanceof i ? ((i) logEvent).f20688e : logEvent.getSourceExtension()) && ((str = this.f20689f) != null ? str.equals(logEvent.getSourceExtensionJsonProto3()) : logEvent.getSourceExtensionJsonProto3() == null) && this.f20690g == logEvent.getTimezoneOffsetSeconds() && ((networkConnectionInfo = this.f20691h) != null ? networkConnectionInfo.equals(logEvent.getNetworkConnectionInfo()) : logEvent.getNetworkConnectionInfo() == null)) {
                ExperimentIds experimentIds = this.f20692i;
                if (experimentIds == null) {
                    if (logEvent.getExperimentIds() == null) {
                        return true;
                    }
                } else if (experimentIds.equals(logEvent.getExperimentIds())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public ComplianceData getComplianceData() {
        return this.f20686c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public Integer getEventCode() {
        return this.f20685b;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getEventTimeMs() {
        return this.f20684a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getEventUptimeMs() {
        return this.f20687d;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public ExperimentIds getExperimentIds() {
        return this.f20692i;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public NetworkConnectionInfo getNetworkConnectionInfo() {
        return this.f20691h;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public byte[] getSourceExtension() {
        return this.f20688e;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public String getSourceExtensionJsonProto3() {
        return this.f20689f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getTimezoneOffsetSeconds() {
        return this.f20690g;
    }

    public int hashCode() {
        long j10 = this.f20684a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f20685b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f20686c;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j11 = this.f20687d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f20688e)) * 1000003;
        String str = this.f20689f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j12 = this.f20690g;
        int i11 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f20691h;
        int iHashCode5 = (i11 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        ExperimentIds experimentIds = this.f20692i;
        return iHashCode5 ^ (experimentIds != null ? experimentIds.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f20684a + ", eventCode=" + this.f20685b + ", complianceData=" + this.f20686c + ", eventUptimeMs=" + this.f20687d + ", sourceExtension=" + Arrays.toString(this.f20688e) + ", sourceExtensionJsonProto3=" + this.f20689f + ", timezoneOffsetSeconds=" + this.f20690g + ", networkConnectionInfo=" + this.f20691h + ", experimentIds=" + this.f20692i + "}";
    }

    private i(long j10, Integer num, ComplianceData complianceData, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo, ExperimentIds experimentIds) {
        this.f20684a = j10;
        this.f20685b = num;
        this.f20686c = complianceData;
        this.f20687d = j11;
        this.f20688e = bArr;
        this.f20689f = str;
        this.f20690g = j12;
        this.f20691h = networkConnectionInfo;
        this.f20692i = experimentIds;
    }
}
