package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.TransportContext;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class d extends TransportContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f20830c;

    static final class b extends TransportContext.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f20832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f20833c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.a
        public TransportContext build() {
            String str = "";
            if (this.f20831a == null) {
                str = " backendName";
            }
            if (this.f20833c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f20831a, this.f20832b, this.f20833c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.a
        public TransportContext.a setBackendName(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f20831a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.a
        public TransportContext.a setExtras(@Nullable byte[] bArr) {
            this.f20832b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.a
        public TransportContext.a setPriority(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f20833c = priority;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransportContext)) {
            return false;
        }
        TransportContext transportContext = (TransportContext) obj;
        if (this.f20828a.equals(transportContext.getBackendName())) {
            if (Arrays.equals(this.f20829b, transportContext instanceof d ? ((d) transportContext).f20829b : transportContext.getExtras()) && this.f20830c.equals(transportContext.getPriority())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    public String getBackendName() {
        return this.f20828a;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    @Nullable
    public byte[] getExtras() {
        return this.f20829b;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Priority getPriority() {
        return this.f20830c;
    }

    public int hashCode() {
        return ((((this.f20828a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20829b)) * 1000003) ^ this.f20830c.hashCode();
    }

    private d(String str, byte[] bArr, Priority priority) {
        this.f20828a = str;
        this.f20829b = bArr;
        this.f20830c = priority;
    }
}
