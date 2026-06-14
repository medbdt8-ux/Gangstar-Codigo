package com.unity3d.mediation.rewarded;

import android.app.Activity;
import com.ironsource.C3481f6;
import com.ironsource.C3612n0;
import com.ironsource.C3623nb;
import com.ironsource.C3771w7;
import com.ironsource.D0;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.Za;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class LevelPlayRewardedAd {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3623nb f53993b;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public final boolean isPlacementCapped(@NotNull String placementName) {
            Intrinsics.checkNotNullParameter(placementName, "placementName");
            return Za.f36265n.a(placementName, LevelPlay.AdFormat.REWARDED);
        }

        private Companion() {
        }
    }

    public static final class Config implements Za.b {

        @NotNull
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Double f53994a;

        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            private Double f53995a;

            @NotNull
            public final Config build() {
                return new Config(this.f53995a);
            }

            @NotNull
            public final Builder setBidFloor(double d10) {
                this.f53995a = Double.valueOf(d10);
                return this;
            }
        }

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @NotNull
            public final Config empty() {
                return new Config(null, 1, 0 == true ? 1 : 0);
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Config() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Config copy$default(Config config, Double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d10 = config.f53994a;
            }
            return config.copy(d10);
        }

        @Nullable
        public final Double component1() {
            return this.f53994a;
        }

        @NotNull
        public final Config copy(@Nullable Double d10) {
            return new Config(d10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Config) && Intrinsics.areEqual((Object) this.f53994a, (Object) ((Config) obj).f53994a);
        }

        @Override // com.ironsource.Za.b
        @Nullable
        public Double getBidFloor() {
            return this.f53994a;
        }

        public int hashCode() {
            Double d10 = this.f53994a;
            if (d10 == null) {
                return 0;
            }
            return d10.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(bidFloor=" + this.f53994a + ")";
        }

        public Config(@Nullable Double d10) {
            this.f53994a = d10;
        }

        public /* synthetic */ Config(Double d10, int i10, l lVar) {
            this((i10 & 1) != 0 ? null : d10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayRewardedAd(@NotNull String adUnitId) {
        this(adUnitId, Config.Companion.empty());
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
    }

    public static final boolean isPlacementCapped(@NotNull String str) {
        return Companion.isPlacementCapped(str);
    }

    public static /* synthetic */ void showAd$default(LevelPlayRewardedAd levelPlayRewardedAd, Activity activity, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        levelPlayRewardedAd.showAd(activity, str);
    }

    @NotNull
    public final String getAdId() {
        return this.f53993b.a();
    }

    @NotNull
    public final String getAdUnitId() {
        return this.f53992a;
    }

    public final boolean isAdReady() {
        return this.f53993b.b();
    }

    public final void loadAd() {
        this.f53993b.c();
    }

    public final void setListener(@Nullable LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        this.f53993b.a(levelPlayRewardedAdListener);
    }

    public final void showAd(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showAd$default(this, activity, null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayRewardedAd(@NotNull String adUnitId, @NotNull Config config) {
        this(adUnitId, new Za.c(new C3612n0(IronSource.a.REWARDED_VIDEO, D0.b.MEDIATION), new C3481f6(), Ib.f35102s.d(), new InterfaceC3667q4.a(), C3771w7.f39738a, config));
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public final void showAd(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f53993b.a(activity, str);
    }

    public LevelPlayRewardedAd(@NotNull String adUnitId, @NotNull Za.c payload) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        IronLog.API.info("adUnitId: " + adUnitId + ", config: " + payload.c());
        this.f53992a = adUnitId;
        this.f53993b = new C3623nb(adUnitId, payload.c(), payload.b(), payload.a(), payload.f(), payload.d(), payload.e());
    }
}
