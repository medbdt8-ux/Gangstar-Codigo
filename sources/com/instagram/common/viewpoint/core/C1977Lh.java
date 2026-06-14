package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1977Lh extends AbstractRunnableC2250Wc {
    public final WeakReference<C2708fp> A00;

    public C1977Lh(C2708fp c2708fp) {
        this.A00 = new WeakReference<>(c2708fp);
    }

    public C1977Lh(WeakReference<C2708fp> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        C2708fp viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
