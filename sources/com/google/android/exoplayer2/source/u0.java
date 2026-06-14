package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class u0 implements u, Loader.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSpec f23903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f23904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f3.r f23905c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0.a f23907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b1 f23908g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f23910i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Format f23912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f23913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f23914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    byte[] f23915n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f23916o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f23909h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Loader f23911j = new Loader("SingleSampleMediaPeriod");

    private final class b implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23918b;

        private b() {
        }

        private void a() {
            if (this.f23918b) {
                return;
            }
            u0.this.f23907f.downstreamFormatChanged(MimeTypes.getTrackType(u0.this.f23912k.f21098m), u0.this.f23912k, 0, null, 0L);
            this.f23918b = true;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public boolean isReady() {
            return u0.this.f23914m;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public void maybeThrowError() throws IOException {
            u0 u0Var = u0.this;
            if (u0Var.f23913l) {
                return;
            }
            u0Var.f23911j.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int readData(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            a();
            u0 u0Var = u0.this;
            boolean z10 = u0Var.f23914m;
            if (z10 && u0Var.f23915n == null) {
                this.f23917a = 2;
            }
            int i11 = this.f23917a;
            if (i11 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                d2Var.f21762b = u0Var.f23912k;
                this.f23917a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            Assertions.checkNotNull(u0Var.f23915n);
            decoderInputBuffer.addFlag(1);
            decoderInputBuffer.f21780f = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.ensureSpaceForWrite(u0.this.f23916o);
                ByteBuffer byteBuffer = decoderInputBuffer.f21778c;
                u0 u0Var2 = u0.this;
                byteBuffer.put(u0Var2.f23915n, 0, u0Var2.f23916o);
            }
            if ((i10 & 1) == 0) {
                this.f23917a = 2;
            }
            return -4;
        }

        public void reset() {
            if (this.f23917a == 2) {
                this.f23917a = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int skipData(long j10) {
            a();
            if (j10 <= 0 || this.f23917a == 2) {
                return 0;
            }
            this.f23917a = 2;
            return 1;
        }
    }

    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23920a = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DataSpec f23921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f3.p f23922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f23923d;

        public c(DataSpec dataSpec, com.google.android.exoplayer2.upstream.c cVar) {
            this.f23921b = dataSpec;
            this.f23922c = new f3.p(cVar);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void load() throws IOException {
            this.f23922c.resetBytesRead();
            try {
                this.f23922c.open(this.f23921b);
                int i10 = 0;
                while (i10 != -1) {
                    int bytesRead = (int) this.f23922c.getBytesRead();
                    byte[] bArr = this.f23923d;
                    if (bArr == null) {
                        this.f23923d = new byte[1024];
                    } else if (bytesRead == bArr.length) {
                        this.f23923d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    f3.p pVar = this.f23922c;
                    byte[] bArr2 = this.f23923d;
                    i10 = pVar.read(bArr2, bytesRead, bArr2.length - bytesRead);
                }
                DataSourceUtil.closeQuietly(this.f23922c);
            } catch (Throwable th) {
                DataSourceUtil.closeQuietly(this.f23922c);
                throw th;
            }
        }
    }

    public u0(DataSpec dataSpec, c.a aVar, @Nullable f3.r rVar, Format format, long j10, com.google.android.exoplayer2.upstream.i iVar, d0.a aVar2, boolean z10) {
        this.f23903a = dataSpec;
        this.f23904b = aVar;
        this.f23905c = rVar;
        this.f23912k = format;
        this.f23910i = j10;
        this.f23906e = iVar;
        this.f23907f = aVar2;
        this.f23913l = z10;
        this.f23908g = new b1(new z0(format));
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        if (this.f23914m || this.f23911j.isLoading() || this.f23911j.hasFatalError()) {
            return false;
        }
        com.google.android.exoplayer2.upstream.c cVarCreateDataSource = this.f23904b.createDataSource();
        f3.r rVar = this.f23905c;
        if (rVar != null) {
            cVarCreateDataSource.addTransferListener(rVar);
        }
        c cVar = new c(this.f23903a, cVarCreateDataSource);
        this.f23907f.loadStarted(new LoadEventInfo(cVar.f23920a, this.f23903a, this.f23911j.startLoading(cVar, this, this.f23906e.getMinimumLoadableRetryCount(1))), 1, -1, this.f23912k, 0, null, 0L, this.f23910i);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.u
    public void discardBuffer(long j10, boolean z10) {
    }

    @Override // com.google.android.exoplayer2.source.u
    public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
        return j10;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getBufferedPositionUs() {
        return this.f23914m ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getNextLoadPositionUs() {
        return (this.f23914m || this.f23911j.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.u
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // com.google.android.exoplayer2.source.u
    public b1 getTrackGroups() {
        return this.f23908g;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        return this.f23911j.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.u
    public void maybeThrowPrepareError() {
    }

    @Override // com.google.android.exoplayer2.source.u
    public void prepare(u.a aVar, long j10) {
        aVar.onPrepared(this);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        this.f23911j.release();
    }

    @Override // com.google.android.exoplayer2.source.u
    public long seekToUs(long j10) {
        for (int i10 = 0; i10 < this.f23909h.size(); i10++) {
            ((b) this.f23909h.get(i10)).reset();
        }
        return j10;
    }

    @Override // com.google.android.exoplayer2.source.u
    public long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < qVarArr.length; i10++) {
            q0 q0Var = q0VarArr[i10];
            if (q0Var != null && (qVarArr[i10] == null || !zArr[i10])) {
                this.f23909h.remove(q0Var);
                q0VarArr[i10] = null;
            }
            if (q0VarArr[i10] == null && qVarArr[i10] != null) {
                b bVar = new b();
                this.f23909h.add(bVar);
                q0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public void onLoadCanceled(c cVar, long j10, long j11, boolean z10) {
        f3.p pVar = cVar.f23922c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f23920a, cVar.f23921b, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, pVar.getBytesRead());
        this.f23906e.onLoadTaskConcluded(cVar.f23920a);
        this.f23907f.loadCanceled(loadEventInfo, 1, -1, null, 0, null, 0L, this.f23910i);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public void onLoadCompleted(c cVar, long j10, long j11) {
        this.f23916o = (int) cVar.f23922c.getBytesRead();
        this.f23915n = (byte[]) Assertions.checkNotNull(cVar.f23923d);
        this.f23914m = true;
        f3.p pVar = cVar.f23922c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f23920a, cVar.f23921b, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, this.f23916o);
        this.f23906e.onLoadTaskConcluded(cVar.f23920a);
        this.f23907f.loadCompleted(loadEventInfo, 1, -1, this.f23912k, 0, null, 0L, this.f23910i);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public Loader.c onLoadError(c cVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        f3.p pVar = cVar.f23922c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(cVar.f23920a, cVar.f23921b, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, pVar.getBytesRead());
        long retryDelayMsFor = this.f23906e.getRetryDelayMsFor(new i.c(loadEventInfo, new t(1, -1, this.f23912k, 0, null, 0L, Util.usToMs(this.f23910i)), iOException, i10));
        boolean z10 = retryDelayMsFor == -9223372036854775807L || i10 >= this.f23906e.getMinimumLoadableRetryCount(1);
        if (this.f23913l && z10) {
            Log.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f23914m = true;
            cVarCreateRetryAction = Loader.f24990f;
        } else {
            cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? Loader.createRetryAction(false, retryDelayMsFor) : Loader.f24991g;
        }
        Loader.c cVar2 = cVarCreateRetryAction;
        boolean zIsRetry = cVar2.isRetry();
        this.f23907f.loadError(loadEventInfo, 1, -1, this.f23912k, 0, null, 0L, this.f23910i, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f23906e.onLoadTaskConcluded(cVar.f23920a);
        }
        return cVar2;
    }
}
