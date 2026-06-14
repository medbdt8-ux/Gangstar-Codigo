package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1856Gp implements InterfaceC2302Yf {
    public final /* synthetic */ AbstractC1850Gj A00;

    public C1856Gp(AbstractC1850Gj abstractC1850Gj) {
        this.A00 = abstractC1850Gj;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2302Yf
    public final void AEZ(int i10) {
        this.A00.A0d();
        if (this.A00.A01 != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = i10;
            this.A00.A01.setLayoutParams(layoutParams);
        }
    }
}
