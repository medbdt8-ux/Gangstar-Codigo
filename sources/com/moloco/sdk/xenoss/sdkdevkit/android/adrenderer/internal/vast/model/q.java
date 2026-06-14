package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f51694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f51698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f51699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f51700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f51701h;

    public q(@Nullable f fVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable w wVar, @NotNull List<p> impressions, @NotNull List<String> errorUrls, @NotNull List<g> creatives) {
        Intrinsics.checkNotNullParameter(impressions, "impressions");
        Intrinsics.checkNotNullParameter(errorUrls, "errorUrls");
        Intrinsics.checkNotNullParameter(creatives, "creatives");
        this.f51694a = fVar;
        this.f51695b = str;
        this.f51696c = str2;
        this.f51697d = str3;
        this.f51698e = wVar;
        this.f51699f = impressions;
        this.f51700g = errorUrls;
        this.f51701h = creatives;
    }

    @Nullable
    public final f a() {
        return this.f51694a;
    }

    @Nullable
    public final String b() {
        return this.f51695b;
    }

    @Nullable
    public final String c() {
        return this.f51697d;
    }

    @NotNull
    public final List<g> d() {
        return this.f51701h;
    }

    @Nullable
    public final String e() {
        return this.f51696c;
    }

    @NotNull
    public final List<String> f() {
        return this.f51700g;
    }

    @NotNull
    public final List<p> g() {
        return this.f51699f;
    }

    @Nullable
    public final w h() {
        return this.f51698e;
    }
}
