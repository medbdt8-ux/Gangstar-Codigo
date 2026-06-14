package c8;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.exoplayer.trackselection.t;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d {

    public static final class a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Pattern f5084m = Pattern.compile(".*-.*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f5085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t f5087c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Boolean f5090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f5091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5092h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f5094j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f5095k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f5096l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5088d = -9223372036854775807L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5089e = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5093i = -9223372036854775807L;

        public a(c cVar, String str) {
            this.f5085a = cVar;
            this.f5086b = str;
        }

        private static String a(Format format) {
            String audioMediaMimeType = MimeTypes.getAudioMediaMimeType(format.f57305k);
            String videoMediaMimeType = MimeTypes.getVideoMediaMimeType(format.f57305k);
            if (audioMediaMimeType != null && videoMediaMimeType != null) {
                return CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO;
            }
            int trackType = MimeTypes.getTrackType(format.f57309o);
            if (trackType == -1) {
                trackType = MimeTypes.getTrackType(format.f57308n);
            }
            if (trackType == 1) {
                return "a";
            }
            if (trackType == 2) {
                return "v";
            }
            return null;
        }

        private static boolean b(String str) {
            return Objects.equals(str, "m");
        }

        private static boolean c(String str) {
            return Objects.equals(str, "a") || Objects.equals(str, "v") || Objects.equals(str, CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO);
        }

        public d createCmcdData() {
            if (!b(this.f5094j)) {
                Assertions.checkStateNotNull(this.f5087c, "Track selection must be set");
            }
            if (this.f5094j == null) {
                this.f5094j = a(((t) Assertions.checkNotNull(this.f5087c)).getSelectedFormat());
            }
            if (c(this.f5094j)) {
                Assertions.checkState(this.f5088d != -9223372036854775807L, "Buffered duration must be set");
                Assertions.checkState(this.f5093i != -9223372036854775807L, "Chunk duration must be set");
            }
            this.f5085a.getClass();
            throw null;
        }

        public a setBufferedDurationUs(long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f5088d = j10;
            return this;
        }

        public a setChunkDurationUs(long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f5093i = j10;
            return this;
        }

        public a setDidRebuffer(boolean z10) {
            this.f5091g = z10;
            return this;
        }

        public a setIsBufferEmpty(boolean z10) {
            this.f5092h = z10;
            return this;
        }

        public a setIsLive(boolean z10) {
            this.f5090f = Boolean.valueOf(z10);
            return this;
        }

        public a setNextObjectRequest(@Nullable String str) {
            this.f5095k = str;
            return this;
        }

        public a setNextRangeRequest(@Nullable String str) {
            this.f5096l = str;
            return this;
        }

        public a setObjectType(@Nullable String str) {
            this.f5094j = str;
            return this;
        }

        public a setPlaybackRate(float f10) {
            Assertions.checkArgument(f10 == -3.4028235E38f || f10 > 0.0f);
            this.f5089e = f10;
            return this;
        }

        public a setTrackSelection(t tVar) {
            this.f5087c = tVar;
            return this;
        }
    }

    public abstract DataSpec a(DataSpec dataSpec);
}
