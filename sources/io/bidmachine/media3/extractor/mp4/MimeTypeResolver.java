package io.bidmachine.media3.extractor.mp4;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class MimeTypeResolver {
    public static String getContainerMimeType(Format format) {
        String str = format.f57309o;
        return MimeTypes.isVideo(str) ? "video/mp4" : MimeTypes.isAudio(str) ? "audio/mp4" : MimeTypes.isImage(str) ? Objects.equals(str, androidx.media3.common.MimeTypes.IMAGE_HEIC) ? androidx.media3.common.MimeTypes.IMAGE_HEIF : Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4" : "application/mp4";
    }

    public static String getContainerMimeType(List<p> list) {
        Iterator<p> it = list.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().f62089a.f62060g.f57309o;
            if (MimeTypes.isVideo(str2)) {
                return "video/mp4";
            }
            if (MimeTypes.isAudio(str2)) {
                z10 = true;
            } else if (MimeTypes.isImage(str2)) {
                if (Objects.equals(str2, androidx.media3.common.MimeTypes.IMAGE_HEIC)) {
                    str = androidx.media3.common.MimeTypes.IMAGE_HEIF;
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z10) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }
}
