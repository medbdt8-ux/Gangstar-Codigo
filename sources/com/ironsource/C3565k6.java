package com.ironsource;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3565k6 implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Activity f37484a;

    public C3565k6(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f37484a = activity;
    }

    @Override // com.ironsource.I
    public void a(@NotNull C3532i6 fullscreenAdInstance) {
        Intrinsics.checkNotNullParameter(fullscreenAdInstance, "fullscreenAdInstance");
        fullscreenAdInstance.a(this.f37484a);
    }
}
