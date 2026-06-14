package io.bidmachine.media3.exoplayer.source;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.q;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.SampleQueue;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;
import java.util.Objects;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public class SampleQueue implements io.bidmachine.media3.extractor.k {
    private Format A;
    private Format B;
    private long C;
    private boolean E;
    private long F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f60477a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f60480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p.a f60481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f60482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Format f60483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DrmSession f60484h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f60492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f60493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f60494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f60495s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f60499w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f60502z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f60478b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f60485i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f60486j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f60487k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f60490n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f60489m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f60488l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k.a[] f60491o = new k.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1 f60479c = new e1(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.v0
        @Override // io.bidmachine.media3.common.util.h
        public final void accept(Object obj) {
            SampleQueue.o((SampleQueue.c) obj);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f60496t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f60497u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f60498v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f60501y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f60500x = true;
    private boolean D = true;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f60504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public k.a f60505c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f60506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q.b f60507b;

        private c(Format format, q.b bVar) {
            this.f60506a = format;
            this.f60507b = bVar;
        }
    }

    public interface d {
        void onUpstreamFormatChanged(Format format);
    }

    protected SampleQueue(c8.b bVar, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar) {
        this.f60480d = qVar;
        this.f60481e = aVar;
        this.f60477a = new u0(bVar);
    }

    private synchronized boolean b(long j10) {
        if (this.f60492p == 0) {
            return j10 > this.f60497u;
        }
        if (getLargestReadTimestampUs() >= j10) {
            return false;
        }
        h(this.f60493q + d(j10));
        return true;
    }

    private synchronized void c(long j10, int i10, long j11, int i11, k.a aVar) {
        try {
            int i12 = this.f60492p;
            if (i12 > 0) {
                int iL = l(i12 - 1);
                Assertions.checkArgument(this.f60487k[iL] + ((long) this.f60488l[iL]) <= j11);
            }
            this.f60499w = (536870912 & i10) != 0;
            this.f60498v = Math.max(this.f60498v, j10);
            int iL2 = l(this.f60492p);
            this.f60490n[iL2] = j10;
            this.f60487k[iL2] = j11;
            this.f60488l[iL2] = i11;
            this.f60489m[iL2] = i10;
            this.f60491o[iL2] = aVar;
            this.f60486j[iL2] = this.C;
            if (this.f60479c.isEmpty() || !((c) this.f60479c.getEndValue()).f60506a.equals(this.B)) {
                Format format = (Format) Assertions.checkNotNull(this.B);
                io.bidmachine.media3.exoplayer.drm.q qVar = this.f60480d;
                this.f60479c.appendSpan(getWriteIndex(), new c(format, qVar != null ? qVar.preacquireSession(this.f60481e, format) : q.b.f59326a));
            }
            int i13 = this.f60492p + 1;
            this.f60492p = i13;
            int i14 = this.f60485i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                k.a[] aVarArr = new k.a[i15];
                int i16 = this.f60494r;
                int i17 = i14 - i16;
                System.arraycopy(this.f60487k, i16, jArr2, 0, i17);
                System.arraycopy(this.f60490n, this.f60494r, jArr3, 0, i17);
                System.arraycopy(this.f60489m, this.f60494r, iArr, 0, i17);
                System.arraycopy(this.f60488l, this.f60494r, iArr2, 0, i17);
                System.arraycopy(this.f60491o, this.f60494r, aVarArr, 0, i17);
                System.arraycopy(this.f60486j, this.f60494r, jArr, 0, i17);
                int i18 = this.f60494r;
                System.arraycopy(this.f60487k, 0, jArr2, i17, i18);
                System.arraycopy(this.f60490n, 0, jArr3, i17, i18);
                System.arraycopy(this.f60489m, 0, iArr, i17, i18);
                System.arraycopy(this.f60488l, 0, iArr2, i17, i18);
                System.arraycopy(this.f60491o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f60486j, 0, jArr, i17, i18);
                this.f60487k = jArr2;
                this.f60490n = jArr3;
                this.f60489m = iArr;
                this.f60488l = iArr2;
                this.f60491o = aVarArr;
                this.f60486j = jArr;
                this.f60494r = 0;
                this.f60485i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static SampleQueue createWithDrm(c8.b bVar, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar) {
        return new SampleQueue(bVar, (io.bidmachine.media3.exoplayer.drm.q) Assertions.checkNotNull(qVar), (p.a) Assertions.checkNotNull(aVar));
    }

    public static SampleQueue createWithoutDrm(c8.b bVar) {
        return new SampleQueue(bVar, null, null);
    }

    private int d(long j10) {
        int i10 = this.f60492p;
        int iL = l(i10 - 1);
        while (i10 > this.f60495s && this.f60490n[iL] >= j10) {
            i10--;
            iL--;
            if (iL == -1) {
                iL = this.f60485i - 1;
            }
        }
        return i10;
    }

    private synchronized long e(long j10, boolean z10, boolean z11) {
        int i10;
        try {
            int i11 = this.f60492p;
            if (i11 != 0) {
                long[] jArr = this.f60490n;
                int i12 = this.f60494r;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f60495s) != i11) {
                        i11 = i10 + 1;
                    }
                    int iJ = j(i12, i11, j10, z10);
                    if (iJ == -1) {
                        return -1L;
                    }
                    return g(iJ);
                }
            }
            return -1L;
        } finally {
        }
    }

    private synchronized long f() {
        int i10 = this.f60492p;
        if (i10 == 0) {
            return -1L;
        }
        return g(i10);
    }

    private long g(int i10) {
        this.f60497u = Math.max(this.f60497u, k(i10));
        this.f60492p -= i10;
        int i11 = this.f60493q + i10;
        this.f60493q = i11;
        int i12 = this.f60494r + i10;
        this.f60494r = i12;
        int i13 = this.f60485i;
        if (i12 >= i13) {
            this.f60494r = i12 - i13;
        }
        int i14 = this.f60495s - i10;
        this.f60495s = i14;
        if (i14 < 0) {
            this.f60495s = 0;
        }
        this.f60479c.discardTo(i11);
        if (this.f60492p != 0) {
            return this.f60487k[this.f60494r];
        }
        int i15 = this.f60494r;
        if (i15 == 0) {
            i15 = this.f60485i;
        }
        int i16 = i15 - 1;
        return this.f60487k[i16] + ((long) this.f60488l[i16]);
    }

    private long h(int i10) {
        int writeIndex = getWriteIndex() - i10;
        boolean z10 = false;
        Assertions.checkArgument(writeIndex >= 0 && writeIndex <= this.f60492p - this.f60495s);
        int i11 = this.f60492p - writeIndex;
        this.f60492p = i11;
        this.f60498v = Math.max(this.f60497u, k(i11));
        if (writeIndex == 0 && this.f60499w) {
            z10 = true;
        }
        this.f60499w = z10;
        this.f60479c.discardFrom(i10);
        int i12 = this.f60492p;
        if (i12 == 0) {
            return 0L;
        }
        int iL = l(i12 - 1);
        return this.f60487k[iL] + ((long) this.f60488l[iL]);
    }

    private int i(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f60490n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f60485i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    private int j(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f60490n[i10];
            if (j11 > j10) {
                return i12;
            }
            if (!z10 || (this.f60489m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f60485i) {
                i10 = 0;
            }
        }
        return i12;
    }

    private long k(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iL = l(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f60490n[iL]);
            if ((this.f60489m[iL] & 1) != 0) {
                break;
            }
            iL--;
            if (iL == -1) {
                iL = this.f60485i - 1;
            }
        }
        return jMax;
    }

    private int l(int i10) {
        int i11 = this.f60494r + i10;
        int i12 = this.f60485i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean m() {
        return this.f60495s != this.f60492p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(c cVar) {
        cVar.f60507b.release();
    }

    private boolean p(int i10) {
        DrmSession drmSession = this.f60484h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f60489m[i10] & 1073741824) == 0 && this.f60484h.playClearSamplesWithoutKeys());
    }

    private void q(Format format, i3 i3Var) {
        Format format2 = this.f60483g;
        boolean z10 = format2 == null;
        DrmInitData drmInitData = format2 == null ? null : format2.f57313s;
        this.f60483g = format;
        DrmInitData drmInitData2 = format.f57313s;
        io.bidmachine.media3.exoplayer.drm.q qVar = this.f60480d;
        i3Var.f59870b = qVar != null ? format.copyWithCryptoType(qVar.getCryptoType(format)) : format;
        i3Var.f59869a = this.f60484h;
        if (this.f60480d == null) {
            return;
        }
        if (z10 || !Objects.equals(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f60484h;
            DrmSession drmSessionAcquireSession = this.f60480d.acquireSession(this.f60481e, format);
            this.f60484h = drmSessionAcquireSession;
            i3Var.f59869a = drmSessionAcquireSession;
            if (drmSession != null) {
                drmSession.release(this.f60481e);
            }
        }
    }

    private synchronized int r(i3 i3Var, DecoderInputBuffer decoderInputBuffer, boolean z10, boolean z11, b bVar) {
        try {
            decoderInputBuffer.f58455f = false;
            if (!m()) {
                if (!z11 && !this.f60499w) {
                    Format format = this.B;
                    if (format == null || (!z10 && format == this.f60483g)) {
                        return -3;
                    }
                    q((Format) Assertions.checkNotNull(format), i3Var);
                    return -5;
                }
                decoderInputBuffer.setFlags(4);
                decoderInputBuffer.f58456g = Long.MIN_VALUE;
                return -4;
            }
            Format format2 = ((c) this.f60479c.get(getReadIndex())).f60506a;
            if (!z10 && format2 == this.f60483g) {
                int iL = l(this.f60495s);
                if (!p(iL)) {
                    decoderInputBuffer.f58455f = true;
                    return -3;
                }
                decoderInputBuffer.setFlags(this.f60489m[iL]);
                if (this.f60495s == this.f60492p - 1 && (z11 || this.f60499w)) {
                    decoderInputBuffer.addFlag(536870912);
                }
                decoderInputBuffer.f58456g = this.f60490n[iL];
                bVar.f60503a = this.f60488l[iL];
                bVar.f60504b = this.f60487k[iL];
                bVar.f60505c = this.f60491o[iL];
                return -4;
            }
            q(format2, i3Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void s() {
        DrmSession drmSession = this.f60484h;
        if (drmSession != null) {
            drmSession.release(this.f60481e);
            this.f60484h = null;
            this.f60483g = null;
        }
    }

    private synchronized void t() {
        this.f60495s = 0;
        this.f60477a.rewind();
    }

    private synchronized boolean u(Format format) {
        try {
            this.f60501y = false;
            if (Objects.equals(format, this.B)) {
                return false;
            }
            if (this.f60479c.isEmpty() || !((c) this.f60479c.getEndValue()).f60506a.equals(format)) {
                this.B = format;
            } else {
                this.B = ((c) this.f60479c.getEndValue()).f60506a;
            }
            boolean z10 = this.D;
            Format format2 = this.B;
            this.D = z10 & MimeTypes.allSamplesAreSyncSamples(format2.f57309o, format2.f57305k);
            this.E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long discardSampleMetadataToRead() {
        int i10 = this.f60495s;
        if (i10 == 0) {
            return -1L;
        }
        return g(i10);
    }

    public final void discardTo(long j10, boolean z10, boolean z11) {
        this.f60477a.discardDownstreamTo(e(j10, z10, z11));
    }

    public final void discardToEnd() {
        this.f60477a.discardDownstreamTo(f());
    }

    public final void discardToRead() {
        this.f60477a.discardDownstreamTo(discardSampleMetadataToRead());
    }

    public final void discardUpstreamFrom(long j10) {
        if (this.f60492p == 0) {
            return;
        }
        Assertions.checkArgument(j10 > getLargestReadTimestampUs());
        discardUpstreamSamples(this.f60493q + d(j10));
    }

    public final void discardUpstreamSamples(int i10) {
        this.f60477a.discardUpstreamSampleBytes(h(i10));
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void durationUs(long j10) {
        super.durationUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public final void format(Format format) {
        Format adjustedUpstreamFormat = getAdjustedUpstreamFormat(format);
        this.f60502z = false;
        this.A = format;
        boolean zU = u(adjustedUpstreamFormat);
        d dVar = this.f60482f;
        if (dVar == null || !zU) {
            return;
        }
        dVar.onUpstreamFormatChanged(adjustedUpstreamFormat);
    }

    protected Format getAdjustedUpstreamFormat(Format format) {
        return (this.F == 0 || format.f57314t == Long.MAX_VALUE) ? format : format.buildUpon().setSubsampleOffsetUs(format.f57314t + this.F).build();
    }

    public final int getFirstIndex() {
        return this.f60493q;
    }

    public final synchronized long getFirstTimestampUs() {
        return this.f60492p == 0 ? Long.MIN_VALUE : this.f60490n[this.f60494r];
    }

    public final synchronized long getLargestQueuedTimestampUs() {
        return this.f60498v;
    }

    public final synchronized long getLargestReadTimestampUs() {
        return Math.max(this.f60497u, k(this.f60495s));
    }

    public final int getReadIndex() {
        return this.f60493q + this.f60495s;
    }

    public final synchronized int getSkipCount(long j10, boolean z10) {
        int iL = l(this.f60495s);
        if (m() && j10 >= this.f60490n[iL]) {
            if (j10 > this.f60498v && z10) {
                return this.f60492p - this.f60495s;
            }
            int iJ = j(iL, this.f60492p - this.f60495s, j10, true);
            if (iJ == -1) {
                return 0;
            }
            return iJ;
        }
        return 0;
    }

    @Nullable
    public final synchronized Format getUpstreamFormat() {
        return this.f60501y ? null : this.B;
    }

    public final int getWriteIndex() {
        return this.f60493q + this.f60492p;
    }

    public final synchronized boolean isLastSampleQueued() {
        return this.f60499w;
    }

    @CallSuper
    public synchronized boolean isReady(boolean z10) {
        Format format;
        boolean z11 = true;
        if (m()) {
            if (((c) this.f60479c.get(getReadIndex())).f60506a != this.f60483g) {
                return true;
            }
            return p(l(this.f60495s));
        }
        if (!z10 && !this.f60499w && ((format = this.B) == null || format == this.f60483g)) {
            z11 = false;
        }
        return z11;
    }

    @CallSuper
    public void maybeThrowError() throws IOException {
        DrmSession drmSession = this.f60484h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.checkNotNull(this.f60484h.getError()));
        }
    }

    protected final void n() {
        this.f60502z = true;
    }

    public final synchronized long peekSourceId() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return m() ? this.f60486j[l(this.f60495s)] : this.C;
    }

    @CallSuper
    public void preRelease() {
        discardToEnd();
        s();
    }

    @CallSuper
    public int read(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        int iR = r(i3Var, decoderInputBuffer, (i10 & 2) != 0, z10, this.f60478b);
        if (iR == -4 && !decoderInputBuffer.isEndOfStream()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f60477a.peekToBuffer(decoderInputBuffer, this.f60478b);
                } else {
                    this.f60477a.readToBuffer(decoderInputBuffer, this.f60478b);
                }
            }
            if (!z11) {
                this.f60495s++;
            }
        }
        return iR;
    }

    @CallSuper
    public void release() {
        reset(true);
        s();
    }

    public final void reset() {
        reset(false);
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
        return super.sampleData(fVar, i10, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // io.bidmachine.media3.extractor.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sampleMetadata(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable io.bidmachine.media3.extractor.k.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f60502z
            if (r0 == 0) goto L10
            io.bidmachine.media3.common.Format r0 = r8.A
            java.lang.Object r0 = io.bidmachine.media3.common.util.Assertions.checkStateNotNull(r0)
            io.bidmachine.media3.common.Format r0 = (io.bidmachine.media3.common.Format) r0
            r11.format(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r4 = r8.f60500x
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f60500x = r1
        L22:
            long r4 = r8.F
            long r4 = r4 + r12
            boolean r6 = r8.D
            if (r6 == 0) goto L54
            long r6 = r8.f60496t
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L54
            boolean r0 = r8.E
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.append(r6)
            io.bidmachine.media3.common.Format r6 = r8.B
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            io.bidmachine.media3.common.util.Log.w(r6, r0)
            r8.E = r2
        L50:
            r0 = r14 | 1
            r6 = r0
            goto L55
        L54:
            r6 = r14
        L55:
            boolean r0 = r8.G
            if (r0 == 0) goto L66
            if (r3 == 0) goto L65
            boolean r0 = r11.b(r4)
            if (r0 != 0) goto L62
            goto L65
        L62:
            r8.G = r1
            goto L66
        L65:
            return
        L66:
            io.bidmachine.media3.exoplayer.source.u0 r0 = r8.f60477a
            long r0 = r0.getTotalBytesWritten()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.c(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.SampleQueue.sampleMetadata(long, int, int, int, io.bidmachine.media3.extractor.k$a):void");
    }

    public final synchronized boolean seekTo(int i10) {
        t();
        int i11 = this.f60493q;
        if (i10 >= i11 && i10 <= this.f60492p + i11) {
            this.f60496t = Long.MIN_VALUE;
            this.f60495s = i10 - i11;
            return true;
        }
        return false;
    }

    public final void setSampleOffsetUs(long j10) {
        if (this.F != j10) {
            this.F = j10;
            n();
        }
    }

    public final void setStartTimeUs(long j10) {
        this.f60496t = j10;
    }

    public final void setUpstreamFormatChangeListener(@Nullable d dVar) {
        this.f60482f = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void skip(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.f60495s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f60492p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            io.bidmachine.media3.common.util.Assertions.checkArgument(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f60495s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f60495s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.SampleQueue.skip(int):void");
    }

    public final void sourceId(long j10) {
        this.C = j10;
    }

    public final void splice() {
        this.G = true;
    }

    @CallSuper
    public void reset(boolean z10) {
        this.f60477a.reset();
        this.f60492p = 0;
        this.f60493q = 0;
        this.f60494r = 0;
        this.f60495s = 0;
        this.f60500x = true;
        this.f60496t = Long.MIN_VALUE;
        this.f60497u = Long.MIN_VALUE;
        this.f60498v = Long.MIN_VALUE;
        this.f60499w = false;
        this.f60479c.clear();
        if (z10) {
            this.A = null;
            this.B = null;
            this.f60501y = true;
            this.D = true;
        }
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void sampleData(io.bidmachine.media3.common.util.v vVar, int i10) {
        super.sampleData(vVar, i10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public final int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException {
        return this.f60477a.sampleData(fVar, i10, z10);
    }

    @Deprecated
    public static SampleQueue createWithDrm(c8.b bVar, Looper looper, io.bidmachine.media3.exoplayer.drm.q qVar, p.a aVar) {
        qVar.setPlayer(looper, b2.f82171d);
        return new SampleQueue(bVar, (io.bidmachine.media3.exoplayer.drm.q) Assertions.checkNotNull(qVar), (p.a) Assertions.checkNotNull(aVar));
    }

    @Override // io.bidmachine.media3.extractor.k
    public final void sampleData(io.bidmachine.media3.common.util.v vVar, int i10, int i11) {
        this.f60477a.sampleData(vVar, i10);
    }

    public final synchronized boolean seekTo(long j10, boolean z10) {
        int iJ;
        try {
            t();
            int iL = l(this.f60495s);
            if (m() && j10 >= this.f60490n[iL] && (j10 <= this.f60498v || z10)) {
                if (this.D) {
                    iJ = i(iL, this.f60492p - this.f60495s, j10, z10);
                } else {
                    iJ = j(iL, this.f60492p - this.f60495s, j10, true);
                }
                if (iJ == -1) {
                    return false;
                }
                this.f60496t = j10;
                this.f60495s += iJ;
                return true;
            }
            return false;
        } finally {
        }
    }
}
