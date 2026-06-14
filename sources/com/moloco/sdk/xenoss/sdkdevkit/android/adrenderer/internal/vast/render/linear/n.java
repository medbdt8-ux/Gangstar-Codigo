package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52453b;

    public n(@NotNull String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f52452a = url;
        this.f52453b = i10;
    }

    public final int a() {
        return this.f52453b;
    }

    @NotNull
    public final String b() {
        return this.f52452a;
    }
}
