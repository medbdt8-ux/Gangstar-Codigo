package com.ironsource;

import android.app.Activity;
import androidx.compose.material.MenuKt;
import com.ironsource.C3515h6;
import com.ironsource.InterfaceC3526i0;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3599m6 implements InterfaceC3652p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Za f37732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f37733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f37734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdInfo f37735d;

    public C3599m6(@NotNull Za adInternal, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(adInternal, "adInternal");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f37732a = adInternal;
        this.f37733b = currentTimeProvider;
        this.f37734c = currentTimeProvider.a();
        String string = adInternal.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        this.f37735d = new LevelPlayAdInfo(string, adInternal.h(), adInternal.d().toString(), null, null, null, null, MenuKt.InTransitionDuration, null);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = this.f37732a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        this.f37732a.a(new LevelPlayAdError(string, this.f37732a.h(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show is called while loading ad"), this.f37735d);
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public LevelPlayAdInfo b() {
        return this.f37735d;
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public InterfaceC3526i0 c() {
        return new InterfaceC3526i0.a("Ad is loading");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void loadAd() {
        String string = this.f37732a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        this.f37732a.a(new LevelPlayAdError(string, this.f37732a.h(), LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED, "Load is already called"), this.f37733b.a() - this.f37734c);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClicked() {
        this.f37732a.a("onAdClicked on loading state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClosed() {
        this.f37732a.a("onAdClosed on loading state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37732a.a("onAdDisplayed on loading state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdInfoChanged(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37732a.a("onAdInfoChanged on loading state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoadFailed(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f37732a.a(error, this.f37733b.a() - this.f37734c);
        this.f37732a.a(C3515h6.a.LoadFailed);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoaded(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Za za2 = this.f37732a;
        za2.a(new C3582l6(za2, adInfo, this.f37733b));
        this.f37732a.a(adInfo);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a() {
        this.f37732a.a("onAdExpired on loading state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f37732a.a("onAdDisplayFailed on loading state with error: " + error.getErrorMessage());
    }
}
