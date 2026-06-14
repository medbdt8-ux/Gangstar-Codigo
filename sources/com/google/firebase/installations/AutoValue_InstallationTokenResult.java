package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.installations.InstallationTokenResult;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_InstallationTokenResult extends InstallationTokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f29704c;

    static final class Builder extends InstallationTokenResult.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f29706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f29707c;

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult build() {
            String str = "";
            if (this.f29705a == null) {
                str = " token";
            }
            if (this.f29706b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f29707c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new AutoValue_InstallationTokenResult(this.f29705a, this.f29706b.longValue(), this.f29707c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder setToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f29705a = str;
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder setTokenCreationTimestamp(long j10) {
            this.f29707c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder setTokenExpirationTimestamp(long j10) {
            this.f29706b = Long.valueOf(j10);
            return this;
        }

        Builder() {
        }

        private Builder(InstallationTokenResult installationTokenResult) {
            this.f29705a = installationTokenResult.getToken();
            this.f29706b = Long.valueOf(installationTokenResult.getTokenExpirationTimestamp());
            this.f29707c = Long.valueOf(installationTokenResult.getTokenCreationTimestamp());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationTokenResult)) {
            return false;
        }
        InstallationTokenResult installationTokenResult = (InstallationTokenResult) obj;
        return this.f29702a.equals(installationTokenResult.getToken()) && this.f29703b == installationTokenResult.getTokenExpirationTimestamp() && this.f29704c == installationTokenResult.getTokenCreationTimestamp();
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    public String getToken() {
        return this.f29702a;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    public long getTokenCreationTimestamp() {
        return this.f29704c;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    @NonNull
    public long getTokenExpirationTimestamp() {
        return this.f29703b;
    }

    public int hashCode() {
        int iHashCode = (this.f29702a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f29703b;
        long j11 = this.f29704c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    public InstallationTokenResult.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f29702a + ", tokenExpirationTimestamp=" + this.f29703b + ", tokenCreationTimestamp=" + this.f29704c + "}";
    }

    private AutoValue_InstallationTokenResult(String str, long j10, long j11) {
        this.f29702a = str;
        this.f29703b = j10;
        this.f29704c = j11;
    }
}
