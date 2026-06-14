package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1852Gl implements InterfaceC2297Ya {
    public final /* synthetic */ AbstractC1850Gj A00;

    public C1852Gl(AbstractC1850Gj abstractC1850Gj) {
        this.A00 = abstractC1850Gj;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2297Ya
    public final void ACl(AbstractC2298Yb abstractC2298Yb) {
        if (abstractC2298Yb.getToolbarActionMode() == 8) {
            this.A00.A0g();
            return;
        }
        this.A00.A07.A04(VH.A07, null);
        if (this.A00.A0l()) {
            return;
        }
        this.A00.A05.A0F().AB0();
        this.A00.A0A.A4j(this.A00.A0B.A7w());
    }
}
