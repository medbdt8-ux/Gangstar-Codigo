package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes5.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f25914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25915b;

    zza(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f25914a = pendingIntent;
        this.f25915b = z10;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final PendingIntent c() {
        return this.f25914a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f25914a.equals(reviewInfo.c()) && this.f25915b == reviewInfo.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25914a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f25915b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f25914a.toString() + ", isNoOp=" + this.f25915b + "}";
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean zzb() {
        return this.f25915b;
    }
}
