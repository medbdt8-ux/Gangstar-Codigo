package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1840Fz implements InterfaceC2527cs {
    public final /* synthetic */ C1839Fy A00;

    public C1840Fz(C1839Fy c1839Fy) {
        this.A00 = c1839Fy;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2527cs
    public final void AGW(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2527cs
    public final void AGY(View view) {
        AbstractC1924Jg abstractC1924Jg = (AbstractC1924Jg) view;
        abstractC1924Jg.A1T();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) abstractC1924Jg.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}
