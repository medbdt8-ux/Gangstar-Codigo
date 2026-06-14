package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f51682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f51683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f51685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f51686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f51687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f51688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f51689i;

    public n(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable t tVar, @Nullable Long l10, @Nullable o oVar, @NotNull List<String> viewTrackingUrlList, @NotNull a0 resource) {
        Intrinsics.checkNotNullParameter(viewTrackingUrlList, "viewTrackingUrlList");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.f51681a = str;
        this.f51682b = num;
        this.f51683c = num2;
        this.f51684d = str2;
        this.f51685e = tVar;
        this.f51686f = l10;
        this.f51687g = oVar;
        this.f51688h = viewTrackingUrlList;
        this.f51689i = resource;
    }

    @Nullable
    public final String a() {
        return this.f51684d;
    }

    @Nullable
    public final o b() {
        return this.f51687g;
    }

    @Nullable
    public final Long c() {
        return this.f51686f;
    }

    @Nullable
    public final Integer d() {
        return this.f51683c;
    }

    @Nullable
    public final t e() {
        return this.f51685e;
    }

    @Nullable
    public final String f() {
        return this.f51681a;
    }

    @NotNull
    public final a0 g() {
        return this.f51689i;
    }

    @NotNull
    public final List<String> h() {
        return this.f51688h;
    }

    @Nullable
    public final Integer i() {
        return this.f51682b;
    }
}
