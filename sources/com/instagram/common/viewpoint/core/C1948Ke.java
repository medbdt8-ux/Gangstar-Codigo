package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1948Ke implements InterfaceC2419b8 {
    public final WeakReference<C6M> A00;

    public C1948Ke(C6M c6m) {
        this.A00 = new WeakReference<>(c6m);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2419b8
    public final void AE7(C2418b7 c2418b7) {
        C6M c6m = this.A00.get();
        if (c6m != null) {
            c6m.A04 = c2418b7.A00() != null;
            c6m.A02();
        }
    }
}
