package com.google.android.datatransport.runtime.backends;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class a extends BackendRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f20800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20801b;

    static final class b extends BackendRequest.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f20802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f20803b;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.a
        public BackendRequest build() {
            String str = "";
            if (this.f20802a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f20802a, this.f20803b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.a
        public BackendRequest.a setEvents(Iterable<EventInternal> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f20802a = iterable;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.a
        public BackendRequest.a setExtras(@Nullable byte[] bArr) {
            this.f20803b = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendRequest)) {
            return false;
        }
        BackendRequest backendRequest = (BackendRequest) obj;
        if (this.f20800a.equals(backendRequest.getEvents())) {
            if (Arrays.equals(this.f20801b, backendRequest instanceof a ? ((a) backendRequest).f20801b : backendRequest.getExtras())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    public Iterable<EventInternal> getEvents() {
        return this.f20800a;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    @Nullable
    public byte[] getExtras() {
        return this.f20801b;
    }

    public int hashCode() {
        return ((this.f20800a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20801b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f20800a + ", extras=" + Arrays.toString(this.f20801b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f20800a = iterable;
        this.f20801b = bArr;
    }
}
