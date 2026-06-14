package com.audiomob.sdk.data.callbacks;

import com.audiomob.sdk.data.models.AudiomobBannerData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobAdData extends AudiomobAd {

    @Nullable
    private final AudiomobBannerData adCompanionBanner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiomobAdData(@NotNull String adUnit, @NotNull String id2, @Nullable AudiomobBannerData audiomobBannerData) {
        super(adUnit, id2);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.adCompanionBanner = audiomobBannerData;
    }

    @Nullable
    public final AudiomobBannerData getAdCompanionBanner() {
        return this.adCompanionBanner;
    }
}
