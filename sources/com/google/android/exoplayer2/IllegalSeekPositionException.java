package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final s3 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(s3 s3Var, int i10, long j10) {
        this.timeline = s3Var;
        this.windowIndex = i10;
        this.positionMs = j10;
    }
}
