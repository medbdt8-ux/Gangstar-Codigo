package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class EE implements InterfaceC2648er {
    public final View A00;
    public final C2763gi A01;

    public EE(C2763gi c2763gi, View view) {
        this.A01 = c2763gi;
        this.A00 = view;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2648er
    public final double A9V() {
        C2709fq result = C2708fp.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
