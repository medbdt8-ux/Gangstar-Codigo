package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class F8 implements InterfaceC2733gE {
    public final /* synthetic */ C2631ea A00;

    public F8(C2631ea c2631ea) {
        this.A00 = c2631ea;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2733gE
    public final void AHA() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4j(this.A00.A03.A94());
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2733gE
    public final void AHC(C2735gG c2735gG) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c2735gG == null || !c2735gG.A00()) {
            this.A00.A01.A0F().ABv();
            this.A00.A02.A4j(this.A00.A03.A94());
        } else {
            this.A00.A01.A0F().ABw();
            this.A00.A02.A4j(this.A00.A03.A95());
        }
    }
}
