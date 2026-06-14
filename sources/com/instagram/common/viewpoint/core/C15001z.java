package com.instagram.common.viewpoint.core;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C15001z {
    public final AudioAttributes A00;

    public C15001z(C3329qQ c3329qQ) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c3329qQ.A02).setFlags(c3329qQ.A03).setUsage(c3329qQ.A05);
        if (C5C.A02 >= 29) {
            C14981x.A00(usage, c3329qQ.A01);
        }
        if (C5C.A02 >= 32) {
            C14991y.A00(usage, c3329qQ.A04);
        }
        this.A00 = usage.build();
    }
}
