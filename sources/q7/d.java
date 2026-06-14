package q7;

import androidx.annotation.Nullable;
import io.bidmachine.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes9.dex */
public interface d {
    @Nullable
    Object dequeueInputBuffer() throws DecoderException;

    @Nullable
    Object dequeueOutputBuffer() throws DecoderException;

    void flush();

    String getName();

    void queueInputBuffer(Object obj) throws DecoderException;

    void release();

    void setOutputStartTimeUs(long j10);
}
