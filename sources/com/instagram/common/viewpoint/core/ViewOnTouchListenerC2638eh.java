package com.instagram.common.viewpoint.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class ViewOnTouchListenerC2638eh implements View.OnTouchListener {
    public final /* synthetic */ C1800Ek A00;

    public ViewOnTouchListenerC2638eh(C1800Ek c1800Ek) {
        this.A00 = c1800Ek;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0C.A02(new C1784Du(view, motionEvent));
        return false;
    }
}
