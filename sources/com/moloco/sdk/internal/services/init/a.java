package com.moloco.sdk.internal.services.init;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49351a;

    public a(@NotNull String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        this.f49351a = appKey;
    }

    @NotNull
    public final String a() {
        return this.f49351a;
    }

    @NotNull
    public final String b() {
        return this.f49351a;
    }

    @NotNull
    public final String c() {
        return this.f49351a + "___v1";
    }

    @NotNull
    public final List<String> d() {
        return b0.emptyList();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f49351a, ((a) obj).f49351a);
    }

    public int hashCode() {
        return this.f49351a.hashCode();
    }

    @NotNull
    public String toString() {
        return "CacheKey(appKey=" + this.f49351a + ')';
    }

    @NotNull
    public final a a(@NotNull String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return new a(appKey);
    }

    public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f49351a;
        }
        return aVar.a(str);
    }
}
