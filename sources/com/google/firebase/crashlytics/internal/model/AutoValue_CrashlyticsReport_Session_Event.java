package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.Session.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application f29301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Device f29302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Log f29303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.RolloutsState f29304f;

    static final class Builder extends CrashlyticsReport.Session.Event.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f29305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application f29307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Device f29308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Log f29309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.RolloutsState f29310f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f29311g;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event build() {
            String str;
            CrashlyticsReport.Session.Event.Application application;
            CrashlyticsReport.Session.Event.Device device;
            if (this.f29311g == 1 && (str = this.f29306b) != null && (application = this.f29307c) != null && (device = this.f29308d) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event(this.f29305a, str, application, device, this.f29309e, this.f29310f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f29311g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f29306b == null) {
                sb2.append(" type");
            }
            if (this.f29307c == null) {
                sb2.append(" app");
            }
            if (this.f29308d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setApp(CrashlyticsReport.Session.Event.Application application) {
            if (application == null) {
                throw new NullPointerException("Null app");
            }
            this.f29307c = application;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setDevice(CrashlyticsReport.Session.Event.Device device) {
            if (device == null) {
                throw new NullPointerException("Null device");
            }
            this.f29308d = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setLog(CrashlyticsReport.Session.Event.Log log) {
            this.f29309e = log;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setRollouts(CrashlyticsReport.Session.Event.RolloutsState rolloutsState) {
            this.f29310f = rolloutsState;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setTimestamp(long j10) {
            this.f29305a = j10;
            this.f29311g = (byte) (this.f29311g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setType(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f29306b = str;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Event event) {
            this.f29305a = event.getTimestamp();
            this.f29306b = event.getType();
            this.f29307c = event.getApp();
            this.f29308d = event.getDevice();
            this.f29309e = event.getLog();
            this.f29310f = event.getRollouts();
            this.f29311g = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.Session.Event.Log log;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event)) {
            return false;
        }
        CrashlyticsReport.Session.Event event = (CrashlyticsReport.Session.Event) obj;
        if (this.f29299a == event.getTimestamp() && this.f29300b.equals(event.getType()) && this.f29301c.equals(event.getApp()) && this.f29302d.equals(event.getDevice()) && ((log = this.f29303e) != null ? log.equals(event.getLog()) : event.getLog() == null)) {
            CrashlyticsReport.Session.Event.RolloutsState rolloutsState = this.f29304f;
            if (rolloutsState == null) {
                if (event.getRollouts() == null) {
                    return true;
                }
            } else if (rolloutsState.equals(event.getRollouts())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    public CrashlyticsReport.Session.Event.Application getApp() {
        return this.f29301c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    public CrashlyticsReport.Session.Event.Device getDevice() {
        return this.f29302d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @Nullable
    public CrashlyticsReport.Session.Event.Log getLog() {
        return this.f29303e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @Nullable
    public CrashlyticsReport.Session.Event.RolloutsState getRollouts() {
        return this.f29304f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public long getTimestamp() {
        return this.f29299a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    @NonNull
    public String getType() {
        return this.f29300b;
    }

    public int hashCode() {
        long j10 = this.f29299a;
        int iHashCode = (((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f29300b.hashCode()) * 1000003) ^ this.f29301c.hashCode()) * 1000003) ^ this.f29302d.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Log log = this.f29303e;
        int iHashCode2 = (iHashCode ^ (log == null ? 0 : log.hashCode())) * 1000003;
        CrashlyticsReport.Session.Event.RolloutsState rolloutsState = this.f29304f;
        return iHashCode2 ^ (rolloutsState != null ? rolloutsState.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "Event{timestamp=" + this.f29299a + ", type=" + this.f29300b + ", app=" + this.f29301c + ", device=" + this.f29302d + ", log=" + this.f29303e + ", rollouts=" + this.f29304f + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event(long j10, String str, CrashlyticsReport.Session.Event.Application application, CrashlyticsReport.Session.Event.Device device, CrashlyticsReport.Session.Event.Log log, CrashlyticsReport.Session.Event.RolloutsState rolloutsState) {
        this.f29299a = j10;
        this.f29300b = str;
        this.f29301c = application;
        this.f29302d = device;
        this.f29303e = log;
        this.f29304f = rolloutsState;
    }
}
