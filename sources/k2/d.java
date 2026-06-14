package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* JADX INFO: loaded from: classes5.dex */
public interface d {
    @Nullable
    Object dequeueInputBuffer() throws DecoderException;

    @Nullable
    Object dequeueOutputBuffer() throws DecoderException;

    void flush();

    String getName();

    void queueInputBuffer(Object obj) throws DecoderException;

    void release();
}
