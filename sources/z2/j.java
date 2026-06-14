package z2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* JADX INFO: loaded from: classes5.dex */
public interface j extends k2.d {
    @Override // k2.d
    @Nullable
    /* synthetic */ Object dequeueInputBuffer() throws DecoderException;

    @Override // k2.d
    @Nullable
    /* synthetic */ Object dequeueOutputBuffer() throws DecoderException;

    @Override // k2.d
    /* synthetic */ void flush();

    @Override // k2.d
    /* synthetic */ String getName();

    @Override // k2.d
    /* synthetic */ void queueInputBuffer(Object obj) throws DecoderException;

    @Override // k2.d
    /* synthetic */ void release();

    void setPositionUs(long j10);
}
