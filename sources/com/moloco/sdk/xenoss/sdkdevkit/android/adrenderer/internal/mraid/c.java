package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C3851i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3851i f50267a;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final C3851i a() {
        return this.f50267a;
    }

    @Nullable
    public final C3851i b() {
        return this.f50267a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f50267a, ((c) obj).f50267a);
    }

    public int hashCode() {
        C3851i c3851i = this.f50267a;
        if (c3851i == null) {
            return 0;
        }
        return c3851i.hashCode();
    }

    @NotNull
    public String toString() {
        return "MraidAdData(dec=" + this.f50267a + ')';
    }

    public c(@Nullable C3851i c3851i) {
        this.f50267a = c3851i;
    }

    @NotNull
    public final c a(@Nullable C3851i c3851i) {
        return new c(c3851i);
    }

    public static /* synthetic */ c a(c cVar, C3851i c3851i, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3851i = cVar.f50267a;
        }
        return cVar.a(c3851i);
    }

    public /* synthetic */ c(C3851i c3851i, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : c3851i);
    }
}
