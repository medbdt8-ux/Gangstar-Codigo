package com.moloco.sdk.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MolocoAdError f48996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c f48997b;

    public s(@NotNull MolocoAdError molocoAdError, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c subErrorType) {
        Intrinsics.checkNotNullParameter(molocoAdError, "molocoAdError");
        Intrinsics.checkNotNullParameter(subErrorType, "subErrorType");
        this.f48996a = molocoAdError;
        this.f48997b = subErrorType;
    }

    @NotNull
    public final MolocoAdError a() {
        return this.f48996a;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c b() {
        return this.f48997b;
    }

    @NotNull
    public final MolocoAdError c() {
        return this.f48996a;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c d() {
        return this.f48997b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.f48996a, sVar.f48996a) && Intrinsics.areEqual(this.f48997b, sVar.f48997b);
    }

    public int hashCode() {
        return (this.f48996a.hashCode() * 31) + this.f48997b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MolocoInternalAdError(molocoAdError=" + this.f48996a + ", subErrorType=" + this.f48997b + ')';
    }

    @NotNull
    public final s a(@NotNull MolocoAdError molocoAdError, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c subErrorType) {
        Intrinsics.checkNotNullParameter(molocoAdError, "molocoAdError");
        Intrinsics.checkNotNullParameter(subErrorType, "subErrorType");
        return new s(molocoAdError, subErrorType);
    }

    public static /* synthetic */ s a(s sVar, MolocoAdError molocoAdError, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            molocoAdError = sVar.f48996a;
        }
        if ((i10 & 2) != 0) {
            cVar = sVar.f48997b;
        }
        return sVar.a(molocoAdError, cVar);
    }
}
