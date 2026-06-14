package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Wa f36006a = new Wa();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f36007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f36009c;

        public a(boolean z10, long j10, long j11) {
            this.f36007a = z10;
            this.f36008b = j10;
            this.f36009c = j11;
        }

        public final boolean a() {
            return this.f36007a;
        }

        public final long b() {
            return this.f36008b;
        }

        public final long c() {
            return this.f36009c;
        }

        public final long d() {
            return this.f36008b;
        }

        public final long e() {
            return this.f36009c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f36007a == aVar.f36007a && this.f36008b == aVar.f36008b && this.f36009c == aVar.f36009c;
        }

        public final boolean f() {
            return this.f36007a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean z10 = this.f36007a;
            ?? r02 = z10;
            if (z10) {
                r02 = 1;
            }
            return (((r02 * 31) + Long.hashCode(this.f36008b)) * 31) + Long.hashCode(this.f36009c);
        }

        @NotNull
        public String toString() {
            return "BannerStrategyConfig(isAutoRefreshEnabled=" + this.f36007a + ", refreshInterval=" + this.f36008b + ", visibilityCheckerInterval=" + this.f36009c + ")";
        }

        @NotNull
        public final a a(boolean z10, long j10, long j11) {
            return new a(z10, j10, j11);
        }

        public static /* synthetic */ a a(a aVar, boolean z10, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = aVar.f36007a;
            }
            if ((i10 & 2) != 0) {
                j10 = aVar.f36008b;
            }
            long j12 = j10;
            if ((i10 & 4) != 0) {
                j11 = aVar.f36009c;
            }
            return aVar.a(z10, j12, j11);
        }
    }

    private Wa() {
    }

    @NotNull
    public final Aa a(@NotNull C3612n0 adTools, @NotNull V2 bannerContainer, @NotNull a config, @NotNull I2 bannerAdProperties, @NotNull Ba strategyListener, @NotNull M2 bannerAdUnitFactory, @NotNull InterfaceC3667q4 timeProvider) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bannerAdProperties, "bannerAdProperties");
        Intrinsics.checkNotNullParameter(strategyListener, "strategyListener");
        Intrinsics.checkNotNullParameter(bannerAdUnitFactory, "bannerAdUnitFactory");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        IronLog.INTERNAL.verbose("Creating banner strategy, isAutoRefreshEnabled: " + config.f() + ", refreshInterval: " + config.d());
        if (config.f()) {
            return new Ea(adTools, bannerContainer, config.d(), config.e(), bannerAdProperties, strategyListener, bannerAdUnitFactory, null, timeProvider, 128, null);
        }
        Qa qa2 = new Qa(adTools, bannerContainer, bannerAdUnitFactory);
        qa2.a(strategyListener);
        return qa2;
    }
}
