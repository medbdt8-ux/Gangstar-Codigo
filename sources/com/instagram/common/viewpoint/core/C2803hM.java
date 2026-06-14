package com.instagram.common.viewpoint.core;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2803hM extends N2 {
    public static byte[] A03;
    public static String[] A04 = {"G2rh", "Fb5x", "6CyVQJjLjUxkB4NOtEwwqOuY7kB2daf", "v2svMG5ZVzKjVXyH1MXvdM9krQWCKsNq", "oRWr7RpHwOoI3beQIRyDA09DO9LlUwST", "SjgxBMhR0kRV74MEQavsGpgIJGrbvWLl", "8l9W", "lapvzpZuNASF"};
    public View A00;
    public final C2124Rd A01;
    public final AnonymousClass76 A02;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {69, 103, 104, 104, 105, 114, 38, 118, 116, 99, 117, 99, 104, 114, 38, 104, 115, 106, 106, 38, 103, 98, 80, 111, 99, 113};
        if (A04[7].length() == 31) {
            throw new RuntimeException();
        }
        A04[0] = "ScK1";
        A03 = bArr;
    }

    static {
        A03();
    }

    public C2803hM(C2124Rd c2124Rd) {
        this.A02 = c2124Rd.A09();
        this.A01 = c2124Rd;
    }

    @Override // com.instagram.common.viewpoint.core.N2
    public final void A0C() {
        this.A02.A0F().A4U();
        WT.A00(new C2805hO(this));
    }

    @Override // com.instagram.common.viewpoint.core.N2
    public final void A0D() {
        this.A02.A0F().A4X();
        WT.A00(new C2804hN(this));
    }

    @Override // com.instagram.common.viewpoint.core.N2
    public final void A0E(View view) {
        if (view != null) {
            AnonymousClass76 anonymousClass76 = this.A02;
            String[] strArr = A04;
            if (strArr[6].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A04[0] = "eqHc";
            anonymousClass76.A0F().A4W();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if ((this.A00 instanceof LV) || (this.A00 instanceof Z2)) {
                AbstractC2240Vs.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C16377k controller = this.A01.A08();
            if (controller != null) {
                controller.A0L();
            }
            WT.A00(new C2806hP(this));
            this.A01.A0B(this.A01.A07(), this.A00);
            if (C2213Up.A1C(this.A01.A07().getContext())) {
                C2417b6 c2417b6 = new C2417b6();
                this.A01.A0D(c2417b6);
                c2417b6.A0C(this.A01.getPlacementId());
                c2417b6.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0J() != null) {
                    c2417b6.A09(this.A01.A08().A0J().A0C());
                }
                if (this.A00 instanceof LV) {
                    c2417b6.A0A(((LV) this.A00).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new ViewOnLongClickListenerC2132Rl(this, c2417b6));
                this.A00.getOverlay().add(c2417b6);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 22));
    }

    @Override // com.instagram.common.viewpoint.core.N2
    public final void A0F(N1 n12) {
        this.A02.A0F().A4V(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0M();
        }
    }

    @Override // com.instagram.common.viewpoint.core.N2
    public final void A0G(C2235Vm c2235Vm) {
        this.A02.A0F().A3N(Y1.A01(this.A01.A04()), c2235Vm.A03().getErrorCode(), c2235Vm.A04());
        WT.A00(new C2807hQ(this, c2235Vm));
    }
}
