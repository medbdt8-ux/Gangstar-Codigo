package com.google.firebase.sessions.settings;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionConfigs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f30326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Double f30327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f30328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f30329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f30330e;

    public SessionConfigs(@Nullable Boolean bool, @Nullable Double d10, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10) {
        this.f30326a = bool;
        this.f30327b = d10;
        this.f30328c = num;
        this.f30329d = num2;
        this.f30330e = l10;
    }

    public static /* synthetic */ SessionConfigs copy$default(SessionConfigs sessionConfigs, Boolean bool, Double d10, Integer num, Integer num2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = sessionConfigs.f30326a;
        }
        if ((i10 & 2) != 0) {
            d10 = sessionConfigs.f30327b;
        }
        Double d11 = d10;
        if ((i10 & 4) != 0) {
            num = sessionConfigs.f30328c;
        }
        Integer num3 = num;
        if ((i10 & 8) != 0) {
            num2 = sessionConfigs.f30329d;
        }
        Integer num4 = num2;
        if ((i10 & 16) != 0) {
            l10 = sessionConfigs.f30330e;
        }
        return sessionConfigs.copy(bool, d11, num3, num4, l10);
    }

    @Nullable
    public final Boolean component1() {
        return this.f30326a;
    }

    @Nullable
    public final Double component2() {
        return this.f30327b;
    }

    @Nullable
    public final Integer component3() {
        return this.f30328c;
    }

    @Nullable
    public final Integer component4() {
        return this.f30329d;
    }

    @Nullable
    public final Long component5() {
        return this.f30330e;
    }

    @NotNull
    public final SessionConfigs copy(@Nullable Boolean bool, @Nullable Double d10, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10) {
        return new SessionConfigs(bool, d10, num, num2, l10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionConfigs)) {
            return false;
        }
        SessionConfigs sessionConfigs = (SessionConfigs) obj;
        return Intrinsics.areEqual(this.f30326a, sessionConfigs.f30326a) && Intrinsics.areEqual((Object) this.f30327b, (Object) sessionConfigs.f30327b) && Intrinsics.areEqual(this.f30328c, sessionConfigs.f30328c) && Intrinsics.areEqual(this.f30329d, sessionConfigs.f30329d) && Intrinsics.areEqual(this.f30330e, sessionConfigs.f30330e);
    }

    @Nullable
    public final Integer getCacheDuration() {
        return this.f30329d;
    }

    @Nullable
    public final Long getCacheUpdatedTime() {
        return this.f30330e;
    }

    @Nullable
    public final Boolean getSessionEnabled() {
        return this.f30326a;
    }

    @Nullable
    public final Integer getSessionRestartTimeout() {
        return this.f30328c;
    }

    @Nullable
    public final Double getSessionSamplingRate() {
        return this.f30327b;
    }

    public int hashCode() {
        Boolean bool = this.f30326a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f30327b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f30328c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f30329d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f30330e;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f30326a + ", sessionSamplingRate=" + this.f30327b + ", sessionRestartTimeout=" + this.f30328c + ", cacheDuration=" + this.f30329d + ", cacheUpdatedTime=" + this.f30330e + ')';
    }
}
