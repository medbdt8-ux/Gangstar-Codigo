package com.instagram.common.viewpoint.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public interface InterfaceC1870Hd {
    void A6e(C3323qI c3323qI);

    int AIp(InterfaceC15032c interfaceC15032c, int i10, boolean z10) throws IOException;

    int AIq(InterfaceC15032c interfaceC15032c, int i10, boolean z10, int i11) throws IOException;

    void AIr(C15704v c15704v, int i10);

    void AIs(C15704v c15704v, int i10, int i11);

    void AIu(long j10, int i10, int i11, int i12, C1868Hb c1868Hb);

    @MetaExoPlayerCustomization("New Meta API")
    void AKf(Uri uri);
}
