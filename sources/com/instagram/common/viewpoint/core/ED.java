package com.instagram.common.viewpoint.core;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class ED extends RelativeLayout implements InterfaceC2651eu {
    public C1800Ek A00;

    public ED(C2763gi c2763gi) {
        super(c2763gi);
    }

    public ED(C2763gi c2763gi, AttributeSet attributeSet, int i10) {
        super(c2763gi, attributeSet, i10);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2651eu
    public final void AAv(C1800Ek c1800Ek) {
        this.A00 = c1800Ek;
        A07();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2651eu
    public final void AKV(C1800Ek c1800Ek) {
        A08();
        this.A00 = null;
    }

    public C1800Ek getVideoView() {
        return this.A00;
    }
}
