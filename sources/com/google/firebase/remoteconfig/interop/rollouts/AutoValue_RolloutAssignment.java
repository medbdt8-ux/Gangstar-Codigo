package com.google.firebase.remoteconfig.interop.rollouts;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f30139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f30140f;

    static final class Builder extends RolloutAssignment.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f30141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f30142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f30143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f30144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f30145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f30146f;

        Builder() {
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment build() {
            if (this.f30146f == 1 && this.f30141a != null && this.f30142b != null && this.f30143c != null && this.f30144d != null) {
                return new AutoValue_RolloutAssignment(this.f30141a, this.f30142b, this.f30143c, this.f30144d, this.f30145e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f30141a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f30142b == null) {
                sb2.append(" variantId");
            }
            if (this.f30143c == null) {
                sb2.append(" parameterKey");
            }
            if (this.f30144d == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f30146f) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder setParameterKey(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f30143c = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder setParameterValue(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f30144d = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder setRolloutId(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f30141a = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder setTemplateVersion(long j10) {
            this.f30145e = j10;
            this.f30146f = (byte) (this.f30146f | 1);
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder setVariantId(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f30142b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RolloutAssignment)) {
            return false;
        }
        RolloutAssignment rolloutAssignment = (RolloutAssignment) obj;
        return this.f30136b.equals(rolloutAssignment.getRolloutId()) && this.f30137c.equals(rolloutAssignment.getVariantId()) && this.f30138d.equals(rolloutAssignment.getParameterKey()) && this.f30139e.equals(rolloutAssignment.getParameterValue()) && this.f30140f == rolloutAssignment.getTemplateVersion();
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    @NonNull
    public String getParameterKey() {
        return this.f30138d;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    @NonNull
    public String getParameterValue() {
        return this.f30139e;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    @NonNull
    public String getRolloutId() {
        return this.f30136b;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public long getTemplateVersion() {
        return this.f30140f;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    @NonNull
    public String getVariantId() {
        return this.f30137c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f30136b.hashCode() ^ 1000003) * 1000003) ^ this.f30137c.hashCode()) * 1000003) ^ this.f30138d.hashCode()) * 1000003) ^ this.f30139e.hashCode()) * 1000003;
        long j10 = this.f30140f;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f30136b + ", variantId=" + this.f30137c + ", parameterKey=" + this.f30138d + ", parameterValue=" + this.f30139e + ", templateVersion=" + this.f30140f + "}";
    }

    private AutoValue_RolloutAssignment(String str, String str2, String str3, String str4, long j10) {
        this.f30136b = str;
        this.f30137c = str2;
        this.f30138d = str3;
        this.f30139e = str4;
        this.f30140f = j10;
    }
}
