package io.bidmachine.media3.exoplayer.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import c8.c;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface z {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f60800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f60801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f60803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f60804e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b copyWithPeriodUid(Object obj) {
            return this.f60800a.equals(obj) ? this : new b(obj, this.f60801b, this.f60802c, this.f60803d, this.f60804e);
        }

        public b copyWithWindowSequenceNumber(long j10) {
            return this.f60803d == j10 ? this : new b(this.f60800a, this.f60801b, this.f60802c, j10, this.f60804e);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f60800a.equals(bVar.f60800a) && this.f60801b == bVar.f60801b && this.f60802c == bVar.f60802c && this.f60803d == bVar.f60803d && this.f60804e == bVar.f60804e;
        }

        public int hashCode() {
            return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f60800a.hashCode()) * 31) + this.f60801b) * 31) + this.f60802c) * 31) + ((int) this.f60803d)) * 31) + this.f60804e;
        }

        public boolean isAd() {
            return this.f60801b != -1;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f60800a = obj;
            this.f60801b = i10;
            this.f60802c = i11;
            this.f60803d = j10;
            this.f60804e = i12;
        }
    }

    public interface c {
        void onSourceInfoRefreshed(z zVar, Timeline timeline);
    }

    void addDrmEventListener(Handler handler, io.bidmachine.media3.exoplayer.drm.p pVar);

    void addEventListener(Handler handler, h0 h0Var);

    default boolean canUpdateMediaItem(MediaItem mediaItem) {
        return false;
    }

    y createPeriod(b bVar, c8.b bVar2, long j10);

    void disable(c cVar);

    void enable(c cVar);

    @Nullable
    default Timeline getInitialTimeline() {
        return null;
    }

    MediaItem getMediaItem();

    default boolean isSingleWindow() {
        return true;
    }

    void maybeThrowSourceInfoRefreshError() throws IOException;

    @Deprecated
    default void prepareSource(c cVar, @Nullable p7.i iVar) {
        prepareSource(cVar, iVar, b2.f82171d);
    }

    void prepareSource(c cVar, @Nullable p7.i iVar, b2 b2Var);

    void releasePeriod(y yVar);

    void releaseSource(c cVar);

    void removeDrmEventListener(io.bidmachine.media3.exoplayer.drm.p pVar);

    void removeEventListener(h0 h0Var);

    default void updateMediaItem(MediaItem mediaItem) {
    }

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60799a = i0.f60624b;

        z createMediaSource(MediaItem mediaItem);

        @Deprecated
        default a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return this;
        }

        default a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return this;
        }

        int[] getSupportedTypes();

        a setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar);

        a setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar);

        default a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return this;
        }

        default a setCmcdConfigurationFactory(c.a aVar) {
            return this;
        }
    }
}
