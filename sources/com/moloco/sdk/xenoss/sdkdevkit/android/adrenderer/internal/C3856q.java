package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class C3856q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f50426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f50427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3852j f50428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f50429d;

    public C3856q(@Nullable Integer num, @Nullable l lVar, @Nullable C3852j c3852j, @Nullable p pVar) {
        this.f50426a = num;
        this.f50427b = lVar;
        this.f50428c = c3852j;
        this.f50429d = pVar;
    }

    @Nullable
    public final Integer a() {
        return this.f50426a;
    }

    @Nullable
    public final l b() {
        return this.f50427b;
    }

    @Nullable
    public final C3852j c() {
        return this.f50428c;
    }

    @Nullable
    public final p d() {
        return this.f50429d;
    }

    @Nullable
    public final Integer e() {
        return this.f50426a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3856q)) {
            return false;
        }
        C3856q c3856q = (C3856q) obj;
        return Intrinsics.areEqual(this.f50426a, c3856q.f50426a) && Intrinsics.areEqual(this.f50427b, c3856q.f50427b) && Intrinsics.areEqual(this.f50428c, c3856q.f50428c) && Intrinsics.areEqual(this.f50429d, c3856q.f50429d);
    }

    @Nullable
    public final C3852j f() {
        return this.f50428c;
    }

    @Nullable
    public final l g() {
        return this.f50427b;
    }

    @Nullable
    public final p h() {
        return this.f50429d;
    }

    public int hashCode() {
        Integer num = this.f50426a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        l lVar = this.f50427b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        C3852j c3852j = this.f50428c;
        int iHashCode3 = (iHashCode2 + (c3852j == null ? 0 : c3852j.hashCode())) * 31;
        p pVar = this.f50429d;
        return iHashCode3 + (pVar != null ? pVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DECRenderingData(appNameFontSize=" + this.f50426a + ", decCTA=" + this.f50427b + ", decAppIcon=" + this.f50428c + ", decRating=" + this.f50429d + ')';
    }

    @NotNull
    public final C3856q a(@Nullable Integer num, @Nullable l lVar, @Nullable C3852j c3852j, @Nullable p pVar) {
        return new C3856q(num, lVar, c3852j, pVar);
    }

    public static /* synthetic */ C3856q a(C3856q c3856q, Integer num, l lVar, C3852j c3852j, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = c3856q.f50426a;
        }
        if ((i10 & 2) != 0) {
            lVar = c3856q.f50427b;
        }
        if ((i10 & 4) != 0) {
            c3852j = c3856q.f50428c;
        }
        if ((i10 & 8) != 0) {
            pVar = c3856q.f50429d;
        }
        return c3856q.a(num, lVar, c3852j, pVar);
    }
}
