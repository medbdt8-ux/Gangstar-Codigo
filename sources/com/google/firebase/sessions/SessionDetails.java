package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f30253d;

    public SessionDetails(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f30250a = sessionId;
        this.f30251b = firstSessionId;
        this.f30252c = i10;
        this.f30253d = j10;
    }

    public static /* synthetic */ SessionDetails copy$default(SessionDetails sessionDetails, String str, String str2, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sessionDetails.f30250a;
        }
        if ((i11 & 2) != 0) {
            str2 = sessionDetails.f30251b;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            i10 = sessionDetails.f30252c;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            j10 = sessionDetails.f30253d;
        }
        return sessionDetails.copy(str, str3, i12, j10);
    }

    @NotNull
    public final String component1() {
        return this.f30250a;
    }

    @NotNull
    public final String component2() {
        return this.f30251b;
    }

    public final int component3() {
        return this.f30252c;
    }

    public final long component4() {
        return this.f30253d;
    }

    @NotNull
    public final SessionDetails copy(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        return new SessionDetails(sessionId, firstSessionId, i10, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionDetails)) {
            return false;
        }
        SessionDetails sessionDetails = (SessionDetails) obj;
        return Intrinsics.areEqual(this.f30250a, sessionDetails.f30250a) && Intrinsics.areEqual(this.f30251b, sessionDetails.f30251b) && this.f30252c == sessionDetails.f30252c && this.f30253d == sessionDetails.f30253d;
    }

    @NotNull
    public final String getFirstSessionId() {
        return this.f30251b;
    }

    @NotNull
    public final String getSessionId() {
        return this.f30250a;
    }

    public final int getSessionIndex() {
        return this.f30252c;
    }

    public final long getSessionStartTimestampUs() {
        return this.f30253d;
    }

    public int hashCode() {
        return (((((this.f30250a.hashCode() * 31) + this.f30251b.hashCode()) * 31) + Integer.hashCode(this.f30252c)) * 31) + Long.hashCode(this.f30253d);
    }

    @NotNull
    public String toString() {
        return "SessionDetails(sessionId=" + this.f30250a + ", firstSessionId=" + this.f30251b + ", sessionIndex=" + this.f30252c + ", sessionStartTimestampUs=" + this.f30253d + ')';
    }
}
