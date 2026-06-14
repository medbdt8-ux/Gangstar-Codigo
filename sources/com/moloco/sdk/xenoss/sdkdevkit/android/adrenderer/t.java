package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f52702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f52703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f52704c;

    public t(@NotNull g0 vastOptions, @NotNull q mraidOptions, @NotNull q staticOptions) {
        Intrinsics.checkNotNullParameter(vastOptions, "vastOptions");
        Intrinsics.checkNotNullParameter(mraidOptions, "mraidOptions");
        Intrinsics.checkNotNullParameter(staticOptions, "staticOptions");
        this.f52702a = vastOptions;
        this.f52703b = mraidOptions;
        this.f52704c = staticOptions;
    }

    @NotNull
    public final q a() {
        return this.f52703b;
    }

    @NotNull
    public final q b() {
        return this.f52704c;
    }

    @NotNull
    public final g0 c() {
        return this.f52702a;
    }
}
