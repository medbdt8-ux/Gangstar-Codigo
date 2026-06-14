package com.ironsource;

import com.google.android.material.internal.ViewUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3461e3 implements Cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final BannerAdRequest f36995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final BannerAdLoaderListener f36996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3442d1 f36997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3630o1 f36998d;

    public C3461e3(@NotNull BannerAdRequest adRequest, @NotNull BannerAdLoaderListener publisherListener, @NotNull InterfaceC3442d1 adapterConfigProvider, @NotNull InterfaceC3630o1 analyticsFactory) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(publisherListener, "publisherListener");
        Intrinsics.checkNotNullParameter(adapterConfigProvider, "adapterConfigProvider");
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        this.f36995a = adRequest;
        this.f36996b = publisherListener;
        this.f36997c = adapterConfigProvider;
        this.f36998d = analyticsFactory;
    }

    @Override // com.ironsource.Cb
    @NotNull
    public InterfaceC3826zb a() throws Exception {
        IronSourceError ironSourceErrorA;
        String instanceId = this.f36995a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.a aVar = IronSource.a.BANNER;
        Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion()");
        InterfaceC3647p1 interfaceC3647p1A = this.f36998d.a(new C3543j1(sDKVersion, instanceId, aVar, false, false, false, 56, null));
        try {
            Ab abA = new Bb(this.f36995a.getAdm(), this.f36995a.getProviderName$mediationsdk_release(), this.f36997c, C3504gc.f37223e.a().c().get()).a();
            new C3427c3(abA, this.f36995a.getSize()).a();
            C3708sc c3708sc = new C3708sc();
            C3561k2 c3561k2 = new C3561k2(this.f36995a.getAdm(), this.f36995a.getProviderName$mediationsdk_release());
            BannerAdRequest bannerAdRequest = this.f36995a;
            AdSize size = bannerAdRequest.getSize();
            Intrinsics.checkNotNull(abA);
            S7 s72 = S7.f35745a;
            return new C3410b3(bannerAdRequest, size, c3561k2, abA, c3708sc, interfaceC3647p1A, new C3444d3(s72, this.f36996b), new D2(interfaceC3647p1A, s72.c()), null, null, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            if (e10 instanceof C3523he) {
                ironSourceErrorA = ((C3523he) e10).a();
            } else {
                C3769w5 c3769w5 = C3769w5.f39730a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceErrorA = c3769w5.a(message);
            }
            return new C3752v5(ironSourceErrorA, new C3444d3(S7.f35745a, this.f36996b), interfaceC3647p1A);
        }
    }

    public /* synthetic */ C3461e3(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, InterfaceC3442d1 interfaceC3442d1, InterfaceC3630o1 interfaceC3630o1, int i10, kotlin.jvm.internal.l lVar) {
        this(bannerAdRequest, bannerAdLoaderListener, interfaceC3442d1, (i10 & 8) != 0 ? new C3613n1(IronSource.a.BANNER) : interfaceC3630o1);
    }
}
