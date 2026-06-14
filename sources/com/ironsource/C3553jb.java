package com.ironsource;

import com.ironsource.D0;
import com.ironsource.InterfaceC3537ib;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3553jb extends AbstractC3791xa implements Sb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final UUID f37449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3520hb f37450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Pb f37451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private String f37452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C3454dd f37453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private InterfaceC3587lb f37454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private AdapterNativeAdData f37455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private AdapterNativeAdViewBinder f37456k;

    public /* synthetic */ C3553jb(UUID uuid, C3520hb c3520hb, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? C3771w7.f39738a.a() : uuid, c3520hb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3553jb this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IronLog.API.info(String.valueOf(this$0));
        try {
            Pb pb2 = this$0.f37451f;
            if (pb2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nativeAdController");
                pb2 = null;
            }
            pb2.n();
            this$0.f37454i = null;
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3553jb this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Pb pb2 = null;
        if (this$0.c()) {
            IronLog.INTERNAL.warning(C3612n0.a(this$0.a(), "Native ad load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.a(true);
        if (this$0.d()) {
            Pb pb3 = this$0.f37451f;
            if (pb3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nativeAdController");
            } else {
                pb2 = pb3;
            }
            pb2.o();
        }
    }

    @Override // com.ironsource.AbstractC3791xa
    public boolean d() {
        this.f37451f = e();
        return true;
    }

    @Nullable
    public final AdapterNativeAdViewBinder l() {
        return this.f37456k;
    }

    @Nullable
    public final String m() {
        AdapterNativeAdData adapterNativeAdData = this.f37455j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    public final void n() {
        a(new Runnable() { // from class: com.ironsource.pk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.b(this.f38687a);
            }
        });
    }

    @Override // com.ironsource.Sb
    public void onNativeAdLoadFailed(@Nullable IronSourceError ironSourceError) {
        String string = this.f37449d.toString();
        Intrinsics.checkNotNullExpressionValue(string, "adId.toString()");
        final LevelPlayAdError levelPlayAdError = new LevelPlayAdError(ironSourceError, string, b());
        b(new Runnable() { // from class: com.ironsource.rk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.a(this.f38877a, levelPlayAdError);
            }
        });
    }

    private final Pb e() {
        this.f37453h = a().c(this.f37452g);
        UUID uuid = this.f37449d;
        String strB = b();
        C3454dd c3454dd = this.f37453h;
        if (c3454dd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placement");
            c3454dd = null;
        }
        Zb zb2 = new Zb(uuid, strB, c3454dd);
        a(zb2);
        return new Pb(this, a(), zb2);
    }

    public final void f() {
        a(new Runnable() { // from class: com.ironsource.ok
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.a(this.f38604a);
            }
        });
    }

    @NotNull
    public final UUID g() {
        return this.f37449d;
    }

    @Nullable
    public final String h() {
        AdapterNativeAdData adapterNativeAdData = this.f37455j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Nullable
    public final String i() {
        AdapterNativeAdData adapterNativeAdData = this.f37455j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Nullable
    public final String j() {
        AdapterNativeAdData adapterNativeAdData = this.f37455j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Nullable
    public final InterfaceC3537ib.a k() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.f37455j;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new InterfaceC3537ib.a(icon.getDrawable(), icon.getUri());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3553jb(@NotNull UUID adId, @NotNull C3520hb nativeAd) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
        IronSource.a aVar = IronSource.a.NATIVE_AD;
        super(new C3612n0(aVar, D0.b.MEDIATION));
        this.f37449d = adId;
        this.f37450e = nativeAd;
        this.f37452g = "";
        a().e().a(new C3611n(aVar, adId, b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C3553jb this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        InterfaceC3587lb interfaceC3587lb = this$0.f37454i;
        if (interfaceC3587lb != null) {
            interfaceC3587lb.b(this$0.f37450e, adInfo);
        }
    }

    public final void a(@Nullable final InterfaceC3587lb interfaceC3587lb) {
        a(new Runnable() { // from class: com.ironsource.qk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.a(this.f38786a, interfaceC3587lb);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3553jb this$0, InterfaceC3587lb interfaceC3587lb) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f37454i = interfaceC3587lb;
    }

    @Override // com.ironsource.Sb
    public void b(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        b(new Runnable() { // from class: com.ironsource.nk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.a(this.f38522a, adInfo);
            }
        });
    }

    @Override // com.ironsource.Sb
    public void a(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        Mb mb2 = new Mb();
        Pb pb2 = this.f37451f;
        if (pb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeAdController");
            pb2 = null;
        }
        pb2.a(mb2);
        this.f37455j = mb2.a();
        this.f37456k = mb2.b();
        b(new Runnable() { // from class: com.ironsource.sk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.b(this.f39453a, adInfo);
            }
        });
    }

    public final void b(@NotNull final String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        a(new Runnable() { // from class: com.ironsource.mk
            @Override // java.lang.Runnable
            public final void run() {
                C3553jb.a(this.f38461a, placementName);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3553jb this$0, LevelPlayAdError levelPlayError) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(levelPlayError, "$levelPlayError");
        InterfaceC3587lb interfaceC3587lb = this$0.f37454i;
        if (interfaceC3587lb != null) {
            interfaceC3587lb.a(this$0.f37450e, levelPlayError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3553jb this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
        InterfaceC3587lb interfaceC3587lb = this$0.f37454i;
        if (interfaceC3587lb != null) {
            interfaceC3587lb.c(this$0.f37450e, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3553jb this$0, String placementName) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(placementName, "$placementName");
        this$0.f37452g = placementName;
    }
}
