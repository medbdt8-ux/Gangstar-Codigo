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

/* JADX INFO: renamed from: com.ironsource.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3582l6 implements InterfaceC3652p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Za f37587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private LevelPlayAdInfo f37588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f37589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f37590d;

    public C3582l6(@NotNull Za adInternal, @NotNull LevelPlayAdInfo adInfo, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(adInternal, "adInternal");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f37587a = adInternal;
        this.f37588b = adInfo;
        this.f37589c = currentTimeProvider;
        this.f37590d = currentTimeProvider.a();
    }

    private final long d() {
        return this.f37589c.a() - this.f37590d;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C3454dd c3454ddA = this.f37587a.f().a(this.f37587a.d(), str);
        LevelPlayAdInfo levelPlayAdInfo = new LevelPlayAdInfo(this.f37588b, str);
        this.f37588b = levelPlayAdInfo;
        Za za2 = this.f37587a;
        za2.a(new C3618n6(za2, levelPlayAdInfo));
        this.f37587a.c().a(activity, c3454ddA);
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public InterfaceC3526i0 c() {
        L3 l3A = this.f37587a.l().f().a(this.f37587a.h());
        return l3A.d() ? InterfaceC3526i0.a.f37336c.a(l3A.e()) : InterfaceC3526i0.b.f37339a;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void loadAd() {
        this.f37587a.f().e().h().a(Long.valueOf(d()));
        this.f37587a.a(this.f37588b);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClicked() {
        this.f37587a.a("onAdClicked on loaded state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClosed() {
        this.f37587a.a("onAdClosed on loaded state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37587a.a("onAdDisplayed on loaded state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdInfoChanged(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        C3612n0 c3612n0F = this.f37587a.f();
        IronLog.INTERNAL.verbose(C3612n0.a(c3612n0F, "onAdInfoChanged adInfo: " + adInfo, (String) null, 2, (Object) null));
        c3612n0F.e().h().a(this.f37588b, adInfo);
        this.f37588b = adInfo;
        c3612n0F.e(new Runnable() { // from class: com.ironsource.tk
            @Override // java.lang.Runnable
            public final void run() {
                C3582l6.a(this.f39553a, adInfo);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoadFailed(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f37587a.a("onAdLoadFailed on loaded state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoaded(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37587a.a("onAdLoaded on loaded state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public LevelPlayAdInfo b() {
        return this.f37588b;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f37587a.f(), "onAdExpired", (String) null, 2, (Object) null));
        this.f37587a.a(C3515h6.a.Expired);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3582l6 this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        InterfaceC3400ab interfaceC3400abK = this$0.f37587a.k();
        if (interfaceC3400abK != null) {
            interfaceC3400abK.onAdInfoChanged(adInfo);
        }
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f37587a.a("onAdDisplayFailed on loaded state with error: " + error.getErrorMessage());
    }
}
