package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2825hj implements RN {
    public final /* synthetic */ R2 A00;

    public C2825hj(R2 r22) {
        this.A00 = r22;
    }

    @Override // com.instagram.common.viewpoint.core.RN
    public final View A7H(int i10) {
        return this.A00.A0v(i10);
    }

    @Override // com.instagram.common.viewpoint.core.RN
    public final int A7J(View view) {
        return this.A00.A0p(view) + ((R3) view.getLayoutParams()).rightMargin;
    }

    @Override // com.instagram.common.viewpoint.core.RN
    public final int A7K(View view) {
        return this.A00.A0m(view) - ((R3) view.getLayoutParams()).leftMargin;
    }

    @Override // com.instagram.common.viewpoint.core.RN
    public final int A8g() {
        return this.A00.A0j() - this.A00.A0h();
    }

    @Override // com.instagram.common.viewpoint.core.RN
    public final int A8h() {
        return this.A00.A0g();
    }
}
