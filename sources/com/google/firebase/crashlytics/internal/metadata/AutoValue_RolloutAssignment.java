package com.google.firebase.crashlytics.internal.metadata;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28973f;

    AutoValue_RolloutAssignment(String str, String str2, String str3, String str4, long j10) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f28969b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f28970c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f28971d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f28972e = str4;
        this.f28973f = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RolloutAssignment)) {
            return false;
        }
        RolloutAssignment rolloutAssignment = (RolloutAssignment) obj;
        return this.f28969b.equals(rolloutAssignment.getRolloutId()) && this.f28970c.equals(rolloutAssignment.getParameterKey()) && this.f28971d.equals(rolloutAssignment.getParameterValue()) && this.f28972e.equals(rolloutAssignment.getVariantId()) && this.f28973f == rolloutAssignment.getTemplateVersion();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String getParameterKey() {
        return this.f28970c;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String getParameterValue() {
        return this.f28971d;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String getRolloutId() {
        return this.f28969b;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public long getTemplateVersion() {
        return this.f28973f;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String getVariantId() {
        return this.f28972e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f28969b.hashCode() ^ 1000003) * 1000003) ^ this.f28970c.hashCode()) * 1000003) ^ this.f28971d.hashCode()) * 1000003) ^ this.f28972e.hashCode()) * 1000003;
        long j10 = this.f28973f;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f28969b + ", parameterKey=" + this.f28970c + ", parameterValue=" + this.f28971d + ", variantId=" + this.f28972e + ", templateVersion=" + this.f28973f + "}";
    }
}
