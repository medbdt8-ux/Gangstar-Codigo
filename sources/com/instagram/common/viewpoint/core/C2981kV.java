package com.instagram.common.viewpoint.core;

import androidx.media3.datasource.cache.CacheDataSink;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2981kV implements C5V {
    public MP A02;
    public long A01 = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
    public int A00 = 20480;

    public final C2981kV A00(MP mp) {
        this.A02 = mp;
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.C5V
    public final C2980kU A5H() {
        return new C2980kU((MP) AbstractC15473y.A01(this.A02), this.A01, this.A00);
    }
}
