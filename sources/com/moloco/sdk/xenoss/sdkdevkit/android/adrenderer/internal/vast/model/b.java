package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f51641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f51642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f51643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f51644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f51645f;

    public b(@NotNull String vastAdTagUrl, @Nullable Boolean bool, @Nullable f fVar, @NotNull List<p> impressions, @NotNull List<String> errorUrls, @NotNull List<g> creatives) {
        Intrinsics.checkNotNullParameter(vastAdTagUrl, "vastAdTagUrl");
        Intrinsics.checkNotNullParameter(impressions, "impressions");
        Intrinsics.checkNotNullParameter(errorUrls, "errorUrls");
        Intrinsics.checkNotNullParameter(creatives, "creatives");
        this.f51640a = vastAdTagUrl;
        this.f51641b = bool;
        this.f51642c = fVar;
        this.f51643d = impressions;
        this.f51644e = errorUrls;
        this.f51645f = creatives;
    }

    @Nullable
    public final f a() {
        return this.f51642c;
    }

    @NotNull
    public final List<g> b() {
        return this.f51645f;
    }

    @NotNull
    public final List<String> c() {
        return this.f51644e;
    }

    @Nullable
    public final Boolean d() {
        return this.f51641b;
    }

    @NotNull
    public final List<p> e() {
        return this.f51643d;
    }

    @NotNull
    public final String f() {
        return this.f51640a;
    }
}
