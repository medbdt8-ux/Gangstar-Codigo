package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StaticSessionData_DeviceData extends StaticSessionData.DeviceData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f29445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f29446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f29447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f29449i;

    AutoValue_StaticSessionData_DeviceData(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f29441a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f29442b = str;
        this.f29443c = i11;
        this.f29444d = j10;
        this.f29445e = j11;
        this.f29446f = z10;
        this.f29447g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f29448h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f29449i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int arch() {
        return this.f29441a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int availableProcessors() {
        return this.f29443c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public long diskSpace() {
        return this.f29445e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.DeviceData)) {
            return false;
        }
        StaticSessionData.DeviceData deviceData = (StaticSessionData.DeviceData) obj;
        return this.f29441a == deviceData.arch() && this.f29442b.equals(deviceData.model()) && this.f29443c == deviceData.availableProcessors() && this.f29444d == deviceData.totalRam() && this.f29445e == deviceData.diskSpace() && this.f29446f == deviceData.isEmulator() && this.f29447g == deviceData.state() && this.f29448h.equals(deviceData.manufacturer()) && this.f29449i.equals(deviceData.modelClass());
    }

    public int hashCode() {
        int iHashCode = (((((this.f29441a ^ 1000003) * 1000003) ^ this.f29442b.hashCode()) * 1000003) ^ this.f29443c) * 1000003;
        long j10 = this.f29444d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f29445e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f29446f ? 1231 : 1237)) * 1000003) ^ this.f29447g) * 1000003) ^ this.f29448h.hashCode()) * 1000003) ^ this.f29449i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public boolean isEmulator() {
        return this.f29446f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String manufacturer() {
        return this.f29448h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String model() {
        return this.f29442b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String modelClass() {
        return this.f29449i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int state() {
        return this.f29447g;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f29441a + ", model=" + this.f29442b + ", availableProcessors=" + this.f29443c + ", totalRam=" + this.f29444d + ", diskSpace=" + this.f29445e + ", isEmulator=" + this.f29446f + ", state=" + this.f29447g + ", manufacturer=" + this.f29448h + ", modelClass=" + this.f29449i + "}";
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public long totalRam() {
        return this.f29444d;
    }
}
