package io.odeeo.sdk;

import android.annotation.SuppressLint;
import io.odeeo.sdk.AdUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdPlaybackStateManager {

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static AdUnitBase<?> plainAdUnit;

    @NotNull
    public static final AdPlaybackStateManager INSTANCE = new AdPlaybackStateManager();

    @NotNull
    private static final List<io.odeeo.internal.v1.b> placementTypeList = new ArrayList();
    private static final List<io.odeeo.internal.v1.b> suspendedPlacementTypeList = Collections.synchronizedList(new ArrayList());

    private AdPlaybackStateManager() {
    }

    public final void addAdUnitType$odeeoSdk_release(@NotNull io.odeeo.internal.v1.b adRequestType) {
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        synchronized (placementTypeList) {
            INSTANCE.getPlacementTypeList$odeeoSdk_release().add(adRequestType);
        }
    }

    public final void clearPlainAd$odeeoSdk_release() {
        synchronized (placementTypeList) {
            try {
                AdPlaybackStateManager adPlaybackStateManager = INSTANCE;
                adPlaybackStateManager.setPlainAdUnit(null);
                if (!adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().isEmpty()) {
                    adPlaybackStateManager.getSuspendedPlacementTypeList$odeeoSdk_release().remove(adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().remove(0));
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disposeAd(@NotNull io.odeeo.internal.v1.b placementType) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        synchronized (placementTypeList) {
            try {
                if (placementType.isRewardedAd()) {
                    AdPlaybackStateManager adPlaybackStateManager = INSTANCE;
                    adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().remove(placementType);
                    adPlaybackStateManager.getSuspendedPlacementTypeList$odeeoSdk_release().remove(placementType);
                    AdUnitBase<?> plainAdUnit2 = adPlaybackStateManager.getPlainAdUnit();
                    if (plainAdUnit2 != null) {
                        plainAdUnit2.setIsAudioFocused$odeeoSdk_release(true);
                        if (!plainAdUnit2.isCurrentlyCovered$odeeoSdk_release() && !plainAdUnit2.getIsSuspended()) {
                            plainAdUnit2.resume(AdUnit.StateChangeReason.OtherOdeeoPlacementEnd);
                        }
                        p.f76826w.sendCustomEvent$odeeoSdk_release(plainAdUnit2);
                        kotlin.m mVar = kotlin.m.f77947a;
                    }
                } else {
                    INSTANCE.clearPlainAd$odeeoSdk_release();
                    kotlin.m mVar2 = kotlin.m.f77947a;
                }
            } finally {
            }
        }
    }

    @Nullable
    public final io.odeeo.internal.v1.b getCurrentPlacementType$odeeoSdk_release() {
        io.odeeo.internal.v1.b bVar;
        synchronized (placementTypeList) {
            AdPlaybackStateManager adPlaybackStateManager = INSTANCE;
            bVar = !adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().isEmpty() ? (io.odeeo.internal.v1.b) kotlin.collections.b0.last((List) adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release()) : null;
        }
        return bVar;
    }

    @NotNull
    public final List<io.odeeo.internal.v1.b> getPlacementTypeList$odeeoSdk_release() {
        return placementTypeList;
    }

    @Nullable
    public final AdUnitBase<?> getPlainAdUnit() {
        return plainAdUnit;
    }

    public final List<io.odeeo.internal.v1.b> getSuspendedPlacementTypeList$odeeoSdk_release() {
        return suspendedPlacementTypeList;
    }

    public final boolean isAnyRewardedAdSuspended() {
        List<io.odeeo.internal.v1.b> suspendedPlacementTypeList2 = suspendedPlacementTypeList;
        Intrinsics.checkNotNullExpressionValue(suspendedPlacementTypeList2, "suspendedPlacementTypeList");
        if (!(suspendedPlacementTypeList2 instanceof Collection) || !suspendedPlacementTypeList2.isEmpty()) {
            Iterator<T> it = suspendedPlacementTypeList2.iterator();
            while (it.hasNext()) {
                if (((io.odeeo.internal.v1.b) it.next()).isRewardedAd()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isResumeAllowedFor(@NotNull io.odeeo.internal.v1.b placementType) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        if (getCurrentPlacementType$odeeoSdk_release() != null && !placementType.isRewardedAd()) {
            io.odeeo.internal.v1.b currentPlacementType$odeeoSdk_release = getCurrentPlacementType$odeeoSdk_release();
            Intrinsics.checkNotNull(currentPlacementType$odeeoSdk_release);
            if (currentPlacementType$odeeoSdk_release.isRewardedAd() && placementType.isPlainAd()) {
                return false;
            }
        }
        return true;
    }

    public final boolean isShowAllowedFor(@NotNull io.odeeo.internal.v1.b placementType) {
        AdUnitBase<?> adUnitBase;
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        if (getCurrentPlacementType$odeeoSdk_release() == null) {
            return true;
        }
        io.odeeo.internal.v1.b currentPlacementType$odeeoSdk_release = getCurrentPlacementType$odeeoSdk_release();
        Intrinsics.checkNotNull(currentPlacementType$odeeoSdk_release);
        if (!currentPlacementType$odeeoSdk_release.isPlainAd() || !placementType.isPlainAd()) {
            io.odeeo.internal.v1.b currentPlacementType$odeeoSdk_release2 = getCurrentPlacementType$odeeoSdk_release();
            Intrinsics.checkNotNull(currentPlacementType$odeeoSdk_release2);
            if (!currentPlacementType$odeeoSdk_release2.isRewardedAd() || !placementType.isRewardedAd()) {
                io.odeeo.internal.v1.b currentPlacementType$odeeoSdk_release3 = getCurrentPlacementType$odeeoSdk_release();
                Intrinsics.checkNotNull(currentPlacementType$odeeoSdk_release3);
                if (currentPlacementType$odeeoSdk_release3.isPlainAd() && placementType.isRewardedAd()) {
                    AdUnitBase<?> adUnitBase2 = plainAdUnit;
                    if (adUnitBase2 != null && adUnitBase2.isPlaying() && (adUnitBase = plainAdUnit) != null) {
                        adUnitBase.pause(AdUnit.StateChangeReason.OtherOdeeoPlacementStart);
                    }
                    AdUnitBase<?> adUnitBase3 = plainAdUnit;
                    if (adUnitBase3 == null) {
                        return true;
                    }
                    p.f76825v.sendCustomEvent$odeeoSdk_release(adUnitBase3);
                    return true;
                }
            }
        }
        return false;
    }

    public final void resumeAd(@NotNull io.odeeo.internal.v1.b placementType) {
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        synchronized (placementTypeList) {
            try {
                if (placementType.isRewardedAd()) {
                    AdPlaybackStateManager adPlaybackStateManager = INSTANCE;
                    adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().add(placementType);
                    adPlaybackStateManager.getSuspendedPlacementTypeList$odeeoSdk_release().remove(placementType);
                    AdUnitBase<?> plainAdUnit2 = adPlaybackStateManager.getPlainAdUnit();
                    if (plainAdUnit2 != null) {
                        plainAdUnit2.setIsAudioFocused$odeeoSdk_release(true);
                        plainAdUnit2.pause(AdUnit.StateChangeReason.OtherOdeeoPlacementStart);
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setPlainAdUnit(@Nullable AdUnitBase<?> adUnitBase) {
        plainAdUnit = adUnitBase;
    }

    public final void suspendAd(@NotNull io.odeeo.internal.v1.b placementType) {
        AdPlaybackStateManager adPlaybackStateManager;
        io.odeeo.internal.v1.b currentPlacementType$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        synchronized (placementTypeList) {
            try {
                if (placementType.isRewardedAd() && (currentPlacementType$odeeoSdk_release = (adPlaybackStateManager = INSTANCE).getCurrentPlacementType$odeeoSdk_release()) != null && currentPlacementType$odeeoSdk_release.isRewardedAd()) {
                    adPlaybackStateManager.getPlacementTypeList$odeeoSdk_release().remove(placementType);
                    adPlaybackStateManager.getSuspendedPlacementTypeList$odeeoSdk_release().add(placementType);
                    AdUnitBase<?> plainAdUnit2 = adPlaybackStateManager.getPlainAdUnit();
                    if (plainAdUnit2 != null && !plainAdUnit2.isCurrentlyCovered$odeeoSdk_release() && !plainAdUnit2.isPlaying() && !plainAdUnit2.getIsSuspended()) {
                        plainAdUnit2.setIsAudioFocused$odeeoSdk_release(true);
                        plainAdUnit2.resume(AdUnit.StateChangeReason.OtherOdeeoPlacementEnd);
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
