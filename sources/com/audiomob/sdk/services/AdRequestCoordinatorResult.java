package com.audiomob.sdk.services;

import com.audiomob.sdk.utility.DeveloperUtility;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestCoordinatorResult {

    @NotNull
    private final AdRequestCoordinator coordinator;

    @NotNull
    private final DeveloperUtility developerUtility;

    public AdRequestCoordinatorResult(@NotNull AdRequestCoordinator coordinator, @NotNull DeveloperUtility developerUtility) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(developerUtility, "developerUtility");
        this.coordinator = coordinator;
        this.developerUtility = developerUtility;
    }

    public static /* synthetic */ AdRequestCoordinatorResult copy$default(AdRequestCoordinatorResult adRequestCoordinatorResult, AdRequestCoordinator adRequestCoordinator, DeveloperUtility developerUtility, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adRequestCoordinator = adRequestCoordinatorResult.coordinator;
        }
        if ((i10 & 2) != 0) {
            developerUtility = adRequestCoordinatorResult.developerUtility;
        }
        return adRequestCoordinatorResult.copy(adRequestCoordinator, developerUtility);
    }

    @NotNull
    public final AdRequestCoordinator component1() {
        return this.coordinator;
    }

    @NotNull
    public final DeveloperUtility component2() {
        return this.developerUtility;
    }

    @NotNull
    public final AdRequestCoordinatorResult copy(@NotNull AdRequestCoordinator coordinator, @NotNull DeveloperUtility developerUtility) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(developerUtility, "developerUtility");
        return new AdRequestCoordinatorResult(coordinator, developerUtility);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdRequestCoordinatorResult)) {
            return false;
        }
        AdRequestCoordinatorResult adRequestCoordinatorResult = (AdRequestCoordinatorResult) obj;
        return Intrinsics.areEqual(this.coordinator, adRequestCoordinatorResult.coordinator) && Intrinsics.areEqual(this.developerUtility, adRequestCoordinatorResult.developerUtility);
    }

    @NotNull
    public final AdRequestCoordinator getCoordinator() {
        return this.coordinator;
    }

    @NotNull
    public final DeveloperUtility getDeveloperUtility() {
        return this.developerUtility;
    }

    public int hashCode() {
        return (this.coordinator.hashCode() * 31) + this.developerUtility.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdRequestCoordinatorResult(coordinator=" + this.coordinator + ", developerUtility=" + this.developerUtility + ')';
    }
}
