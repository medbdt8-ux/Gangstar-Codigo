package io.bidmachine.media3.exoplayer.offline;

import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DownloadRequest f60242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f60244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f60246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f60247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f60248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final p f60249h;

    public c(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12) {
        this(downloadRequest, i10, j10, j11, j12, i11, i12, new p());
    }

    public long getBytesDownloaded() {
        return this.f60249h.f60301a;
    }

    public float getPercentDownloaded() {
        return this.f60249h.f60302b;
    }

    public boolean isTerminalState() {
        int i10 = this.f60243b;
        return i10 == 3 || i10 == 4;
    }

    public c(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12, p pVar) {
        Assertions.checkNotNull(pVar);
        boolean z10 = false;
        Assertions.checkArgument((i12 == 0) == (i10 != 4));
        if (i11 != 0) {
            if (i10 != 2 && i10 != 0) {
                z10 = true;
            }
            Assertions.checkArgument(z10);
        }
        this.f60242a = downloadRequest;
        this.f60243b = i10;
        this.f60244c = j10;
        this.f60245d = j11;
        this.f60246e = j12;
        this.f60247f = i11;
        this.f60248g = i12;
        this.f60249h = pVar;
    }
}
