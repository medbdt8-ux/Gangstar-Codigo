package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.LogRequest;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class j extends LogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientInfo f20704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f20705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f20706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f20707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final QosTier f20708g;

    static final class b extends LogRequest.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f20709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f20710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ClientInfo f20711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f20712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f20714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private QosTier f20715g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        LogRequest.a a(Integer num) {
            this.f20712d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        LogRequest.a b(String str) {
            this.f20713e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest build() {
            String str = "";
            if (this.f20709a == null) {
                str = " requestTimeMs";
            }
            if (this.f20710b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new j(this.f20709a.longValue(), this.f20710b.longValue(), this.f20711c, this.f20712d, this.f20713e, this.f20714f, this.f20715g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest.a setClientInfo(@Nullable ClientInfo clientInfo) {
            this.f20711c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest.a setLogEvents(@Nullable List<LogEvent> list) {
            this.f20714f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest.a setQosTier(@Nullable QosTier qosTier) {
            this.f20715g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest.a setRequestTimeMs(long j10) {
            this.f20709a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.a
        public LogRequest.a setRequestUptimeMs(long j10) {
            this.f20710b = Long.valueOf(j10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogRequest)) {
            return false;
        }
        LogRequest logRequest = (LogRequest) obj;
        if (this.f20702a == logRequest.getRequestTimeMs() && this.f20703b == logRequest.getRequestUptimeMs() && ((clientInfo = this.f20704c) != null ? clientInfo.equals(logRequest.getClientInfo()) : logRequest.getClientInfo() == null) && ((num = this.f20705d) != null ? num.equals(logRequest.getLogSource()) : logRequest.getLogSource() == null) && ((str = this.f20706e) != null ? str.equals(logRequest.getLogSourceName()) : logRequest.getLogSourceName() == null) && ((list = this.f20707f) != null ? list.equals(logRequest.getLogEvents()) : logRequest.getLogEvents() == null)) {
            QosTier qosTier = this.f20708g;
            if (qosTier == null) {
                if (logRequest.getQosTier() == null) {
                    return true;
                }
            } else if (qosTier.equals(logRequest.getQosTier())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public ClientInfo getClientInfo() {
        return this.f20704c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    @Encodable.Field(name = "logEvent")
    public List<LogEvent> getLogEvents() {
        return this.f20707f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public Integer getLogSource() {
        return this.f20705d;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public String getLogSourceName() {
        return this.f20706e;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public QosTier getQosTier() {
        return this.f20708g;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long getRequestTimeMs() {
        return this.f20702a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long getRequestUptimeMs() {
        return this.f20703b;
    }

    public int hashCode() {
        long j10 = this.f20702a;
        long j11 = this.f20703b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f20704c;
        int iHashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f20705d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f20706e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f20707f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f20708g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f20702a + ", requestUptimeMs=" + this.f20703b + ", clientInfo=" + this.f20704c + ", logSource=" + this.f20705d + ", logSourceName=" + this.f20706e + ", logEvents=" + this.f20707f + ", qosTier=" + this.f20708g + "}";
    }

    private j(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f20702a = j10;
        this.f20703b = j11;
        this.f20704c = clientInfo;
        this.f20705d = num;
        this.f20706e = str;
        this.f20707f = list;
        this.f20708g = qosTier;
    }
}
