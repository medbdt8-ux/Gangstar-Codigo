package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.VisibilitySource;

/* JADX INFO: loaded from: classes9.dex */
class a extends aa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f55540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e0 f55541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d0 f55542c;

    private static final class b extends io.bidmachine.ads.networks.gam.b implements e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f55543b;

        private b(a aVar, aa.f fVar) {
            super(fVar);
            this.f55543b = aVar;
        }

        @Override // io.bidmachine.ads.networks.gam.b, io.bidmachine.ads.networks.gam.b0, io.bidmachine.ads.networks.gam.e0
        public void onAdLoaded(@NonNull d0 d0Var) {
            this.f55543b.f55542c = d0Var;
            ((aa.f) a()).onAdLoaded(d0Var.w());
        }
    }

    protected a(o oVar) {
        this.f55540a = oVar;
    }

    @Override // aa.b
    public void onDestroy() {
        this.f55541b = null;
        d0 d0Var = this.f55542c;
        if (d0Var != null) {
            d0Var.destroy();
            this.f55542c = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        d0 d0Var = this.f55542c;
        if (d0Var != null) {
            d0Var.onAdShown();
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.f fVar, @NonNull aa.g gVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        if (new p(kVar).isValid(fVar)) {
            if (!this.f55540a.isOverrideCallbacks()) {
                fVar.setVisibilitySource(VisibilitySource.BidMachine);
            }
            b bVar = new b(fVar);
            this.f55541b = bVar;
            this.f55540a.k(networkAdUnit, bVar);
        }
    }
}
