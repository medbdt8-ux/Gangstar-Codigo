package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.Session {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f29243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CrashlyticsReport.Session.Application f29245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CrashlyticsReport.Session.User f29246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CrashlyticsReport.Session.OperatingSystem f29247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CrashlyticsReport.Session.Device f29248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f29249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f29250l;

    static final class Builder extends CrashlyticsReport.Session.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f29254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f29255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f29256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CrashlyticsReport.Session.Application f29257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CrashlyticsReport.Session.User f29258h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private CrashlyticsReport.Session.OperatingSystem f29259i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CrashlyticsReport.Session.Device f29260j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List f29261k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f29262l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f29263m;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session build() {
            String str;
            String str2;
            CrashlyticsReport.Session.Application application;
            if (this.f29263m == 7 && (str = this.f29251a) != null && (str2 = this.f29252b) != null && (application = this.f29257g) != null) {
                return new AutoValue_CrashlyticsReport_Session(str, str2, this.f29253c, this.f29254d, this.f29255e, this.f29256f, application, this.f29258h, this.f29259i, this.f29260j, this.f29261k, this.f29262l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f29251a == null) {
                sb2.append(" generator");
            }
            if (this.f29252b == null) {
                sb2.append(" identifier");
            }
            if ((this.f29263m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f29263m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f29257g == null) {
                sb2.append(" app");
            }
            if ((this.f29263m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setApp(CrashlyticsReport.Session.Application application) {
            if (application == null) {
                throw new NullPointerException("Null app");
            }
            this.f29257g = application;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setAppQualitySessionId(@Nullable String str) {
            this.f29253c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setCrashed(boolean z10) {
            this.f29256f = z10;
            this.f29263m = (byte) (this.f29263m | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setDevice(CrashlyticsReport.Session.Device device) {
            this.f29260j = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setEndedAt(Long l10) {
            this.f29255e = l10;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setEvents(List<CrashlyticsReport.Session.Event> list) {
            this.f29261k = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setGenerator(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f29251a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setGeneratorType(int i10) {
            this.f29262l = i10;
            this.f29263m = (byte) (this.f29263m | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f29252b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setOs(CrashlyticsReport.Session.OperatingSystem operatingSystem) {
            this.f29259i = operatingSystem;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setStartedAt(long j10) {
            this.f29254d = j10;
            this.f29263m = (byte) (this.f29263m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setUser(CrashlyticsReport.Session.User user) {
            this.f29258h = user;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session session) {
            this.f29251a = session.getGenerator();
            this.f29252b = session.getIdentifier();
            this.f29253c = session.getAppQualitySessionId();
            this.f29254d = session.getStartedAt();
            this.f29255e = session.getEndedAt();
            this.f29256f = session.isCrashed();
            this.f29257g = session.getApp();
            this.f29258h = session.getUser();
            this.f29259i = session.getOs();
            this.f29260j = session.getDevice();
            this.f29261k = session.getEvents();
            this.f29262l = session.getGeneratorType();
            this.f29263m = (byte) 7;
        }
    }

    public boolean equals(Object obj) {
        String str;
        Long l10;
        CrashlyticsReport.Session.User user;
        CrashlyticsReport.Session.OperatingSystem operatingSystem;
        CrashlyticsReport.Session.Device device;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session)) {
            return false;
        }
        CrashlyticsReport.Session session = (CrashlyticsReport.Session) obj;
        return this.f29239a.equals(session.getGenerator()) && this.f29240b.equals(session.getIdentifier()) && ((str = this.f29241c) != null ? str.equals(session.getAppQualitySessionId()) : session.getAppQualitySessionId() == null) && this.f29242d == session.getStartedAt() && ((l10 = this.f29243e) != null ? l10.equals(session.getEndedAt()) : session.getEndedAt() == null) && this.f29244f == session.isCrashed() && this.f29245g.equals(session.getApp()) && ((user = this.f29246h) != null ? user.equals(session.getUser()) : session.getUser() == null) && ((operatingSystem = this.f29247i) != null ? operatingSystem.equals(session.getOs()) : session.getOs() == null) && ((device = this.f29248j) != null ? device.equals(session.getDevice()) : session.getDevice() == null) && ((list = this.f29249k) != null ? list.equals(session.getEvents()) : session.getEvents() == null) && this.f29250l == session.getGeneratorType();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    public CrashlyticsReport.Session.Application getApp() {
        return this.f29245g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public String getAppQualitySessionId() {
        return this.f29241c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public CrashlyticsReport.Session.Device getDevice() {
        return this.f29248j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public Long getEndedAt() {
        return this.f29243e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public List<CrashlyticsReport.Session.Event> getEvents() {
        return this.f29249k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    public String getGenerator() {
        return this.f29239a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public int getGeneratorType() {
        return this.f29250l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @NonNull
    @Encodable.Ignore
    public String getIdentifier() {
        return this.f29240b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public CrashlyticsReport.Session.OperatingSystem getOs() {
        return this.f29247i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public long getStartedAt() {
        return this.f29242d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    @Nullable
    public CrashlyticsReport.Session.User getUser() {
        return this.f29246h;
    }

    public int hashCode() {
        int iHashCode = (((this.f29239a.hashCode() ^ 1000003) * 1000003) ^ this.f29240b.hashCode()) * 1000003;
        String str = this.f29241c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f29242d;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Long l10 = this.f29243e;
        int iHashCode3 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f29244f ? 1231 : 1237)) * 1000003) ^ this.f29245g.hashCode()) * 1000003;
        CrashlyticsReport.Session.User user = this.f29246h;
        int iHashCode4 = (iHashCode3 ^ (user == null ? 0 : user.hashCode())) * 1000003;
        CrashlyticsReport.Session.OperatingSystem operatingSystem = this.f29247i;
        int iHashCode5 = (iHashCode4 ^ (operatingSystem == null ? 0 : operatingSystem.hashCode())) * 1000003;
        CrashlyticsReport.Session.Device device = this.f29248j;
        int iHashCode6 = (iHashCode5 ^ (device == null ? 0 : device.hashCode())) * 1000003;
        List list = this.f29249k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f29250l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public boolean isCrashed() {
        return this.f29244f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "Session{generator=" + this.f29239a + ", identifier=" + this.f29240b + ", appQualitySessionId=" + this.f29241c + ", startedAt=" + this.f29242d + ", endedAt=" + this.f29243e + ", crashed=" + this.f29244f + ", app=" + this.f29245g + ", user=" + this.f29246h + ", os=" + this.f29247i + ", device=" + this.f29248j + ", events=" + this.f29249k + ", generatorType=" + this.f29250l + "}";
    }

    private AutoValue_CrashlyticsReport_Session(String str, String str2, String str3, long j10, Long l10, boolean z10, CrashlyticsReport.Session.Application application, CrashlyticsReport.Session.User user, CrashlyticsReport.Session.OperatingSystem operatingSystem, CrashlyticsReport.Session.Device device, List list, int i10) {
        this.f29239a = str;
        this.f29240b = str2;
        this.f29241c = str3;
        this.f29242d = j10;
        this.f29243e = l10;
        this.f29244f = z10;
        this.f29245g = application;
        this.f29246h = user;
        this.f29247i = operatingSystem;
        this.f29248j = device;
        this.f29249k = list;
        this.f29250l = i10;
    }
}
