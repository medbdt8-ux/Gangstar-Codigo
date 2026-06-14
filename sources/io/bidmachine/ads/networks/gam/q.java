package io.bidmachine.ads.networks.gam;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class q extends aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f55593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f55594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k0 f55595c;

    private static final class b extends c implements l0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f55596b;

        private b(aa.i iVar, q qVar) {
            super(iVar);
            this.f55596b = qVar;
        }

        @Override // io.bidmachine.ads.networks.gam.c
        public void onAdLoaded(@NonNull k0 k0Var) {
            this.f55596b.f55595c = k0Var;
            super.onAdLoaded((g0) k0Var);
        }
    }

    protected q(o oVar) {
        this.f55593a = oVar;
    }

    @Override // aa.b
    public void onDestroy() {
        this.f55594b = null;
        k0 k0Var = this.f55595c;
        if (k0Var != null) {
            k0Var.destroy();
            this.f55595c = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        k0 k0Var = this.f55595c;
        if (k0Var != null) {
            k0Var.onAdShown();
        }
    }

    @Override // aa.h
    public void show(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        Activity activity = contextProvider.getActivity();
        if (activity == null) {
            iVar.onAdShowFailed(BMError.internal("Activity is null"));
            return;
        }
        k0 k0Var = this.f55595c;
        if (k0Var == null) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM rewarded object is null"));
            return;
        }
        if (k0Var.j()) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM rewarded object is expired"));
            return;
        }
        if (!this.f55595c.k()) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM rewarded object not loaded"));
            return;
        }
        b bVar = this.f55594b;
        if (bVar == null) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM rewarded listener is null"));
        } else {
            this.f55595c.show(activity, bVar);
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @NonNull aa.j jVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        if (new p(kVar).isValid(iVar)) {
            b bVar = new b(iVar, this);
            this.f55594b = bVar;
            this.f55593a.m(networkAdUnit, bVar);
        }
    }
}
