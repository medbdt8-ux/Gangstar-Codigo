package io.odeeo.internal.f0;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.text.cea.Cea608Decoder;
import io.odeeo.internal.d.t;

/* JADX INFO: loaded from: classes10.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f71921a = new a();

    public class a implements i {
        @Override // io.odeeo.internal.f0.i
        public g createDecoder(t tVar) {
            String str = tVar.f71248l;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new io.odeeo.internal.h0.a(tVar.f71250n);
                    case "application/pgs":
                        return new io.odeeo.internal.i0.a();
                    case "application/x-mp4-vtt":
                        return new io.odeeo.internal.o0.a();
                    case "text/vtt":
                        return new io.odeeo.internal.o0.g();
                    case "application/x-quicktime-tx3g":
                        return new io.odeeo.internal.n0.a(tVar.f71250n);
                    case "text/x-ssa":
                        return new io.odeeo.internal.k0.a(tVar.f71250n);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new io.odeeo.internal.g0.a(str, tVar.D, Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
                    case "text/x-exoplayer-cues":
                        return new d();
                    case "application/cea-708":
                        return new io.odeeo.internal.g0.b(tVar.D, tVar.f71250n);
                    case "application/x-subrip":
                        return new io.odeeo.internal.l0.a();
                    case "application/ttml+xml":
                        return new io.odeeo.internal.m0.c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // io.odeeo.internal.f0.i
        public boolean supportsFormat(t tVar) {
            String str = tVar.f71248l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || MimeTypes.TEXT_EXOPLAYER_CUES.equals(str);
        }
    }

    g createDecoder(t tVar);

    boolean supportsFormat(t tVar);
}
