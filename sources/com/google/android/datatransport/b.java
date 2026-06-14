package com.google.android.datatransport;

import androidx.annotation.Nullable;
import com.google.android.datatransport.EventContext;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class b extends EventContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f20507c;

    /* JADX INFO: renamed from: com.google.android.datatransport.b$b, reason: collision with other inner class name */
    static final class C0291b extends EventContext.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f20509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f20510c;

        C0291b() {
        }

        @Override // com.google.android.datatransport.EventContext.a
        public EventContext build() {
            return new b(this.f20508a, this.f20509b, this.f20510c);
        }

        @Override // com.google.android.datatransport.EventContext.a
        public EventContext.a setExperimentIdsClear(byte[] bArr) {
            this.f20509b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.a
        public EventContext.a setExperimentIdsEncrypted(byte[] bArr) {
            this.f20510c = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.a
        public EventContext.a setPseudonymousId(String str) {
            this.f20508a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventContext)) {
            return false;
        }
        EventContext eventContext = (EventContext) obj;
        String str = this.f20505a;
        if (str != null ? str.equals(eventContext.getPseudonymousId()) : eventContext.getPseudonymousId() == null) {
            boolean z10 = eventContext instanceof b;
            if (Arrays.equals(this.f20506b, z10 ? ((b) eventContext).f20506b : eventContext.getExperimentIdsClear())) {
                if (Arrays.equals(this.f20507c, z10 ? ((b) eventContext).f20507c : eventContext.getExperimentIdsEncrypted())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.EventContext
    @Nullable
    public byte[] getExperimentIdsClear() {
        return this.f20506b;
    }

    @Override // com.google.android.datatransport.EventContext
    @Nullable
    public byte[] getExperimentIdsEncrypted() {
        return this.f20507c;
    }

    @Override // com.google.android.datatransport.EventContext
    @Nullable
    public String getPseudonymousId() {
        return this.f20505a;
    }

    public int hashCode() {
        String str = this.f20505a;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20506b)) * 1000003) ^ Arrays.hashCode(this.f20507c);
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.f20505a + ", experimentIdsClear=" + Arrays.toString(this.f20506b) + ", experimentIdsEncrypted=" + Arrays.toString(this.f20507c) + "}";
    }

    private b(String str, byte[] bArr, byte[] bArr2) {
        this.f20505a = str;
        this.f20506b = bArr;
        this.f20507c = bArr2;
    }
}
