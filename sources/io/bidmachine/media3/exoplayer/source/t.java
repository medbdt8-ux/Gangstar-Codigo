package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import c8.c;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class t extends io.bidmachine.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f60758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaItem f60759i;

    public static final class b implements z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f60760c;

        public b(long j10, r rVar) {
            this.f60760c = j10;
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        @Deprecated
        public /* bridge */ /* synthetic */ z.a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return super.experimentalParseSubtitlesDuringExtraction(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return super.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setCmcdConfigurationFactory(c.a aVar) {
            return super.setCmcdConfigurationFactory(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public z.a setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar) {
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public z.a setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return super.setSubtitleParserFactory(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.source.z.a
        public t createMediaSource(MediaItem mediaItem) {
            return new t(mediaItem, this.f60760c, null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        MediaItem.LocalConfiguration localConfiguration2 = (MediaItem.LocalConfiguration) Assertions.checkNotNull(getMediaItem().f57363b);
        if (localConfiguration != null && localConfiguration.f57446a.equals(localConfiguration2.f57446a) && Objects.equals(localConfiguration.f57447b, localConfiguration2.f57447b)) {
            long j10 = localConfiguration.f57455j;
            if (j10 == -9223372036854775807L || Util.msToUs(j10) == this.f60758h) {
                return true;
            }
        }
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        MediaItem mediaItem = getMediaItem();
        Assertions.checkNotNull(mediaItem.f57363b);
        Assertions.checkNotNull(mediaItem.f57363b.f57447b, "Externally loaded mediaItems require a MIME type.");
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        return new s(localConfiguration.f57446a, localConfiguration.f57447b, null);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized MediaItem getMediaItem() {
        return this.f60759i;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        j(new z0(this.f60758h, true, false, false, (Object) null, getMediaItem()));
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        ((s) yVar).releasePeriod();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized void updateMediaItem(MediaItem mediaItem) {
        this.f60759i = mediaItem;
    }

    private t(MediaItem mediaItem, long j10, r rVar) {
        this.f60759i = mediaItem;
        this.f60758h = j10;
    }
}
