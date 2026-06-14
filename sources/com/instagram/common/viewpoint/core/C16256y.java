package com.instagram.common.viewpoint.core;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C16256y implements InterfaceC2193Tv {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C16256y(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ACm() {
        WT.A00(new C2188Tq(this));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ACq() {
        WT.A00(new C2189Tr(this));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ADp(C2235Vm c2235Vm) {
        WT.A00(new C2191Tt(this, c2235Vm));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void AEl() {
        WT.A00(new C2187Tp(this));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2193Tv
    public final void AEq() {
        WT.A00(new C2190Ts(this));
    }
}
