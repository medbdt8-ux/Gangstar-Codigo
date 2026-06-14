package w7;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.decoder.DecoderException;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.image.ImageDecoderException;
import w7.a;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends q7.d {

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f83089a = new a.c();

        c createImageDecoder();

        int supportsFormat(Format format);
    }

    @Override // q7.d
    @Nullable
    /* synthetic */ Object dequeueInputBuffer() throws DecoderException;

    @Override // q7.d
    @Nullable
    d dequeueOutputBuffer() throws ImageDecoderException;

    @Override // q7.d
    /* synthetic */ void flush();

    @Override // q7.d
    /* synthetic */ String getName();

    @Override // q7.d
    void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;

    @Override // q7.d
    /* synthetic */ void release();

    @Override // q7.d
    /* synthetic */ void setOutputStartTimeUs(long j10);
}
