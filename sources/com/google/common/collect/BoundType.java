package com.google.common.collect;

/* JADX INFO: loaded from: classes6.dex */
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    BoundType(boolean z10) {
        this.inclusive = z10;
    }

    static BoundType e(boolean z10) {
        return z10 ? CLOSED : OPEN;
    }
}
