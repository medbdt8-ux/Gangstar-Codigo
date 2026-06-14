package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.v;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.upstream.Loader;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class q0 implements y, e8.g, Loader.b, Loader.f, SampleQueue.d {
    private static final Map S = r();
    private static final Format T = new Format.b().setId("icy").setSampleMimeType(MimeTypes.APPLICATION_ICY).build();
    private boolean A;
    private boolean B;
    private f C;
    private io.bidmachine.media3.extractor.h D;
    private long E;
    private boolean F;
    private int G;
    private boolean H;
    private boolean I;
    private boolean J;
    private int K;
    private boolean L;
    private long M;
    private long N;
    private boolean O;
    private int P;
    private boolean Q;
    private boolean R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f60677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f60678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f60679c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f60680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h0.a f60681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p.a f60682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f60683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c8.b f60684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f60685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f60686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f60687l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Format f60688m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f60689n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Loader f60690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l0 f60691p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.g f60692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f60693r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f60694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f60695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private y.a f60696u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private IcyHeaders f60697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SampleQueue[] f60698w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private e[] f60699x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f60700y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f60701z;

    class a extends io.bidmachine.media3.extractor.f {
        a(io.bidmachine.media3.extractor.h hVar) {
            super(hVar);
        }

        @Override // io.bidmachine.media3.extractor.f, io.bidmachine.media3.extractor.h
        public long getDurationUs() {
            return q0.this.E;
        }
    }

    final class b implements Loader.e, v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f60704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p7.g f60705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l0 f60706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final e8.g f60707e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.g f60708f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f60710h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f60712j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private io.bidmachine.media3.extractor.k f60714l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f60715m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e8.n f60709g = new e8.n();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f60711i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f60703a = LoadEventInfo.getNewId();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private DataSpec f60713k = f(0);

        public b(Uri uri, io.bidmachine.media3.datasource.a aVar, l0 l0Var, e8.g gVar, io.bidmachine.media3.common.util.g gVar2) {
            this.f60704b = uri;
            this.f60705c = new p7.g(aVar);
            this.f60706d = l0Var;
            this.f60707e = gVar;
            this.f60708f = gVar2;
        }

        private DataSpec f(long j10) {
            return new DataSpec.b().setUri(this.f60704b).setPosition(j10).setKey(q0.this.f60685j).setFlags(6).setHttpRequestHeaders(q0.S).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(long j10, long j11) {
            this.f60709g.f54617a = j10;
            this.f60712j = j11;
            this.f60711i = true;
            this.f60715m = false;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void cancelLoad() {
            this.f60710h = true;
        }

        @Override // io.bidmachine.media3.exoplayer.upstream.Loader.e
        public void load() throws IOException {
            int i10 = 0;
            while (i10 == 0 && !this.f60710h) {
                try {
                    long j10 = this.f60709g.f54617a;
                    DataSpec dataSpecF = f(j10);
                    this.f60713k = dataSpecF;
                    long jOpen = this.f60705c.open(dataSpecF);
                    if (this.f60710h) {
                        if (i10 != 1 && this.f60706d.getCurrentInputPosition() != -1) {
                            this.f60709g.f54617a = this.f60706d.getCurrentInputPosition();
                        }
                        DataSourceUtil.closeQuietly(this.f60705c);
                        return;
                    }
                    if (jOpen != -1) {
                        jOpen += j10;
                        q0.this.F();
                    }
                    long j11 = jOpen;
                    q0.this.f60697v = IcyHeaders.parse(this.f60705c.getResponseHeaders());
                    io.bidmachine.media3.common.f vVar = this.f60705c;
                    if (q0.this.f60697v != null && q0.this.f60697v.f61770f != -1) {
                        vVar = new v(this.f60705c, q0.this.f60697v.f61770f, this);
                        io.bidmachine.media3.extractor.k kVarU = q0.this.u();
                        this.f60714l = kVarU;
                        kVarU.format(q0.T);
                    }
                    long currentInputPosition = j10;
                    this.f60706d.init(vVar, this.f60704b, this.f60705c.getResponseHeaders(), j10, j11, this.f60707e);
                    if (q0.this.f60697v != null) {
                        this.f60706d.disableSeekingOnMp3Streams();
                    }
                    if (this.f60711i) {
                        this.f60706d.seek(currentInputPosition, this.f60712j);
                        this.f60711i = false;
                    }
                    while (true) {
                        long j12 = currentInputPosition;
                        while (i10 == 0 && !this.f60710h) {
                            try {
                                this.f60708f.block();
                                i10 = this.f60706d.read(this.f60709g);
                                currentInputPosition = this.f60706d.getCurrentInputPosition();
                                if (currentInputPosition > q0.this.f60686k + j12) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f60708f.close();
                        q0.this.f60695t.post(q0.this.f60694s);
                    }
                    if (i10 == 1) {
                        i10 = 0;
                    } else if (this.f60706d.getCurrentInputPosition() != -1) {
                        this.f60709g.f54617a = this.f60706d.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f60705c);
                } catch (Throwable th) {
                    if (i10 != 1 && this.f60706d.getCurrentInputPosition() != -1) {
                        this.f60709g.f54617a = this.f60706d.getCurrentInputPosition();
                    }
                    DataSourceUtil.closeQuietly(this.f60705c);
                    throw th;
                }
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.v.a
        public void onIcyMetadata(io.bidmachine.media3.common.util.v vVar) {
            long jMax = !this.f60715m ? this.f60712j : Math.max(q0.this.t(true), this.f60712j);
            int iBytesLeft = vVar.bytesLeft();
            io.bidmachine.media3.extractor.k kVar = (io.bidmachine.media3.extractor.k) Assertions.checkNotNull(this.f60714l);
            kVar.sampleData(vVar, iBytesLeft);
            kVar.sampleMetadata(jMax, 1, iBytesLeft, 0, null);
            this.f60715m = true;
        }
    }

    interface c {
        void onSourceInfoRefreshed(long j10, io.bidmachine.media3.extractor.h hVar, boolean z10);
    }

    private final class d implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60717a;

        public d(int i10) {
            this.f60717a = i10;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return q0.this.w(this.f60717a);
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() throws IOException {
            q0.this.E(this.f60717a);
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            return q0.this.H(this.f60717a, i3Var, decoderInputBuffer, i10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            return q0.this.K(this.f60717a, j10);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60720b;

        public e(int i10, boolean z10) {
            this.f60719a = i10;
            this.f60720b = z10;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f60719a == eVar.f60719a && this.f60720b == eVar.f60720b;
        }

        public int hashCode() {
            return (this.f60719a * 31) + (this.f60720b ? 1 : 0);
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TrackGroupArray f60721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f60722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f60723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f60724d;

        public f(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f60721a = trackGroupArray;
            this.f60722b = zArr;
            int i10 = trackGroupArray.f60510a;
            this.f60723c = new boolean[i10];
            this.f60724d = new boolean[i10];
        }
    }

    public q0(Uri uri, io.bidmachine.media3.datasource.a aVar, l0 l0Var, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar2, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar3, c cVar, c8.b bVar, @Nullable String str, int i10, int i11, @Nullable Format format, long j10, @Nullable ReleasableExecutor releasableExecutor) {
        this.f60677a = uri;
        this.f60678b = aVar;
        this.f60679c = qVar;
        this.f60682g = aVar2;
        this.f60680e = dVar;
        this.f60681f = aVar3;
        this.f60683h = cVar;
        this.f60684i = bVar;
        this.f60685j = str;
        this.f60686k = i10;
        this.f60687l = i11;
        this.f60688m = format;
        this.f60690o = releasableExecutor != null ? new Loader(releasableExecutor) : new Loader("ProgressiveMediaPeriod");
        this.f60691p = l0Var;
        this.f60689n = j10;
        this.f60692q = new io.bidmachine.media3.common.util.g();
        this.f60693r = new Runnable() { // from class: io.bidmachine.media3.exoplayer.source.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60647a.A();
            }
        };
        this.f60694s = new Runnable() { // from class: io.bidmachine.media3.exoplayer.source.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60649a.x();
            }
        };
        this.f60695t = Util.createHandlerForCurrentLooper();
        this.f60699x = new e[0];
        this.f60698w = new SampleQueue[0];
        this.N = -9223372036854775807L;
        this.G = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (this.R || this.f60701z || !this.f60700y || this.D == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.f60698w) {
            if (sampleQueue.getUpstreamFormat() == null) {
                return;
            }
        }
        this.f60692q.close();
        int length = this.f60698w.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            Format formatBuild = (Format) Assertions.checkNotNull(this.f60698w[i10].getUpstreamFormat());
            String str = formatBuild.f57309o;
            boolean zIsAudio = io.bidmachine.media3.common.MimeTypes.isAudio(str);
            boolean z10 = zIsAudio || io.bidmachine.media3.common.MimeTypes.isVideo(str);
            zArr[i10] = z10;
            this.A = z10 | this.A;
            this.B = this.f60689n != -9223372036854775807L && length == 1 && io.bidmachine.media3.common.MimeTypes.isImage(str);
            IcyHeaders icyHeaders = this.f60697v;
            if (icyHeaders != null) {
                if (zIsAudio || this.f60699x[i10].f60720b) {
                    io.bidmachine.media3.common.r rVar = formatBuild.f57306l;
                    formatBuild = formatBuild.buildUpon().setMetadata(rVar == null ? new io.bidmachine.media3.common.r(icyHeaders) : rVar.copyWithAppendedEntries(icyHeaders)).build();
                }
                if (zIsAudio && formatBuild.f57302h == -1 && formatBuild.f57303i == -1 && icyHeaders.f61765a != -1) {
                    formatBuild = formatBuild.buildUpon().setAverageBitrate(icyHeaders.f61765a).build();
                }
            }
            Format formatCopyWithCryptoType = formatBuild.copyWithCryptoType(this.f60679c.getCryptoType(formatBuild));
            trackGroupArr[i10] = new TrackGroup(Integer.toString(i10), formatCopyWithCryptoType);
            this.J = formatCopyWithCryptoType.f57315u | this.J;
        }
        this.C = new f(new TrackGroupArray(trackGroupArr), zArr);
        if (this.B && this.E == -9223372036854775807L) {
            this.E = this.f60689n;
            this.D = new a(this.D);
        }
        this.f60683h.onSourceInfoRefreshed(this.E, this.D, this.F);
        this.f60701z = true;
        ((y.a) Assertions.checkNotNull(this.f60696u)).onPrepared(this);
    }

    private void B(int i10) {
        p();
        f fVar = this.C;
        boolean[] zArr = fVar.f60724d;
        if (zArr[i10]) {
            return;
        }
        Format format = fVar.f60721a.get(i10).getFormat(0);
        this.f60681f.downstreamFormatChanged(io.bidmachine.media3.common.MimeTypes.getTrackType(format.f57309o), format, 0, null, this.M);
        zArr[i10] = true;
    }

    private void C(int i10) {
        p();
        if (this.O) {
            if (!this.A || this.C.f60722b[i10]) {
                if (this.f60698w[i10].isReady(false)) {
                    return;
                }
                this.N = 0L;
                this.O = false;
                this.I = true;
                this.M = 0L;
                this.P = 0;
                for (SampleQueue sampleQueue : this.f60698w) {
                    sampleQueue.reset();
                }
                ((y.a) Assertions.checkNotNull(this.f60696u)).onContinueLoadingRequested(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.f60695t.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.source.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60676a.y();
            }
        });
    }

    private io.bidmachine.media3.extractor.k G(e eVar) {
        int length = this.f60698w.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (eVar.equals(this.f60699x[i10])) {
                return this.f60698w[i10];
            }
        }
        if (this.f60700y) {
            Log.w("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f60719a + ") after finishing tracks.");
            return new io.bidmachine.media3.extractor.c();
        }
        SampleQueue sampleQueueCreateWithDrm = SampleQueue.createWithDrm(this.f60684i, this.f60679c, this.f60682g);
        sampleQueueCreateWithDrm.setUpstreamFormatChangeListener(this);
        int i11 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f60699x, i11);
        eVarArr[length] = eVar;
        this.f60699x = (e[]) Util.castNonNullTypeArray(eVarArr);
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f60698w, i11);
        sampleQueueArr[length] = sampleQueueCreateWithDrm;
        this.f60698w = (SampleQueue[]) Util.castNonNullTypeArray(sampleQueueArr);
        return sampleQueueCreateWithDrm;
    }

    private boolean I(boolean[] zArr, long j10, boolean z10) {
        int length = this.f60698w.length;
        for (int i10 = 0; i10 < length; i10++) {
            SampleQueue sampleQueue = this.f60698w[i10];
            if (sampleQueue.getReadIndex() != 0 || !z10) {
                if (!(this.B ? sampleQueue.seekTo(sampleQueue.getFirstIndex()) : sampleQueue.seekTo(j10, false)) && (zArr[i10] || !this.A)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void z(io.bidmachine.media3.extractor.h hVar) {
        this.D = this.f60697v == null ? hVar : new h.b(-9223372036854775807L);
        this.E = hVar.getDurationUs();
        boolean z10 = !this.L && hVar.getDurationUs() == -9223372036854775807L;
        this.F = z10;
        this.G = z10 ? 7 : 1;
        if (this.f60701z) {
            this.f60683h.onSourceInfoRefreshed(this.E, hVar, z10);
        } else {
            A();
        }
    }

    private void L() {
        b bVar = new b(this.f60677a, this.f60678b, this.f60691p, this, this.f60692q);
        if (this.f60701z) {
            Assertions.checkState(v());
            long j10 = this.E;
            if (j10 != -9223372036854775807L && this.N > j10) {
                this.Q = true;
                this.N = -9223372036854775807L;
                return;
            }
            bVar.g(((io.bidmachine.media3.extractor.h) Assertions.checkNotNull(this.D)).getSeekPoints(this.N).f61708a.f54620b, this.N);
            for (SampleQueue sampleQueue : this.f60698w) {
                sampleQueue.setStartTimeUs(this.N);
            }
            this.N = -9223372036854775807L;
        }
        this.P = s();
        this.f60690o.startLoading(bVar, this, this.f60680e.getMinimumLoadableRetryCount(this.G));
    }

    private boolean M() {
        return this.I || v();
    }

    private void p() {
        Assertions.checkState(this.f60701z);
        Assertions.checkNotNull(this.C);
        Assertions.checkNotNull(this.D);
    }

    private boolean q(b bVar, int i10) {
        io.bidmachine.media3.extractor.h hVar;
        if (this.L || !((hVar = this.D) == null || hVar.getDurationUs() == -9223372036854775807L)) {
            this.P = i10;
            return true;
        }
        if (this.f60701z && !M()) {
            this.O = true;
            return false;
        }
        this.I = this.f60701z;
        this.M = 0L;
        this.P = 0;
        for (SampleQueue sampleQueue : this.f60698w) {
            sampleQueue.reset();
        }
        bVar.g(0L, 0L);
        return true;
    }

    private static Map r() {
        HashMap map = new HashMap();
        map.put(androidx.media3.extractor.metadata.icy.IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    private int s() {
        int writeIndex = 0;
        for (SampleQueue sampleQueue : this.f60698w) {
            writeIndex += sampleQueue.getWriteIndex();
        }
        return writeIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long t(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f60698w.length; i10++) {
            if (z10 || ((f) Assertions.checkNotNull(this.C)).f60723c[i10]) {
                jMax = Math.max(jMax, this.f60698w[i10].getLargestQueuedTimestampUs());
            }
        }
        return jMax;
    }

    private boolean v() {
        return this.N != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        if (this.R) {
            return;
        }
        ((y.a) Assertions.checkNotNull(this.f60696u)).onContinueLoadingRequested(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.L = true;
    }

    void D() throws IOException {
        this.f60690o.maybeThrowError(this.f60680e.getMinimumLoadableRetryCount(this.G));
    }

    void E(int i10) throws IOException {
        this.f60698w[i10].maybeThrowError();
        D();
    }

    int H(int i10, i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i11) {
        if (M()) {
            return -3;
        }
        B(i10);
        int i12 = this.f60698w[i10].read(i3Var, decoderInputBuffer, i11, this.Q);
        if (i12 == -3) {
            C(i10);
        }
        return i12;
    }

    int K(int i10, long j10) {
        if (M()) {
            return 0;
        }
        B(i10);
        SampleQueue sampleQueue = this.f60698w[i10];
        int skipCount = sampleQueue.getSkipCount(j10, this.Q);
        sampleQueue.skip(skipCount);
        if (skipCount == 0) {
            C(i10);
        }
        return skipCount;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        if (this.Q || this.f60690o.hasFatalError() || this.O) {
            return false;
        }
        if ((this.f60701z || this.f60688m != null) && this.K == 0) {
            return false;
        }
        boolean zOpen = this.f60692q.open();
        if (this.f60690o.isLoading()) {
            return zOpen;
        }
        L();
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        if (this.B) {
            return;
        }
        p();
        if (v()) {
            return;
        }
        boolean[] zArr = this.C.f60723c;
        int length = this.f60698w.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f60698w[i10].discardTo(j10, z10, zArr[i10]);
        }
    }

    @Override // e8.g
    public void endTracks() {
        this.f60700y = true;
        this.f60695t.post(this.f60693r);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        p();
        if (!this.D.isSeekable()) {
            return 0L;
        }
        h.a seekPoints = this.D.getSeekPoints(j10);
        return o4Var.resolveSeekPositionUs(j10, seekPoints.f61708a.f54619a, seekPoints.f61709b.f54619a);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        long jT;
        p();
        if (this.Q || this.K == 0) {
            return Long.MIN_VALUE;
        }
        if (v()) {
            return this.N;
        }
        if (this.A) {
            int length = this.f60698w.length;
            jT = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                f fVar = this.C;
                if (fVar.f60722b[i10] && fVar.f60723c[i10] && !this.f60698w[i10].isLastSampleQueued()) {
                    jT = Math.min(jT, this.f60698w[i10].getLargestQueuedTimestampUs());
                }
            }
        } else {
            jT = Long.MAX_VALUE;
        }
        if (jT == Long.MAX_VALUE) {
            jT = t(false);
        }
        return jT == Long.MIN_VALUE ? this.M : jT;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        p();
        return this.C.f60721a;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f60690o.isLoading() && this.f60692q.isOpen();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        D();
        if (this.Q && !this.f60701z) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.f
    public void onLoaderReleased() {
        for (SampleQueue sampleQueue : this.f60698w) {
            sampleQueue.release();
        }
        this.f60691p.release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.SampleQueue.d
    public void onUpstreamFormatChanged(Format format) {
        this.f60695t.post(this.f60693r);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f60696u = aVar;
        if (this.f60688m == null) {
            this.f60692q.open();
            L();
        } else {
            track(this.f60687l, 3).format(this.f60688m);
            z(new io.bidmachine.media3.extractor.g(new long[]{0}, new long[]{0}, -9223372036854775807L));
            endTracks();
            this.N = j10;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        if (this.J) {
            this.J = false;
            return this.M;
        }
        if (!this.I) {
            return -9223372036854775807L;
        }
        if (!this.Q && s() <= this.P) {
            return -9223372036854775807L;
        }
        this.I = false;
        return this.M;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        if (this.f60701z) {
            for (SampleQueue sampleQueue : this.f60698w) {
                sampleQueue.preRelease();
            }
        }
        this.f60690o.release(this);
        this.f60695t.removeCallbacksAndMessages(null);
        this.f60696u = null;
        this.R = true;
    }

    @Override // e8.g
    public void seekMap(final io.bidmachine.media3.extractor.h hVar) {
        this.f60695t.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.source.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60652a.z(hVar);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        p();
        boolean[] zArr = this.C.f60722b;
        if (!this.D.isSeekable()) {
            j10 = 0;
        }
        int i10 = 0;
        this.I = false;
        boolean z10 = this.M == j10;
        this.M = j10;
        if (v()) {
            this.N = j10;
            return j10;
        }
        if (this.G != 7 && ((this.Q || this.f60690o.isLoading()) && I(zArr, j10, z10))) {
            return j10;
        }
        this.O = false;
        this.N = j10;
        this.Q = false;
        this.J = false;
        if (this.f60690o.isLoading()) {
            SampleQueue[] sampleQueueArr = this.f60698w;
            int length = sampleQueueArr.length;
            while (i10 < length) {
                sampleQueueArr[i10].discardToEnd();
                i10++;
            }
            this.f60690o.cancelLoading();
        } else {
            this.f60690o.clearFatalError();
            SampleQueue[] sampleQueueArr2 = this.f60698w;
            int length2 = sampleQueueArr2.length;
            while (i10 < length2) {
                sampleQueueArr2[i10].reset();
                i10++;
            }
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        io.bidmachine.media3.exoplayer.trackselection.t tVar;
        p();
        f fVar = this.C;
        TrackGroupArray trackGroupArray = fVar.f60721a;
        boolean[] zArr3 = fVar.f60723c;
        int i10 = this.K;
        int i11 = 0;
        for (int i12 = 0; i12 < tVarArr.length; i12++) {
            w0 w0Var = w0VarArr[i12];
            if (w0Var != null && (tVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((d) w0Var).f60717a;
                Assertions.checkState(zArr3[i13]);
                this.K--;
                zArr3[i13] = false;
                w0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.H ? j10 == 0 || this.B : i10 != 0;
        for (int i14 = 0; i14 < tVarArr.length; i14++) {
            if (w0VarArr[i14] == null && (tVar = tVarArr[i14]) != null) {
                Assertions.checkState(tVar.length() == 1);
                Assertions.checkState(tVar.getIndexInTrackGroup(0) == 0);
                int iIndexOf = trackGroupArray.indexOf(tVar.getTrackGroup());
                Assertions.checkState(!zArr3[iIndexOf]);
                this.K++;
                zArr3[iIndexOf] = true;
                this.J = tVar.getSelectedFormat().f57315u | this.J;
                w0VarArr[i14] = new d(iIndexOf);
                zArr2[i14] = true;
                if (!z10) {
                    SampleQueue sampleQueue = this.f60698w[iIndexOf];
                    z10 = (sampleQueue.getReadIndex() == 0 || sampleQueue.seekTo(j10, true)) ? false : true;
                }
            }
        }
        if (this.K == 0) {
            this.O = false;
            this.I = false;
            this.J = false;
            if (this.f60690o.isLoading()) {
                SampleQueue[] sampleQueueArr = this.f60698w;
                int length = sampleQueueArr.length;
                while (i11 < length) {
                    sampleQueueArr[i11].discardToEnd();
                    i11++;
                }
                this.f60690o.cancelLoading();
            } else {
                this.Q = false;
                SampleQueue[] sampleQueueArr2 = this.f60698w;
                int length2 = sampleQueueArr2.length;
                while (i11 < length2) {
                    sampleQueueArr2[i11].reset();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = seekToUs(j10);
            while (i11 < w0VarArr.length) {
                if (w0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.H = true;
        return j10;
    }

    @Override // e8.g
    public io.bidmachine.media3.extractor.k track(int i10, int i11) {
        return G(new e(i10, false));
    }

    io.bidmachine.media3.extractor.k u() {
        return G(new e(0, true));
    }

    boolean w(int i10) {
        return !M() && this.f60698w[i10].isReady(this.Q);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCanceled(b bVar, long j10, long j11, boolean z10) {
        p7.g gVar = bVar.f60705c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(bVar.f60703a, bVar.f60713k, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead());
        this.f60680e.onLoadTaskConcluded(bVar.f60703a);
        this.f60681f.loadCanceled(loadEventInfo, 1, -1, null, 0, null, bVar.f60712j, this.E);
        if (z10) {
            return;
        }
        for (SampleQueue sampleQueue : this.f60698w) {
            sampleQueue.reset();
        }
        if (this.K > 0) {
            ((y.a) Assertions.checkNotNull(this.f60696u)).onContinueLoadingRequested(this);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadCompleted(b bVar, long j10, long j11) {
        if (this.E == -9223372036854775807L && this.D != null) {
            long jT = t(true);
            long j12 = jT == Long.MIN_VALUE ? 0L : jT + WorkRequest.MIN_BACKOFF_MILLIS;
            this.E = j12;
            this.f60683h.onSourceInfoRefreshed(j12, this.D, this.F);
        }
        p7.g gVar = bVar.f60705c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(bVar.f60703a, bVar.f60713k, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead());
        this.f60680e.onLoadTaskConcluded(bVar.f60703a);
        this.f60681f.loadCompleted(loadEventInfo, 1, -1, null, 0, null, bVar.f60712j, this.E);
        this.Q = true;
        ((y.a) Assertions.checkNotNull(this.f60696u)).onContinueLoadingRequested(this);
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public Loader.c onLoadError(b bVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarCreateRetryAction;
        p7.g gVar = bVar.f60705c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(bVar.f60703a, bVar.f60713k, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead());
        long retryDelayMsFor = this.f60680e.getRetryDelayMsFor(new d.c(loadEventInfo, new x(1, -1, null, 0, null, Util.usToMs(bVar.f60712j), Util.usToMs(this.E)), iOException, i10));
        if (retryDelayMsFor == -9223372036854775807L) {
            cVarCreateRetryAction = Loader.f61031g;
        } else {
            int iS = s();
            cVarCreateRetryAction = q(bVar, iS) ? Loader.createRetryAction(iS > this.P, retryDelayMsFor) : Loader.f61030f;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.f60681f.loadError(loadEventInfo, 1, -1, null, 0, null, bVar.f60712j, this.E, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f60680e.onLoadTaskConcluded(bVar.f60703a);
        }
        return cVarCreateRetryAction;
    }

    @Override // io.bidmachine.media3.exoplayer.upstream.Loader.b
    public void onLoadStarted(b bVar, long j10, long j11, int i10) {
        p7.g gVar = bVar.f60705c;
        this.f60681f.loadStarted(i10 == 0 ? new LoadEventInfo(bVar.f60703a, bVar.f60713k, j10) : new LoadEventInfo(bVar.f60703a, bVar.f60713k, gVar.getLastOpenedUri(), gVar.getLastResponseHeaders(), j10, j11, gVar.getBytesRead()), 1, -1, null, 0, null, bVar.f60712j, this.E, i10);
    }
}
