package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f49150a;

    public d(@Nullable Long l10) {
        this.f49150a = l10;
    }

    @Nullable
    public final Long a() {
        return this.f49150a;
    }

    @Nullable
    public final Long b() {
        return this.f49150a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.areEqual(this.f49150a, ((d) obj).f49150a);
    }

    public int hashCode() {
        Long l10 = this.f49150a;
        if (l10 == null) {
            return 0;
        }
        return l10.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppDirInfo(appDirSize=" + this.f49150a + ')';
    }

    @NotNull
    public final d a(@Nullable Long l10) {
        return new d(l10);
    }

    public static /* synthetic */ d a(d dVar, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = dVar.f49150a;
        }
        return dVar.a(l10);
    }
}
