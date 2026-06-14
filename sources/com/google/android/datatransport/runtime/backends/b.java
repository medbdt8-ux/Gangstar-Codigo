package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

/* JADX INFO: loaded from: classes5.dex */
final class b extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BackendResponse.Status f20804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20805b;

    b(BackendResponse.Status status, long j10) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f20804a = status;
        this.f20805b = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f20804a.equals(backendResponse.getStatus()) && this.f20805b == backendResponse.getNextRequestWaitMillis();
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long getNextRequestWaitMillis() {
        return this.f20805b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status getStatus() {
        return this.f20804a;
    }

    public int hashCode() {
        int iHashCode = (this.f20804a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f20805b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f20804a + ", nextRequestWaitMillis=" + this.f20805b + "}";
    }
}
