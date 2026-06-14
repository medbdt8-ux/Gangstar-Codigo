package io.odeeo.internal.l1;

import io.odeeo.internal.l1.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface e {

    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.f2.b f72994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.f2.e f72995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.c1.g f72996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.m1.a f72997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final y f72998e;

        public a(@NotNull io.odeeo.internal.f2.b generateBidRequestUseCase, @NotNull io.odeeo.internal.f2.e makeBidRequestUseCase, @NotNull io.odeeo.internal.c1.g placementConfigParser, @NotNull io.odeeo.internal.m1.a displayBannerConfig, @NotNull y displayMetricsProvider) {
            Intrinsics.checkNotNullParameter(generateBidRequestUseCase, "generateBidRequestUseCase");
            Intrinsics.checkNotNullParameter(makeBidRequestUseCase, "makeBidRequestUseCase");
            Intrinsics.checkNotNullParameter(placementConfigParser, "placementConfigParser");
            Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
            Intrinsics.checkNotNullParameter(displayMetricsProvider, "displayMetricsProvider");
            this.f72994a = generateBidRequestUseCase;
            this.f72995b = makeBidRequestUseCase;
            this.f72996c = placementConfigParser;
            this.f72997d = displayBannerConfig;
            this.f72998e = displayMetricsProvider;
        }

        @Override // io.odeeo.internal.l1.e
        @NotNull
        public d create() {
            return new d.a(this.f72994a, this.f72995b, this.f72996c, this.f72997d, this.f72998e);
        }
    }

    @NotNull
    d create();
}
