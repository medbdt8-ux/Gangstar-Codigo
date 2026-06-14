package b8;

import androidx.media3.extractor.text.cea.Cea608Decoder;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.text.cea.Cea708Decoder;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f4948a = new a();

    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.text.a f4949b = new io.bidmachine.media3.extractor.text.a();

        a() {
        }

        @Override // b8.g
        public v8.i createDecoder(Format format) {
            String str = format.f57309o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new io.bidmachine.media3.extractor.text.cea.a(str, format.J, Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
                    case "application/cea-708":
                        return new Cea708Decoder(format.J, format.f57312r);
                }
            }
            if (!this.f4949b.supportsFormat(format)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            SubtitleParser subtitleParserCreate = this.f4949b.create(format);
            return new b(subtitleParserCreate.getClass().getSimpleName() + "Decoder", subtitleParserCreate);
        }

        @Override // b8.g
        public boolean supportsFormat(Format format) {
            String str = format.f57309o;
            return this.f4949b.supportsFormat(format) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }
    }

    v8.i createDecoder(Format format);

    boolean supportsFormat(Format format);
}
