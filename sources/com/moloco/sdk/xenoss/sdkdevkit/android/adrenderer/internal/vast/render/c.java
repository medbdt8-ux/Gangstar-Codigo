package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f51870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f51871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f51874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f51875f;

    public c(@NotNull a0 resource, int i10, int i11, @Nullable String str, @NotNull List<String> clickTracking, @NotNull List<String> creativeViewTracking) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(clickTracking, "clickTracking");
        Intrinsics.checkNotNullParameter(creativeViewTracking, "creativeViewTracking");
        this.f51870a = resource;
        this.f51871b = i10;
        this.f51872c = i11;
        this.f51873d = str;
        this.f51874e = clickTracking;
        this.f51875f = creativeViewTracking;
    }

    @Nullable
    public final String a() {
        return this.f51873d;
    }

    @NotNull
    public final List<String> b() {
        return this.f51874e;
    }

    @NotNull
    public final List<String> c() {
        return this.f51875f;
    }

    public final int d() {
        return this.f51872c;
    }

    @NotNull
    public final a0 e() {
        return this.f51870a;
    }

    public final int f() {
        return this.f51871b;
    }
}
