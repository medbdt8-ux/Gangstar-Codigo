package v8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes9.dex */
public interface i extends q7.d {
    @Override // q7.d
    @Nullable
    /* synthetic */ Object dequeueInputBuffer() throws DecoderException;

    @Override // q7.d
    @Nullable
    /* synthetic */ Object dequeueOutputBuffer() throws DecoderException;

    @Override // q7.d
    /* synthetic */ void flush();

    @Override // q7.d
    /* synthetic */ String getName();

    @Override // q7.d
    /* synthetic */ void queueInputBuffer(Object obj) throws DecoderException;

    @Override // q7.d
    /* synthetic */ void release();

    @Override // q7.d
    /* synthetic */ void setOutputStartTimeUs(long j10);

    void setPositionUs(long j10);
}
