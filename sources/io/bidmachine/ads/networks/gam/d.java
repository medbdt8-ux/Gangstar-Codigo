package io.bidmachine.ads.networks.gam;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class d extends aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f55546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f55547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i0 f55548c;

    private static final class b extends c implements j0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f55549b;

        private b(aa.i iVar, d dVar) {
            super(iVar);
            this.f55549b = dVar;
        }

        @Override // io.bidmachine.ads.networks.gam.c
        public void onAdLoaded(@NonNull i0 i0Var) {
            this.f55549b.f55548c = i0Var;
            super.onAdLoaded((g0) i0Var);
        }
    }

    protected d(o oVar) {
        this.f55546a = oVar;
    }

    @Override // aa.b
    public void onDestroy() {
        this.f55547b = null;
        i0 i0Var = this.f55548c;
        if (i0Var != null) {
            i0Var.destroy();
            this.f55548c = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        i0 i0Var = this.f55548c;
        if (i0Var != null) {
            i0Var.onAdShown();
        }
    }

    @Override // aa.h
    public void show(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @Nullable RendererConfiguration rendererConfiguration) throws Throwable {
        Activity activity = contextProvider.getActivity();
        if (activity == null) {
            iVar.onAdShowFailed(BMError.internal("Activity is null"));
            return;
        }
        i0 i0Var = this.f55548c;
        if (i0Var == null) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM interstitial object is null"));
            return;
        }
        if (i0Var.j()) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM interstitial object is expired"));
            return;
        }
        if (!this.f55548c.k()) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM interstitial object not loaded"));
            return;
        }
        b bVar = this.f55547b;
        if (bVar == null) {
            iVar.onAdShowFailed(BMError.internal("InternalGAM interstitial listener is null"));
        } else {
            this.f55548c.show(activity, bVar);
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @NonNull aa.j jVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        if (new p(kVar).isValid(iVar)) {
            b bVar = new b(iVar, this);
            this.f55547b = bVar;
            this.f55546a.l(networkAdUnit, bVar);
        }
    }
}
