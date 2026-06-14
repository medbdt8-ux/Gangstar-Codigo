package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f51723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f51725c;

    public u(@NotNull v event, @NotNull String url, @Nullable t tVar) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f51723a = event;
        this.f51724b = url;
        this.f51725c = tVar;
    }

    @NotNull
    public final v a() {
        return this.f51723a;
    }

    @NotNull
    public final String b() {
        return this.f51724b;
    }

    @Nullable
    public final t c() {
        return this.f51725c;
    }

    @NotNull
    public final v d() {
        return this.f51723a;
    }

    @Nullable
    public final t e() {
        return this.f51725c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f51723a == uVar.f51723a && Intrinsics.areEqual(this.f51724b, uVar.f51724b) && Intrinsics.areEqual(this.f51725c, uVar.f51725c);
    }

    @NotNull
    public final String f() {
        return this.f51724b;
    }

    public int hashCode() {
        int iHashCode = ((this.f51723a.hashCode() * 31) + this.f51724b.hashCode()) * 31;
        t tVar = this.f51725c;
        return iHashCode + (tVar == null ? 0 : tVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "Tracking(event=" + this.f51723a + ", url=" + this.f51724b + ", offset=" + this.f51725c + ')';
    }

    public /* synthetic */ u(v vVar, String str, t tVar, int i10, kotlin.jvm.internal.l lVar) {
        this(vVar, str, (i10 & 4) != 0 ? null : tVar);
    }

    @NotNull
    public final u a(@NotNull v event, @NotNull String url, @Nullable t tVar) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(url, "url");
        return new u(event, url, tVar);
    }

    public static /* synthetic */ u a(u uVar, v vVar, String str, t tVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vVar = uVar.f51723a;
        }
        if ((i10 & 2) != 0) {
            str = uVar.f51724b;
        }
        if ((i10 & 4) != 0) {
            tVar = uVar.f51725c;
        }
        return uVar.a(vVar, str, tVar);
    }
}
