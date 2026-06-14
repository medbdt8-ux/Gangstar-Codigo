package io.bidmachine.media3.exoplayer.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f59603a = new d();

    i createExtractor(Uri uri, Format format, @Nullable List<Format> list, TimestampAdjuster timestampAdjuster, Map<String, List<String>> map, e8.f fVar, b2 b2Var) throws IOException;

    default g experimentalParseSubtitlesDuringExtraction(boolean z10) {
        return this;
    }

    default g experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        return this;
    }

    default Format getOutputTextFormat(Format format) {
        return format;
    }

    default g setSubtitleParserFactory(SubtitleParser.a aVar) {
        return this;
    }
}
