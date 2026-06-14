package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3696s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3629o0 f38909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final LevelPlayAdInfo f38910b;

    public C3696s0(@NotNull AbstractC3629o0 adUnit, @Nullable LevelPlayAdInfo levelPlayAdInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f38909a = adUnit;
        this.f38910b = levelPlayAdInfo;
    }

    @NotNull
    public final AbstractC3629o0 a() {
        return this.f38909a;
    }

    @Nullable
    public final LevelPlayAdInfo b() {
        return this.f38910b;
    }

    @Nullable
    public final LevelPlayAdInfo c() {
        return this.f38910b;
    }

    @NotNull
    public final AbstractC3629o0 d() {
        return this.f38909a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3696s0)) {
            return false;
        }
        C3696s0 c3696s0 = (C3696s0) obj;
        return Intrinsics.areEqual(this.f38909a, c3696s0.f38909a) && Intrinsics.areEqual(this.f38910b, c3696s0.f38910b);
    }

    public int hashCode() {
        int iHashCode = this.f38909a.hashCode() * 31;
        LevelPlayAdInfo levelPlayAdInfo = this.f38910b;
        return iHashCode + (levelPlayAdInfo == null ? 0 : levelPlayAdInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdUnitCallback(adUnit=" + this.f38909a + ", adInfo=" + this.f38910b + ")";
    }

    public /* synthetic */ C3696s0(AbstractC3629o0 abstractC3629o0, LevelPlayAdInfo levelPlayAdInfo, int i10, kotlin.jvm.internal.l lVar) {
        this(abstractC3629o0, (i10 & 2) != 0 ? null : levelPlayAdInfo);
    }

    @NotNull
    public final C3696s0 a(@NotNull AbstractC3629o0 adUnit, @Nullable LevelPlayAdInfo levelPlayAdInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        return new C3696s0(adUnit, levelPlayAdInfo);
    }

    public static /* synthetic */ C3696s0 a(C3696s0 c3696s0, AbstractC3629o0 abstractC3629o0, LevelPlayAdInfo levelPlayAdInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            abstractC3629o0 = c3696s0.f38909a;
        }
        if ((i10 & 2) != 0) {
            levelPlayAdInfo = c3696s0.f38910b;
        }
        return c3696s0.a(abstractC3629o0, levelPlayAdInfo);
    }
}
