package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.util.Assertions;
import v2.m;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DownloadRequest f23437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final m f23444h;

    public b(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12) {
        this(downloadRequest, i10, j10, j11, j12, i11, i12, new m());
    }

    public long getBytesDownloaded() {
        return this.f23444h.f82835a;
    }

    public float getPercentDownloaded() {
        return this.f23444h.f82836b;
    }

    public boolean isTerminalState() {
        int i10 = this.f23438b;
        return i10 == 3 || i10 == 4;
    }

    public b(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12, m mVar) {
        Assertions.checkNotNull(mVar);
        boolean z10 = false;
        Assertions.checkArgument((i12 == 0) == (i10 != 4));
        if (i11 != 0) {
            if (i10 != 2 && i10 != 0) {
                z10 = true;
            }
            Assertions.checkArgument(z10);
        }
        this.f23437a = downloadRequest;
        this.f23438b = i10;
        this.f23439c = j10;
        this.f23440d = j11;
        this.f23441e = j12;
        this.f23442f = i11;
        this.f23443g = i12;
        this.f23444h = mVar;
    }
}
