package com.audiomob.sdk.data.callbacks;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class AudiomobAd {

    @NotNull
    private final String adUnit;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f10333id;

    public AudiomobAd(@NotNull String adUnit, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.adUnit = adUnit;
        this.f10333id = id2;
    }

    @NotNull
    public final String getAdUnit() {
        return this.adUnit;
    }

    @NotNull
    public final String getId() {
        return this.f10333id;
    }
}
