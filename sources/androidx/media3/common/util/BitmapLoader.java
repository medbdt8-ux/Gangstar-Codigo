package androidx.media3.common.util;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import com.google.common.util.concurrent.k0;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface BitmapLoader {
    k0 decodeBitmap(byte[] bArr);

    k0 loadBitmap(Uri uri);

    @Nullable
    default k0 loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        byte[] bArr = mediaMetadata.artworkData;
        if (bArr != null) {
            return decodeBitmap(bArr);
        }
        Uri uri = mediaMetadata.artworkUri;
        if (uri != null) {
            return loadBitmap(uri);
        }
        return null;
    }
}
