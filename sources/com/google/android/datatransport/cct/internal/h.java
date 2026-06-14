package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.ExternalPrivacyContext;

/* JADX INFO: loaded from: classes5.dex */
final class h extends ExternalPrivacyContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExternalPRequestContext f20682a;

    static final class b extends ExternalPrivacyContext.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ExternalPRequestContext f20683a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.a
        public ExternalPrivacyContext build() {
            return new h(this.f20683a);
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.a
        public ExternalPrivacyContext.a setPrequest(@Nullable ExternalPRequestContext externalPRequestContext) {
            this.f20683a = externalPRequestContext;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExternalPrivacyContext)) {
            return false;
        }
        ExternalPRequestContext externalPRequestContext = this.f20682a;
        ExternalPRequestContext prequest = ((ExternalPrivacyContext) obj).getPrequest();
        return externalPRequestContext == null ? prequest == null : externalPRequestContext.equals(prequest);
    }

    @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext
    @Nullable
    public ExternalPRequestContext getPrequest() {
        return this.f20682a;
    }

    public int hashCode() {
        ExternalPRequestContext externalPRequestContext = this.f20682a;
        return (externalPRequestContext == null ? 0 : externalPRequestContext.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f20682a + "}";
    }

    private h(ExternalPRequestContext externalPRequestContext) {
        this.f20682a = externalPRequestContext;
    }
}
