package io.odeeo.internal.l1;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface v {

    public static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.m1.a f73129a;

        public a(@NotNull io.odeeo.internal.m1.a displayBannerConfig) {
            Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
            this.f73129a = displayBannerConfig;
        }

        @Override // io.odeeo.internal.l1.v
        @NotNull
        public io.odeeo.internal.u1.c create(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new x(activity, this.f73129a, null, 0, null, null, null, 124, null);
        }
    }

    @NotNull
    io.odeeo.internal.u1.c create(@NotNull Activity activity);
}
