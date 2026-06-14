package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC2423bC {
    public static void A00(View view, boolean z10, View.OnClickListener onClickListener) {
        if (!z10) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z10) {
                return;
            }
            ViewOnClickListenerC2422bB viewOnClickListenerC2422bB = new ViewOnClickListenerC2422bB(onClickListener);
            view.setOnClickListener(viewOnClickListenerC2422bB);
            view.setOnTouchListener(new ViewOnTouchListenerC2421bA(viewOnClickListenerC2422bB));
        }
    }
}
