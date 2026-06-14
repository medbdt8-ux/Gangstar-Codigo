package io.odeeo.internal.k2;

import io.odeeo.sdk.AdUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f72887a = new l();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f72888a;

        static {
            int[] iArr = new int[io.odeeo.internal.v1.b.values().length];
            iArr[io.odeeo.internal.v1.b.AudioBannerAd.ordinal()] = 1;
            iArr[io.odeeo.internal.v1.b.RewardedAudioBannerAd.ordinal()] = 2;
            iArr[io.odeeo.internal.v1.b.AudioIconAd.ordinal()] = 3;
            iArr[io.odeeo.internal.v1.b.RewardedAudioIconAd.ordinal()] = 4;
            f72888a = iArr;
        }
    }

    @NotNull
    public final AdUnit.PlacementType map(@NotNull io.odeeo.internal.v1.b placementType) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        int i10 = a.f72888a[placementType.ordinal()];
        if (i10 == 1) {
            return AdUnit.PlacementType.AudioBannerAd;
        }
        if (i10 == 2) {
            return AdUnit.PlacementType.RewardedAudioBannerAd;
        }
        if (i10 == 3) {
            return AdUnit.PlacementType.AudioIconAd;
        }
        if (i10 == 4) {
            return AdUnit.PlacementType.RewardedAudioIconAd;
        }
        throw new NoWhenBranchMatchedException();
    }
}
