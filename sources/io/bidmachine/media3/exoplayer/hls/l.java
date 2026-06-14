package io.bidmachine.media3.exoplayer.hls;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.source.w0;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class l implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f59632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f59633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59634c = -1;

    public l(q qVar, int i10) {
        this.f59633b = qVar;
        this.f59632a = i10;
    }

    private boolean a() {
        int i10 = this.f59634c;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    public void bindSampleQueue() {
        Assertions.checkArgument(this.f59634c == -1);
        this.f59634c = this.f59633b.bindSampleQueueToSampleStream(this.f59632a);
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public boolean isReady() {
        return this.f59634c == -3 || (a() && this.f59633b.isReady(this.f59634c));
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public void maybeThrowError() throws IOException {
        int i10 = this.f59634c;
        if (i10 == -2) {
            throw new SampleQueueMappingException(this.f59633b.getTrackGroups().get(this.f59632a).getFormat(0).f57309o);
        }
        if (i10 == -1) {
            this.f59633b.maybeThrowError();
        } else if (i10 != -3) {
            this.f59633b.maybeThrowError(i10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int readData(i3 i3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        if (this.f59634c == -3) {
            decoderInputBuffer.addFlag(4);
            return -4;
        }
        if (a()) {
            return this.f59633b.readData(this.f59634c, i3Var, decoderInputBuffer, i10);
        }
        return -3;
    }

    @Override // io.bidmachine.media3.exoplayer.source.w0
    public int skipData(long j10) {
        if (a()) {
            return this.f59633b.skipData(this.f59634c, j10);
        }
        return 0;
    }

    public void unbindSampleQueue() {
        if (this.f59634c != -1) {
            this.f59633b.unbindSampleQueue(this.f59632a);
            this.f59634c = -1;
        }
    }
}
