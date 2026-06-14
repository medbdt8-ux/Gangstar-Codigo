package io.odeeo.internal.k1;

import android.content.Context;
import io.odeeo.sdk.AdUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.k1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0981a {
        @NotNull
        a build();

        @NotNull
        InterfaceC0981a bundleId(@NotNull String str);

        @NotNull
        InterfaceC0981a context(@NotNull Context context);
    }

    @NotNull
    b getAppKeyHolder();

    @NotNull
    io.odeeo.internal.y1.a getAvailabilityCallback();

    @NotNull
    io.odeeo.internal.a2.b getClientMetadata();

    @NotNull
    io.odeeo.internal.l1.t getDisplayBannerFactory();

    @NotNull
    io.odeeo.internal.h1.h getOdeeoSDKParameters();

    @NotNull
    io.odeeo.internal.x1.l getPopUpImageController();

    void inject(@NotNull io.odeeo.internal.l1.l lVar);

    void inject(@NotNull AdUnit adUnit);
}
