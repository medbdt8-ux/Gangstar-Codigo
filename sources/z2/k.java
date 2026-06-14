package z2;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;

/* JADX INFO: loaded from: classes5.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f83510a = new a();

    class a implements k {
        a() {
        }

        @Override // z2.k
        public j createDecoder(Format format) {
            String str = format.f21098m;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new a3.a(format.f21100o);
                    case "application/pgs":
                        return new b3.a();
                    case "application/x-mp4-vtt":
                        return new com.google.android.exoplayer2.text.webvtt.a();
                    case "text/vtt":
                        return new com.google.android.exoplayer2.text.webvtt.g();
                    case "application/x-quicktime-tx3g":
                        return new e3.a(format.f21100o);
                    case "text/x-ssa":
                        return new com.google.android.exoplayer2.text.ssa.a(format.f21100o);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new com.google.android.exoplayer2.text.cea.a(str, format.E, Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
                    case "text/x-exoplayer-cues":
                        return new g();
                    case "application/cea-708":
                        return new Cea708Decoder(format.E, format.f21100o);
                    case "application/x-subrip":
                        return new d3.a();
                    case "application/ttml+xml":
                        return new com.google.android.exoplayer2.text.ttml.b();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // z2.k
        public boolean supportsFormat(Format format) {
            String str = format.f21098m;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || MimeTypes.TEXT_EXOPLAYER_CUES.equals(str);
        }
    }

    j createDecoder(Format format);

    boolean supportsFormat(Format format);
}
