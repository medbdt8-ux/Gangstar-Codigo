package com.ironsource;

import androidx.compose.material.MenuKt;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Pb extends AbstractC3592m implements InterfaceC3453dc, L0, InterfaceC3781x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Sb f35606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3612n0 f35607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Zb f35608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3419bc f35609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private LevelPlayAdInfo f35610f;

    public Pb(@NotNull Sb listener, @NotNull C3612n0 adTools, @NotNull Zb nativeAdProperties) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(nativeAdProperties, "nativeAdProperties");
        this.f35606b = listener;
        this.f35607c = adTools;
        this.f35608d = nativeAdProperties;
        this.f35610f = m();
    }

    private final LevelPlayAdInfo m() {
        String string = this.f35608d.b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "nativeAdProperties.adId.toString()");
        String strC = this.f35608d.c();
        String string2 = this.f35608d.a().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "nativeAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(string, strC, string2, null, null, null, null, MenuKt.InTransitionDuration, null);
    }

    public final void a(@NotNull Mb nativeAdBinder) {
        Intrinsics.checkNotNullParameter(nativeAdBinder, "nativeAdBinder");
        C3419bc c3419bc = this.f35609e;
        if (c3419bc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeAdUnit");
            c3419bc = null;
        }
        c3419bc.a(new Ub(nativeAdBinder), this);
    }

    @Override // com.ironsource.InterfaceC3781x0
    public void c(@Nullable IronSourceError ironSourceError) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.ironsource.J0
    public void e() {
        this.f35606b.b(this.f35610f);
    }

    public final void n() {
        this.f35610f = m();
        C3419bc c3419bc = this.f35609e;
        if (c3419bc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeAdUnit");
            c3419bc = null;
        }
        c3419bc.a(true);
    }

    public final void o() {
        C3419bc c3419bcA = a(this.f35607c, this.f35608d);
        this.f35609e = c3419bcA;
        if (c3419bcA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nativeAdUnit");
            c3419bcA = null;
        }
        c3419bcA.a((L0) this);
    }

    private final C3419bc a(C3612n0 c3612n0, Zb zb2) {
        IronLog.INTERNAL.verbose();
        return new C3419bc(c3612n0, C3436cc.f36859y.a(zb2, l().a()), this);
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo levelPlayAdInfoC = adUnitCallback.c();
        if (levelPlayAdInfoC != null) {
            this.f35610f = levelPlayAdInfoC;
            this.f35606b.a(levelPlayAdInfoC);
        }
    }

    @Override // com.ironsource.InterfaceC3781x0
    public void a(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35606b.onNativeAdLoadFailed(ironSourceError);
    }
}
