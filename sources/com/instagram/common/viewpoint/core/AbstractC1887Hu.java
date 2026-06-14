package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC1887Hu {
    public final InterfaceC1870Hd A00;

    public abstract boolean A0B(C15704v c15704v) throws C3K;

    public abstract boolean A0C(C15704v c15704v, long j10) throws C3K;

    public AbstractC1887Hu(InterfaceC1870Hd interfaceC1870Hd) {
        this.A00 = interfaceC1870Hd;
    }

    public final boolean A00(C15704v c15704v, long j10) throws C3K {
        return A0B(c15704v) && A0C(c15704v, j10);
    }
}
