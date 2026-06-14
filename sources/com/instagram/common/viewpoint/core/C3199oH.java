package com.instagram.common.viewpoint.core;

import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C3199oH implements A6 {
    @Override // com.instagram.common.viewpoint.core.A6
    public final /* synthetic */ A5 AH3(A1 a12, C3323qI c3323qI) {
        return A3.A00(this, a12, c3323qI);
    }

    @Override // com.instagram.common.viewpoint.core.A6
    public final /* synthetic */ void AH4() {
    }

    @Override // com.instagram.common.viewpoint.core.A6
    public final InterfaceC16899s A3C(A1 a12, C3323qI c3323qI) {
        if (c3323qI.A0O == null) {
            return null;
        }
        return new C3197oF(new C16879q(new C1692Ab(1), 6001));
    }

    @Override // com.instagram.common.viewpoint.core.A6
    public final int A7W(C3323qI c3323qI) {
        return c3323qI.A0O != null ? 1 : 0;
    }

    @Override // com.instagram.common.viewpoint.core.A6
    public final void AJe(Looper looper, C8O c8o) {
    }
}
