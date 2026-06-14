package io.odeeo.internal.u;

import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;

/* JADX INFO: loaded from: classes10.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f75279a = new a();

    public class a implements c {
        @Override // io.odeeo.internal.u.c
        public b createDecoder(t tVar) {
            String str = tVar.f71248l;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new io.odeeo.internal.v.b();
                    case "application/x-icy":
                        return new io.odeeo.internal.y.a();
                    case "application/id3":
                        return new io.odeeo.internal.z.g();
                    case "application/x-emsg":
                        return new io.odeeo.internal.w.b();
                    case "application/x-scte35":
                        return new io.odeeo.internal.b0.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // io.odeeo.internal.u.c
        public boolean supportsFormat(t tVar) {
            String str = tVar.f71248l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
        }
    }

    b createDecoder(t tVar);

    boolean supportsFormat(t tVar);
}
