package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class PU extends AbstractC2298Yb {
    public static byte[] A03;
    public C2763gi A00;
    public InterfaceC2297Ya A01;
    public final ZM A02;

    static {
        A05();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-75, -34, -31, -27, -41, -110, -77, -42};
    }

    public PU(C2763gi c2763gi, AbstractC2928jd abstractC2928jd, int i10) {
        super(c2763gi);
        this.A00 = c2763gi;
        setGravity(16);
        A04();
        this.A02 = new ZM(this.A00, abstractC2928jd, i10);
        A03();
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 39));
        this.A02.setActionClickListener(new ViewOnClickListenerC2314Yr(this));
        addView(this.A02, layoutParams);
    }

    private void A04() {
        View view = new View(this.A00);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(view);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final void A09() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final void A0A() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final void A0B() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final void A0C(float f10, int i10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final void A0D(C2021Na c2021Na, boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public final boolean A0E() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public int getToolbarHeight() {
        return AbstractC2298Yb.A01;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public InterfaceC2297Ya getToolbarListener() {
        return null;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setAdReportingVisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setCTAClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setCTAClickListener(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setFullscreen(boolean z10) {
    }

    public void setInitialUnskippableSeconds(int i10) {
        this.A02.setInitialUnskippableSeconds(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setPageDetails(C2033Nm c2033Nm, String str, int i10, C2039Ns c2039Ns) {
        this.A02.setInitialUnskippableSeconds(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setPageDetailsVisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setProgress(float f10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setProgressClickListener(View.OnClickListener onClickListener) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setProgressImage(YM ym) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setProgressImmediate(float f10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setProgressSpinnerInvisible(boolean z10) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setToolbarActionMessage(String str) {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setToolbarActionMode(int i10) {
        this.A02.setToolbarActionMode(i10);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2298Yb
    public void setToolbarListener(InterfaceC2297Ya interfaceC2297Ya) {
        this.A01 = interfaceC2297Ya;
    }
}
