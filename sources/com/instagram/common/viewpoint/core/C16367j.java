package com.instagram.common.viewpoint.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C16367j extends AbstractC2898j0 {
    public C16367j(C2763gi c2763gi, O7 o72) {
        super(c2763gi, o72);
    }

    private C2896iy A00(Runnable runnable) {
        return new C2896iy(this, runnable);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2898j0
    public final NQ A0I() {
        C2950jz successfullyLoadedAdapter = (C2950jz) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2898j0
    public final void A0P() {
        C2950jz interstitialAdapter = (C2950jz) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2898j0
    public final void A0R(N1 n12, C2194Tw c2194Tw, C2192Tu c2192Tu, O8 o82) {
        C2950jz c2950jz = (C2950jz) n12;
        C2897iz c2897iz = new C2897iz(this, o82, c2950jz);
        A0H().postDelayed(c2897iz, c2194Tw.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c2950jz.A0A(this.A0B, A00(c2897iz), o82, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}
