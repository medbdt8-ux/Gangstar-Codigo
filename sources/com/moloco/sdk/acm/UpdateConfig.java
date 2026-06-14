package com.moloco.sdk.acm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class UpdateConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f47698b;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpdateConfig copy$default(UpdateConfig updateConfig, String str, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = updateConfig.f47697a;
        }
        if ((i10 & 2) != 0) {
            l10 = updateConfig.f47698b;
        }
        return updateConfig.copy(str, l10);
    }

    @Nullable
    public final String component1() {
        return this.f47697a;
    }

    @Nullable
    public final Long component2() {
        return this.f47698b;
    }

    @NotNull
    public final UpdateConfig copy(@Nullable String str, @Nullable Long l10) {
        return new UpdateConfig(str, l10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateConfig)) {
            return false;
        }
        UpdateConfig updateConfig = (UpdateConfig) obj;
        return Intrinsics.areEqual(this.f47697a, updateConfig.f47697a) && Intrinsics.areEqual(this.f47698b, updateConfig.f47698b);
    }

    @Nullable
    public final String getPostAnalyticsUrl() {
        return this.f47697a;
    }

    @Nullable
    public final Long getRequestPeriodSeconds() {
        return this.f47698b;
    }

    public int hashCode() {
        String str = this.f47697a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.f47698b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpdateConfig(postAnalyticsUrl=" + this.f47697a + ", requestPeriodSeconds=" + this.f47698b + ')';
    }

    public UpdateConfig(@Nullable String str, @Nullable Long l10) {
        this.f47697a = str;
        this.f47698b = l10;
    }

    public /* synthetic */ UpdateConfig(String str, Long l10, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10);
    }
}
