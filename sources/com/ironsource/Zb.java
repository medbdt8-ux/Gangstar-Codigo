package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Zb extends C3475f0 {
    public /* synthetic */ Zb(UUID uuid, String str, C3454dd c3454dd, int i10, kotlin.jvm.internal.l lVar) {
        this(uuid, str, (i10 & 4) != 0 ? null : c3454dd);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zb(@NotNull UUID adId, @NotNull String adUnitId, @Nullable C3454dd c3454dd) {
        super(IronSource.a.NATIVE_AD, adId, adUnitId, c3454dd, null, null, 48, null);
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
    }

    public Zb() {
        this(C3771w7.f39738a.a(), "", null, 4, null);
    }
}
