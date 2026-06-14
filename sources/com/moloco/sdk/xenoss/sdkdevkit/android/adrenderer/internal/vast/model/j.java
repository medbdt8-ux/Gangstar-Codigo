package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f51676b;

    public j(@NotNull String clickThroughUrl, @NotNull List<String> clickTrackingUrls) {
        Intrinsics.checkNotNullParameter(clickThroughUrl, "clickThroughUrl");
        Intrinsics.checkNotNullParameter(clickTrackingUrls, "clickTrackingUrls");
        this.f51675a = clickThroughUrl;
        this.f51676b = clickTrackingUrls;
    }

    @NotNull
    public final String a() {
        return this.f51675a;
    }

    @NotNull
    public final List<String> b() {
        return this.f51676b;
    }
}
