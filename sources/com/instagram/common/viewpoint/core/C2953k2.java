package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2953k2 implements InterfaceC2536d1 {
    public final /* synthetic */ AnonymousClass81 A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.instagram.common.viewpoint.core.InterfaceC2536d1
    public final void AAn() {
        String strA00 = this.A00.A03.A2C().A00();
        if (TextUtils.isEmpty(strA00)) {
            return;
        }
        X6.A0O(new X6(), this.A00.A04, XB.A00(strA00), this.A00.A7O());
    }

    public C2953k2(AnonymousClass81 anonymousClass81) {
        this.A00 = anonymousClass81;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2536d1
    public final void ADm(AnonymousClass62 anonymousClass62) {
        new Handler(Looper.getMainLooper()).postDelayed(new C2954k3(this, anonymousClass62), 1L);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2536d1
    public final void AE2() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2536d1
    public final void AGC(View view, MotionEvent motionEvent) {
    }
}
