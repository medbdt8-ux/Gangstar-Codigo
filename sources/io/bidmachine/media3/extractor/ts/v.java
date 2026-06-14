package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class v implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Format f62840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimestampAdjuster f62841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62842c;

    public v(String str, String str2) {
        this.f62840a = new Format.b().setContainerMimeType(str2).setSampleMimeType(str).build();
    }

    private void a() {
        Assertions.checkStateNotNull(this.f62841b);
        Util.castNonNull(this.f62842c);
    }

    @Override // io.bidmachine.media3.extractor.ts.a0
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        a();
        long lastAdjustedTimestampUs = this.f62841b.getLastAdjustedTimestampUs();
        long timestampOffsetUs = this.f62841b.getTimestampOffsetUs();
        if (lastAdjustedTimestampUs == -9223372036854775807L || timestampOffsetUs == -9223372036854775807L) {
            return;
        }
        Format format = this.f62840a;
        if (timestampOffsetUs != format.f57314t) {
            Format formatBuild = format.buildUpon().setSubsampleOffsetUs(timestampOffsetUs).build();
            this.f62840a = formatBuild;
            this.f62842c.format(formatBuild);
        }
        int iBytesLeft = vVar.bytesLeft();
        this.f62842c.sampleData(vVar, iBytesLeft);
        this.f62842c.sampleMetadata(lastAdjustedTimestampUs, 1, iBytesLeft, 0, null);
    }

    @Override // io.bidmachine.media3.extractor.ts.a0
    public void init(TimestampAdjuster timestampAdjuster, e8.g gVar, i0.d dVar) {
        this.f62841b = timestampAdjuster;
        dVar.generateNewId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 5);
        this.f62842c = kVarTrack;
        kVarTrack.format(this.f62840a);
    }
}
