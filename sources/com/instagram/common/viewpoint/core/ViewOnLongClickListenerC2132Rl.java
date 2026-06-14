package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class ViewOnLongClickListenerC2132Rl implements View.OnLongClickListener {
    public final /* synthetic */ C2803hM A00;
    public final /* synthetic */ C2417b6 A01;

    public ViewOnLongClickListenerC2132Rl(C2803hM c2803hM, C2417b6 c2417b6) {
        this.A00 = c2803hM;
        this.A01 = c2417b6;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A00.A00 != null) {
            this.A01.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
            this.A01.A0D(!this.A01.A0E());
        }
        return true;
    }
}
