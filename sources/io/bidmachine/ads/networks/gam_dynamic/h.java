package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.VisibilitySource;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class h extends aa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f55687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    i0 f55688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    h0 f55689c;

    static final class a extends i implements i0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f55690b;

        a(aa.f fVar, h hVar) {
            super(fVar);
            this.f55690b = hVar;
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.i, io.bidmachine.ads.networks.gam_dynamic.f0, io.bidmachine.ads.networks.gam_dynamic.i0
        public void onAdLoaded(@NonNull h0 h0Var) {
            this.f55690b.f55689c = h0Var;
            if (h0Var.getAdUnit().getOverrideCallbacks()) {
                ((aa.f) a()).setVisibilitySource(VisibilitySource.BidMachine);
            }
            ((aa.f) a()).onAdLoaded(h0Var.z());
        }
    }

    protected h(o oVar) {
        this.f55687a = oVar;
    }

    @Override // aa.b
    @Nullable
    public Map<String, Object> getCustomParams() {
        h0 h0Var = this.f55689c;
        if (h0Var != null) {
            return h0Var.getCustomParamsMap();
        }
        return null;
    }

    @Override // aa.b
    public void onDestroy() {
        this.f55688b = null;
        h0 h0Var = this.f55689c;
        if (h0Var != null) {
            h0Var.destroy();
            this.f55689c = null;
        }
    }

    @Override // aa.b
    public void onShown() {
        super.onShown();
        h0 h0Var = this.f55689c;
        if (h0Var != null) {
            h0Var.onAdShown();
        }
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.f fVar, @NonNull aa.g gVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        a aVar = new a(fVar, this);
        this.f55688b = aVar;
        this.f55687a.loadBanner(networkAdUnit, aVar);
    }
}
