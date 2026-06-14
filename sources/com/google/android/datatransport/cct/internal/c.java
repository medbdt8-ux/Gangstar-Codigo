package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class c extends BatchedLogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f20667a;

    c(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f20667a = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BatchedLogRequest) {
            return this.f20667a.equals(((BatchedLogRequest) obj).getLogRequests());
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.BatchedLogRequest
    @NonNull
    @Encodable.Field(name = "logRequest")
    public List<LogRequest> getLogRequests() {
        return this.f20667a;
    }

    public int hashCode() {
        return this.f20667a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f20667a + "}";
    }
}
