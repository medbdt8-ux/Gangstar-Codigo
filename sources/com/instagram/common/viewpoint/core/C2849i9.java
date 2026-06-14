package com.instagram.common.viewpoint.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2849i9 implements InterfaceC2067Ou {
    private C2068Ov A00(InterfaceC2066Ot interfaceC2066Ot) {
        return (C2068Ov) interfaceC2066Ot.A7E();
    }

    public final void A01(InterfaceC2066Ot interfaceC2066Ot) {
        if (!interfaceC2066Ot.A9R()) {
            interfaceC2066Ot.AJl(0, 0, 0, 0);
            return;
        }
        float fA8S = A8S(interfaceC2066Ot);
        float fA8r = A8r(interfaceC2066Ot);
        float elevation = AbstractC2070Ox.A00(fA8S, fA8r, interfaceC2066Ot.A8q());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = AbstractC2070Ox.A01(fA8S, fA8r, interfaceC2066Ot.A8q());
        int iCeil = (int) Math.ceil(elevation2);
        interfaceC2066Ot.AJl(vPadding, iCeil, vPadding, iCeil);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final ColorStateList A71(InterfaceC2066Ot interfaceC2066Ot) {
        return A00(interfaceC2066Ot).A05();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final float A7v(InterfaceC2066Ot interfaceC2066Ot) {
        return interfaceC2066Ot.A7F().getElevation();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final float A8S(InterfaceC2066Ot interfaceC2066Ot) {
        return A00(interfaceC2066Ot).A03();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final float A8X(InterfaceC2066Ot interfaceC2066Ot) {
        return A8r(interfaceC2066Ot) * 2.0f;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final float A8Y(InterfaceC2066Ot interfaceC2066Ot) {
        return A8r(interfaceC2066Ot) * 2.0f;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final float A8r(InterfaceC2066Ot interfaceC2066Ot) {
        return A00(interfaceC2066Ot).A04();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AAE() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AAG(InterfaceC2066Ot interfaceC2066Ot, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        C2068Ov background = new C2068Ov(colorStateList, f10);
        interfaceC2066Ot.AJK(background);
        View view = interfaceC2066Ot.A7F();
        view.setClipToOutline(true);
        view.setElevation(f11);
        AJX(interfaceC2066Ot, f12);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void ADP(InterfaceC2066Ot interfaceC2066Ot) {
        AJX(interfaceC2066Ot, A8S(interfaceC2066Ot));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AFT(InterfaceC2066Ot interfaceC2066Ot) {
        AJX(interfaceC2066Ot, A8S(interfaceC2066Ot));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AJJ(InterfaceC2066Ot interfaceC2066Ot, ColorStateList colorStateList) {
        A00(interfaceC2066Ot).A08(colorStateList);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AJP(InterfaceC2066Ot interfaceC2066Ot, float f10) {
        interfaceC2066Ot.A7F().setElevation(f10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AJX(InterfaceC2066Ot interfaceC2066Ot, float f10) {
        A00(interfaceC2066Ot).A07(f10, interfaceC2066Ot.A9R(), interfaceC2066Ot.A8q());
        A01(interfaceC2066Ot);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2067Ou
    public final void AJj(InterfaceC2066Ot interfaceC2066Ot, float f10) {
        A00(interfaceC2066Ot).A06(f10);
    }
}
