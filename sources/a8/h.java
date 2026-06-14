package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.q;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.w0;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.x0;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class h implements w0, x0, Loader.b, Loader.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f3367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Format[] f3368c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean[] f3369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f3370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x0.a f3371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h0.a f3372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f3373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Loader f3374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f3375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f3376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f3377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final SampleQueue f3378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final SampleQueue[] f3379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c f3380p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f3381q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Format f3382r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b f3383s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3384t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3385u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3386v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a8.a f3387w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3388x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3389y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f3390z;

    public interface b {
        void onSampleStreamReleased(h hVar);
    }

    public h(int i10, @Nullable int[] iArr, @Nullable Format[] formatArr, i iVar, x0.a aVar, c8.b bVar, long j10, q qVar, p.a aVar2, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar3, boolean z10, @Nullable ReleasableExecutor releasableExecutor) {
        this.f3366a = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f3367b = iArr;
        this.f3368c = formatArr == null ? new Format[0] : formatArr;
        this.f3370f = iVar;
        this.f3371g = aVar;
        this.f3372h = aVar3;
        this.f3373i = dVar;
        this.f3388x = z10;
        this.f3374j = releasableExecutor != null ? new Loader(releasableExecutor) : new Loader("ChunkSampleStream");
        this.f3375k = new g();
        ArrayList arrayList = new ArrayList();
        this.f3376l = arrayList;
        this.f3377m = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f3379o = new SampleQueue[length];
        this.f3369e = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        SampleQueue[] sampleQueueArr = new SampleQueue[i12];
        SampleQueue sampleQueueCreateWithDrm = SampleQueue.createWithDrm(bVar, qVar, aVar2);
        this.f3378n = sampleQueueCreateWithDrm;
        iArr2[0] = i10;
        sampleQueueArr[0] = sampleQueueCreateWithDrm;
        while (i11 < length) {
            SampleQueue sampleQueueCreateWithoutDrm = SampleQueue.createWithoutDrm(bVar);
            this.f3379o[i11] = sampleQueueCreateWithoutDrm;
            int i13 = i11 + 1;
            sampleQueueArr[i13] = sampleQueueCreateWithoutDrm;
            iArr2[i13] = this.f3367b[i11];
            i11 = i13;
        }
        this.f3380p = new c(iArr2, sampleQueueArr);
        this.f3384t = j10;
        this.f3385u = j10;
    }

    private void g(int i10) {
        int iMin = Math.min(p(i10, 0), this.f3386v);
        if (iMin > 0) {
            Util.removeRange(this.f3376l, 0, iMin);
            this.f3386v -= iMin;
        }
    }

    private void h(int i10) {
        Assertions.checkState(!this.f3374j.isLoading());
        int size = this.f3376l.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (!k(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = j().f3362h;
        a8.a aVarI = i(i10);
        if (this.f3376l.isEmpty()) {
            this.f3384t = this.f3385u;
        }
        this.f3390z = false;
        this.f3372h.upstreamDiscarded(this.f3366a, aVarI.f3361g, j10);
    }

    private a8.a i(int i10) {
        a8.a aVar = (a8.a) this.f3376l.get(i10);
        ArrayList arrayList = this.f3376l;
        Util.removeRange(arrayList, i10, arrayList.size());
        this.f3386v = Math.max(this.f3386v, this.f3376l.size());
        int i11 = 0;
        this.f3378n.discardUpstreamSamples(aVar.getFirstSampleIndex(0));
        while (true) {
            SampleQueue[] sampleQueueArr = this.f3379o;
            if (i11 >= sampleQueueArr.length) {
                return aVar;
            }
            SampleQueue sampleQueue = sampleQueueArr[i11];
            i11++;
            sampleQueue.discardUpstreamSamples(aVar.getFirstSampleIndex(i11));
        }
    }

    private a8.a j() {
        return (a8.a) this.f3376l.get(r0.size() - 1);
    }

    private boolean k(int i10) {
        int readIndex;
        a8.a aVar = (a8.a) this.f3376l.get(i10);
        if (this.f3378n.getReadIndex() > aVar.getFirstSampleIndex(0)) {
            return true;
        }
        int i11 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.f3379o;
            if (i11 >= sampleQueueArr.length) {
                return false;
            }
            readIndex = sampleQueueArr[i11].getReadIndex();
            i11++;
        } while (readIndex <= aVar.getFirstSampleIndex(i11));
        return true;
    }

    private boolean l(e eVar) {
        return eVar instanceof a8.a;
    }

    private void n() {
        int iP = p(this.f3378n.getReadIndex(), this.f3386v - 1);
        while (true) {
            int i10 = this.f3386v;
            if (i10 > iP) {
                return;
            }
            this.f3386v = i10 + 1;
            o(i10);
        }
    }

    private void o(int i10) {
        a8.a aVar = (a8.a) this.f3376l.get(i10);
        Format format = aVar.f3358d;
        if (!format.equals(this.f3382r)) {
            this.f3372h.downstreamFormatChanged(this.f3366a, format, aVar.f3359e, aVar.f3360f, aVar.f3361g);
        }
        this.f3382r = format;
    }

    private int p(int i10, int i11) {
        do {
            i11++;
            if (i11 >= this.f3376l.size()) {
                return this.f3376l.size() - 1;
            }
        } while (((a8.a) this.f3376l.get(i11)).getFirstSampleIndex(0) <= i10);
        return i11 - 1;
    }

    private void q() {
        this.f3378n.reset();
        for (SampleQueue sampleQueue : this.f3379o) {
            sampleQueue.reset();
        }
    }

    public boolean consumeInitialDiscontinuity() {
        try {
            return this.f3389y;
        } finally {
            this.f3389y = false;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        List<? extends m> listEmptyList;
        long j10;
        if (this.f3390z || this.f3374j.isLoading() || this.f3374j.hasFatalError()) {
            return false;
        }
        boolean zM = m();
        if (zM) {
            listEmptyList = Collections.emptyList();
            j10 = this.f3384t;
        } else {
            listEmptyList = this.f3377m;
            j10 = j().f3362h;
        }
        this.f3370f.getNextChunk(l3Var, j10, listEmptyList, this.f3375k);
        g gVar = this.f3375k;
        boolean z10 = gVar.f3365b;
        e eVar = gVar.f3364a;
        gVar.clear();
        if (z10) {
            this.f3384t = -9223372036854775807L;
            this.f3390z = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f3381q = eVar;
        if (l(eVar)) {
            a8.a aVar = (a8.a) eVar;
            if (zM) {
                long j11 = aVar.f3361g;
                long j12 = this.f3384t;
                if (j11 < j12) {
                    this.f3378n.setStartTimeUs(j12);
                    for (SampleQueue sampleQueue : this.f3379o) {
                        sampleQueue.setStartTimeUs(this.f3384t);
                    }
                    if (this.f3388x) {
                        Format format = aVar.f3358d;
                        this.f3389y = !MimeTypes.allSamplesAreSyncSamples(format.f57309o, format.f57305k);
                    }
                }
                this.f3388x = false;
                this.f3384t = -9223372036854775807L;
            }
            aVar.init(this.f3380p);
            this.f3376l.add(aVar);
        } else if (eVar instanceof l) {
            ((l) eVar).init(this.f3380p);
        }
        this.f3374j.startLoading(eVar, this, this.f3373i.getMinimumLoadableRetryCount(eVar.f3357c));
        return true;
    }

    public void discardBuffer(long j10, boolean z10) {
        if (m()) {
            return;
        }
        int firstIndex = this.f3378n.getFirstIndex();
        this.f3378n.discardTo(j10, z10, true);
        int firstIndex2 = this.f3378n.getFirstIndex();
        if (firstIndex2 > firstIndex) {
            long firstTimestampUs = this.f3378n.getFirstTimestampUs();
            int i10 = 0;
            while (true) {
                SampleQueue[] sampleQueueArr = this.f3379o;
                if (i10 >= sampleQueueArr.length) {
                    break;
                }
                sampleQueueArr[i10].discardTo(firstTimestampUs, z10, this.f3369e[i10]);
                i10++;
            }
        }
        g(firstIndex2);
    }

    public void discardUpstreamSamplesForClippedDuration(long j10) {
        Assertions.checkState(!this.f3374j.isLoading());
        if (m() || j10 == -9223372036854775807L || this.f3376l.isEmpty()) {
            return;
        }
        a8.a aVarJ = j();
        long j11 = aVarJ.f3326l;
        if (j11 == -9223372036854775807L) {
            j11 = aVarJ.f3362h;
        }
        if (j11 <= j10) {
            return;
        }
        long largestQueuedTimestampUs = this.f3378n.getLargestQueuedTimestampUs();
        if (largestQueuedTimestampUs <= j10) {
            return;
        }
        this.f3378n.discardUpstreamFrom(j10);
        for (SampleQueue sampleQueue : this.f3379o) {
            sampleQueue.discardUpstreamFrom(j10);
        }
        this.f3372h.upstreamDiscarded(this.f3366a, j10, largestQueuedTimestampUs);
    }

    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        return this.f3370f.getAdjustedSeekPositionUs(j10, o4Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        if (this.f3390z) {
            return Long.MIN_VALUE;
        }
        if (m()) {
            return this.f3384t;
        }
        long jMax = this.f3385u;
        a8.a aVarJ = j();
        if (!aVarJ.isLoadCompleted()) {
            if (this.f3376l.size() > 1) {
                aVarJ = (a8.a) this.f3376l.get(r2.size() - 2);
            } else {
                aVarJ = null;
            }
        }
        if (aVarJ != null) {
            jMax = Math.max(jMax, aVarJ.f3362h);
        }
        return Math.max(jMax, this.f3378n.getLargestQueuedTimestampUs());
    }

    public i getChunkSource() {
        return this.f3370f;
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        if (m()) {
            return this.f3384t;
        }
        if (this.f3390z) {
            return Long.MIN_VALUE;
        }
        return j().f3362h;
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f3374j.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public boolean isReady() {
        return !m() && this.f3378n.isReady(this.f3390z);
    }

    boolean m() {
        return this.f3384t != -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public void maybeThrowError() throws IOException {
        this.f3374j.maybeThrowError();
        this.f3378n.maybeThrowError();
        if (this.f3374j.isLoading()) {
            return;
        }
        this.f3370f.maybeThrowError();
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.f
    public void onLoaderReleased() {
        this.f3378n.release();
        for (SampleQueue sampleQueue : this.f3379o) {
            sampleQueue.release();
        }
        this.f3370f.release();
        b bVar = this.f3383s;
        if (bVar != null) {
            bVar.onSampleStreamReleased(this);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        if (m()) {
            return -3;
        }
        a8.a aVar = this.f3387w;
        if (aVar != null && aVar.getFirstSampleIndex(0) <= this.f3378n.getReadIndex()) {
            return -3;
        }
        n();
        return this.f3378n.read(i3Var, decoderInputBuffer, i10, this.f3390z);
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        if (this.f3374j.hasFatalError() || m()) {
            return;
        }
        if (!this.f3374j.isLoading()) {
            int preferredQueueSize = this.f3370f.getPreferredQueueSize(j10, this.f3377m);
            if (preferredQueueSize < this.f3376l.size()) {
                h(preferredQueueSize);
                return;
            }
            return;
        }
        e eVar = (e) Assertions.checkNotNull(this.f3381q);
        if (!(l(eVar) && k(this.f3376l.size() - 1)) && this.f3370f.shouldCancelLoad(j10, eVar, this.f3377m)) {
            this.f3374j.cancelLoading();
            if (l(eVar)) {
                this.f3387w = (a8.a) eVar;
            }
        }
    }

    public void release() {
        release(null);
    }

    public void seekToUs(long j10) {
        a8.a aVar;
        this.f3385u = j10;
        int i10 = 0;
        this.f3388x = false;
        if (m()) {
            this.f3384t = j10;
            return;
        }
        for (int i11 = 0; i11 < this.f3376l.size(); i11++) {
            aVar = (a8.a) this.f3376l.get(i11);
            long j11 = aVar.f3361g;
            if (j11 == j10 && aVar.f3325k == -9223372036854775807L) {
                break;
            } else {
                if (j11 > j10) {
                    break;
                }
            }
        }
        aVar = null;
        if (aVar != null ? this.f3378n.seekTo(aVar.getFirstSampleIndex(0)) : this.f3378n.seekTo(j10, j10 < getNextLoadPositionUs())) {
            this.f3386v = p(this.f3378n.getReadIndex(), 0);
            SampleQueue[] sampleQueueArr = this.f3379o;
            int length = sampleQueueArr.length;
            while (i10 < length) {
                sampleQueueArr[i10].seekTo(j10, true);
                i10++;
            }
            return;
        }
        this.f3384t = j10;
        this.f3390z = false;
        this.f3376l.clear();
        this.f3386v = 0;
        if (!this.f3374j.isLoading()) {
            this.f3374j.clearFatalError();
            q();
            return;
        }
        this.f3378n.discardToEnd();
        SampleQueue[] sampleQueueArr2 = this.f3379o;
        int length2 = sampleQueueArr2.length;
        while (i10 < length2) {
            sampleQueueArr2[i10].discardToEnd();
            i10++;
        }
        this.f3374j.cancelLoading();
    }

    public a8.h.a selectEmbeddedTrack(long j10, int i10) {
        for (int i11 = 0; i11 < this.f3379o.length; i11++) {
            if (this.f3367b[i11] == i10) {
                Assertions.checkState(!this.f3369e[i11]);
                this.f3369e[i11] = true;
                this.f3379o[i11].seekTo(j10, true);
                return new a(this, this.f3379o[i11], i11);
            }
        }
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int skipData(long j10) {
        if (m()) {
            return 0;
        }
        int skipCount = this.f3378n.getSkipCount(j10, this.f3390z);
        a8.a aVar = this.f3387w;
        if (aVar != null) {
            skipCount = Math.min(skipCount, aVar.getFirstSampleIndex(0) - this.f3378n.getReadIndex());
        }
        this.f3378n.skip(skipCount);
        n();
        return skipCount;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCanceled(e eVar, long j10, long j11, boolean z10) {
        this.f3381q = null;
        this.f3387w = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded());
        this.f3373i.onLoadTaskConcluded(eVar.f3355a);
        this.f3372h.loadCanceled(loadEventInfo, eVar.f3357c, this.f3366a, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h);
        if (z10) {
            return;
        }
        if (m()) {
            q();
        } else if (l(eVar)) {
            i(this.f3376l.size() - 1);
            if (this.f3376l.isEmpty()) {
                this.f3384t = this.f3385u;
            }
        }
        this.f3371g.onContinueLoadingRequested(this);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCompleted(e eVar, long j10, long j11) {
        this.f3381q = null;
        this.f3370f.onChunkLoadCompleted(eVar);
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded());
        this.f3373i.onLoadTaskConcluded(eVar.f3355a);
        this.f3372h.loadCompleted(loadEventInfo, eVar.f3357c, this.f3366a, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h);
        this.f3371g.onContinueLoadingRequested(this);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public Loader.c onLoadError(e eVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        long jBytesLoaded = eVar.bytesLoaded();
        boolean zL = l(eVar);
        int size = this.f3376l.size() - 1;
        boolean z10 = (jBytesLoaded != 0 && zL && k(size)) ? false : true;
        LoadEventInfo loadEventInfo = new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, jBytesLoaded);
        d.c cVar = new d.c(loadEventInfo, new x(eVar.f3357c, this.f3366a, eVar.f3358d, eVar.f3359e, eVar.f3360f, Util.usToMs(eVar.f3361g), Util.usToMs(eVar.f3362h)), iOException, i10);
        if (!this.f3370f.onChunkLoadError(eVar, z10, cVar, this.f3373i)) {
            cVarCreateRetryAction = null;
        } else if (z10) {
            cVarCreateRetryAction = Loader.f61030f;
            if (zL) {
                Assertions.checkState(i(size) == eVar);
                if (this.f3376l.isEmpty()) {
                    this.f3384t = this.f3385u;
                }
            }
        } else {
            Log.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarCreateRetryAction = null;
        }
        if (cVarCreateRetryAction == null) {
            long retryDelayMsFor = this.f3373i.getRetryDelayMsFor(cVar);
            cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.f61031g;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.f3372h.loadError(loadEventInfo, eVar.f3357c, this.f3366a, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f3381q = null;
            this.f3373i.onLoadTaskConcluded(eVar.f3355a);
            this.f3371g.onContinueLoadingRequested(this);
        }
        return cVarCreateRetryAction;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadStarted(e eVar, long j10, long j11, int i10) {
        this.f3372h.loadStarted(i10 == 0 ? new LoadEventInfo(eVar.f3355a, eVar.f3356b, j10) : new LoadEventInfo(eVar.f3355a, eVar.f3356b, eVar.getUri(), eVar.getResponseHeaders(), j10, j11, eVar.bytesLoaded()), eVar.f3357c, this.f3366a, eVar.f3358d, eVar.f3359e, eVar.f3360f, eVar.f3361g, eVar.f3362h, i10);
    }

    public void release(@Nullable b bVar) {
        this.f3383s = bVar;
        this.f3378n.preRelease();
        for (SampleQueue sampleQueue : this.f3379o) {
            sampleQueue.preRelease();
        }
        this.f3374j.release(this);
    }

    public final class a implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f3391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SampleQueue f3392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3393c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3394e;

        public a(h hVar, SampleQueue sampleQueue, int i10) {
            this.f3391a = hVar;
            this.f3392b = sampleQueue;
            this.f3393c = i10;
        }

        private void a() {
            if (this.f3394e) {
                return;
            }
            h.this.f3372h.downstreamFormatChanged(h.this.f3367b[this.f3393c], h.this.f3368c[this.f3393c], 0, null, h.this.f3385u);
            this.f3394e = true;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return !h.this.m() && this.f3392b.isReady(h.this.f3390z);
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (h.this.m()) {
                return -3;
            }
            if (h.this.f3387w != null && h.this.f3387w.getFirstSampleIndex(this.f3393c + 1) <= this.f3392b.getReadIndex()) {
                return -3;
            }
            a();
            return this.f3392b.read(i3Var, decoderInputBuffer, i10, h.this.f3390z);
        }

        public void release() {
            Assertions.checkState(h.this.f3369e[this.f3393c]);
            h.this.f3369e[this.f3393c] = false;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            if (h.this.m()) {
                return 0;
            }
            int skipCount = this.f3392b.getSkipCount(j10, h.this.f3390z);
            if (h.this.f3387w != null) {
                skipCount = Math.min(skipCount, h.this.f3387w.getFirstSampleIndex(this.f3393c + 1) - this.f3392b.getReadIndex());
            }
            this.f3392b.skip(skipCount);
            if (skipCount > 0) {
                a();
            }
            return skipCount;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() {
        }
    }
}
