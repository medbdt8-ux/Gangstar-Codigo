package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1923Jf implements InterfaceC2419b8 {
    public final WeakReference<AnonymousClass67> A00;

    public C1923Jf(AnonymousClass67 anonymousClass67) {
        this.A00 = new WeakReference<>(anonymousClass67);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2419b8
    public final void AE7(C2418b7 c2418b7) {
        AnonymousClass67 anonymousClass67 = this.A00.get();
        if (anonymousClass67 != null) {
            anonymousClass67.A06 = c2418b7.A00() != null;
            anonymousClass67.A02();
        }
    }
}
