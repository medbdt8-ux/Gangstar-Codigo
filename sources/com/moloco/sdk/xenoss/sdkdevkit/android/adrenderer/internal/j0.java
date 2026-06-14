package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f50077a = new j0();

    public final boolean a(@NotNull String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        return kotlin.text.j.contains((CharSequence) adm, (CharSequence) "mraid.js", true);
    }

    public final boolean b(@NotNull String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        return kotlin.text.j.contains((CharSequence) adm, (CharSequence) "<VAST", true);
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i c(@NotNull String adm) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        return b(adm) ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a : a(adm) ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49670b : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49671c;
    }
}
