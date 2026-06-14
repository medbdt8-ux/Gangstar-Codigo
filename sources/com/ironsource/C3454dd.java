package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3454dd extends AbstractC3716t3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private String f36962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36963f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3454dd(int i10, @NotNull String placementName, boolean z10, @NotNull String rewardName, int i11, @Nullable C3471ed c3471ed) {
        super(i10, placementName, z10, c3471ed);
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(rewardName, "rewardName");
        this.f36963f = i11;
        this.f36962e = rewardName;
    }

    public final int e() {
        return this.f36963f;
    }

    @NotNull
    public final String f() {
        return this.f36962e;
    }

    @Override // com.ironsource.AbstractC3716t3
    @NotNull
    public String toString() {
        return super.toString() + ", reward name: " + this.f36962e + " , amount: " + this.f36963f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3454dd(@NotNull AbstractC3716t3 placement) {
        super(placement.b(), placement.c(), placement.d(), placement.a());
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.f36962e = "";
    }
}
