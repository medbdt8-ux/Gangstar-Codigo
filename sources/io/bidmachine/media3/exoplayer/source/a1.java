package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class a1 implements y, Loader.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSpec f60525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.InterfaceC0832a f60526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p7.i f60527c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f60528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h0.a f60529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TrackGroupArray f60530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f60531h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f60532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Loader f60533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Format f60534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f60535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f60536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    byte[] f60537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f60538o;

    private final class b implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f60539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f60540b;

        private b() {
        }

        private void a() {
            if (this.f60540b) {
                return;
            }
            a1.this.f60529f.downstreamFormatChanged(MimeTypes.getTrackType(a1.this.f60534k.f57309o), a1.this.f60534k, 0, null, 0L);
            this.f60540b = true;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return a1.this.f60536m;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() throws IOException {
            a1 a1Var = a1.this;
            if (a1Var.f60535l) {
                return;
            }
            a1Var.f60533j.maybeThrowError();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            a();
            a1 a1Var = a1.this;
            boolean z10 = a1Var.f60536m;
            if (z10 && a1Var.f60537n == null) {
                this.f60539a = 2;
            }
            int i11 = this.f60539a;
            if (i11 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                i3Var.f59870b = a1Var.f60534k;
                this.f60539a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            Assertions.checkNotNull(a1Var.f60537n);
            decoderInputBuffer.addFlag(1);
            decoderInputBuffer.f58456g = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.ensureSpaceForWrite(a1.this.f60538o);
                ByteBuffer byteBuffer = decoderInputBuffer.f58454e;
                a1 a1Var2 = a1.this;
                byteBuffer.put(a1Var2.f60537n, 0, a1Var2.f60538o);
            }
            if ((i10 & 1) == 0) {
                this.f60539a = 2;
            }
            return -4;
        }

        public void reset() {
            if (this.f60539a == 2) {
                this.f60539a = 1;
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            a();
            if (j10 <= 0 || this.f60539a == 2) {
                return 0;
            }
            this.f60539a = 2;
            return 1;
        }
    }

    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f60542a = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DataSpec f60543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p7.g f60544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f60545d;

        public c(DataSpec dataSpec, io.bidmachine.media3.datasource.a aVar) {
            this.f60543b = dataSpec;
            this.f60544c = new p7.g(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void cancelLoad() {
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void load() throws IOException {
            this.f60544c.resetBytesRead();
            try {
                this.f60544c.open(this.f60543b);
                int i10 = 0;
                while (i10 != -1) {
                    int bytesRead = (int) this.f60544c.getBytesRead();
                    byte[] bArr = this.f60545d;
                    if (bArr == null) {
                        this.f60545d = new byte[1024];
                    } else if (bytesRead == bArr.length) {
                        this.f60545d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    p7.g gVar = this.f60544c;
                    byte[] bArr2 = this.f60545d;
                    i10 = gVar.read(bArr2, bytesRead, bArr2.length - bytesRead);
                }
                DataSourceUtil.closeQuietly(this.f60544c);
            } catch (Throwable th) {
                DataSourceUtil.closeQuietly(this.f60544c);
                throw th;
            }
        }
    }

    public a1(DataSpec dataSpec, a.InterfaceC0832a interfaceC0832a, @Nullable p7.i iVar, Format format, long j10, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar, boolean z10, @Nullable ReleasableExecutor releasableExecutor) {
        this.f60525a = dataSpec;
        this.f60526b = interfaceC0832a;
        this.f60527c = iVar;
        this.f60534k = format;
        this.f60532i = j10;
        this.f60528e = dVar;
        this.f60529f = aVar;
        this.f60535l = z10;
        this.f60530g = new TrackGroupArray(new TrackGroup(format));
        this.f60533j = releasableExecutor != null ? new Loader(releasableExecutor) : new Loader("SingleSampleMediaPeriod");
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        if (this.f60536m || this.f60533j.isLoading() || this.f60533j.hasFatalError()) {
            return false;
        }
        io.bidmachine.media3.datasource.a aVarCreateDataSource = this.f60526b.createDataSource();
        p7.i iVar = this.f60527c;
        if (iVar != null) {
            aVarCreateDataSource.addTransferListener(iVar);
        }
        this.f60533j.startLoading(new c(this.f60525a, aVarCreateDataSource), this, this.f60528e.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        return this.f60536m ? Long.MIN_VALUE : 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return (this.f60536m || this.f60533j.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return this.f60530g;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f60533j.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        aVar.onPrepared(this);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        this.f60533j.release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        for (int i10 = 0; i10 < this.f60531h.size(); i10++) {
            ((b) this.f60531h.get(i10)).reset();
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            w0 w0Var = w0VarArr[i10];
            if (w0Var != null && (tVarArr[i10] == null || !zArr[i10])) {
                this.f60531h.remove(w0Var);
                w0VarArr[i10] = null;
            }
            if (w0VarArr[i10] == null && tVarArr[i10] != null) {
                b bVar = new b();
                this.f60531h.add(bVar);
                w0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCanceled(c cVar, long j10, long j11, boolean z10) {
        p7.g gVar = cVar.f60544c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f60542a, cVar.f60543b, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead());
        this.f60528e.onLoadTaskConcluded(cVar.f60542a);
        this.f60529f.loadCanceled(loadEventInfo, 1, -1, null, 0, null, 0L, this.f60532i);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCompleted(c cVar, long j10, long j11) {
        this.f60538o = (int) cVar.f60544c.getBytesRead();
        this.f60537n = (byte[]) Assertions.checkNotNull(cVar.f60545d);
        this.f60536m = true;
        p7.g gVar = cVar.f60544c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f60542a, cVar.f60543b, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, this.f60538o);
        this.f60528e.onLoadTaskConcluded(cVar.f60542a);
        this.f60529f.loadCompleted(loadEventInfo, 1, -1, this.f60534k, 0, null, 0L, this.f60532i);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public Loader.c onLoadError(c cVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        p7.g gVar = cVar.f60544c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f60542a, cVar.f60543b, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead());
        long retryDelayMsFor = this.f60528e.getRetryDelayMsFor(new d.c(loadEventInfo, new x(1, -1, this.f60534k, 0, null, 0L, Util.usToMs(this.f60532i)), iOException, i10));
        boolean z10 = retryDelayMsFor == -9223372036854775807L || i10 >= this.f60528e.getMinimumLoadableRetryCount(1);
        if (this.f60535l && z10) {
            Log.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f60536m = true;
            cVarCreateRetryAction = Loader.f61030f;
        } else {
            cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.f61031g;
        }
        Loader.c cVar2 = cVarCreateRetryAction;
        boolean zIsRetry = cVar2.isRetry();
        this.f60529f.loadError(loadEventInfo, 1, -1, this.f60534k, 0, null, 0L, this.f60532i, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f60528e.onLoadTaskConcluded(cVar.f60542a);
        }
        return cVar2;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadStarted(c cVar, long j10, long j11, int i10) {
        p7.g gVar = cVar.f60544c;
        this.f60529f.loadStarted(i10 == 0 ? new LoadEventInfo(cVar.f60542a, cVar.f60543b, j10) : new LoadEventInfo(cVar.f60542a, cVar.f60543b, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead()), 1, -1, this.f60534k, 0, null, 0L, this.f60532i, i10);
    }
}
