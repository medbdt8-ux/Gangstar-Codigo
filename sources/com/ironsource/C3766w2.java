package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3766w2 extends AbstractC3814z implements BannerAdListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private WeakReference<InterfaceC3800y2> f39711x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private View f39712y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private FrameLayout.LayoutParams f39713z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3766w2(@NotNull V0 adTools, @NotNull A instanceData, @NotNull G adInstancePayload, @NotNull InterfaceC3800y2 listener) {
        super(adTools, instanceData, adInstancePayload, listener);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        Intrinsics.checkNotNullParameter(adInstancePayload, "adInstancePayload");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f39711x = new WeakReference<>(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C3766w2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.L();
    }

    @Override // com.ironsource.AbstractC3814z
    protected void A() {
        if (!(g() instanceof AdapterBannerInterface)) {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
            return;
        }
        AdData adDataI = i();
        ISBannerSize iSBannerSizeI = I();
        Map<String, Object> adUnitData = adDataI.getAdUnitData();
        Intrinsics.checkNotNullExpressionValue(adUnitData, "adData.adUnitData");
        adUnitData.put(J2.f35167t, new com.ironsource.mediationsdk.q(ContextProvider.getInstance().getApplicationContext(), iSBannerSizeI));
        Object objG = g();
        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterBannerInterface) objG).loadAd(adDataI, ContextProvider.getInstance().getCurrentActiveActivity(), iSBannerSizeI, this);
    }

    @Override // com.ironsource.AbstractC3814z
    public void a(@NotNull I adInstancePresenter) {
        Intrinsics.checkNotNullParameter(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.a(this);
    }

    @Override // com.ironsource.AbstractC3814z
    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(q());
        C3724tb.a(f(), new Runnable() { // from class: com.ironsource.rm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.a(this.f38884a);
            }
        }, 0L, 2, (Object) null);
        if (g() == null) {
            ironLog.warning("adapter == null");
        } else {
            c();
            super.b();
        }
    }

    @Override // com.ironsource.AbstractC3814z
    public void c() {
        try {
            if (g() instanceof AdapterBannerInterface) {
                Object objG = g();
                Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) objG).destroyAd(i());
            } else {
                IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
        }
    }

    @Override // com.ironsource.AbstractC3814z
    @NotNull
    public LevelPlayAdInfo e() {
        String string = n().i().b().b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "instanceData.adUnitData.…roperties.adId.toString()");
        String strC = n().i().b().c();
        String string2 = n().h().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "instanceData.adFormat.toString()");
        C3595m2 c3595m2N = n().n();
        AbstractC3747v0 abstractC3747v0I = n().i();
        Intrinsics.checkNotNull(abstractC3747v0I, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new LevelPlayAdInfo(string, strC, string2, c3595m2N, ((L2) abstractC3747v0I).b().h(), n().i().l(), kotlin.collections.o0.toMap(l()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        a(new Runnable() { // from class: com.ironsource.wm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.b(this.f39826a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(@NotNull View adView, @NotNull FrameLayout.LayoutParams frameLayoutParams) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(frameLayoutParams, "frameLayoutParams");
        onAdLoadSuccess(adView, frameLayoutParams, new LinkedHashMap());
    }

    @Override // com.ironsource.AbstractC3814z, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(@NotNull final Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        a(new Runnable() { // from class: com.ironsource.vm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.a(this.f39705a, extraData);
            }
        });
        super.onAdOpened(extraData);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        a(new Runnable() { // from class: com.ironsource.qm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.c(this.f38791a);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        a(new Runnable() { // from class: com.ironsource.sm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.d(this.f39458a);
            }
        });
    }

    private final ISBannerSize I() {
        V0 v0F = f();
        AbstractC3747v0 abstractC3747v0I = n().i();
        Intrinsics.checkNotNull(abstractC3747v0I, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return v0F.a(((L2) abstractC3747v0I).b().h());
    }

    private final void J() {
        C3454dd c3454ddJ = j();
        if (c3454ddJ != null) {
            f().e().a().f(c3454ddJ.c());
        }
        InterfaceC3800y2 interfaceC3800y2 = this.f39711x.get();
        if (interfaceC3800y2 != null) {
            interfaceC3800y2.a(this);
        }
    }

    private final void K() {
        C3454dd c3454ddJ = j();
        if (c3454ddJ != null) {
            f().e().a().c(c3454ddJ.c());
        }
        InterfaceC3800y2 interfaceC3800y2 = this.f39711x.get();
        if (interfaceC3800y2 != null) {
            interfaceC3800y2.b(this);
        }
    }

    private final void L() {
        C3454dd c3454ddJ = j();
        if (c3454ddJ != null) {
            f().e().a().h(c3454ddJ.c());
        }
        InterfaceC3800y2 interfaceC3800y2 = this.f39711x.get();
        if (interfaceC3800y2 != null) {
            interfaceC3800y2.c(this);
        }
    }

    public final void a(@NotNull final eg viewBinder) {
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        C3724tb.a(f(), new Runnable() { // from class: com.ironsource.um
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.a(this.f39617a, viewBinder);
            }
        }, 0L, 2, (Object) null);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(@NotNull final View adView, @NotNull final FrameLayout.LayoutParams frameLayoutParams, @NotNull Map<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(frameLayoutParams, "frameLayoutParams");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C3724tb.a(f(), new Runnable() { // from class: com.ironsource.xm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.a(this.f39864a, adView, frameLayoutParams);
            }
        }, 0L, 2, (Object) null);
        super.onAdLoadSuccess(extraData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(final C3766w2 this$0, eg viewBinder) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewBinder, "$viewBinder");
        View view = this$0.f39712y;
        if (view == null || (layoutParams = this$0.f39713z) == null) {
            return;
        }
        viewBinder.a(view, layoutParams, this$0.f());
        IronLog.INTERNAL.verbose(C3612n0.a(this$0.f(), "Bind banner view", (String) null, 2, (Object) null));
        this$0.f().d(new Runnable() { // from class: com.ironsource.tm
            @Override // java.lang.Runnable
            public final void run() {
                C3766w2.e(this.f39556a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3766w2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3766w2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f39712y = null;
        this$0.f39713z = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C3766w2 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3766w2 this$0, View adView, FrameLayout.LayoutParams frameLayoutParams) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adView, "$adView");
        Intrinsics.checkNotNullParameter(frameLayoutParams, "$frameLayoutParams");
        this$0.f39712y = adView;
        this$0.f39713z = frameLayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(C3766w2 this$0) {
        String strC;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        M mA = this$0.f().e().a();
        C3454dd c3454ddJ = this$0.j();
        if (c3454ddJ == null || (strC = c3454ddJ.c()) == null) {
            strC = "";
        }
        mA.j(strC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3766w2 this$0, Map extraData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(extraData, "$extraData");
        this$0.l().putAll(extraData);
    }
}
