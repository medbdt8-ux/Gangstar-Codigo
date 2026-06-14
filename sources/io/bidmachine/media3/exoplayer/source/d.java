package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.ClippingMediaSource;
import io.bidmachine.media3.exoplayer.source.y;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements y, y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f60574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y.a f60575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f60576c = new a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f60577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f60578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f60579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ClippingMediaSource.IllegalClippingException f60580h;

    private final class a implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w0 f60581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f60582b;

        public a(w0 w0Var) {
            this.f60581a = w0Var;
        }

        public void clearSentEos() {
            this.f60582b = false;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return !d.this.c() && this.f60581a.isReady();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() throws IOException {
            this.f60581a.maybeThrowError();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (d.this.c()) {
                return -3;
            }
            if (this.f60582b) {
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            long bufferedPositionUs = d.this.getBufferedPositionUs();
            int data = this.f60581a.readData(i3Var, decoderInputBuffer, i10);
            if (data == -5) {
                Format format = (Format) Assertions.checkNotNull(i3Var.f59870b);
                int i11 = format.H;
                if (i11 != 0 || format.I != 0) {
                    d dVar = d.this;
                    if (dVar.f60578f != 0) {
                        i11 = 0;
                    }
                    i3Var.f59870b = format.buildUpon().setEncoderDelay(i11).setEncoderPadding(dVar.f60579g == Long.MIN_VALUE ? format.I : 0).build();
                }
                return -5;
            }
            long j10 = d.this.f60579g;
            if (j10 == Long.MIN_VALUE || ((data != -4 || decoderInputBuffer.f58456g < j10) && !(data == -3 && bufferedPositionUs == Long.MIN_VALUE && !decoderInputBuffer.f58455f))) {
                return data;
            }
            decoderInputBuffer.clear();
            decoderInputBuffer.setFlags(4);
            this.f60582b = true;
            return -4;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            if (d.this.c()) {
                return -3;
            }
            return this.f60581a.skipData(j10);
        }
    }

    public d(y yVar, boolean z10, long j10, long j11) {
        this.f60574a = yVar;
        this.f60577e = z10 ? j10 : -9223372036854775807L;
        this.f60578f = j10;
        this.f60579g = j11;
    }

    private o4 a(long j10, o4 o4Var) {
        long jConstrainValue = Util.constrainValue(o4Var.f60164a, 0L, j10 - this.f60578f);
        long j11 = o4Var.f60165b;
        long j12 = this.f60579g;
        long jConstrainValue2 = Util.constrainValue(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jConstrainValue == o4Var.f60164a && jConstrainValue2 == o4Var.f60165b) ? o4Var : new o4(jConstrainValue, jConstrainValue2);
    }

    private static long b(long j10, long j11, long j12) {
        long jMax = Math.max(j10, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }

    private static boolean d(long j10, long j11, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        if (j10 < j11) {
            return true;
        }
        if (j10 != 0) {
            for (io.bidmachine.media3.exoplayer.trackselection.t tVar : tVarArr) {
                if (tVar != null) {
                    Format selectedFormat = tVar.getSelectedFormat();
                    if (!MimeTypes.allSamplesAreSyncSamples(selectedFormat.f57309o, selectedFormat.f57305k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean c() {
        return this.f60577e != -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        return this.f60574a.continueLoading(l3Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        this.f60574a.discardBuffer(j10, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        long j11 = this.f60578f;
        if (j10 == j11) {
            return j11;
        }
        return this.f60574a.getAdjustedSeekPositionUs(j10, a(j10, o4Var));
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f60574a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j10 = this.f60579g;
            if (j10 == Long.MIN_VALUE || bufferedPositionUs < j10) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f60574a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j10 = this.f60579g;
            if (j10 == Long.MIN_VALUE || nextLoadPositionUs < j10) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public List<StreamKey> getStreamKeys(List<io.bidmachine.media3.exoplayer.trackselection.t> list) {
        return this.f60574a.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return this.f60574a.getTrackGroups();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f60574a.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f60580h;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f60574a.maybeThrowPrepareError();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a
    public void onPrepared(y yVar) {
        if (this.f60580h != null) {
            return;
        }
        ((y.a) Assertions.checkNotNull(this.f60575b)).onPrepared(this);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f60575b = aVar;
        this.f60574a.prepare(this, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        if (c()) {
            long j10 = this.f60577e;
            this.f60577e = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j10;
        }
        long discontinuity2 = this.f60574a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return b(discontinuity2, this.f60578f, this.f60579g);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        this.f60574a.reevaluateBuffer(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        this.f60577e = -9223372036854775807L;
        for (a aVar : this.f60576c) {
            if (aVar != null) {
                aVar.clearSentEos();
            }
        }
        return b(this.f60574a.seekToUs(j10), this.f60578f, this.f60579g);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        this.f60576c = new a[w0VarArr.length];
        w0[] w0VarArr2 = new w0[w0VarArr.length];
        int i10 = 0;
        while (true) {
            w0 w0Var = null;
            if (i10 >= w0VarArr.length) {
                break;
            }
            a[] aVarArr = this.f60576c;
            a aVar = (a) w0VarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                w0Var = aVar.f60581a;
            }
            w0VarArr2[i10] = w0Var;
            i10++;
        }
        long jSelectTracks = this.f60574a.selectTracks(tVarArr, zArr, w0VarArr2, zArr2, j10);
        long jB = b(jSelectTracks, j10, this.f60579g);
        this.f60577e = (c() && d(jSelectTracks, j10, tVarArr)) ? jB : -9223372036854775807L;
        for (int i11 = 0; i11 < w0VarArr.length; i11++) {
            w0 w0Var2 = w0VarArr2[i11];
            if (w0Var2 == null) {
                this.f60576c[i11] = null;
            } else {
                a[] aVarArr2 = this.f60576c;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f60581a != w0Var2) {
                    aVarArr2[i11] = new a(w0Var2);
                }
            }
            w0VarArr[i11] = this.f60576c[i11];
        }
        return jB;
    }

    public void setClippingError(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f60580h = illegalClippingException;
    }

    public void updateClipping(long j10, long j11) {
        this.f60578f = j10;
        this.f60579g = j11;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(y yVar) {
        ((y.a) Assertions.checkNotNull(this.f60575b)).onContinueLoadingRequested(this);
    }
}
