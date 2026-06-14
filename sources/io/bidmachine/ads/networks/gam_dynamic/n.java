package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;

/* JADX INFO: loaded from: classes9.dex */
class n extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    n0 f55720c;

    static final class a extends m implements n0 {
        a(aa.i iVar, l lVar) {
            super(iVar, lVar);
        }
    }

    protected n(o oVar) {
        super(oVar);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l
    protected l0 a() {
        return this.f55720c;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l, aa.b
    public void onDestroy() {
        this.f55720c = null;
        super.onDestroy();
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @NonNull aa.j jVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        a aVar = new a(iVar, this);
        this.f55720c = aVar;
        this.f55715a.loadInterstitial(networkAdUnit, aVar);
    }
}
