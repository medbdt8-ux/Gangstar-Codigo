package io.bidmachine.internal.version;

import io.bidmachine.util.version.Version;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VersionMilestone {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Version f57092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f57095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f57096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f57097f;

    public VersionMilestone(@NotNull Version version, int i10, long j10, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.f57092a = version;
        this.f57093b = i10;
        this.f57094c = j10;
        this.f57095d = j11;
        this.f57096e = j12;
        this.f57097f = j13;
    }

    @NotNull
    public final Version component1() {
        return this.f57092a;
    }

    public final int component2() {
        return this.f57093b;
    }

    public final long component3() {
        return this.f57094c;
    }

    public final long component4() {
        return this.f57095d;
    }

    public final long component5() {
        return this.f57096e;
    }

    public final long component6() {
        return this.f57097f;
    }

    @NotNull
    public final VersionMilestone copy(@NotNull Version version, int i10, long j10, long j11, long j12, long j13) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new VersionMilestone(version, i10, j10, j11, j12, j13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VersionMilestone)) {
            return false;
        }
        VersionMilestone versionMilestone = (VersionMilestone) obj;
        return Intrinsics.areEqual(this.f57092a, versionMilestone.f57092a) && this.f57093b == versionMilestone.f57093b && this.f57094c == versionMilestone.f57094c && this.f57095d == versionMilestone.f57095d && this.f57096e == versionMilestone.f57096e && this.f57097f == versionMilestone.f57097f;
    }

    public final long getCurrentSessionDuration() {
        return this.f57096e;
    }

    public final long getFirstSessionTime() {
        return this.f57094c;
    }

    public final long getLastSessionDuration() {
        return this.f57097f;
    }

    public final long getLastSessionTime() {
        return this.f57095d;
    }

    public final int getSessionCount() {
        return this.f57093b;
    }

    @NotNull
    public final Version getVersion() {
        return this.f57092a;
    }

    public int hashCode() {
        return (((((((((this.f57092a.hashCode() * 31) + Integer.hashCode(this.f57093b)) * 31) + Long.hashCode(this.f57094c)) * 31) + Long.hashCode(this.f57095d)) * 31) + Long.hashCode(this.f57096e)) * 31) + Long.hashCode(this.f57097f);
    }

    @NotNull
    public String toString() {
        return "VersionMilestone(version=" + this.f57092a + ", sessionCount=" + this.f57093b + ", firstSessionTime=" + this.f57094c + ", lastSessionTime=" + this.f57095d + ", currentSessionDuration=" + this.f57096e + ", lastSessionDuration=" + this.f57097f + ')';
    }
}
