package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import c8.c;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes9.dex */
public interface i0 extends z.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f60624b = new a();

    class a implements i0 {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public z createMediaSource(MediaItem mediaItem) {
            throw new UnsupportedOperationException();
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        @Deprecated
        public /* bridge */ /* synthetic */ z.a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return super.experimentalParseSubtitlesDuringExtraction(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return super.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public int[] getSupportedTypes() {
            throw new UnsupportedOperationException();
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setCmcdConfigurationFactory(c.a aVar) {
            return super.setCmcdConfigurationFactory(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public i0 setDrmSessionManagerProvider(@Nullable io.bidmachine.media3.exoplayer.drm.s sVar) {
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public i0 setLoadErrorHandlingPolicy(@Nullable io.bidmachine.media3.exoplayer.upstream.d dVar) {
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return super.setSubtitleParserFactory(aVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* synthetic */ z createMediaSource(MediaItem mediaItem);

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    @Deprecated
    /* bridge */ /* synthetic */ default z.a experimentalParseSubtitlesDuringExtraction(boolean z10) {
        return super.experimentalParseSubtitlesDuringExtraction(z10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* bridge */ /* synthetic */ default z.a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        return super.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* synthetic */ int[] getSupportedTypes();

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* bridge */ /* synthetic */ default z.a setCmcdConfigurationFactory(c.a aVar) {
        return super.setCmcdConfigurationFactory(aVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* synthetic */ z.a setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar);

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* synthetic */ z.a setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar);

    @Override // io.bidmachine.media3.exoplayer.source.z.a
    /* bridge */ /* synthetic */ default z.a setSubtitleParserFactory(SubtitleParser.a aVar) {
        return super.setSubtitleParserFactory(aVar);
    }
}
