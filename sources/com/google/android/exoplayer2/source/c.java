package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.source.ClippingMediaSource;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements u, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f23701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.a f23702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f23703c = new a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f23704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f23705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f23706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ClippingMediaSource.IllegalClippingException f23707h;

    private final class a implements q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0 f23708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23709b;

        public a(q0 q0Var) {
            this.f23708a = q0Var;
        }

        public void clearSentEos() {
            this.f23709b = false;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public boolean isReady() {
            return !c.this.b() && this.f23708a.isReady();
        }

        @Override // com.google.android.exoplayer2.source.q0
        public void maybeThrowError() throws IOException {
            this.f23708a.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int readData(d2 d2Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (c.this.b()) {
                return -3;
            }
            if (this.f23709b) {
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            int data = this.f23708a.readData(d2Var, decoderInputBuffer, i10);
            if (data == -5) {
                Format format = (Format) Assertions.checkNotNull(d2Var.f21762b);
                int i11 = format.C;
                if (i11 != 0 || format.D != 0) {
                    c cVar = c.this;
                    if (cVar.f23705f != 0) {
                        i11 = 0;
                    }
                    d2Var.f21762b = format.buildUpon().setEncoderDelay(i11).setEncoderPadding(cVar.f23706g == Long.MIN_VALUE ? format.D : 0).build();
                }
                return -5;
            }
            c cVar2 = c.this;
            long j10 = cVar2.f23706g;
            if (j10 == Long.MIN_VALUE || ((data != -4 || decoderInputBuffer.f21780f < j10) && !(data == -3 && cVar2.getBufferedPositionUs() == Long.MIN_VALUE && !decoderInputBuffer.f21779e))) {
                return data;
            }
            decoderInputBuffer.clear();
            decoderInputBuffer.setFlags(4);
            this.f23709b = true;
            return -4;
        }

        @Override // com.google.android.exoplayer2.source.q0
        public int skipData(long j10) {
            if (c.this.b()) {
                return -3;
            }
            return this.f23708a.skipData(j10);
        }
    }

    public c(u uVar, boolean z10, long j10, long j11) {
        this.f23701a = uVar;
        this.f23704e = z10 ? j10 : -9223372036854775807L;
        this.f23705f = j10;
        this.f23706g = j11;
    }

    private k3 a(long j10, k3 k3Var) {
        long jConstrainValue = Util.constrainValue(k3Var.f22984a, 0L, j10 - this.f23705f);
        long j11 = k3Var.f22985b;
        long j12 = this.f23706g;
        long jConstrainValue2 = Util.constrainValue(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jConstrainValue == k3Var.f22984a && jConstrainValue2 == k3Var.f22985b) ? k3Var : new k3(jConstrainValue, jConstrainValue2);
    }

    private static boolean c(long j10, com.google.android.exoplayer2.trackselection.q[] qVarArr) {
        if (j10 != 0) {
            for (com.google.android.exoplayer2.trackselection.q qVar : qVarArr) {
                if (qVar != null) {
                    Format selectedFormat = qVar.getSelectedFormat();
                    if (!MimeTypes.allSamplesAreSyncSamples(selectedFormat.f21098m, selectedFormat.f21095j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean b() {
        return this.f23704e != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        return this.f23701a.continueLoading(j10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public void discardBuffer(long j10, boolean z10) {
        this.f23701a.discardBuffer(j10, z10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
        long j11 = this.f23705f;
        if (j10 == j11) {
            return j11;
        }
        return this.f23701a.getAdjustedSeekPositionUs(j10, a(j10, k3Var));
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f23701a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j10 = this.f23706g;
            if (j10 == Long.MIN_VALUE || bufferedPositionUs < j10) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f23701a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j10 = this.f23706g;
            if (j10 == Long.MIN_VALUE || nextLoadPositionUs < j10) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.u
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // com.google.android.exoplayer2.source.u
    public b1 getTrackGroups() {
        return this.f23701a.getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        return this.f23701a.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.u
    public void maybeThrowPrepareError() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f23707h;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f23701a.maybeThrowPrepareError();
    }

    @Override // com.google.android.exoplayer2.source.u.a
    public void onPrepared(u uVar) {
        if (this.f23707h != null) {
            return;
        }
        ((u.a) Assertions.checkNotNull(this.f23702b)).onPrepared(this);
    }

    @Override // com.google.android.exoplayer2.source.u
    public void prepare(u.a aVar, long j10) {
        this.f23702b = aVar;
        this.f23701a.prepare(this, j10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long readDiscontinuity() {
        if (b()) {
            long j10 = this.f23704e;
            this.f23704e = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j10;
        }
        long discontinuity2 = this.f23701a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        Assertions.checkState(discontinuity2 >= this.f23705f);
        long j11 = this.f23706g;
        Assertions.checkState(j11 == Long.MIN_VALUE || discontinuity2 <= j11);
        return discontinuity2;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public void reevaluateBuffer(long j10) {
        this.f23701a.reevaluateBuffer(j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // com.google.android.exoplayer2.source.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f23704e = r0
            com.google.android.exoplayer2.source.c$a[] r0 = r5.f23703c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.clearSentEos()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.u r0 = r5.f23701a
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f23705f
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.f23706g
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.c.seekToUs(long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // com.google.android.exoplayer2.source.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long selectTracks(com.google.android.exoplayer2.trackselection.q[] r13, boolean[] r14, com.google.android.exoplayer2.source.q0[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.c$a[] r2 = new com.google.android.exoplayer2.source.c.a[r2]
            r0.f23703c = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.q0[] r9 = new com.google.android.exoplayer2.source.q0[r2]
            r10 = 0
            r2 = r10
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.source.c$a[] r3 = r0.f23703c
            r4 = r1[r2]
            com.google.android.exoplayer2.source.c$a r4 = (com.google.android.exoplayer2.source.c.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            com.google.android.exoplayer2.source.q0 r11 = r4.f23708a
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.google.android.exoplayer2.source.u r2 = r0.f23701a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.selectTracks(r3, r4, r5, r6, r7)
            boolean r4 = r12.b()
            if (r4 == 0) goto L43
            long r4 = r0.f23705f
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = c(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.f23704e = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.f23705f
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L61
            long r4 = r0.f23706g
            r6 = -9223372036854775808
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L63
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 > 0) goto L61
            goto L63
        L61:
            r4 = r10
            goto L64
        L63:
            r4 = 1
        L64:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L8d
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.google.android.exoplayer2.source.c$a[] r4 = r0.f23703c
            r4[r10] = r11
            goto L84
        L73:
            com.google.android.exoplayer2.source.c$a[] r5 = r0.f23703c
            r6 = r5[r10]
            if (r6 == 0) goto L7d
            com.google.android.exoplayer2.source.q0 r6 = r6.f23708a
            if (r6 == r4) goto L84
        L7d:
            com.google.android.exoplayer2.source.c$a r6 = new com.google.android.exoplayer2.source.c$a
            r6.<init>(r4)
            r5[r10] = r6
        L84:
            com.google.android.exoplayer2.source.c$a[] r4 = r0.f23703c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.c.selectTracks(com.google.android.exoplayer2.trackselection.q[], boolean[], com.google.android.exoplayer2.source.q0[], boolean[], long):long");
    }

    public void setClippingError(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f23707h = illegalClippingException;
    }

    public void updateClipping(long j10, long j11) {
        this.f23705f = j10;
        this.f23706g = j11;
    }

    @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
    public void onContinueLoadingRequested(u uVar) {
        ((u.a) Assertions.checkNotNull(this.f23702b)).onContinueLoadingRequested(this);
    }
}
