package io.odeeo.internal.h1;

import io.odeeo.sdk.domain.PlacementId;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f72437a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Map<PlacementId, io.odeeo.internal.i1.c> f72438b = new LinkedHashMap();

    public final io.odeeo.internal.i1.c a() {
        io.odeeo.internal.w1.b.f76269a.d("No placement config found for this placementId - using default config");
        return new io.odeeo.internal.i1.c(null, null, null, null, 0, null, null, null, 0.0d, null, 0, false, 0, false, 0L, null, 65535, null);
    }

    /* JADX INFO: renamed from: addPlacementConfig-3Jeh2E8, reason: not valid java name */
    public final void m8190addPlacementConfig3Jeh2E8(@NotNull String placementId, @NotNull io.odeeo.internal.i1.c placementConfig) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(placementConfig, "placementConfig");
        f72438b.put(PlacementId.m8221boximpl(placementId), placementConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: getPlacementConfig-00XPtyU, reason: not valid java name */
    public final io.odeeo.internal.i1.c m8191getPlacementConfig00XPtyU(@NotNull String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        io.odeeo.internal.i1.c cVar = f72438b.get(PlacementId.m8221boximpl(placementId));
        return cVar == null ? a() : cVar;
    }
}
