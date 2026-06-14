package a8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface f {

    public interface b {
        io.bidmachine.media3.extractor.k track(int i10, int i11);
    }

    @Nullable
    io.bidmachine.media3.extractor.a getChunkIndex();

    @Nullable
    Format[] getSampleFormats();

    void init(@Nullable b bVar, long j10, long j11);

    boolean read(e8.f fVar) throws IOException;

    void release();

    public interface a {
        @Nullable
        f createProgressiveMediaExtractor(int i10, Format format, boolean z10, List<Format> list, @Nullable io.bidmachine.media3.extractor.k kVar, b2 b2Var);

        default a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return this;
        }

        default a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return this;
        }

        default Format getOutputTextFormat(Format format) {
            return format;
        }

        default a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return this;
        }
    }
}
