package com.moloco.sdk.internal.services.init;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.l0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f49360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49361b;

    public c(@NotNull l0 sdkInitResult, @NotNull String fetchType) {
        Intrinsics.checkNotNullParameter(sdkInitResult, "sdkInitResult");
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        this.f49360a = sdkInitResult;
        this.f49361b = fetchType;
    }

    @NotNull
    public final l0 a() {
        return this.f49360a;
    }

    @NotNull
    public final String b() {
        return this.f49361b;
    }

    @NotNull
    public final String c() {
        return this.f49361b;
    }

    @NotNull
    public final l0 d() {
        return this.f49360a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f49360a, cVar.f49360a) && Intrinsics.areEqual(this.f49361b, cVar.f49361b);
    }

    public int hashCode() {
        return (this.f49360a.hashCode() * 31) + this.f49361b.hashCode();
    }

    @NotNull
    public String toString() {
        return "FetchState(sdkInitResult=" + this.f49360a + ", fetchType=" + this.f49361b + ')';
    }

    @NotNull
    public final c a(@NotNull l0 sdkInitResult, @NotNull String fetchType) {
        Intrinsics.checkNotNullParameter(sdkInitResult, "sdkInitResult");
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        return new c(sdkInitResult, fetchType);
    }

    public static /* synthetic */ c a(c cVar, l0 l0Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l0Var = cVar.f49360a;
        }
        if ((i10 & 2) != 0) {
            str = cVar.f49361b;
        }
        return cVar.a(l0Var, str);
    }
}
