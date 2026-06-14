package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2831hp extends AbstractC2107Qm {
    public C2831hp(R2 r22) {
        super(r22, null);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A06() {
        return this.A02.A0j();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A07() {
        return this.A02.A0j() - this.A02.A0h();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A08() {
        return this.A02.A0h();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A09() {
        return this.A02.A0k();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0A() {
        return this.A02.A0g();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0B() {
        return (this.A02.A0j() - this.A02.A0g()) - this.A02.A0h();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0C(View view) {
        return this.A02.A0p(view) + ((R3) view.getLayoutParams()).rightMargin;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0D(View view) {
        R3 r32 = (R3) view.getLayoutParams();
        return this.A02.A0o(view) + r32.leftMargin + r32.rightMargin;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0E(View view) {
        R3 r32 = (R3) view.getLayoutParams();
        return this.A02.A0n(view) + r32.topMargin + r32.bottomMargin;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0F(View view) {
        return this.A02.A0m(view) - ((R3) view.getLayoutParams()).leftMargin;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0G(View view) {
        this.A02.A1G(view, true, this.A01);
        return this.A01.right;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final int A0H(View view) {
        this.A02.A1G(view, true, this.A01);
        return this.A01.left;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2107Qm
    public final void A0J(int i10) {
        this.A02.A11(i10);
    }
}
