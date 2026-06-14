package io.odeeo.internal.k1;

import io.odeeo.internal.k1.k;
import io.odeeo.internal.l1.a0;
import io.odeeo.internal.l1.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k {
    public static final long a() {
        return io.odeeo.internal.k2.e.f72877a.getDeviceTime();
    }

    @NotNull
    public final io.odeeo.internal.l1.h provideApplicationStateProvider(@NotNull io.odeeo.internal.e1.d sessionManager) {
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        return new a0();
    }

    @NotNull
    public final io.odeeo.internal.l1.j provideDeviceTimeProvider() {
        return new io.odeeo.internal.l1.j() { // from class: kb.a
            @Override // io.odeeo.internal.l1.j
            public final long currentTimeMillis() {
                return k.a();
            }
        };
    }

    @NotNull
    public final io.odeeo.internal.l1.t provideDisplayBannerFactory(@NotNull io.odeeo.internal.m1.a displayBannerConfig, @NotNull io.odeeo.internal.l1.v displayBannerViewFactory, @NotNull b0 urlLauncher, @NotNull io.odeeo.internal.l1.b activityProviderFactory, @NotNull io.odeeo.internal.l1.e adInfoCacheProviderFactory, @NotNull io.odeeo.internal.l1.n displayBannerAdUnitStateProviderFactory, @NotNull io.odeeo.internal.d1.b displayOmSdkFactory, @NotNull io.odeeo.internal.w1.a odeeoLogger, @NotNull io.odeeo.internal.x1.f networkChecker, @NotNull io.odeeo.internal.t1.f viewabilityTrackerFactory, @NotNull io.odeeo.internal.l1.r eventTracker, @NotNull io.odeeo.internal.l1.h applicationStateProvider, @NotNull io.odeeo.internal.o1.a displayBannerTrackingMapper, @NotNull io.odeeo.internal.h1.a configManager, @NotNull io.odeeo.internal.e1.d sessionManager, @NotNull io.odeeo.internal.j2.a personalInfo) {
        Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
        Intrinsics.checkNotNullParameter(displayBannerViewFactory, "displayBannerViewFactory");
        Intrinsics.checkNotNullParameter(urlLauncher, "urlLauncher");
        Intrinsics.checkNotNullParameter(activityProviderFactory, "activityProviderFactory");
        Intrinsics.checkNotNullParameter(adInfoCacheProviderFactory, "adInfoCacheProviderFactory");
        Intrinsics.checkNotNullParameter(displayBannerAdUnitStateProviderFactory, "displayBannerAdUnitStateProviderFactory");
        Intrinsics.checkNotNullParameter(displayOmSdkFactory, "displayOmSdkFactory");
        Intrinsics.checkNotNullParameter(odeeoLogger, "odeeoLogger");
        Intrinsics.checkNotNullParameter(networkChecker, "networkChecker");
        Intrinsics.checkNotNullParameter(viewabilityTrackerFactory, "viewabilityTrackerFactory");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(applicationStateProvider, "applicationStateProvider");
        Intrinsics.checkNotNullParameter(displayBannerTrackingMapper, "displayBannerTrackingMapper");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        return new io.odeeo.internal.l1.t(displayBannerConfig, displayBannerViewFactory, urlLauncher, activityProviderFactory, adInfoCacheProviderFactory, displayBannerAdUnitStateProviderFactory, null, displayOmSdkFactory, odeeoLogger, networkChecker, viewabilityTrackerFactory, eventTracker, applicationStateProvider, displayBannerTrackingMapper, configManager, sessionManager, personalInfo, 64, null);
    }
}
