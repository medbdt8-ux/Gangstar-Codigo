package com.google.firebase.heartbeatinfo;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_HeartBeatResult extends HeartBeatResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f29683b;

    AutoValue_HeartBeatResult(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f29682a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f29683b = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeartBeatResult)) {
            return false;
        }
        HeartBeatResult heartBeatResult = (HeartBeatResult) obj;
        return this.f29682a.equals(heartBeatResult.getUserAgent()) && this.f29683b.equals(heartBeatResult.getUsedDates());
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    public List<String> getUsedDates() {
        return this.f29683b;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatResult
    public String getUserAgent() {
        return this.f29682a;
    }

    public int hashCode() {
        return ((this.f29682a.hashCode() ^ 1000003) * 1000003) ^ this.f29683b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f29682a + ", usedDates=" + this.f29683b + "}";
    }
}
