package io.bidmachine.media3.exoplayer.hls;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e8.n f59556f = new e8.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e8.e f59557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Format f59558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimestampAdjuster f59559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SubtitleParser.a f59560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f59561e;

    public b(e8.e eVar, Format format, TimestampAdjuster timestampAdjuster) {
        this(eVar, format, timestampAdjuster, SubtitleParser.a.f62169a, false);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public void init(e8.g gVar) {
        this.f59557a.init(gVar);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public boolean isPackedAudioExtractor() {
        e8.e underlyingImplementation = this.f59557a.getUnderlyingImplementation();
        return (underlyingImplementation instanceof io.bidmachine.media3.extractor.ts.h) || (underlyingImplementation instanceof io.bidmachine.media3.extractor.ts.b) || (underlyingImplementation instanceof io.bidmachine.media3.extractor.ts.e) || (underlyingImplementation instanceof io.bidmachine.media3.extractor.mp3.e);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public boolean isReusable() {
        e8.e underlyingImplementation = this.f59557a.getUnderlyingImplementation();
        return (underlyingImplementation instanceof TsExtractor) || (underlyingImplementation instanceof FragmentedMp4Extractor);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public void onTruncatedSegmentParsed() {
        this.f59557a.seek(0L, 0L);
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public boolean read(e8.f fVar) throws IOException {
        return this.f59557a.read(fVar, f59556f) == 0;
    }

    @Override // io.bidmachine.media3.exoplayer.hls.i
    public i recreate() {
        e8.e eVar;
        Assertions.checkState(!isReusable());
        Assertions.checkState(this.f59557a.getUnderlyingImplementation() == this.f59557a, "Can't recreate wrapped extractors. Outer type: " + this.f59557a.getClass());
        e8.e eVar2 = this.f59557a;
        if (eVar2 instanceof t) {
            eVar = new t(this.f59558b.f57298d, this.f59559c, this.f59560d, this.f59561e);
        } else if (eVar2 instanceof io.bidmachine.media3.extractor.ts.h) {
            eVar = new io.bidmachine.media3.extractor.ts.h();
        } else if (eVar2 instanceof io.bidmachine.media3.extractor.ts.b) {
            eVar = new io.bidmachine.media3.extractor.ts.b();
        } else if (eVar2 instanceof io.bidmachine.media3.extractor.ts.e) {
            eVar = new io.bidmachine.media3.extractor.ts.e();
        } else {
            if (!(eVar2 instanceof io.bidmachine.media3.extractor.mp3.e)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f59557a.getClass().getSimpleName());
            }
            eVar = new io.bidmachine.media3.extractor.mp3.e();
        }
        return new b(eVar, this.f59558b, this.f59559c, this.f59560d, this.f59561e);
    }

    b(e8.e eVar, Format format, TimestampAdjuster timestampAdjuster, SubtitleParser.a aVar, boolean z10) {
        this.f59557a = eVar;
        this.f59558b = format;
        this.f59559c = timestampAdjuster;
        this.f59560d = aVar;
        this.f59561e = z10;
    }
}
