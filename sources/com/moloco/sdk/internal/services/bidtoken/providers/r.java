package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f49200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f49201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f49202c;

    public r() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final Boolean a() {
        return this.f49200a;
    }

    @Nullable
    public final Long b() {
        return this.f49201b;
    }

    @Nullable
    public final Long c() {
        return this.f49202c;
    }

    @Nullable
    public final Boolean d() {
        return this.f49200a;
    }

    @Nullable
    public final Long e() {
        return this.f49201b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.areEqual(this.f49200a, rVar.f49200a) && Intrinsics.areEqual(this.f49201b, rVar.f49201b) && Intrinsics.areEqual(this.f49202c, rVar.f49202c);
    }

    @Nullable
    public final Long f() {
        return this.f49202c;
    }

    public int hashCode() {
        Boolean bool = this.f49200a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.f49201b;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f49202c;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemoryInfoSignal(lowMemory=" + this.f49200a + ", threshold=" + this.f49201b + ", totalMem=" + this.f49202c + ')';
    }

    public r(@Nullable Boolean bool, @Nullable Long l10, @Nullable Long l11) {
        this.f49200a = bool;
        this.f49201b = l10;
        this.f49202c = l11;
    }

    @NotNull
    public final r a(@Nullable Boolean bool, @Nullable Long l10, @Nullable Long l11) {
        return new r(bool, l10, l11);
    }

    public static /* synthetic */ r a(r rVar, Boolean bool, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = rVar.f49200a;
        }
        if ((i10 & 2) != 0) {
            l10 = rVar.f49201b;
        }
        if ((i10 & 4) != 0) {
            l11 = rVar.f49202c;
        }
        return rVar.a(bool, l10, l11);
    }

    public /* synthetic */ r(Boolean bool, Long l10, Long l11, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : l11);
    }
}
