package com.instagram.common.viewpoint.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1706Ar implements InterfaceC3379rY {
    public final List<InterfaceC3380rZ> A00 = new ArrayList();

    @Override // com.instagram.common.viewpoint.core.InterfaceC3379rY
    public final InterfaceC3380rZ A6i(int i10) {
        this.A00.get(i10);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC3380rZ> iterator() {
        return this.A00.iterator();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3379rY
    public final int size() {
        return this.A00.size();
    }
}
