package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.Session.Event.Device {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f29391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f29395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f29396f;

    static final class Builder extends CrashlyticsReport.Session.Event.Device.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f29397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f29399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f29400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f29401e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f29402f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f29403g;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device build() {
            if (this.f29403g == 31) {
                return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f29397a, this.f29398b, this.f29399c, this.f29400d, this.f29401e, this.f29402f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f29403g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f29403g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f29403g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f29403g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f29403g & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setBatteryLevel(Double d10) {
            this.f29397a = d10;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setBatteryVelocity(int i10) {
            this.f29398b = i10;
            this.f29403g = (byte) (this.f29403g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setDiskUsed(long j10) {
            this.f29402f = j10;
            this.f29403g = (byte) (this.f29403g | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setOrientation(int i10) {
            this.f29400d = i10;
            this.f29403g = (byte) (this.f29403g | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setProximityOn(boolean z10) {
            this.f29399c = z10;
            this.f29403g = (byte) (this.f29403g | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setRamUsed(long j10) {
            this.f29401e = j10;
            this.f29403g = (byte) (this.f29403g | 8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Device device = (CrashlyticsReport.Session.Event.Device) obj;
        Double d10 = this.f29391a;
        if (d10 != null ? d10.equals(device.getBatteryLevel()) : device.getBatteryLevel() == null) {
            if (this.f29392b == device.getBatteryVelocity() && this.f29393c == device.isProximityOn() && this.f29394d == device.getOrientation() && this.f29395e == device.getRamUsed() && this.f29396f == device.getDiskUsed()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    @Nullable
    public Double getBatteryLevel() {
        return this.f29391a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int getBatteryVelocity() {
        return this.f29392b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long getDiskUsed() {
        return this.f29396f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int getOrientation() {
        return this.f29394d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long getRamUsed() {
        return this.f29395e;
    }

    public int hashCode() {
        Double d10 = this.f29391a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f29392b) * 1000003) ^ (this.f29393c ? 1231 : 1237)) * 1000003) ^ this.f29394d) * 1000003;
        long j10 = this.f29395e;
        long j11 = this.f29396f;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public boolean isProximityOn() {
        return this.f29393c;
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f29391a + ", batteryVelocity=" + this.f29392b + ", proximityOn=" + this.f29393c + ", orientation=" + this.f29394d + ", ramUsed=" + this.f29395e + ", diskUsed=" + this.f29396f + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Device(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f29391a = d10;
        this.f29392b = i10;
        this.f29393c = z10;
        this.f29394d = i11;
        this.f29395e = j10;
        this.f29396f = j11;
    }
}
