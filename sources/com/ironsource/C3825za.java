package com.ironsource;

import androidx.compose.material.MenuKt;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3825za extends AbstractC3592m implements N2, Ba {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3612n0 f39989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final I2 f39990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final WeakReference<InterfaceC3749v2> f39991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private LevelPlayAdInfo f39992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Aa f39993f;

    public C3825za(@NotNull InterfaceC3749v2 listener, @NotNull C3612n0 adTools, @NotNull I2 bannerAdProperties, @NotNull V2 bannerViewContainer) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(bannerAdProperties, "bannerAdProperties");
        Intrinsics.checkNotNullParameter(bannerViewContainer, "bannerViewContainer");
        this.f39989b = adTools;
        this.f39990c = bannerAdProperties;
        this.f39991d = new WeakReference<>(listener);
        this.f39992e = n();
        this.f39993f = Wa.f36006a.a(adTools, bannerViewContainer, adTools.d(bannerAdProperties.c()), bannerAdProperties, this, m(), (64 & 64) != 0 ? new InterfaceC3667q4.a() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final K2 a(C3825za this$0, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.a(this$0.f39989b, this$0.f39990c, z10);
    }

    private final M2 m() {
        return new M2() { // from class: com.ironsource.in
            @Override // com.ironsource.M2
            public final K2 a(boolean z10) {
                return C3825za.a(this.f37422a, z10);
            }
        };
    }

    private final LevelPlayAdInfo n() {
        String string = this.f39990c.b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "bannerAdProperties.adId.toString()");
        String strC = this.f39990c.c();
        String string2 = this.f39990c.a().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "bannerAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(string, strC, string2, null, null, null, null, MenuKt.InTransitionDuration, null);
    }

    public final void c() {
        this.f39993f.c();
    }

    public final void d() {
        this.f39993f.d();
    }

    @Override // com.ironsource.J0
    public void e() {
        onAdClicked();
    }

    public final void f() {
        this.f39993f.f();
    }

    @Override // com.ironsource.N2
    public /* bridge */ /* synthetic */ kotlin.m g() {
        o();
        return kotlin.m.f77947a;
    }

    @Override // com.ironsource.N2
    public /* bridge */ /* synthetic */ kotlin.m h() {
        q();
        return kotlin.m.f77947a;
    }

    @Override // com.ironsource.Ba
    public void i() {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.a(this.f39992e);
        }
    }

    @Override // com.ironsource.N2
    public /* bridge */ /* synthetic */ kotlin.m j() {
        p();
        return kotlin.m.f77947a;
    }

    @Override // com.ironsource.Ba
    public void k() {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.c(this.f39992e);
        }
    }

    public void o() {
        onAdLeftApplication();
    }

    @Override // com.ironsource.Ba
    public void onAdClicked() {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.d(this.f39992e);
        }
    }

    @Override // com.ironsource.Ba
    public void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39992e = adInfo;
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.b(this.f39992e);
        }
    }

    @Override // com.ironsource.Ba
    public void onAdLeftApplication() {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.e(this.f39992e);
        }
    }

    @Override // com.ironsource.Ba
    public void onAdLoaded(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39992e = adInfo;
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            interfaceC3749v2.a(adInfo, false);
        }
    }

    public void p() {
        k();
    }

    public void q() {
        i();
    }

    private final K2 a(C3612n0 c3612n0, I2 i22, boolean z10) {
        IronLog.INTERNAL.verbose();
        return new K2(c3612n0, L2.f35237z.a(i22, l().a(), z10), this);
    }

    public final void b() {
        this.f39993f.b();
    }

    @Override // com.ironsource.Ba
    public void d(@Nullable IronSourceError ironSourceError) {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            LevelPlayAdInfo levelPlayAdInfo = this.f39992e;
            String string = this.f39990c.b().toString();
            Intrinsics.checkNotNullExpressionValue(string, "bannerAdProperties.adId.toString()");
            interfaceC3749v2.a(levelPlayAdInfo, new LevelPlayAdError(ironSourceError, string, this.f39990c.c()));
        }
    }

    @Override // com.ironsource.Ba
    public void b(@Nullable IronSourceError ironSourceError) {
        InterfaceC3749v2 interfaceC3749v2 = this.f39991d.get();
        if (interfaceC3749v2 != null) {
            String string = this.f39990c.b().toString();
            Intrinsics.checkNotNullExpressionValue(string, "bannerAdProperties.adId.toString()");
            interfaceC3749v2.a(new LevelPlayAdError(ironSourceError, string, this.f39990c.c()));
        }
    }
}
