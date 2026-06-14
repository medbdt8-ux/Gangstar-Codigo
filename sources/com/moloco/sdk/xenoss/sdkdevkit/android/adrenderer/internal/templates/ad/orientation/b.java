package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f50535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f50536b;

    public b(@NotNull a orientation, boolean z10) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.f50535a = orientation;
        this.f50536b = z10;
    }

    @NotNull
    public final a a() {
        return this.f50535a;
    }

    public final boolean b() {
        return this.f50536b;
    }

    public final boolean c() {
        return this.f50536b;
    }

    @NotNull
    public final a d() {
        return this.f50535a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f50535a == bVar.f50535a && this.f50536b == bVar.f50536b;
    }

    public int hashCode() {
        return (this.f50535a.hashCode() * 31) + Boolean.hashCode(this.f50536b);
    }

    @NotNull
    public String toString() {
        return "OrientationSettings(orientation=" + this.f50535a + ", allowOrientationChange=" + this.f50536b + ')';
    }

    public /* synthetic */ b(a aVar, boolean z10, int i10, l lVar) {
        this(aVar, (i10 & 2) != 0 ? true : z10);
    }

    @NotNull
    public final b a(@NotNull a orientation, boolean z10) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return new b(orientation, z10);
    }

    public static /* synthetic */ b a(b bVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = bVar.f50535a;
        }
        if ((i10 & 2) != 0) {
            z10 = bVar.f50536b;
        }
        return bVar.a(aVar, z10);
    }
}
