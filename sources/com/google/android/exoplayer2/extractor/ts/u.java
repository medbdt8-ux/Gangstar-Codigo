package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Format f22814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimestampAdjuster f22815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22816c;

    public u(String str) {
        this.f22814a = new Format.b().setSampleMimeType(str).build();
    }

    private void a() {
        Assertions.checkStateNotNull(this.f22815b);
        Util.castNonNull(this.f22816c);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        a();
        long lastAdjustedTimestampUs = this.f22815b.getLastAdjustedTimestampUs();
        long timestampOffsetUs = this.f22815b.getTimestampOffsetUs();
        if (lastAdjustedTimestampUs == -9223372036854775807L || timestampOffsetUs == -9223372036854775807L) {
            return;
        }
        Format format = this.f22814a;
        if (timestampOffsetUs != format.f21102q) {
            Format formatBuild = format.buildUpon().setSubsampleOffsetUs(timestampOffsetUs).build();
            this.f22814a = formatBuild;
            this.f22816c.format(formatBuild);
        }
        int iBytesLeft = qVar.bytesLeft();
        this.f22816c.sampleData(qVar, iBytesLeft);
        this.f22816c.sampleMetadata(lastAdjustedTimestampUs, 1, iBytesLeft, 0, null);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.z
    public void init(TimestampAdjuster timestampAdjuster, l2.h hVar, g0.d dVar) {
        this.f22815b = timestampAdjuster;
        dVar.generateNewId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 5);
        this.f22816c = hVarTrack;
        hVarTrack.format(this.f22814a);
    }
}
