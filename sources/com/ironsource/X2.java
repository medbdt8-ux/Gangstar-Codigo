package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class X2 extends C3555jd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3612n0 f36029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ISBannerSize f36030c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X2(@NotNull C3612n0 adTools, @NotNull ISBannerSize size, @NotNull String placement) {
        super(placement);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.f36029b = adTools;
        this.f36030c = size;
    }

    @Override // com.ironsource.C3555jd, com.ironsource.C0
    @NotNull
    public Map<String, Object> a(@Nullable A0 a02) {
        Map<String, Object> mutableMap = kotlin.collections.o0.toMutableMap(super.a(a02));
        this.f36029b.a(mutableMap, this.f36030c);
        return mutableMap;
    }
}
