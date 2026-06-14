package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class ZB implements View.OnClickListener {
    public final /* synthetic */ C2033Nm A00;
    public final /* synthetic */ VI A01;
    public final /* synthetic */ InterfaceC2304Yh A02;
    public final /* synthetic */ ZC A03;
    public final /* synthetic */ String A04;

    public ZB(ZC zc2, VI vi, InterfaceC2304Yh interfaceC2304Yh, String str, C2033Nm c2033Nm) {
        this.A03 = zc2;
        this.A01 = vi;
        this.A02 = interfaceC2304Yh;
        this.A04 = str;
        this.A00 = c2033Nm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A01.A04(VH.A0A, null);
            if (this.A03.A01.A0O(this.A03.A02.A02(), true)) {
                this.A02.AAo(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                X6.A0O(new X6(), this.A03.A02, XB.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}
