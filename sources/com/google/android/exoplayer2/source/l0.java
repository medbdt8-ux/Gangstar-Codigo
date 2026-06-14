package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class l0 implements u, l2.h, Loader.b, Loader.f, SampleQueue.d {
    private static final Map N = q();
    private static final Format O = new Format.b().setId("icy").setSampleMimeType(MimeTypes.APPLICATION_ICY).build();
    private boolean B;
    private boolean D;
    private boolean E;
    private int F;
    private boolean G;
    private long H;
    private boolean J;
    private int K;
    private boolean L;
    private boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f23763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f23764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DrmSessionManager f23765c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0.a f23767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p.a f23768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f23769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f3.b f23770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f23771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f23772k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g0 f23774m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u.a f23779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private IcyHeaders f23780s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f23783v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f23784w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f23785x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private e f23786y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.g f23787z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Loader f23773l = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f23775n = new com.google.android.exoplayer2.util.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Runnable f23776o = new Runnable() { // from class: com.google.android.exoplayer2.source.h0
        @Override // java.lang.Runnable
        public final void run() {
            this.f23751a.z();
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f23777p = new Runnable() { // from class: com.google.android.exoplayer2.source.i0
        @Override // java.lang.Runnable
        public final void run() {
            this.f23753a.w();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f23778q = Util.createHandlerForCurrentLooper();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d[] f23782u = new d[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SampleQueue[] f23781t = new SampleQueue[0];
    private long I = -9223372036854775807L;
    private long A = -9223372036854775807L;
    private int C = 1;

    final class a implements Loader.e, r.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f23789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f3.p f23790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final g0 f23791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l2.h f23792e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c f23793f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f23795h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f23797j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private com.google.android.exoplayer2.extractor.h f23799l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f23800m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final l2.n f23794g = new l2.n();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f23796i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f23788a = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private DataSpec f23798k = f(0);

        public a(Uri uri, com.google.android.exoplayer2.upstream.c cVar, g0 g0Var, l2.h hVar, com.google.android.exoplayer2.util.c cVar2) {
            this.f23789b = uri;
            this.f23790c = new f3.p(cVar);
            this.f23791d = g0Var;
            this.f23792e = hVar;
            this.f23793f = cVar2;
        }

        private DataSpec f(long j10) {
            return new DataSpec.b().setUri(this.f23789b).setPosition(j10).setKey(l0.this.f23771j).setFlags(6).setHttpRequestHeaders(l0.N).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(long j10, long j11) {
            this.f23794g.f79715a = j10;
            this.f23797j = j11;
            this.f23796i = true;
            this.f23800m = false;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void cancelLoad() {
            this.f23795h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void load() throws IOException {
            int i10 = 0;
            while (i10 == 0 && !this.f23795h) {
                try {
                    long j10 = this.f23794g.f79715a;
                    DataSpec dataSpecF = f(j10);
                    this.f23798k = dataSpecF;
                    long jOpen = this.f23790c.open(dataSpecF);
                    if (jOpen != -1) {
                        jOpen += j10;
                        l0.this.E();
                    }
                    long j11 = jOpen;
                    l0.this.f23780s = IcyHeaders.parse(this.f23790c.getResponseHeaders());
                    f3.d rVar = this.f23790c;
                    if (l0.this.f23780s != null && l0.this.f23780s.f23165g != -1) {
                        rVar = new r(this.f23790c, l0.this.f23780s.f23165g, this);
                        com.google.android.exoplayer2.extractor.h hVarT = l0.this.t();
                        this.f23799l = hVarT;
                        hVarT.format(l0.O);
                    }
                    long currentInputPosition = j10;
                    this.f23791d.init(rVar, this.f23789b, this.f23790c.getResponseHeaders(), j10, j11, this.f23792e);
                    if (l0.this.f23780s != null) {
                        this.f23791d.disableSeekingOnMp3Streams();
                    }
                    if (this.f23796i) {
                        this.f23791d.seek(currentInputPosition, this.f23797j);
                        this.f23796i = false;
                    }
                    while (true) {
                        long j12 = currentInputPosition;
                        while (i10 == 0 && !this.f23795h) {
                            try {
                                this.f23793f.block();
                                i10 = this.f23791d.read(this.f23794g);
                                currentInputPosition = this.f23791d.getCurrentInputPosition();
                                if (currentInputPosition > l0.this.f23772k + j12) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f23793f.close();
                        l0.this.f23778q.post(l0.this.f23777p);
                    }
                    if (i10 == 1) {
                        i10 = 0;
                    } else if (this.f23791d.getCurrentInputPosition() != -1) {
                        this.f23794g.f79715a = this.f23791d.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f23790c);
                } catch (Throwable th) {
                    if (i10 != 1 && this.f23791d.getCurrentInputPosition() != -1) {
                        this.f23794g.f79715a = this.f23791d.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f23790c);
                    throw th;
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.r.a
        public void onIcyMetadata(com.google.android.exoplayer2.util.q qVar) {
            long jMax = !this.f23800m ? this.f23797j : Math.max(l0.this.s(true), this.f23797j);
            int iBytesLeft = qVar.bytesLeft();
            com.google.android.exoplayer2.extractor.h hVar = (com.google.android.exoplayer2.extractor.h) Assertions.checkNotNull(this.f23799l);
            hVar.sampleData(qVar, iBytesLeft);
            hVar.sampleMetadata(jMax, 1, iBytesLeft, 0, null);
            this.f23800m = true;
        }
    }

    interface b {
        void onSourceInfoRefreshed(long j10, boolean z10, boolean z11);
    }

    private final class c implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23802a;

        public c(int i10) {
            this.f23802a = i10;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public boolean isReady() {
            return l0.this.v(this.f23802a);
        }

        @Override // com.google.android.exoplayer2.source.q0
        public void maybeThrowError() throws IOException {
            l0.this.D(this.f23802a);
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int readData(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            return l0.this.G(this.f23802a, d2Var, decoderInputBuffer, i10);
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int skipData(long j10) {
            return l0.this.J(this.f23802a, j10);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23805b;

        public d(int i10, boolean z10) {
            this.f23804a = i10;
            this.f23805b = z10;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f23804a == dVar.f23804a && this.f23805b == dVar.f23805b;
        }

        public int hashCode() {
            return (this.f23804a * 31) + (this.f23805b ? 1 : 0);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b1 f23806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f23807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f23808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f23809d;

        public e(b1 b1Var, boolean[] zArr) {
            this.f23806a = b1Var;
            this.f23807b = zArr;
            int i10 = b1Var.f23698a;
            this.f23808c = new boolean[i10];
            this.f23809d = new boolean[i10];
        }
    }

    public l0(Uri uri, com.google.android.exoplayer2.upstream.c cVar, g0 g0Var, DrmSessionManager drmSessionManager, p.a aVar, com.google.android.exoplayer2.upstream.i iVar, d0.a aVar2, b bVar, f3.b bVar2, @Nullable String str, int i10) {
        this.f23763a = uri;
        this.f23764b = cVar;
        this.f23765c = drmSessionManager;
        this.f23768g = aVar;
        this.f23766e = iVar;
        this.f23767f = aVar2;
        this.f23769h = bVar;
        this.f23770i = bVar2;
        this.f23771j = str;
        this.f23772k = i10;
        this.f23774m = g0Var;
    }

    private void A(int i10) {
        o();
        e eVar = this.f23786y;
        boolean[] zArr = eVar.f23809d;
        if (zArr[i10]) {
            return;
        }
        Format format = eVar.f23806a.get(i10).getFormat(0);
        this.f23767f.downstreamFormatChanged(com.google.android.exoplayer2.util.MimeTypes.getTrackType(format.f21098m), format, 0, null, this.H);
        zArr[i10] = true;
    }

    private void B(int i10) {
        o();
        boolean[] zArr = this.f23786y.f23807b;
        if (this.J && zArr[i10]) {
            if (this.f23781t[i10].isReady(false)) {
                return;
            }
            this.I = 0L;
            this.J = false;
            this.E = true;
            this.H = 0L;
            this.K = 0;
            for (SampleQueue sampleQueue : this.f23781t) {
                sampleQueue.reset();
            }
            ((u.a) Assertions.checkNotNull(this.f23779r)).onContinueLoadingRequested(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f23778q.post(new Runnable() { // from class: com.google.android.exoplayer2.source.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f23756a.x();
            }
        });
    }

    private com.google.android.exoplayer2.extractor.h F(d dVar) {
        int length = this.f23781t.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.f23782u[i10])) {
                return this.f23781t[i10];
            }
        }
        SampleQueue sampleQueueCreateWithDrm = SampleQueue.createWithDrm(this.f23770i, this.f23765c, this.f23768g);
        sampleQueueCreateWithDrm.setUpstreamFormatChangeListener(this);
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f23782u, i11);
        dVarArr[length] = dVar;
        this.f23782u = (d[]) Util.castNonNullTypeArray(dVarArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f23781t, i11);
        sampleQueueArr[length] = sampleQueueCreateWithDrm;
        this.f23781t = (SampleQueue[]) Util.castNonNullTypeArray(sampleQueueArr);
        return sampleQueueCreateWithDrm;
    }

    private boolean H(boolean[] zArr, long j10) {
        int length = this.f23781t.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!this.f23781t[i10].seekTo(j10, false) && (zArr[i10] || !this.f23785x)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void y(com.google.android.exoplayer2.extractor.g gVar) {
        this.f23787z = this.f23780s == null ? gVar : new g.b(-9223372036854775807L);
        this.A = gVar.getDurationUs();
        boolean z10 = !this.G && gVar.getDurationUs() == -9223372036854775807L;
        this.B = z10;
        this.C = z10 ? 7 : 1;
        this.f23769h.onSourceInfoRefreshed(this.A, gVar.isSeekable(), this.B);
        if (this.f23784w) {
            return;
        }
        z();
    }

    private void K() {
        a aVar = new a(this.f23763a, this.f23764b, this.f23774m, this, this.f23775n);
        if (this.f23784w) {
            Assertions.checkState(u());
            long j10 = this.A;
            if (j10 != -9223372036854775807L && this.I > j10) {
                this.L = true;
                this.I = -9223372036854775807L;
                return;
            }
            aVar.g(((com.google.android.exoplayer2.extractor.g) Assertions.checkNotNull(this.f23787z)).getSeekPoints(this.I).f22096a.f79718b, this.I);
            for (SampleQueue sampleQueue : this.f23781t) {
                sampleQueue.setStartTimeUs(this.I);
            }
            this.I = -9223372036854775807L;
        }
        this.K = r();
        this.f23767f.loadStarted(new LoadEventInfo(aVar.f23788a, aVar.f23798k, this.f23773l.startLoading(aVar, this, this.f23766e.getMinimumLoadableRetryCount(this.C))), 1, -1, null, 0, null, aVar.f23797j, this.A);
    }

    private boolean L() {
        return this.E || u();
    }

    private void o() {
        Assertions.checkState(this.f23784w);
        Assertions.checkNotNull(this.f23786y);
        Assertions.checkNotNull(this.f23787z);
    }

    private boolean p(a aVar, int i10) {
        com.google.android.exoplayer2.extractor.g gVar;
        if (this.G || !((gVar = this.f23787z) == null || gVar.getDurationUs() == -9223372036854775807L)) {
            this.K = i10;
            return true;
        }
        if (this.f23784w && !L()) {
            this.J = true;
            return false;
        }
        this.E = this.f23784w;
        this.H = 0L;
        this.K = 0;
        for (SampleQueue sampleQueue : this.f23781t) {
            sampleQueue.reset();
        }
        aVar.g(0L, 0L);
        return true;
    }

    private static Map q() {
        HashMap map = new HashMap();
        map.put(androidx.media3.extractor.metadata.icy.IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    private int r() {
        int writeIndex = 0;
        for (SampleQueue sampleQueue : this.f23781t) {
            writeIndex += sampleQueue.getWriteIndex();
        }
        return writeIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long s(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f23781t.length; i10++) {
            if (z10 || ((e) Assertions.checkNotNull(this.f23786y)).f23808c[i10]) {
                jMax = Math.max(jMax, this.f23781t[i10].getLargestQueuedTimestampUs());
            }
        }
        return jMax;
    }

    private boolean u() {
        return this.I != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        if (this.M) {
            return;
        }
        ((u.a) Assertions.checkNotNull(this.f23779r)).onContinueLoadingRequested(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.G = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (this.M || this.f23784w || !this.f23783v || this.f23787z == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f23781t) {
            if (sampleQueue.getUpstreamFormat() == null) {
                return;
            }
        }
        this.f23775n.close();
        int length = this.f23781t.length;
        z0[] z0VarArr = new z0[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            Format formatBuild = (Format) Assertions.checkNotNull(this.f23781t[i10].getUpstreamFormat());
            String str = formatBuild.f21098m;
            boolean zIsAudio = com.google.android.exoplayer2.util.MimeTypes.isAudio(str);
            boolean z10 = zIsAudio || com.google.android.exoplayer2.util.MimeTypes.isVideo(str);
            zArr[i10] = z10;
            this.f23785x = z10 | this.f23785x;
            IcyHeaders icyHeaders = this.f23780s;
            if (icyHeaders != null) {
                if (zIsAudio || this.f23782u[i10].f23805b) {
                    Metadata metadata = formatBuild.f21096k;
                    formatBuild = formatBuild.buildUpon().setMetadata(metadata == null ? new Metadata(icyHeaders) : metadata.copyWithAppendedEntries(icyHeaders)).build();
                }
                if (zIsAudio && formatBuild.f21092g == -1 && formatBuild.f21093h == -1 && icyHeaders.f23160a != -1) {
                    formatBuild = formatBuild.buildUpon().setAverageBitrate(icyHeaders.f23160a).build();
                }
            }
            z0VarArr[i10] = new z0(Integer.toString(i10), formatBuild.copyWithCryptoType(this.f23765c.getCryptoType(formatBuild)));
        }
        this.f23786y = new e(new b1(z0VarArr), zArr);
        this.f23784w = true;
        ((u.a) Assertions.checkNotNull(this.f23779r)).onPrepared(this);
    }

    void C() throws IOException {
        this.f23773l.maybeThrowError(this.f23766e.getMinimumLoadableRetryCount(this.C));
    }

    void D(int i10) throws IOException {
        this.f23781t[i10].maybeThrowError();
        C();
    }

    int G(int i10, d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i11) {
        if (L()) {
            return -3;
        }
        A(i10);
        int i12 = this.f23781t[i10].read(d2Var, decoderInputBuffer, i11, this.L);
        if (i12 == -3) {
            B(i10);
        }
        return i12;
    }

    int J(int i10, long j10) {
        if (L()) {
            return 0;
        }
        A(i10);
        SampleQueue sampleQueue = this.f23781t[i10];
        int skipCount = sampleQueue.getSkipCount(j10, this.L);
        sampleQueue.skip(skipCount);
        if (skipCount == 0) {
            B(i10);
        }
        return skipCount;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        if (this.L || this.f23773l.hasFatalError() || this.J) {
            return false;
        }
        if (this.f23784w && this.F == 0) {
            return false;
        }
        boolean zOpen = this.f23775n.open();
        if (this.f23773l.isLoading()) {
            return zOpen;
        }
        K();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.u
    public void discardBuffer(long j10, boolean z10) {
        o();
        if (u()) {
            return;
        }
        boolean[] zArr = this.f23786y.f23808c;
        int length = this.f23781t.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f23781t[i10].discardTo(j10, z10, zArr[i10]);
        }
    }

    @Override // l2.h
    public void endTracks() {
        this.f23783v = true;
        this.f23778q.post(this.f23776o);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
        o();
        if (!this.f23787z.isSeekable()) {
            return 0L;
        }
        g.a seekPoints = this.f23787z.getSeekPoints(j10);
        return k3Var.resolveSeekPositionUs(j10, seekPoints.f22096a.f79717a, seekPoints.f22097b.f79717a);
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getBufferedPositionUs() {
        long jS;
        o();
        if (this.L || this.F == 0) {
            return Long.MIN_VALUE;
        }
        if (u()) {
            return this.I;
        }
        if (this.f23785x) {
            int length = this.f23781t.length;
            jS = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                e eVar = this.f23786y;
                if (eVar.f23807b[i10] && eVar.f23808c[i10] && !this.f23781t[i10].isLastSampleQueued()) {
                    jS = Math.min(jS, this.f23781t[i10].getLargestQueuedTimestampUs());
                }
            }
        } else {
            jS = Long.MAX_VALUE;
        }
        if (jS == Long.MAX_VALUE) {
            jS = s(false);
        }
        return jS == Long.MIN_VALUE ? this.H : jS;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.u
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // com.google.android.exoplayer2.source.u
    public b1 getTrackGroups() {
        o();
        return this.f23786y.f23806a;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        return this.f23773l.isLoading() && this.f23775n.isOpen();
    }

    @Override // com.google.android.exoplayer2.source.u
    public void maybeThrowPrepareError() throws IOException {
        C();
        if (this.L && !this.f23784w) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void onLoaderReleased() {
        for (SampleQueue sampleQueue : this.f23781t) {
            sampleQueue.release();
        }
        this.f23774m.release();
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.d
    public void onUpstreamFormatChanged(Format format) {
        this.f23778q.post(this.f23776o);
    }

    @Override // com.google.android.exoplayer2.source.u
    public void prepare(u.a aVar, long j10) {
        this.f23779r = aVar;
        this.f23775n.open();
        K();
    }

    @Override // com.google.android.exoplayer2.source.u
    public long readDiscontinuity() {
        if (!this.E) {
            return -9223372036854775807L;
        }
        if (!this.L && r() <= this.K) {
            return -9223372036854775807L;
        }
        this.E = false;
        return this.H;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        if (this.f23784w) {
            for (SampleQueue sampleQueue : this.f23781t) {
                sampleQueue.preRelease();
            }
        }
        this.f23773l.release(this);
        this.f23778q.removeCallbacksAndMessages(null);
        this.f23779r = null;
        this.M = true;
    }

    @Override // l2.h
    public void seekMap(final com.google.android.exoplayer2.extractor.g gVar) {
        this.f23778q.post(new Runnable() { // from class: com.google.android.exoplayer2.source.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f23759a.y(gVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.u
    public long seekToUs(long j10) {
        o();
        boolean[] zArr = this.f23786y.f23807b;
        if (!this.f23787z.isSeekable()) {
            j10 = 0;
        }
        int i10 = 0;
        this.E = false;
        this.H = j10;
        if (u()) {
            this.I = j10;
            return j10;
        }
        if (this.C != 7 && H(zArr, j10)) {
            return j10;
        }
        this.J = false;
        this.I = j10;
        this.L = false;
        if (this.f23773l.isLoading()) {
            SampleQueue[] sampleQueueArr = this.f23781t;
            int length = sampleQueueArr.length;
            while (i10 < length) {
                sampleQueueArr[i10].discardToEnd();
                i10++;
            }
            this.f23773l.cancelLoading();
        } else {
            this.f23773l.clearFatalError();
            SampleQueue[] sampleQueueArr2 = this.f23781t;
            int length2 = sampleQueueArr2.length;
            while (i10 < length2) {
                sampleQueueArr2[i10].reset();
                i10++;
            }
        }
        return j10;
    }

    @Override // com.google.android.exoplayer2.source.u
    public long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10) {
        com.google.android.exoplayer2.trackselection.q qVar;
        o();
        e eVar = this.f23786y;
        b1 b1Var = eVar.f23806a;
        boolean[] zArr3 = eVar.f23808c;
        int i10 = this.F;
        int i11 = 0;
        for (int i12 = 0; i12 < qVarArr.length; i12++) {
            q0 q0Var = q0VarArr[i12];
            if (q0Var != null && (qVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) q0Var).f23802a;
                Assertions.checkState(zArr3[i13]);
                this.F--;
                zArr3[i13] = false;
                q0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.D ? j10 == 0 : i10 != 0;
        for (int i14 = 0; i14 < qVarArr.length; i14++) {
            if (q0VarArr[i14] == null && (qVar = qVarArr[i14]) != null) {
                Assertions.checkState(qVar.length() == 1);
                Assertions.checkState(qVar.getIndexInTrackGroup(0) == 0);
                int iIndexOf = b1Var.indexOf(qVar.getTrackGroup());
                Assertions.checkState(!zArr3[iIndexOf]);
                this.F++;
                zArr3[iIndexOf] = true;
                q0VarArr[i14] = new c(iIndexOf);
                zArr2[i14] = true;
                if (!z10) {
                    SampleQueue sampleQueue = this.f23781t[iIndexOf];
                    z10 = (sampleQueue.seekTo(j10, true) || sampleQueue.getReadIndex() == 0) ? false : true;
                }
            }
        }
        if (this.F == 0) {
            this.J = false;
            this.E = false;
            if (this.f23773l.isLoading()) {
                SampleQueue[] sampleQueueArr = this.f23781t;
                int length = sampleQueueArr.length;
                while (i11 < length) {
                    sampleQueueArr[i11].discardToEnd();
                    i11++;
                }
                this.f23773l.cancelLoading();
            } else {
                SampleQueue[] sampleQueueArr2 = this.f23781t;
                int length2 = sampleQueueArr2.length;
                while (i11 < length2) {
                    sampleQueueArr2[i11].reset();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = seekToUs(j10);
            while (i11 < q0VarArr.length) {
                if (q0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.D = true;
        return j10;
    }

    com.google.android.exoplayer2.extractor.h t() {
        return F(new d(0, true));
    }

    @Override // l2.h
    public com.google.android.exoplayer2.extractor.h track(int i10, int i11) {
        return F(new d(i10, false));
    }

    boolean v(int i10) {
        return !L() && this.f23781t[i10].isReady(this.L);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public void onLoadCanceled(a aVar, long j10, long j11, boolean z10) {
        f3.p pVar = aVar.f23790c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(aVar.f23788a, aVar.f23798k, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, pVar.getBytesRead());
        this.f23766e.onLoadTaskConcluded(aVar.f23788a);
        this.f23767f.loadCanceled(loadEventInfo, 1, -1, null, 0, null, aVar.f23797j, this.A);
        if (z10) {
            return;
        }
        for (SampleQueue sampleQueue : this.f23781t) {
            sampleQueue.reset();
        }
        if (this.F > 0) {
            ((u.a) Assertions.checkNotNull(this.f23779r)).onContinueLoadingRequested(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public void onLoadCompleted(a aVar, long j10, long j11) {
        com.google.android.exoplayer2.extractor.g gVar;
        if (this.A == -9223372036854775807L && (gVar = this.f23787z) != null) {
            boolean zIsSeekable = gVar.isSeekable();
            long jS = s(true);
            long j12 = jS == Long.MIN_VALUE ? 0L : jS + WorkRequest.MIN_BACKOFF_MILLIS;
            this.A = j12;
            this.f23769h.onSourceInfoRefreshed(j12, zIsSeekable, this.B);
        }
        f3.p pVar = aVar.f23790c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(aVar.f23788a, aVar.f23798k, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, pVar.getBytesRead());
        this.f23766e.onLoadTaskConcluded(aVar.f23788a);
        this.f23767f.loadCompleted(loadEventInfo, 1, -1, null, 0, null, aVar.f23797j, this.A);
        this.L = true;
        ((u.a) Assertions.checkNotNull(this.f23779r)).onContinueLoadingRequested(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    public Loader.c onLoadError(a aVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        f3.p pVar = aVar.f23790c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(aVar.f23788a, aVar.f23798k, pVar.getLastOpenedUri(), pVar.getLastResponseHeaders(), j10, j11, pVar.getBytesRead());
        long retryDelayMsFor = this.f23766e.getRetryDelayMsFor(new i.c(loadEventInfo, new t(1, -1, null, 0, null, Util.usToMs(aVar.f23797j), Util.usToMs(this.A)), iOException, i10));
        if (retryDelayMsFor == -9223372036854775807L) {
            cVarCreateRetryAction = Loader.f24991g;
        } else {
            int iR = r();
            cVarCreateRetryAction = p(aVar, iR) ? Loader.createRetryAction(iR > this.K, retryDelayMsFor) : Loader.f24990f;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.f23767f.loadError(loadEventInfo, 1, -1, null, 0, null, aVar.f23797j, this.A, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f23766e.onLoadTaskConcluded(aVar.f23788a);
        }
        return cVarCreateRetryAction;
    }
}
