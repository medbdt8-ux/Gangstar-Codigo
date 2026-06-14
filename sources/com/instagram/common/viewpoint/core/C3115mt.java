package com.instagram.common.viewpoint.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3115mt implements InterfaceC1870Hd {
    public final byte[] A00 = new byte[4096];

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final /* synthetic */ int AIp(InterfaceC15032c interfaceC15032c, int i10, boolean z10) {
        return AbstractC1867Ha.A00(this, interfaceC15032c, i10, z10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final /* synthetic */ void AIr(C15704v c15704v, int i10) {
        AbstractC1867Ha.A01(this, c15704v, i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final void A6e(C3323qI c3323qI) {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final int AIq(InterfaceC15032c interfaceC15032c, int i10, boolean z10, int i11) throws IOException {
        int bytesSkipped = interfaceC15032c.read(this.A00, 0, Math.min(this.A00.length, i10));
        if (bytesSkipped == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesSkipped;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final void AIs(C15704v c15704v, int i10, int i11) {
        c15704v.A0g(i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    public final void AIu(long j10, int i10, int i11, int i12, C1868Hb c1868Hb) {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1870Hd
    @MetaExoPlayerCustomization("New API added for Meta")
    public final void AKf(Uri uri) {
    }
}
