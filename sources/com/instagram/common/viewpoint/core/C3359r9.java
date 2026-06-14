package com.instagram.common.viewpoint.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3359r9 {
    public final InterfaceC3363rD A00;
    public final String A01;
    public final Collection<C3372rN> A02;
    public final Collection<C3372rN> A03;
    public final List<Rect> A04;

    public C3359r9(String str, InterfaceC3363rD interfaceC3363rD, List<Rect> rects, Collection<C3372rN> collection, Collection<C3372rN> collection2) {
        this.A01 = str;
        this.A00 = interfaceC3363rD;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
