package com.instagram.common.viewpoint.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class CL implements InterfaceC2757gc {
    public final C1741Cb A00;
    public final EnumC2762gh A01;

    public CL(C1741Cb c1741Cb, EnumC2762gh enumC2762gh) {
        this.A00 = c1741Cb;
        this.A01 = enumC2762gh;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2757gc
    public void A4D(Map<InterfaceC2739gK, EnumC2762gh> map, Map<SyncModifiableBundle, EnumC2749gU> map2) {
        map.put(this.A00, this.A01);
    }
}
