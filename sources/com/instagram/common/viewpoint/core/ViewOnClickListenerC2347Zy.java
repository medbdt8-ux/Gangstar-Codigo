package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class ViewOnClickListenerC2347Zy implements View.OnClickListener {
    public final /* synthetic */ C2330Zh A00;
    public final /* synthetic */ MC A01;

    public ViewOnClickListenerC2347Zy(MC mc2, C2330Zh c2330Zh) {
        this.A01 = mc2;
        this.A00 = c2330Zh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0D.AEr(EnumC2055Oi.A06);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}
