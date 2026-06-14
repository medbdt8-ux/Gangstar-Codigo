package com.ironsource;

import androidx.media3.exoplayer.RendererCapabilities;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Kd implements Cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final RewardedAdRequest f35227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final RewardedAdLoaderListener f35228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3442d1 f35229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3630o1 f35230d;

    public Kd(@NotNull RewardedAdRequest adRequest, @NotNull RewardedAdLoaderListener publisherListener, @NotNull InterfaceC3442d1 adapterConfigProvider, @NotNull InterfaceC3630o1 analyticsFactory) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(publisherListener, "publisherListener");
        Intrinsics.checkNotNullParameter(adapterConfigProvider, "adapterConfigProvider");
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        this.f35227a = adRequest;
        this.f35228b = publisherListener;
        this.f35229c = adapterConfigProvider;
        this.f35230d = analyticsFactory;
    }

    @Override // com.ironsource.Cb
    @NotNull
    public InterfaceC3826zb a() throws Exception {
        IronSourceError ironSourceErrorD;
        String instanceId = this.f35227a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.a aVar = IronSource.a.REWARDED_VIDEO;
        Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion()");
        InterfaceC3647p1 interfaceC3647p1A = this.f35230d.a(new C3543j1(sDKVersion, instanceId, aVar, false, false, false, 56, null));
        try {
            Ab abA = new Bb(this.f35227a.getAdm(), this.f35227a.getProviderName$mediationsdk_release(), this.f35229c, C3504gc.f37223e.a().c().get()).a();
            new Id(abA).a();
            C3708sc c3708sc = new C3708sc();
            C3561k2 c3561k2 = new C3561k2(this.f35227a.getAdm(), this.f35227a.getProviderName$mediationsdk_release());
            RewardedAdRequest rewardedAdRequest = this.f35227a;
            Intrinsics.checkNotNull(abA);
            S7 s72 = S7.f35745a;
            return new Hd(rewardedAdRequest, abA, new Jd(s72, this.f35228b), c3561k2, c3708sc, interfaceC3647p1A, new Cd(interfaceC3647p1A, s72.c()), null, null, RendererCapabilities.MODE_SUPPORT_MASK, null);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            if (e10 instanceof C3523he) {
                ironSourceErrorD = ((C3523he) e10).a();
            } else {
                C3769w5 c3769w5 = C3769w5.f39730a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceErrorD = c3769w5.d(message);
            }
            return new C3803y5(this.f35227a, new Jd(S7.f35745a, this.f35228b), interfaceC3647p1A, ironSourceErrorD);
        }
    }

    public /* synthetic */ Kd(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener, InterfaceC3442d1 interfaceC3442d1, InterfaceC3630o1 interfaceC3630o1, int i10, kotlin.jvm.internal.l lVar) {
        this(rewardedAdRequest, rewardedAdLoaderListener, interfaceC3442d1, (i10 & 8) != 0 ? new C3613n1(IronSource.a.REWARDED_VIDEO) : interfaceC3630o1);
    }
}
