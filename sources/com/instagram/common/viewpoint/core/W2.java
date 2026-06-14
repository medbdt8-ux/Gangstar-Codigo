package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class W2 implements InterfaceC2419b8 {
    public final /* synthetic */ C2247Vz A00;

    public W2(C2247Vz c2247Vz) {
        this.A00 = c2247Vz;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2419b8
    public final void AE7(C2418b7 c2418b7) {
        this.A00.A0G.set(c2418b7.A00() != null);
        if (this.A00.A0H.get() && this.A00.A05 != null) {
            this.A00.A05.AFB(c2418b7.A00() != null);
        }
    }
}
