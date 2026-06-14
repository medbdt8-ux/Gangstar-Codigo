package com.instagram.common.viewpoint.core;

import com.instagram.common.viewpoint.core.AbstractC1797Eh;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC1797Eh<T extends AbstractC1797Eh<T>> {
    public final int A00;
    public final int A01;
    public final C3323qI A02;
    public final C3286pg A03;

    public abstract int A08();

    public abstract boolean A09(T t10);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Eh != com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TrackInfo<T extends com.facebook.ads.redexgen.X.Eh<T>> */
    public AbstractC1797Eh(int i10, C3286pg c3286pg, int i11) {
        this.A00 = i10;
        this.A03 = c3286pg;
        this.A01 = i11;
        this.A02 = c3286pg.A08(i11);
    }
}
