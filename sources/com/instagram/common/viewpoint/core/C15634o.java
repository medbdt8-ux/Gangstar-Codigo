package com.instagram.common.viewpoint.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C15634o extends BroadcastReceiver {
    public final /* synthetic */ C15644p A00;

    public C15634o(C15644p c15644p) {
        this.A00 = c15644p;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iA00 = C15644p.A00(context);
        if (C5C.A02 >= 31 && iA00 == 5) {
            C15614m.A02(context, this.A00);
        } else {
            this.A00.A07(iA00);
        }
    }
}
