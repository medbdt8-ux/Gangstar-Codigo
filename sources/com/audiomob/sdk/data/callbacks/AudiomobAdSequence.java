package com.audiomob.sdk.data.callbacks;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class AudiomobAdSequence {

    @NotNull
    private final String adUnit;
    private final float duration;

    @NotNull
    private final List<String> ids;

    public AudiomobAdSequence(@NotNull String adUnit, @NotNull List<String> ids, float f10) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.adUnit = adUnit;
        this.ids = ids;
        this.duration = f10;
    }

    @NotNull
    public final String getAdUnit() {
        return this.adUnit;
    }

    public final float getDuration() {
        return this.duration;
    }

    @NotNull
    public final List<String> getIds() {
        return this.ids;
    }
}
