package io.odeeo.internal.t;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.d.t;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public interface h {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f75056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f75057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f75058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Surface f75059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final MediaCrypto f75060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f75061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f75062g;

        public a(j jVar, MediaFormat mediaFormat, t tVar, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i10, boolean z10) {
            this.f75056a = jVar;
            this.f75057b = mediaFormat;
            this.f75058c = tVar;
            this.f75059d = surface;
            this.f75060e = mediaCrypto;
            this.f75061f = i10;
            this.f75062g = z10;
        }

        public static a createForAudioDecoding(j jVar, MediaFormat mediaFormat, t tVar, @Nullable MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, tVar, null, mediaCrypto, 0, false);
        }

        public static a createForAudioEncoding(j jVar, MediaFormat mediaFormat, t tVar) {
            return new a(jVar, mediaFormat, tVar, null, null, 1, false);
        }

        public static a createForVideoDecoding(j jVar, MediaFormat mediaFormat, t tVar, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, tVar, surface, mediaCrypto, 0, false);
        }

        @RequiresApi(18)
        public static a createForVideoEncoding(j jVar, MediaFormat mediaFormat, t tVar) {
            return new a(jVar, mediaFormat, tVar, null, null, 1, true);
        }
    }

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f75063a = new f();

        h createAdapter(a aVar) throws IOException;
    }

    public interface c {
        void onFrameRendered(h hVar, long j10, long j11);
    }

    int dequeueInputBufferIndex();

    int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo);

    void flush();

    @Nullable
    ByteBuffer getInputBuffer(int i10);

    @Nullable
    Surface getInputSurface();

    @Nullable
    ByteBuffer getOutputBuffer(int i10);

    MediaFormat getOutputFormat();

    boolean needsReconfiguration();

    void queueInputBuffer(int i10, int i11, int i12, long j10, int i13);

    void queueSecureInputBuffer(int i10, int i11, io.odeeo.internal.g.c cVar, long j10, int i12);

    void release();

    @RequiresApi(21)
    void releaseOutputBuffer(int i10, long j10);

    void releaseOutputBuffer(int i10, boolean z10);

    @RequiresApi(23)
    void setOnFrameRenderedListener(c cVar, Handler handler);

    @RequiresApi(23)
    void setOutputSurface(Surface surface);

    @RequiresApi(19)
    void setParameters(Bundle bundle);

    void setVideoScalingMode(int i10);

    @RequiresApi(18)
    void signalEndOfInputStream();
}
