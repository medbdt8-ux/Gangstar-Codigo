package com.instagram.common.viewpoint.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class CM implements InterfaceC2757gc {
    public final EnumC2749gU A00;
    public final AbstractC15042d A01;

    public CM(AbstractC15042d abstractC15042d, EnumC2749gU enumC2749gU) {
        this.A01 = abstractC15042d;
        this.A00 = enumC2749gU;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2757gc
    public void A4D(Map<InterfaceC2739gK, EnumC2762gh> map, Map<SyncModifiableBundle, EnumC2749gU> map2) {
        map2.put(null, this.A00);
    }
}
