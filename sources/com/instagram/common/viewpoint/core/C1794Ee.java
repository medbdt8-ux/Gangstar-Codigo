package com.instagram.common.viewpoint.core;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1794Ee implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ C1795Ef A00;
    public final /* synthetic */ C16809h A01;

    public C1794Ee(C1795Ef c1795Ef, C16809h c16809h) {
        this.A00 = c1795Ef;
        this.A01 = c16809h;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
        this.A01.A0L();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
        this.A01.A0L();
    }
}
