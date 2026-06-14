package com.ironsource;

import android.app.Activity;
import com.ironsource.Za;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3435cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final I7 f36856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Za f36857b;

    /* JADX INFO: renamed from: com.ironsource.cb$a */
    public static final class a implements InterfaceC3764w0 {
        a() {
        }

        @Override // com.ironsource.InterfaceC3764w0
        @NotNull
        public AbstractC3747v0 a(boolean z10, @NotNull C3475f0 adProperties) {
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            return C9.f34493z.a(adProperties, C3435cb.this.f36856a.e().a(), z10);
        }
    }

    public C3435cb(@NotNull String adUnitId, @NotNull Za.b config, @NotNull C3612n0 adTools, @NotNull C3481f6 adControllerFactory, @NotNull I7 provider, @NotNull InterfaceC3667q4 currentTimeProvider, @NotNull C3771w7 idFactory) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adControllerFactory, "adControllerFactory");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(idFactory, "idFactory");
        this.f36856a = provider;
        this.f36857b = new Za(LevelPlay.AdFormat.INTERSTITIAL, adUnitId, config, adTools, adControllerFactory, a(), provider, currentTimeProvider, idFactory);
    }

    @NotNull
    public final String b() {
        String string = this.f36857b.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "fullScreenAdInternal.adId.toString()");
        return string;
    }

    public final boolean c() {
        IronLog.API.info("LevelPlayInterstitialAd.isAdReady()");
        return this.f36857b.m();
    }

    public final void d() {
        IronLog.API.info("LevelPlayInterstitialAd.loadAd()");
        this.f36857b.n();
    }

    public final void a(@Nullable LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        IronLog.API.info("LevelPlayInterstitialAd.setListener()");
        this.f36857b.a(levelPlayInterstitialAdListener != null ? C3452db.b(levelPlayInterstitialAdListener) : null);
    }

    public final void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IronLog.API.info("LevelPlayInterstitialAd.showAd() placementName: " + str);
        this.f36857b.a(activity, str);
    }

    private final InterfaceC3764w0 a() {
        return new a();
    }
}
