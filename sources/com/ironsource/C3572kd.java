package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3572kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final LevelPlay.AdFormat f37511b;

    public C3572kd(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.f37510a = placementName;
        this.f37511b = adFormat;
    }

    @NotNull
    public final String a() {
        return this.f37510a + "_" + this.f37511b;
    }
}
