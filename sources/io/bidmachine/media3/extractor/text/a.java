package io.bidmachine.media3.extractor.text;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.text.subrip.SubripParser;
import io.bidmachine.media3.extractor.text.webvtt.f;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser.a {
    @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
    public SubtitleParser create(Format format) {
        String str = format.f57309o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new w8.a(format.f57312r);
                case "application/pgs":
                    return new x8.a();
                case "application/x-mp4-vtt":
                    return new io.bidmachine.media3.extractor.text.webvtt.a();
                case "text/vtt":
                    return new f();
                case "application/x-quicktime-tx3g":
                    return new y8.a(format.f57312r);
                case "text/x-ssa":
                    return new io.bidmachine.media3.extractor.text.ssa.a(format.f57312r);
                case "application/vobsub":
                    return new z8.a(format.f57312r);
                case "application/x-subrip":
                    return new SubripParser();
                case "application/ttml+xml":
                    return new io.bidmachine.media3.extractor.text.ttml.b();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
    public int getCueReplacementBehavior(Format format) {
        String str = format.f57309o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser.a
    public boolean supportsFormat(Format format) {
        String str = format.f57309o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }
}
