package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.r;
import io.bidmachine.media3.exoplayer.source.y;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
final class s implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f60749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TrackGroupArray f60750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f60751c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f60752e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f60753f = new AtomicReference();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.common.util.concurrent.k0 f60754g;

    private final class a implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f60755a = 0;

        public a() {
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public boolean isReady() {
            return s.this.f60752e.get();
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public void maybeThrowError() throws IOException {
            Throwable th = (Throwable) s.this.f60753f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int i11 = this.f60755a;
            if (i11 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                i3Var.f59870b = s.this.f60750b.get(0).getFormat(0);
                this.f60755a = 1;
                return -5;
            }
            if (!s.this.f60752e.get()) {
                return -3;
            }
            int length = s.this.f60751c.length;
            decoderInputBuffer.addFlag(1);
            decoderInputBuffer.f58456g = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.ensureSpaceForWrite(length);
                decoderInputBuffer.f58454e.put(s.this.f60751c, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f60755a = 2;
            }
            return -4;
        }

        @Override // io.bidmachine.media3.exoplayer.source.w0
        public int skipData(long j10) {
            return 0;
        }
    }

    public s(Uri uri, String str, r rVar) {
        this.f60749a = uri;
        this.f60750b = new TrackGroupArray(new TrackGroup(new Format.b().setSampleMimeType(str).build()));
        this.f60751c = uri.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        return !this.f60752e.get();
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
        return this.f60752e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return this.f60752e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return this.f60750b;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return !this.f60752e.get();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        aVar.onPrepared(this);
        new r.a(this.f60749a);
        throw null;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
    }

    public void releasePeriod() {
        com.google.common.util.concurrent.k0 k0Var = this.f60754g;
        if (k0Var != null) {
            k0Var.cancel(false);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (w0VarArr[i10] != null && (tVarArr[i10] == null || !zArr[i10])) {
                w0VarArr[i10] = null;
            }
            if (w0VarArr[i10] == null && tVarArr[i10] != null) {
                w0VarArr[i10] = new a();
                zArr2[i10] = true;
            }
        }
        return j10;
    }
}
