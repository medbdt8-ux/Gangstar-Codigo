package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;

/* JADX INFO: loaded from: classes9.dex */
class t extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q0 f55733c;

    static final class a extends m implements q0 {
        a(aa.i iVar, l lVar) {
            super(iVar, lVar);
        }
    }

    protected t(o oVar) {
        super(oVar);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l
    protected l0 a() {
        return this.f55733c;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l, aa.b
    public void onDestroy() {
        this.f55733c = null;
        super.onDestroy();
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull aa.i iVar, @NonNull aa.j jVar, @NonNull aa.k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        a aVar = new a(iVar, this);
        this.f55733c = aVar;
        this.f55715a.loadRewarded(networkAdUnit, aVar);
    }
}
