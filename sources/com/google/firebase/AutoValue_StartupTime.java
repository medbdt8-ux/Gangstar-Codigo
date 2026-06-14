package com.google.firebase;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StartupTime extends StartupTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28459c;

    AutoValue_StartupTime(long j10, long j11, long j12) {
        this.f28457a = j10;
        this.f28458b = j11;
        this.f28459c = j12;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StartupTime)) {
            return false;
        }
        StartupTime startupTime = (StartupTime) obj;
        return this.f28457a == startupTime.getEpochMillis() && this.f28458b == startupTime.getElapsedRealtime() && this.f28459c == startupTime.getUptimeMillis();
    }

    @Override // com.google.firebase.StartupTime
    public long getElapsedRealtime() {
        return this.f28458b;
    }

    @Override // com.google.firebase.StartupTime
    public long getEpochMillis() {
        return this.f28457a;
    }

    @Override // com.google.firebase.StartupTime
    public long getUptimeMillis() {
        return this.f28459c;
    }

    public int hashCode() {
        long j10 = this.f28457a;
        long j11 = this.f28458b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f28459c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f28457a + ", elapsedRealtime=" + this.f28458b + ", uptimeMillis=" + this.f28459c + "}";
    }
}
