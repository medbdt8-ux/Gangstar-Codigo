package p2;

import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;

/* JADX INFO: loaded from: classes5.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f81516a = new a();

    class a implements b {
        a() {
        }

        @Override // p2.b
        public p2.a createDecoder(Format format) {
            String str = format.f21098m;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new q2.a();
                    case "application/x-icy":
                        return new s2.a();
                    case "application/id3":
                        return new t2.b();
                    case "application/x-emsg":
                        return new r2.a();
                    case "application/x-scte35":
                        return new com.google.android.exoplayer2.metadata.scte35.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // p2.b
        public boolean supportsFormat(Format format) {
            String str = format.f21098m;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
        }
    }

    p2.a createDecoder(Format format);

    boolean supportsFormat(Format format);
}
