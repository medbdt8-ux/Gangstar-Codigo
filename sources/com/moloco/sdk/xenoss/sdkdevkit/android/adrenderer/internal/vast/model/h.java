package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f51663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f51664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f51666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f51667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f51668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f51669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f51670i;

    public h(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable j jVar, @Nullable e eVar, @NotNull List<u> creativeViewTrackingList, @NotNull List<? extends a0> resources) {
        Intrinsics.checkNotNullParameter(creativeViewTrackingList, "creativeViewTrackingList");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f51662a = str;
        this.f51663b = num;
        this.f51664c = num2;
        this.f51665d = str2;
        this.f51666e = str3;
        this.f51667f = jVar;
        this.f51668g = eVar;
        this.f51669h = creativeViewTrackingList;
        this.f51670i = resources;
    }

    @Nullable
    public final e a() {
        return this.f51668g;
    }

    @Nullable
    public final String b() {
        return this.f51665d;
    }

    @Nullable
    public final String c() {
        return this.f51666e;
    }

    @Nullable
    public final j d() {
        return this.f51667f;
    }

    @NotNull
    public final List<u> e() {
        return this.f51669h;
    }

    @Nullable
    public final Integer f() {
        return this.f51664c;
    }

    @Nullable
    public final String g() {
        return this.f51662a;
    }

    @NotNull
    public final List<a0> h() {
        return this.f51670i;
    }

    @Nullable
    public final Integer i() {
        return this.f51663b;
    }
}
