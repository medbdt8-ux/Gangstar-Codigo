package io.ktor.http.content;

import io.ktor.http.CacheControl;
import io.ktor.util.date.GMTDate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CachingOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CacheControl f69591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GMTDate f69592b;

    /* JADX WARN: Multi-variable type inference failed */
    public CachingOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CachingOptions copy$default(CachingOptions cachingOptions, CacheControl cacheControl, GMTDate gMTDate, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cacheControl = cachingOptions.f69591a;
        }
        if ((i10 & 2) != 0) {
            gMTDate = cachingOptions.f69592b;
        }
        return cachingOptions.copy(cacheControl, gMTDate);
    }

    @Nullable
    public final CacheControl component1() {
        return this.f69591a;
    }

    @Nullable
    public final GMTDate component2() {
        return this.f69592b;
    }

    @NotNull
    public final CachingOptions copy(@Nullable CacheControl cacheControl, @Nullable GMTDate gMTDate) {
        return new CachingOptions(cacheControl, gMTDate);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachingOptions)) {
            return false;
        }
        CachingOptions cachingOptions = (CachingOptions) obj;
        return Intrinsics.areEqual(this.f69591a, cachingOptions.f69591a) && Intrinsics.areEqual(this.f69592b, cachingOptions.f69592b);
    }

    @Nullable
    public final CacheControl getCacheControl() {
        return this.f69591a;
    }

    @Nullable
    public final GMTDate getExpires() {
        return this.f69592b;
    }

    public int hashCode() {
        CacheControl cacheControl = this.f69591a;
        int iHashCode = (cacheControl == null ? 0 : cacheControl.hashCode()) * 31;
        GMTDate gMTDate = this.f69592b;
        return iHashCode + (gMTDate != null ? gMTDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CachingOptions(cacheControl=" + this.f69591a + ", expires=" + this.f69592b + ')';
    }

    public CachingOptions(@Nullable CacheControl cacheControl, @Nullable GMTDate gMTDate) {
        this.f69591a = cacheControl;
        this.f69592b = gMTDate;
    }

    public /* synthetic */ CachingOptions(CacheControl cacheControl, GMTDate gMTDate, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : cacheControl, (i10 & 2) != 0 ? null : gMTDate);
    }
}
