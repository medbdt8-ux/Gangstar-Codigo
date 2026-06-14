package com.instagram.common.viewpoint.core;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class LO {
    public final int A00;
    public final long A01;

    public LO(int i10, long j10) {
        this.A00 = i10;
        this.A01 = j10;
    }

    public static LO A00(InterfaceC3114ms interfaceC3114ms, C15704v c15704v) throws IOException {
        interfaceC3114ms.AGt(c15704v.A0l(), 0, 8);
        c15704v.A0f(0);
        int iA0C = c15704v.A0C();
        long size = c15704v.A0O();
        return new LO(iA0C, size);
    }
}
