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

/* JADX INFO: renamed from: com.ironsource.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3635o6 implements InterfaceC3652p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Za f38576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final LevelPlayAdInfo f38577b;

    public C3635o6(@NotNull Za adInternal, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInternal, "adInternal");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38576a = adInternal;
        this.f38577b = adInfo;
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = this.f38576a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        this.f38576a.a(new LevelPlayAdError(string, this.f38576a.h(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already shown"), this.f38577b);
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public LevelPlayAdInfo b() {
        return this.f38577b;
    }

    @Override // com.ironsource.InterfaceC3652p6
    @NotNull
    public InterfaceC3526i0 c() {
        return new InterfaceC3526i0.a("ad is shown");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void loadAd() {
        String string = this.f38576a.e().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adInternal.adId.toString()");
        Za.a(this.f38576a, new LevelPlayAdError(string, this.f38576a.h(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is shown"), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClicked() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38576a.f(), "onAdClicked adInfo: " + this.f38577b, (String) null, 2, (Object) null));
        this.f38576a.f().e(new Runnable() { // from class: com.ironsource.xk
            @Override // java.lang.Runnable
            public final void run() {
                C3635o6.a(this.f39862a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdClosed() {
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38576a.f(), "onAdClosed adInfo: " + this.f38577b, (String) null, 2, (Object) null));
        this.f38576a.f().d(new Runnable() { // from class: com.ironsource.yk
            @Override // java.lang.Runnable
            public final void run() {
                C3635o6.b(this.f39936a);
            }
        });
        this.f38576a.f().e(new Runnable() { // from class: com.ironsource.zk
            @Override // java.lang.Runnable
            public final void run() {
                C3635o6.c(this.f40004a);
            }
        });
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38576a.a("onAdDisplayed on shown state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdInfoChanged(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38576a.a("onAdInfoChanged on shown state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoadFailed(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f38576a.a("onAdLoadFailed on shown state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void onAdLoaded(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f38576a.a("onAdLoaded on shown state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3635o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f38576a.a(C3515h6.a.Closed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C3635o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3400ab interfaceC3400abK = this$0.f38576a.k();
        if (interfaceC3400abK != null) {
            interfaceC3400abK.onAdClosed(this$0.f38577b);
        }
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a() {
        this.f38576a.a("onAdExpired on shown state");
    }

    @Override // com.ironsource.InterfaceC3652p6
    public void a(@NotNull LevelPlayAdError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f38576a.a("onAdDisplayFailed on shown state with error: " + error.getErrorMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3635o6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC3400ab interfaceC3400abK = this$0.f38576a.k();
        if (interfaceC3400abK != null) {
            interfaceC3400abK.onAdClicked(this$0.f38577b);
        }
    }
}
