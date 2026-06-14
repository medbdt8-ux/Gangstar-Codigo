package com.ironsource;

import android.app.Activity;
import com.ironsource.Za;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3623nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Za f38493a;

    /* JADX INFO: renamed from: com.ironsource.nb$a */
    public static final class a implements InterfaceC3764w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ I7 f38494a;

        a(I7 i72) {
            this.f38494a = i72;
        }

        @Override // com.ironsource.InterfaceC3764w0
        @NotNull
        public AbstractC3747v0 a(boolean z10, @NotNull C3475f0 adProperties) {
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            return Ld.f35300z.a(adProperties, this.f38494a.e().a(), z10);
        }
    }

    public C3623nb(@NotNull String adUnitId, @NotNull Za.b config, @NotNull C3612n0 adTools, @NotNull C3481f6 adControllerFactory, @NotNull I7 provider, @NotNull InterfaceC3667q4 currentTimeProvider, @NotNull C3771w7 idFactory) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adControllerFactory, "adControllerFactory");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(idFactory, "idFactory");
        this.f38493a = new Za(LevelPlay.AdFormat.REWARDED, adUnitId, config, adTools, adControllerFactory, a(provider), provider, currentTimeProvider, idFactory);
    }

    @NotNull
    public final String a() {
        String string = this.f38493a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "fullScreenAdInternal.adId.toString()");
        return string;
    }

    public final boolean b() {
        IronLog.API.info("LevelPlayRewardedAd.isAdReady()");
        return this.f38493a.m();
    }

    public final void c() {
        IronLog.API.info("LevelPlayRewardedAd.loadAd()");
        this.f38493a.n();
    }

    public final void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IronLog.API.info("LevelPlayRewardedAd.showAd() placementName: " + str);
        this.f38493a.a(activity, str);
    }

    public final void a(@Nullable LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        IronLog.API.info("LevelPlayRewardedAd.setListener()");
        this.f38493a.a(levelPlayRewardedAdListener != null ? C3640ob.b(levelPlayRewardedAdListener) : null);
    }

    private final a a(I7 i72) {
        return new a(i72);
    }
}
