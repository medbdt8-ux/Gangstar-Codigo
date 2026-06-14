package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class F implements RewardedInterstitialAd, l0, FullscreenAd<RewardedInterstitialAdShowListener> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f48429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48430b;

    public F(@NotNull u<? super RewardedInterstitialAdShowListener> fullscreenAd, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(fullscreenAd, "fullscreenAd");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.f48429a = fullscreenAd;
        this.f48430b = adUnitId;
    }

    public static final com.moloco.sdk.internal.ortb.model.x a(F f10) {
        return f10.f48429a.c();
    }

    public static final Boolean b(F f10) {
        return f10.f48429a.e();
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        this.f48429a.destroy();
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public long getCreateAdObjectStartTime() {
        return this.f48429a.getCreateAdObjectStartTime();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f48429a.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(@NotNull String bidResponseJson, @Nullable AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.f48429a.load(bidResponseJson, listener);
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public void setCreateAdObjectStartTime(long j10) {
        this.f48429a.setCreateAdObjectStartTime(j10);
    }

    public static final kotlin.m a(RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener, F f10, boolean z10) {
        rewardedInterstitialAdShowListener.onRewardedVideoCompleted(MolocoAdKt.createAdInfo$default(f10.f48430b, null, null, 6, null));
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public void show(@Nullable RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener) {
        final RewardedInterstitialAdShowListener rewardedInterstitialAdShowListenerA = G.a(G.a(rewardedInterstitialAdShowListener, new a() { // from class: com.moloco.sdk.internal.publisher.r
            @Override // oc.a
            public final Object invoke() {
                return F.a(this.f48891a);
            }
        }), this.f48429a.b() == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a, new a() { // from class: com.moloco.sdk.internal.publisher.t
            @Override // oc.a
            public final Object invoke() {
                return F.b(this.f48901a);
            }
        });
        this.f48429a.a(new oc.l() { // from class: com.moloco.sdk.internal.publisher.x
            @Override // oc.l
            public final Object invoke(Object obj) {
                return F.a(rewardedInterstitialAdShowListenerA, this, ((Boolean) obj).booleanValue());
            }
        });
        this.f48429a.show(rewardedInterstitialAdShowListenerA);
    }
}
