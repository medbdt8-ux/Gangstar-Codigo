package io.bidmachine.media3.exoplayer;

import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f59862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f59863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f59865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f59866l;

    private void a(long j10, int i10) {
        this.f59865k += j10;
        this.f59866l += i10;
    }

    public void addVideoFrameProcessingOffset(long j10) {
        a(j10, 1);
    }

    public synchronized void ensureUpdated() {
    }

    public void merge(i iVar) {
        this.f59855a += iVar.f59855a;
        this.f59856b += iVar.f59856b;
        this.f59857c += iVar.f59857c;
        this.f59858d += iVar.f59858d;
        this.f59859e += iVar.f59859e;
        this.f59860f += iVar.f59860f;
        this.f59861g += iVar.f59861g;
        this.f59862h += iVar.f59862h;
        this.f59863i = Math.max(this.f59863i, iVar.f59863i);
        this.f59864j += iVar.f59864j;
        a(iVar.f59865k, iVar.f59866l);
    }

    public String toString() {
        return Util.formatInvariant("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f59855a), Integer.valueOf(this.f59856b), Integer.valueOf(this.f59857c), Integer.valueOf(this.f59858d), Integer.valueOf(this.f59859e), Integer.valueOf(this.f59860f), Integer.valueOf(this.f59861g), Integer.valueOf(this.f59862h), Integer.valueOf(this.f59863i), Integer.valueOf(this.f59864j), Long.valueOf(this.f59865k), Integer.valueOf(this.f59866l));
    }
}
