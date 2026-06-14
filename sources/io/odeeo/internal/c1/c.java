package io.odeeo.internal.c1;

import io.odeeo.sdk.domain.PlacementId;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f70758a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static Map<PlacementId, b> f70759b = new LinkedHashMap();

    @NotNull
    /* JADX INFO: renamed from: build-00XPtyU, reason: not valid java name */
    public final b m8169build00XPtyU(@NotNull String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        if (!f70759b.containsKey(PlacementId.m8221boximpl(placementId))) {
            f70759b.put(PlacementId.m8221boximpl(placementId), new b());
        }
        b bVar = f70759b.get(PlacementId.m8221boximpl(placementId));
        Intrinsics.checkNotNull(bVar);
        return bVar;
    }
}
