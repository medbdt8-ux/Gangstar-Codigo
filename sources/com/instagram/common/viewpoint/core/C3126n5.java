package com.instagram.common.viewpoint.core;

import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3126n5 implements InterfaceC1714Az {
    public final /* synthetic */ AnonymousClass10 A00;

    public C3126n5(AnonymousClass10 anonymousClass10, B0 b02) {
        this.A00 = anonymousClass10;
        b02.AJa(this, new Handler());
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1714Az
    public final void ADz(B0 b02, long j10, long j11) {
        if (this != this.A00.A00) {
            return;
        }
        this.A00.A27();
    }
}
