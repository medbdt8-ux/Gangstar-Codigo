package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class I2 extends C3475f0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdSize f35088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final Boolean f35089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final Long f35090i;

    public /* synthetic */ I2(UUID uuid, String str, C3454dd c3454dd, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l10, C3813yf c3813yf, Double d10, int i10, kotlin.jvm.internal.l lVar) {
        this(uuid, str, (i10 & 4) != 0 ? null : c3454dd, (i10 & 8) != 0 ? LevelPlayAdSize.BANNER : levelPlayAdSize, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : l10, (i10 & 64) != 0 ? null : c3813yf, (i10 & 128) != 0 ? null : d10);
    }

    @NotNull
    public final LevelPlayAdSize h() {
        return this.f35088g;
    }

    @Nullable
    public final Boolean i() {
        return this.f35089h;
    }

    @Nullable
    public final Long j() {
        return this.f35090i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I2(@NotNull UUID adId, @NotNull String adUnitId, @Nullable C3454dd c3454dd, @NotNull LevelPlayAdSize adSize, @Nullable Boolean bool, @Nullable Long l10, @Nullable C3813yf c3813yf, @Nullable Double d10) {
        super(IronSource.a.BANNER, adId, adUnitId, c3454dd, c3813yf, d10);
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        this.f35088g = adSize;
        this.f35089h = bool;
        this.f35090i = l10;
    }

    public I2() {
        this(C3771w7.f39738a.a(), "", null, null, null, null, null, null, 252, null);
    }
}
