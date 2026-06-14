package com.ironsource;

import androidx.media3.exoplayer.RendererCapabilities;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.y9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3807y9 implements Cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterstitialAdRequest f39895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterstitialAdLoaderListener f39896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3442d1 f39897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3630o1 f39898d;

    public C3807y9(@NotNull InterstitialAdRequest adRequest, @NotNull InterstitialAdLoaderListener publisherListener, @NotNull InterfaceC3442d1 adapterConfigProvider, @NotNull InterfaceC3630o1 analyticsFactory) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(publisherListener, "publisherListener");
        Intrinsics.checkNotNullParameter(adapterConfigProvider, "adapterConfigProvider");
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        this.f39895a = adRequest;
        this.f39896b = publisherListener;
        this.f39897c = adapterConfigProvider;
        this.f39898d = analyticsFactory;
    }

    @Override // com.ironsource.Cb
    @NotNull
    public InterfaceC3826zb a() throws Exception {
        IronSourceError ironSourceErrorB;
        String instanceId = this.f39895a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.a aVar = IronSource.a.INTERSTITIAL;
        Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion()");
        InterfaceC3647p1 interfaceC3647p1A = this.f39898d.a(new C3543j1(sDKVersion, instanceId, aVar, false, false, false, 56, null));
        try {
            Ab abA = new Bb(this.f39895a.getAdm(), this.f39895a.getProviderName$mediationsdk_release(), this.f39897c, C3504gc.f37223e.a().c().get()).a();
            new C3773w9(abA).a();
            C3708sc c3708sc = new C3708sc();
            C3561k2 c3561k2 = new C3561k2(this.f39895a.getAdm(), this.f39895a.getProviderName$mediationsdk_release());
            InterstitialAdRequest interstitialAdRequest = this.f39895a;
            Intrinsics.checkNotNull(abA);
            S7 s72 = S7.f35745a;
            return new C3756v9(interstitialAdRequest, abA, new C3790x9(s72, this.f39896b), c3561k2, c3708sc, interfaceC3647p1A, new C3688r9(interfaceC3647p1A, s72.c()), null, null, RendererCapabilities.MODE_SUPPORT_MASK, null);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            if (e10 instanceof C3523he) {
                ironSourceErrorB = ((C3523he) e10).a();
            } else {
                C3769w5 c3769w5 = C3769w5.f39730a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                ironSourceErrorB = c3769w5.b(message);
            }
            return new C3786x5(this.f39895a, new C3790x9(S7.f35745a, this.f39896b), interfaceC3647p1A, ironSourceErrorB);
        }
    }

    public /* synthetic */ C3807y9(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener, InterfaceC3442d1 interfaceC3442d1, InterfaceC3630o1 interfaceC3630o1, int i10, kotlin.jvm.internal.l lVar) {
        this(interstitialAdRequest, interstitialAdLoaderListener, interfaceC3442d1, (i10 & 8) != 0 ? new C3613n1(IronSource.a.INTERSTITIAL) : interfaceC3630o1);
    }
}
