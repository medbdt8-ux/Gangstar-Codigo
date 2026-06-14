package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes5.dex */
final class k extends LogResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20716a;

    k(long j10) {
        this.f20716a = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LogResponse) && this.f20716a == ((LogResponse) obj).getNextRequestWaitMillis();
    }

    @Override // com.google.android.datatransport.cct.internal.LogResponse
    public long getNextRequestWaitMillis() {
        return this.f20716a;
    }

    public int hashCode() {
        long j10 = this.f20716a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f20716a + "}";
    }
}
