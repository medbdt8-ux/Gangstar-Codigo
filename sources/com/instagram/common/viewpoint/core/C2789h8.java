package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2789h8 extends WP {
    public final /* synthetic */ C2786h5 A00;
    public final /* synthetic */ C2235Vm A01;

    public C2789h8(C2786h5 c2786h5, C2235Vm c2235Vm) {
        this.A00 = c2786h5;
        this.A01 = c2235Vm;
    }

    @Override // com.instagram.common.viewpoint.core.WP
    public final void A01() {
        if (this.A00.A01.A00() != null) {
            this.A00.A01.A00().onAdError(XE.A00(this.A01));
        }
    }
}
