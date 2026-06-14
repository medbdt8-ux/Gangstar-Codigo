package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.y;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class f1 implements y, y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f60607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f60608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y.a f60609c;

    private static final class a implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w0 f60610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f60611b;

        public a(w0 w0Var, long j10) {
            this.f60610a = w0Var;
            this.f60611b = j10;
        }

        public w0 getChildStream() {
            return this.f60610a;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return this.f60610a.isReady();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() throws IOException {
            this.f60610a.maybeThrowError();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int data = this.f60610a.readData(i3Var, decoderInputBuffer, i10);
            if (data == -4) {
                decoderInputBuffer.f58456g += this.f60611b;
            }
            return data;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            return this.f60610a.skipData(j10 - this.f60611b);
        }
    }

    public f1(y yVar, long j10) {
        this.f60607a = yVar;
        this.f60608b = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        return this.f60607a.continueLoading(l3Var.buildUpon().setPlaybackPositionUs(l3Var.f59956a - this.f60608b).build());
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        this.f60607a.discardBuffer(j10 - this.f60608b, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        return this.f60607a.getAdjustedSeekPositionUs(j10 - this.f60608b, o4Var) + this.f60608b;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f60607a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f60608b + bufferedPositionUs;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f60607a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f60608b + nextLoadPositionUs;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public List<StreamKey> getStreamKeys(List<io.bidmachine.media3.exoplayer.trackselection.t> list) {
        return this.f60607a.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return this.f60607a.getTrackGroups();
    }

    public y getWrappedMediaPeriod() {
        return this.f60607a;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f60607a.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        this.f60607a.maybeThrowPrepareError();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a
    public void onPrepared(y yVar) {
        ((y.a) Assertions.checkNotNull(this.f60609c)).onPrepared(this);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f60609c = aVar;
        this.f60607a.prepare(this, j10 - this.f60608b);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        long discontinuity = this.f60607a.readDiscontinuity();
        if (discontinuity == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f60608b + discontinuity;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        this.f60607a.reevaluateBuffer(j10 - this.f60608b);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        return this.f60607a.seekToUs(j10 - this.f60608b) + this.f60608b;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        w0[] w0VarArr2 = new w0[w0VarArr.length];
        int i10 = 0;
        while (true) {
            w0 childStream = null;
            if (i10 >= w0VarArr.length) {
                break;
            }
            a aVar = (a) w0VarArr[i10];
            if (aVar != null) {
                childStream = aVar.getChildStream();
            }
            w0VarArr2[i10] = childStream;
            i10++;
        }
        long jSelectTracks = this.f60607a.selectTracks(tVarArr, zArr, w0VarArr2, zArr2, j10 - this.f60608b);
        for (int i11 = 0; i11 < w0VarArr.length; i11++) {
            w0 w0Var = w0VarArr2[i11];
            if (w0Var == null) {
                w0VarArr[i11] = null;
            } else {
                w0 w0Var2 = w0VarArr[i11];
                if (w0Var2 == null || ((a) w0Var2).getChildStream() != w0Var) {
                    w0VarArr[i11] = new a(w0Var, this.f60608b);
                }
            }
        }
        return jSelectTracks + this.f60608b;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(y yVar) {
        ((y.a) Assertions.checkNotNull(this.f60609c)).onContinueLoadingRequested(this);
    }
}
