package com.instagram.common.viewpoint.core;

import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC1812Ew {
    public InterfaceC1811Ev A00;
    public F6 A01;

    public abstract boolean A0Y();

    public abstract C1813Ex A0b(InterfaceC16427p[] interfaceC16427pArr, C3153nW c3153nW, C3171no c3171no, Timeline timeline) throws AD;

    public abstract void A0c(Object obj);

    public final F6 A00() {
        return (F6) AbstractC15473y.A02(this.A01);
    }

    public final void A01() {
        if (this.A00 != null) {
            this.A00.AGD();
        }
    }

    public final void A02(InterfaceC1811Ev interfaceC1811Ev, F6 f62) {
        this.A00 = interfaceC1811Ev;
        this.A01 = f62;
    }
}
