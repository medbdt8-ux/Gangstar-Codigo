package com.google.firebase.heartbeatinfo;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_SdkHeartBeatResult extends SdkHeartBeatResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29685b;

    AutoValue_SdkHeartBeatResult(String str, long j10) {
        if (str == null) {
            throw new NullPointerException("Null sdkName");
        }
        this.f29684a = str;
        this.f29685b = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkHeartBeatResult)) {
            return false;
        }
        SdkHeartBeatResult sdkHeartBeatResult = (SdkHeartBeatResult) obj;
        return this.f29684a.equals(sdkHeartBeatResult.getSdkName()) && this.f29685b == sdkHeartBeatResult.getMillis();
    }

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    public long getMillis() {
        return this.f29685b;
    }

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    public String getSdkName() {
        return this.f29684a;
    }

    public int hashCode() {
        int iHashCode = (this.f29684a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f29685b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SdkHeartBeatResult{sdkName=" + this.f29684a + ", millis=" + this.f29685b + "}";
    }
}
