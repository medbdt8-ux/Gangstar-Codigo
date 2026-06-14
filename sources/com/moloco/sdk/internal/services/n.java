package com.moloco.sdk.internal.services;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements l {
    @Override // com.moloco.sdk.internal.services.l
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // com.moloco.sdk.internal.services.l
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.moloco.sdk.internal.services.l
    public long invoke() {
        return System.currentTimeMillis();
    }
}
