package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.Session.Device {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f29284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f29286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f29288i;

    static final class Builder extends CrashlyticsReport.Session.Device.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f29292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f29293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f29294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f29295g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f29296h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f29297i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f29298j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device build() {
            String str;
            String str2;
            String str3;
            if (this.f29298j == 63 && (str = this.f29290b) != null && (str2 = this.f29296h) != null && (str3 = this.f29297i) != null) {
                return new AutoValue_CrashlyticsReport_Session_Device(this.f29289a, str, this.f29291c, this.f29292d, this.f29293e, this.f29294f, this.f29295g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f29298j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f29290b == null) {
                sb2.append(" model");
            }
            if ((this.f29298j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f29298j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f29298j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f29298j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f29298j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f29296h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f29297i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setArch(int i10) {
            this.f29289a = i10;
            this.f29298j = (byte) (this.f29298j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setCores(int i10) {
            this.f29291c = i10;
            this.f29298j = (byte) (this.f29298j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setDiskSpace(long j10) {
            this.f29293e = j10;
            this.f29298j = (byte) (this.f29298j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setManufacturer(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f29296h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setModel(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f29290b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setModelClass(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f29297i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setRam(long j10) {
            this.f29292d = j10;
            this.f29298j = (byte) (this.f29298j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setSimulator(boolean z10) {
            this.f29294f = z10;
            this.f29298j = (byte) (this.f29298j | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setState(int i10) {
            this.f29295g = i10;
            this.f29298j = (byte) (this.f29298j | 32);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Device device = (CrashlyticsReport.Session.Device) obj;
        return this.f29280a == device.getArch() && this.f29281b.equals(device.getModel()) && this.f29282c == device.getCores() && this.f29283d == device.getRam() && this.f29284e == device.getDiskSpace() && this.f29285f == device.isSimulator() && this.f29286g == device.getState() && this.f29287h.equals(device.getManufacturer()) && this.f29288i.equals(device.getModelClass());
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    public int getArch() {
        return this.f29280a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int getCores() {
        return this.f29282c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long getDiskSpace() {
        return this.f29284e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    public String getManufacturer() {
        return this.f29287h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    public String getModel() {
        return this.f29281b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    @NonNull
    public String getModelClass() {
        return this.f29288i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long getRam() {
        return this.f29283d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int getState() {
        return this.f29286g;
    }

    public int hashCode() {
        int iHashCode = (((((this.f29280a ^ 1000003) * 1000003) ^ this.f29281b.hashCode()) * 1000003) ^ this.f29282c) * 1000003;
        long j10 = this.f29283d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f29284e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f29285f ? 1231 : 1237)) * 1000003) ^ this.f29286g) * 1000003) ^ this.f29287h.hashCode()) * 1000003) ^ this.f29288i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public boolean isSimulator() {
        return this.f29285f;
    }

    public String toString() {
        return "Device{arch=" + this.f29280a + ", model=" + this.f29281b + ", cores=" + this.f29282c + ", ram=" + this.f29283d + ", diskSpace=" + this.f29284e + ", simulator=" + this.f29285f + ", state=" + this.f29286g + ", manufacturer=" + this.f29287h + ", modelClass=" + this.f29288i + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Device(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f29280a = i10;
        this.f29281b = str;
        this.f29282c = i11;
        this.f29283d = j10;
        this.f29284e = j11;
        this.f29285f = z10;
        this.f29286g = i12;
        this.f29287h = str2;
        this.f29288i = str3;
    }
}
