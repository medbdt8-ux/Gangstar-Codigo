package com.google.android.exoplayer2.source;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import i2.u1;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class SampleQueue implements com.google.android.exoplayer2.extractor.h {
    private Format A;
    private Format B;
    private int C;
    private boolean D;
    private boolean E;
    private long F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f23629a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DrmSessionManager f23632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p.a f23633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f23634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Format f23635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DrmSession f23636h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f23644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f23645q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f23646r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f23647s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f23651w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f23654z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f23630b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23637i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f23638j = new int[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f23639k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f23642n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f23641m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f23640l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h.a[] f23643o = new h.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0 f23631c = new x0(new com.google.android.exoplayer2.util.d() { // from class: com.google.android.exoplayer2.source.p0
        @Override // com.google.android.exoplayer2.util.d
        public final void accept(Object obj) {
            SampleQueue.o((SampleQueue.c) obj);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f23648t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f23649u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f23650v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f23653y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f23652x = true;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f23656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h.a f23657c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f23658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DrmSessionManager.b f23659b;

        private c(Format format, DrmSessionManager.b bVar) {
            this.f23658a = format;
            this.f23659b = bVar;
        }
    }

    public interface d {
        void onUpstreamFormatChanged(Format format);
    }

    protected SampleQueue(f3.b bVar, DrmSessionManager drmSessionManager, p.a aVar) {
        this.f23632d = drmSessionManager;
        this.f23633e = aVar;
        this.f23629a = new o0(bVar);
    }

    private synchronized boolean b(long j10) {
        if (this.f23644p == 0) {
            return j10 > this.f23649u;
        }
        if (getLargestReadTimestampUs() >= j10) {
            return false;
        }
        h(this.f23645q + d(j10));
        return true;
    }

    private synchronized void c(long j10, int i10, long j11, int i11, h.a aVar) {
        try {
            int i12 = this.f23644p;
            if (i12 > 0) {
                int iL = l(i12 - 1);
                Assertions.checkArgument(this.f23639k[iL] + ((long) this.f23640l[iL]) <= j11);
            }
            this.f23651w = (536870912 & i10) != 0;
            this.f23650v = Math.max(this.f23650v, j10);
            int iL2 = l(this.f23644p);
            this.f23642n[iL2] = j10;
            this.f23639k[iL2] = j11;
            this.f23640l[iL2] = i11;
            this.f23641m[iL2] = i10;
            this.f23643o[iL2] = aVar;
            this.f23638j[iL2] = this.C;
            if (this.f23631c.isEmpty() || !((c) this.f23631c.getEndValue()).f23658a.equals(this.B)) {
                DrmSessionManager drmSessionManager = this.f23632d;
                this.f23631c.appendSpan(getWriteIndex(), new c((Format) Assertions.checkNotNull(this.B), drmSessionManager != null ? drmSessionManager.preacquireSession(this.f23633e, this.B) : DrmSessionManager.b.f21868a));
            }
            int i13 = this.f23644p + 1;
            this.f23644p = i13;
            int i14 = this.f23637i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                int[] iArr = new int[i15];
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                int[] iArr2 = new int[i15];
                int[] iArr3 = new int[i15];
                h.a[] aVarArr = new h.a[i15];
                int i16 = this.f23646r;
                int i17 = i14 - i16;
                System.arraycopy(this.f23639k, i16, jArr, 0, i17);
                System.arraycopy(this.f23642n, this.f23646r, jArr2, 0, i17);
                System.arraycopy(this.f23641m, this.f23646r, iArr2, 0, i17);
                System.arraycopy(this.f23640l, this.f23646r, iArr3, 0, i17);
                System.arraycopy(this.f23643o, this.f23646r, aVarArr, 0, i17);
                System.arraycopy(this.f23638j, this.f23646r, iArr, 0, i17);
                int i18 = this.f23646r;
                System.arraycopy(this.f23639k, 0, jArr, i17, i18);
                System.arraycopy(this.f23642n, 0, jArr2, i17, i18);
                System.arraycopy(this.f23641m, 0, iArr2, i17, i18);
                System.arraycopy(this.f23640l, 0, iArr3, i17, i18);
                System.arraycopy(this.f23643o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f23638j, 0, iArr, i17, i18);
                this.f23639k = jArr;
                this.f23642n = jArr2;
                this.f23641m = iArr2;
                this.f23640l = iArr3;
                this.f23643o = aVarArr;
                this.f23638j = iArr;
                this.f23646r = 0;
                this.f23637i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static SampleQueue createWithDrm(f3.b bVar, DrmSessionManager drmSessionManager, p.a aVar) {
        return new SampleQueue(bVar, (DrmSessionManager) Assertions.checkNotNull(drmSessionManager), (p.a) Assertions.checkNotNull(aVar));
    }

    public static SampleQueue createWithoutDrm(f3.b bVar) {
        return new SampleQueue(bVar, null, null);
    }

    private int d(long j10) {
        int i10 = this.f23644p;
        int iL = l(i10 - 1);
        while (i10 > this.f23647s && this.f23642n[iL] >= j10) {
            i10--;
            iL--;
            if (iL == -1) {
                iL = this.f23637i - 1;
            }
        }
        return i10;
    }

    private synchronized long e(long j10, boolean z10, boolean z11) {
        int i10;
        try {
            int i11 = this.f23644p;
            if (i11 != 0) {
                long[] jArr = this.f23642n;
                int i12 = this.f23646r;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f23647s) != i11) {
                        i11 = i10 + 1;
                    }
                    int i13 = i(i12, i11, j10, z10);
                    if (i13 == -1) {
                        return -1L;
                    }
                    return g(i13);
                }
            }
            return -1L;
        } finally {
        }
    }

    private synchronized long f() {
        int i10 = this.f23644p;
        if (i10 == 0) {
            return -1L;
        }
        return g(i10);
    }

    private long g(int i10) {
        this.f23649u = Math.max(this.f23649u, k(i10));
        this.f23644p -= i10;
        int i11 = this.f23645q + i10;
        this.f23645q = i11;
        int i12 = this.f23646r + i10;
        this.f23646r = i12;
        int i13 = this.f23637i;
        if (i12 >= i13) {
            this.f23646r = i12 - i13;
        }
        int i14 = this.f23647s - i10;
        this.f23647s = i14;
        if (i14 < 0) {
            this.f23647s = 0;
        }
        this.f23631c.discardTo(i11);
        if (this.f23644p != 0) {
            return this.f23639k[this.f23646r];
        }
        int i15 = this.f23646r;
        if (i15 == 0) {
            i15 = this.f23637i;
        }
        int i16 = i15 - 1;
        return this.f23639k[i16] + ((long) this.f23640l[i16]);
    }

    private long h(int i10) {
        int writeIndex = getWriteIndex() - i10;
        boolean z10 = false;
        Assertions.checkArgument(writeIndex >= 0 && writeIndex <= this.f23644p - this.f23647s);
        int i11 = this.f23644p - writeIndex;
        this.f23644p = i11;
        this.f23650v = Math.max(this.f23649u, k(i11));
        if (writeIndex == 0 && this.f23651w) {
            z10 = true;
        }
        this.f23651w = z10;
        this.f23631c.discardFrom(i10);
        int i12 = this.f23644p;
        if (i12 == 0) {
            return 0L;
        }
        int iL = l(i12 - 1);
        return this.f23639k[iL] + ((long) this.f23640l[iL]);
    }

    private int i(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f23642n[i10];
            if (j11 > j10) {
                return i12;
            }
            if (!z10 || (this.f23641m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f23637i) {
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
            jMax = Math.max(jMax, this.f23642n[iL]);
            if ((this.f23641m[iL] & 1) != 0) {
                break;
            }
            iL--;
            if (iL == -1) {
                iL = this.f23637i - 1;
            }
        }
        return jMax;
    }

    private int l(int i10) {
        int i11 = this.f23646r + i10;
        int i12 = this.f23637i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean m() {
        return this.f23647s != this.f23644p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(c cVar) {
        cVar.f23659b.release();
    }

    private boolean p(int i10) {
        DrmSession drmSession = this.f23636h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f23641m[i10] & 1073741824) == 0 && this.f23636h.playClearSamplesWithoutKeys());
    }

    private void q(Format format, d2 d2Var) {
        Format format2 = this.f23635g;
        boolean z10 = format2 == null;
        DrmInitData drmInitData = z10 ? null : format2.f21101p;
        this.f23635g = format;
        DrmInitData drmInitData2 = format.f21101p;
        DrmSessionManager drmSessionManager = this.f23632d;
        d2Var.f21762b = drmSessionManager != null ? format.copyWithCryptoType(drmSessionManager.getCryptoType(format)) : format;
        d2Var.f21761a = this.f23636h;
        if (this.f23632d == null) {
            return;
        }
        if (z10 || !Util.areEqual(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f23636h;
            DrmSession drmSessionAcquireSession = this.f23632d.acquireSession(this.f23633e, format);
            this.f23636h = drmSessionAcquireSession;
            d2Var.f21761a = drmSessionAcquireSession;
            if (drmSession != null) {
                drmSession.release(this.f23633e);
            }
        }
    }

    private synchronized int r(d2 d2Var, DecoderInputBuffer decoderInputBuffer, boolean z10, boolean z11, b bVar) {
        try {
            decoderInputBuffer.f21779e = false;
            if (!m()) {
                if (!z11 && !this.f23651w) {
                    Format format = this.B;
                    if (format == null || (!z10 && format == this.f23635g)) {
                        return -3;
                    }
                    q((Format) Assertions.checkNotNull(format), d2Var);
                    return -5;
                }
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            Format format2 = ((c) this.f23631c.get(getReadIndex())).f23658a;
            if (!z10 && format2 == this.f23635g) {
                int iL = l(this.f23647s);
                if (!p(iL)) {
                    decoderInputBuffer.f21779e = true;
                    return -3;
                }
                decoderInputBuffer.setFlags(this.f23641m[iL]);
                long j10 = this.f23642n[iL];
                decoderInputBuffer.f21780f = j10;
                if (j10 < this.f23648t) {
                    decoderInputBuffer.addFlag(Integer.MIN_VALUE);
                }
                bVar.f23655a = this.f23640l[iL];
                bVar.f23656b = this.f23639k[iL];
                bVar.f23657c = this.f23643o[iL];
                return -4;
            }
            q(format2, d2Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void s() {
        DrmSession drmSession = this.f23636h;
        if (drmSession != null) {
            drmSession.release(this.f23633e);
            this.f23636h = null;
            this.f23635g = null;
        }
    }

    private synchronized void t() {
        this.f23647s = 0;
        this.f23629a.rewind();
    }

    private synchronized boolean u(Format format) {
        try {
            this.f23653y = false;
            if (Util.areEqual(format, this.B)) {
                return false;
            }
            if (this.f23631c.isEmpty() || !((c) this.f23631c.getEndValue()).f23658a.equals(format)) {
                this.B = format;
            } else {
                this.B = ((c) this.f23631c.getEndValue()).f23658a;
            }
            Format format2 = this.B;
            this.D = MimeTypes.allSamplesAreSyncSamples(format2.f21098m, format2.f21095j);
            this.E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long discardSampleMetadataToRead() {
        int i10 = this.f23647s;
        if (i10 == 0) {
            return -1L;
        }
        return g(i10);
    }

    public final void discardTo(long j10, boolean z10, boolean z11) {
        this.f23629a.discardDownstreamTo(e(j10, z10, z11));
    }

    public final void discardToEnd() {
        this.f23629a.discardDownstreamTo(f());
    }

    public final void discardToRead() {
        this.f23629a.discardDownstreamTo(discardSampleMetadataToRead());
    }

    public final void discardUpstreamFrom(long j10) {
        if (this.f23644p == 0) {
            return;
        }
        Assertions.checkArgument(j10 > getLargestReadTimestampUs());
        discardUpstreamSamples(this.f23645q + d(j10));
    }

    public final void discardUpstreamSamples(int i10) {
        this.f23629a.discardUpstreamSampleBytes(h(i10));
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public final void format(Format format) {
        Format formatJ = j(format);
        this.f23654z = false;
        this.A = format;
        boolean zU = u(formatJ);
        d dVar = this.f23634f;
        if (dVar == null || !zU) {
            return;
        }
        dVar.onUpstreamFormatChanged(formatJ);
    }

    public final int getFirstIndex() {
        return this.f23645q;
    }

    public final synchronized long getFirstTimestampUs() {
        return this.f23644p == 0 ? Long.MIN_VALUE : this.f23642n[this.f23646r];
    }

    public final synchronized long getLargestQueuedTimestampUs() {
        return this.f23650v;
    }

    public final synchronized long getLargestReadTimestampUs() {
        return Math.max(this.f23649u, k(this.f23647s));
    }

    public final int getReadIndex() {
        return this.f23645q + this.f23647s;
    }

    public final synchronized int getSkipCount(long j10, boolean z10) {
        int iL = l(this.f23647s);
        if (m() && j10 >= this.f23642n[iL]) {
            if (j10 > this.f23650v && z10) {
                return this.f23644p - this.f23647s;
            }
            int i10 = i(iL, this.f23644p - this.f23647s, j10, true);
            if (i10 == -1) {
                return 0;
            }
            return i10;
        }
        return 0;
    }

    @Nullable
    public final synchronized Format getUpstreamFormat() {
        return this.f23653y ? null : this.B;
    }

    public final int getWriteIndex() {
        return this.f23645q + this.f23644p;
    }

    public final synchronized boolean isLastSampleQueued() {
        return this.f23651w;
    }

    @CallSuper
    public synchronized boolean isReady(boolean z10) {
        Format format;
        boolean z11 = true;
        if (m()) {
            if (((c) this.f23631c.get(getReadIndex())).f23658a != this.f23635g) {
                return true;
            }
            return p(l(this.f23647s));
        }
        if (!z10 && !this.f23651w && ((format = this.B) == null || format == this.f23635g)) {
            z11 = false;
        }
        return z11;
    }

    protected Format j(Format format) {
        return (this.F == 0 || format.f21102q == Long.MAX_VALUE) ? format : format.buildUpon().setSubsampleOffsetUs(format.f21102q + this.F).build();
    }

    @CallSuper
    public void maybeThrowError() throws IOException {
        DrmSession drmSession = this.f23636h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.checkNotNull(this.f23636h.getError()));
        }
    }

    protected final void n() {
        this.f23654z = true;
    }

    public final synchronized int peekSourceId() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return m() ? this.f23638j[l(this.f23647s)] : this.C;
    }

    @CallSuper
    public void preRelease() {
        discardToEnd();
        s();
    }

    @CallSuper
    public int read(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        int iR = r(d2Var, decoderInputBuffer, (i10 & 2) != 0, z10, this.f23630b);
        if (iR == -4 && !decoderInputBuffer.isEndOfStream()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f23629a.peekToBuffer(decoderInputBuffer, this.f23630b);
                } else {
                    this.f23629a.readToBuffer(decoderInputBuffer, this.f23630b);
                }
            }
            if (!z11) {
                this.f23647s++;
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

    @Override // com.google.android.exoplayer2.extractor.h
    public /* bridge */ /* synthetic */ int sampleData(f3.d dVar, int i10, boolean z10) throws IOException {
        return super.sampleData(dVar, i10, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // com.google.android.exoplayer2.extractor.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sampleMetadata(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable com.google.android.exoplayer2.extractor.h.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f23654z
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.Format r0 = r8.A
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkStateNotNull(r0)
            com.google.android.exoplayer2.Format r0 = (com.google.android.exoplayer2.Format) r0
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
            boolean r4 = r8.f23652x
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f23652x = r1
        L22:
            long r4 = r8.F
            long r4 = r4 + r12
            boolean r6 = r8.D
            if (r6 == 0) goto L54
            long r6 = r8.f23648t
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
            com.google.android.exoplayer2.Format r6 = r8.B
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            com.google.android.exoplayer2.util.Log.w(r6, r0)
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
            com.google.android.exoplayer2.source.o0 r0 = r8.f23629a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.SampleQueue.sampleMetadata(long, int, int, int, com.google.android.exoplayer2.extractor.h$a):void");
    }

    public final synchronized boolean seekTo(int i10) {
        t();
        int i11 = this.f23645q;
        if (i10 >= i11 && i10 <= this.f23644p + i11) {
            this.f23648t = Long.MIN_VALUE;
            this.f23647s = i10 - i11;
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
        this.f23648t = j10;
    }

    public final void setUpstreamFormatChangeListener(@Nullable d dVar) {
        this.f23634f = dVar;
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
            int r0 = r2.f23647s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f23644p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f23647s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f23647s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.SampleQueue.skip(int):void");
    }

    public final void sourceId(int i10) {
        this.C = i10;
    }

    public final void splice() {
        this.G = true;
    }

    @CallSuper
    public void reset(boolean z10) {
        this.f23629a.reset();
        this.f23644p = 0;
        this.f23645q = 0;
        this.f23646r = 0;
        this.f23647s = 0;
        this.f23652x = true;
        this.f23648t = Long.MIN_VALUE;
        this.f23649u = Long.MIN_VALUE;
        this.f23650v = Long.MIN_VALUE;
        this.f23651w = false;
        this.f23631c.clear();
        if (z10) {
            this.A = null;
            this.B = null;
            this.f23653y = true;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public /* bridge */ /* synthetic */ void sampleData(com.google.android.exoplayer2.util.q qVar, int i10) {
        super.sampleData(qVar, i10);
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public final int sampleData(f3.d dVar, int i10, boolean z10, int i11) throws IOException {
        return this.f23629a.sampleData(dVar, i10, z10);
    }

    @Deprecated
    public static SampleQueue createWithDrm(f3.b bVar, Looper looper, DrmSessionManager drmSessionManager, p.a aVar) {
        drmSessionManager.setPlayer(looper, u1.f55202b);
        return new SampleQueue(bVar, (DrmSessionManager) Assertions.checkNotNull(drmSessionManager), (p.a) Assertions.checkNotNull(aVar));
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public final void sampleData(com.google.android.exoplayer2.util.q qVar, int i10, int i11) {
        this.f23629a.sampleData(qVar, i10);
    }

    public final synchronized boolean seekTo(long j10, boolean z10) {
        t();
        int iL = l(this.f23647s);
        if (m() && j10 >= this.f23642n[iL] && (j10 <= this.f23650v || z10)) {
            int i10 = i(iL, this.f23644p - this.f23647s, j10, true);
            if (i10 == -1) {
                return false;
            }
            this.f23648t = j10;
            this.f23647s += i10;
            return true;
        }
        return false;
    }
}
