package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f52309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f52313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f52314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f52315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t f52316h;

    public e(@NotNull a0 resource, int i10, int i11, @Nullable String str, @NotNull List<String> clickTracking, @NotNull List<String> viewTracking, @Nullable Long l10, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t tVar) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(clickTracking, "clickTracking");
        Intrinsics.checkNotNullParameter(viewTracking, "viewTracking");
        this.f52309a = resource;
        this.f52310b = i10;
        this.f52311c = i11;
        this.f52312d = str;
        this.f52313e = clickTracking;
        this.f52314f = viewTracking;
        this.f52315g = l10;
        this.f52316h = tVar;
    }

    @Nullable
    public final String a() {
        return this.f52312d;
    }

    @NotNull
    public final List<String> b() {
        return this.f52313e;
    }

    @Nullable
    public final Long c() {
        return this.f52315g;
    }

    public final int d() {
        return this.f52311c;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t e() {
        return this.f52316h;
    }

    @NotNull
    public final a0 f() {
        return this.f52309a;
    }

    @NotNull
    public final List<String> g() {
        return this.f52314f;
    }

    public final int h() {
        return this.f52310b;
    }
}
