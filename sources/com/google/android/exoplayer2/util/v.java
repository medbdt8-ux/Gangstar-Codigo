package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class v implements b {
    protected v() {
    }

    @Override // com.google.android.exoplayer2.util.b
    public i createHandler(Looper looper, @Nullable Handler.Callback callback) {
        return new w(new Handler(looper, callback));
    }

    @Override // com.google.android.exoplayer2.util.b
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.exoplayer2.util.b
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.exoplayer2.util.b
    public void onThreadBlocked() {
    }

    @Override // com.google.android.exoplayer2.util.b
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
