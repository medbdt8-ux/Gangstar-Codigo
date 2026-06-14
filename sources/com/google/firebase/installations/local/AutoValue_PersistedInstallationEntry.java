package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PersistedInstallation.RegistrationStatus f29758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f29759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f29760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f29761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f29762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29763h;

    static final class Builder extends PersistedInstallationEntry.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PersistedInstallation.RegistrationStatus f29765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f29767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f29768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f29769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f29770g;

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry build() {
            String str = "";
            if (this.f29765b == null) {
                str = " registrationStatus";
            }
            if (this.f29768e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f29769f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new AutoValue_PersistedInstallationEntry(this.f29764a, this.f29765b, this.f29766c, this.f29767d, this.f29768e.longValue(), this.f29769f.longValue(), this.f29770g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setAuthToken(@Nullable String str) {
            this.f29766c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setExpiresInSecs(long j10) {
            this.f29768e = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setFirebaseInstallationId(String str) {
            this.f29764a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setFisError(@Nullable String str) {
            this.f29770g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setRefreshToken(@Nullable String str) {
            this.f29767d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setRegistrationStatus(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f29765b = registrationStatus;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder setTokenCreationEpochInSecs(long j10) {
            this.f29769f = Long.valueOf(j10);
            return this;
        }

        Builder() {
        }

        private Builder(PersistedInstallationEntry persistedInstallationEntry) {
            this.f29764a = persistedInstallationEntry.getFirebaseInstallationId();
            this.f29765b = persistedInstallationEntry.getRegistrationStatus();
            this.f29766c = persistedInstallationEntry.getAuthToken();
            this.f29767d = persistedInstallationEntry.getRefreshToken();
            this.f29768e = Long.valueOf(persistedInstallationEntry.getExpiresInSecs());
            this.f29769f = Long.valueOf(persistedInstallationEntry.getTokenCreationEpochInSecs());
            this.f29770g = persistedInstallationEntry.getFisError();
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedInstallationEntry)) {
            return false;
        }
        PersistedInstallationEntry persistedInstallationEntry = (PersistedInstallationEntry) obj;
        String str3 = this.f29757b;
        if (str3 != null ? str3.equals(persistedInstallationEntry.getFirebaseInstallationId()) : persistedInstallationEntry.getFirebaseInstallationId() == null) {
            if (this.f29758c.equals(persistedInstallationEntry.getRegistrationStatus()) && ((str = this.f29759d) != null ? str.equals(persistedInstallationEntry.getAuthToken()) : persistedInstallationEntry.getAuthToken() == null) && ((str2 = this.f29760e) != null ? str2.equals(persistedInstallationEntry.getRefreshToken()) : persistedInstallationEntry.getRefreshToken() == null) && this.f29761f == persistedInstallationEntry.getExpiresInSecs() && this.f29762g == persistedInstallationEntry.getTokenCreationEpochInSecs()) {
                String str4 = this.f29763h;
                if (str4 == null) {
                    if (persistedInstallationEntry.getFisError() == null) {
                        return true;
                    }
                } else if (str4.equals(persistedInstallationEntry.getFisError())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getAuthToken() {
        return this.f29759d;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getExpiresInSecs() {
        return this.f29761f;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getFirebaseInstallationId() {
        return this.f29757b;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getFisError() {
        return this.f29763h;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @Nullable
    public String getRefreshToken() {
        return this.f29760e;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    @NonNull
    public PersistedInstallation.RegistrationStatus getRegistrationStatus() {
        return this.f29758c;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getTokenCreationEpochInSecs() {
        return this.f29762g;
    }

    public int hashCode() {
        String str = this.f29757b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f29758c.hashCode()) * 1000003;
        String str2 = this.f29759d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f29760e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f29761f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f29762g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f29763h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public PersistedInstallationEntry.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f29757b + ", registrationStatus=" + this.f29758c + ", authToken=" + this.f29759d + ", refreshToken=" + this.f29760e + ", expiresInSecs=" + this.f29761f + ", tokenCreationEpochInSecs=" + this.f29762g + ", fisError=" + this.f29763h + "}";
    }

    private AutoValue_PersistedInstallationEntry(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j10, long j11, String str4) {
        this.f29757b = str;
        this.f29758c = registrationStatus;
        this.f29759d = str2;
        this.f29760e = str3;
        this.f29761f = j10;
        this.f29762g = j11;
        this.f29763h = str4;
    }
}
