package io.odeeo.internal.v1;

import io.odeeo.sdk.AdUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public enum b {
    AudioBannerAd("banner"),
    RewardedAudioBannerAd("rewarded_banner"),
    AudioIconAd("icon"),
    RewardedAudioIconAd("rewarded_icon");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f75552a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75553a;

        static {
            int[] iArr = new int[b.values().length];
            iArr[b.RewardedAudioBannerAd.ordinal()] = 1;
            iArr[b.RewardedAudioIconAd.ordinal()] = 2;
            f75553a = iArr;
        }
    }

    b(String str) {
        this.f75552a = str;
    }

    @NotNull
    public final String getHeaderValue() {
        return this.f75552a;
    }

    @NotNull
    public final AdUnit.PopUpType getRewardedPopUpType() {
        int i10 = a.f75553a[ordinal()];
        return i10 != 1 ? i10 != 2 ? AdUnit.PopUpType.IconPopUp : AdUnit.PopUpType.IconPopUp : AdUnit.PopUpType.BannerPopUp;
    }

    public final boolean isIconAd() {
        return this == AudioIconAd || this == RewardedAudioIconAd;
    }

    public final boolean isPlainAd() {
        return !isRewardedAd();
    }

    public final boolean isRewardedAd() {
        return this == RewardedAudioBannerAd || this == RewardedAudioIconAd;
    }
}
