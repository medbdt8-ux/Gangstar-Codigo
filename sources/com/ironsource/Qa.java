package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Qa implements Aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f35639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final V2 f35640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final M2 f35641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Ba f35642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private Va f35643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private K2 f35644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final L0 f35645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final InterfaceC3781x0 f35646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final N2 f35647i;

    public static final class a implements N2 {
        a() {
        }

        public void a() {
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.onAdLeftApplication();
            }
        }

        public void b() {
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.k();
            }
        }

        public void c() {
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.i();
            }
        }

        @Override // com.ironsource.J0
        public void e() {
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.onAdClicked();
            }
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m g() {
            a();
            return kotlin.m.f77947a;
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m h() {
            c();
            return kotlin.m.f77947a;
        }

        @Override // com.ironsource.N2
        public /* bridge */ /* synthetic */ kotlin.m j() {
            b();
            return kotlin.m.f77947a;
        }
    }

    public static final class b implements L0 {
        b() {
        }

        @Override // com.ironsource.L0
        public void a(@NotNull C3696s0 adUnitCallback) {
            Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
            Qa.this.l().a(adUnitCallback);
        }

        @Override // com.ironsource.L0
        public void a(@Nullable IronSourceError ironSourceError) {
            Qa.this.l().a(ironSourceError);
        }
    }

    public static final class c implements InterfaceC3781x0 {
        c() {
        }

        @Override // com.ironsource.InterfaceC3781x0
        public void a(@NotNull LevelPlayAdInfo adInfo) {
            Intrinsics.checkNotNullParameter(adInfo, "adInfo");
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.onAdDisplayed(adInfo);
            }
        }

        @Override // com.ironsource.InterfaceC3781x0
        public void c(@Nullable IronSourceError ironSourceError) {
            Ba baM = Qa.this.m();
            if (baM != null) {
                baM.d(ironSourceError);
            }
        }
    }

    public Qa(@NotNull C3612n0 adTools, @NotNull V2 bannerContainer, @NotNull M2 bannerAdUnitFactory) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        Intrinsics.checkNotNullParameter(bannerAdUnitFactory, "bannerAdUnitFactory");
        this.f35639a = adTools;
        this.f35640b = bannerContainer;
        this.f35641c = bannerAdUnitFactory;
        this.f35643e = new Ra(this);
        this.f35645g = new b();
        this.f35646h = new c();
        this.f35647i = new a();
    }

    @NotNull
    public final C3612n0 a() {
        return this.f35639a;
    }

    public final void b(@Nullable Ba ba2) {
        this.f35642d = ba2;
    }

    @Override // com.ironsource.Aa
    public void c() {
        this.f35643e.c();
    }

    @Override // com.ironsource.Aa
    public void d() {
    }

    @NotNull
    public final N2 e() {
        return this.f35647i;
    }

    @Override // com.ironsource.Aa
    public void f() {
    }

    @NotNull
    public final L0 g() {
        return this.f35645g;
    }

    @NotNull
    public final InterfaceC3781x0 h() {
        return this.f35646h;
    }

    @NotNull
    public final M2 i() {
        return this.f35641c;
    }

    @NotNull
    public final V2 j() {
        return this.f35640b;
    }

    @Nullable
    public final K2 k() {
        return this.f35644f;
    }

    @NotNull
    public final Va l() {
        return this.f35643e;
    }

    @Nullable
    public final Ba m() {
        return this.f35642d;
    }

    public final void a(@NotNull Va va2) {
        Intrinsics.checkNotNullParameter(va2, "<set-?>");
        this.f35643e = va2;
    }

    @Override // com.ironsource.Aa
    public void b() {
        this.f35643e.b();
    }

    public final void a(@Nullable K2 k22) {
        this.f35644f = k22;
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f35639a.e().h().f("Banner Single Ad Unit Strategy - " + message);
    }

    public final void a(@NotNull C3696s0 adUnitCallback, @NotNull K2 adUnit) {
        Ba ba2;
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        adUnit.a(this.f35640b.getViewBinder(), this.f35646h);
        LevelPlayAdInfo levelPlayAdInfoC = adUnitCallback.c();
        if (levelPlayAdInfoC == null || (ba2 = this.f35642d) == null) {
            return;
        }
        ba2.onAdLoaded(levelPlayAdInfoC);
    }

    public final void a(@Nullable IronSourceError ironSourceError) {
        Ba ba2 = this.f35642d;
        if (ba2 != null) {
            ba2.b(ironSourceError);
        }
    }

    @Override // com.ironsource.Aa
    public void a(@NotNull Ba listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f35642d = listener;
    }
}
