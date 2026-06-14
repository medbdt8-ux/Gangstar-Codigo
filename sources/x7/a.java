package x7;

import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.Format;
import q8.h;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83247a = new C1134a();

    /* JADX INFO: renamed from: x7.a$a, reason: collision with other inner class name */
    class C1134a implements a {
        C1134a() {
        }

        @Override // x7.a
        public l8.a createDecoder(Format format) {
            String str = format.f57309o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new m8.b();
                    case "application/x-icy":
                        return new p8.a();
                    case "application/id3":
                        return new h();
                    case "application/x-emsg":
                        return new n8.b();
                    case "application/x-scte35":
                        return new s8.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // x7.a
        public boolean supportsFormat(Format format) {
            String str = format.f57309o;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
        }
    }

    l8.a createDecoder(Format format);

    boolean supportsFormat(Format format);
}
