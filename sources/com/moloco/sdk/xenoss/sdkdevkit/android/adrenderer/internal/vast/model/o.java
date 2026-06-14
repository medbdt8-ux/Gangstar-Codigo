package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f51691b;

    public o(@NotNull String clickThroughUrl, @NotNull List<String> clickTrackingUrlList) {
        Intrinsics.checkNotNullParameter(clickThroughUrl, "clickThroughUrl");
        Intrinsics.checkNotNullParameter(clickTrackingUrlList, "clickTrackingUrlList");
        this.f51690a = clickThroughUrl;
        this.f51691b = clickTrackingUrlList;
    }

    @NotNull
    public final String a() {
        return this.f51690a;
    }

    @NotNull
    public final List<String> b() {
        return this.f51691b;
    }
}
