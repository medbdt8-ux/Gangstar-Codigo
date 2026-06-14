package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f30278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DataCollectionStatus f30279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f30280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30281g;

    public SessionInfo(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10, @NotNull DataCollectionStatus dataCollectionStatus, @NotNull String firebaseInstallationId, @NotNull String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f30275a = sessionId;
        this.f30276b = firstSessionId;
        this.f30277c = i10;
        this.f30278d = j10;
        this.f30279e = dataCollectionStatus;
        this.f30280f = firebaseInstallationId;
        this.f30281g = firebaseAuthenticationToken;
    }

    @NotNull
    public final String component1() {
        return this.f30275a;
    }

    @NotNull
    public final String component2() {
        return this.f30276b;
    }

    public final int component3() {
        return this.f30277c;
    }

    public final long component4() {
        return this.f30278d;
    }

    @NotNull
    public final DataCollectionStatus component5() {
        return this.f30279e;
    }

    @NotNull
    public final String component6() {
        return this.f30280f;
    }

    @NotNull
    public final String component7() {
        return this.f30281g;
    }

    @NotNull
    public final SessionInfo copy(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10, @NotNull DataCollectionStatus dataCollectionStatus, @NotNull String firebaseInstallationId, @NotNull String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new SessionInfo(sessionId, firstSessionId, i10, j10, dataCollectionStatus, firebaseInstallationId, firebaseAuthenticationToken);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionInfo)) {
            return false;
        }
        SessionInfo sessionInfo = (SessionInfo) obj;
        return Intrinsics.areEqual(this.f30275a, sessionInfo.f30275a) && Intrinsics.areEqual(this.f30276b, sessionInfo.f30276b) && this.f30277c == sessionInfo.f30277c && this.f30278d == sessionInfo.f30278d && Intrinsics.areEqual(this.f30279e, sessionInfo.f30279e) && Intrinsics.areEqual(this.f30280f, sessionInfo.f30280f) && Intrinsics.areEqual(this.f30281g, sessionInfo.f30281g);
    }

    @NotNull
    public final DataCollectionStatus getDataCollectionStatus() {
        return this.f30279e;
    }

    public final long getEventTimestampUs() {
        return this.f30278d;
    }

    @NotNull
    public final String getFirebaseAuthenticationToken() {
        return this.f30281g;
    }

    @NotNull
    public final String getFirebaseInstallationId() {
        return this.f30280f;
    }

    @NotNull
    public final String getFirstSessionId() {
        return this.f30276b;
    }

    @NotNull
    public final String getSessionId() {
        return this.f30275a;
    }

    public final int getSessionIndex() {
        return this.f30277c;
    }

    public int hashCode() {
        return (((((((((((this.f30275a.hashCode() * 31) + this.f30276b.hashCode()) * 31) + Integer.hashCode(this.f30277c)) * 31) + Long.hashCode(this.f30278d)) * 31) + this.f30279e.hashCode()) * 31) + this.f30280f.hashCode()) * 31) + this.f30281g.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionInfo(sessionId=" + this.f30275a + ", firstSessionId=" + this.f30276b + ", sessionIndex=" + this.f30277c + ", eventTimestampUs=" + this.f30278d + ", dataCollectionStatus=" + this.f30279e + ", firebaseInstallationId=" + this.f30280f + ", firebaseAuthenticationToken=" + this.f30281g + ')';
    }
}
