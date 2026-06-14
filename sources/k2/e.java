package k2;

import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f77379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f77380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f77384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f77385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f77386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f77387l;

    private void a(long j10, int i10) {
        this.f77386k += j10;
        this.f77387l += i10;
    }

    public void addVideoFrameProcessingOffset(long j10) {
        a(j10, 1);
    }

    public synchronized void ensureUpdated() {
    }

    public void merge(e eVar) {
        this.f77376a += eVar.f77376a;
        this.f77377b += eVar.f77377b;
        this.f77378c += eVar.f77378c;
        this.f77379d += eVar.f77379d;
        this.f77380e += eVar.f77380e;
        this.f77381f += eVar.f77381f;
        this.f77382g += eVar.f77382g;
        this.f77383h += eVar.f77383h;
        this.f77384i = Math.max(this.f77384i, eVar.f77384i);
        this.f77385j += eVar.f77385j;
        a(eVar.f77386k, eVar.f77387l);
    }

    public String toString() {
        return Util.formatInvariant("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f77376a), Integer.valueOf(this.f77377b), Integer.valueOf(this.f77378c), Integer.valueOf(this.f77379d), Integer.valueOf(this.f77380e), Integer.valueOf(this.f77381f), Integer.valueOf(this.f77382g), Integer.valueOf(this.f77383h), Integer.valueOf(this.f77384i), Integer.valueOf(this.f77385j), Long.valueOf(this.f77386k), Integer.valueOf(this.f77387l));
    }
}
