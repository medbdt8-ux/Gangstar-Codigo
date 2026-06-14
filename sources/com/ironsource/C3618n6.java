package com.ironsource;

import android.app.Activity;
import com.ironsource.C3515h6;
import com.ironsource.InterfaceC3526i0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3618n6 implements InterfaceC3652p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Za f38483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdInfo f38484b;

    public C3618n6(@NotNull Za adInternal, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInternal, "adInternal");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38483a = adInternal;
        this.f38484b = adInfo;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = this.f38483a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        this.f38483a.a(new LevelPlayAdError(string, this.f38483a.h(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already showing"), this.f38484b);
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public InterfaceC3526i0 c() {
        return new InterfaceC3526i0.a("ad is showing");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void loadAd() {
        String string = this.f38483a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        Za.a(this.f38483a, new LevelPlayAdError(string, this.f38483a.h(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is showing"), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClicked() {
        this.f38483a.a("onAdClicked on showing state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClosed() {
        this.f38483a.a("onAdClosed on showing state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        C3612n0 c3612n0F = this.f38483a.f();
        final LevelPlayAdInfo levelPlayAdInfo = new LevelPlayAdInfo(adInfo, this.f38484b.getPlacementName());
        IronLog.INTERNAL.verbose(C3612n0.a(c3612n0F, "onAdDisplayed adInfo: " + levelPlayAdInfo, (String) null, 2, (Object) null));
        c3612n0F.e().h().e();
        Za za2 = this.f38483a;
        za2.a(new C3635o6(za2, levelPlayAdInfo));
        c3612n0F.e(new Runnable() { // from class: com.ironsource.vk
            @Override // java.lang.Runnable
            public final void run() {
                C3618n6.a(this.f39701a, levelPlayAdInfo);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdInfoChanged(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38483a.a("onAdInfoChanged on showing state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoadFailed(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f38483a.a("onAdLoadFailed on showing state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoaded(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38483a.a("onAdLoaded on showing state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public LevelPlayAdInfo b() {
        return this.f38484b;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f38483a.a(a(error, this.f38484b));
        this.f38483a.a(error, this.f38484b);
    }

    private final InterfaceC3652p6 a(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        if (C3429c5.f36851a.a(Gf.f35026a.a(levelPlayAdError))) {
            Za za2 = this.f38483a;
            return new C3582l6(za2, levelPlayAdInfo, za2.j());
        }
        return new C3515h6(this.f38483a, C3515h6.a.ShowFailed);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a() {
        this.f38483a.a("onAdExpired on showing state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3618n6 this$0, LevelPlayAdInfo adInfoWithPlacement) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfoWithPlacement, "$adInfoWithPlacement");
        InterfaceC3400ab interfaceC3400abK = this$0.f38483a.k();
        if (interfaceC3400abK != null) {
            interfaceC3400abK.onAdDisplayed(adInfoWithPlacement);
        }
    }
}
