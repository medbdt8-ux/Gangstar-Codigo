package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.TraceUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.mediacodec.b;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class b implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f60057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f60058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f60059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f60060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60062f;

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.mediacodec.b$b, reason: collision with other inner class name */
    public static final class C0844b implements MediaCodecAdapter.Factory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.k f60063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.base.k f60064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f60065d;

        public C0844b(final int i10) {
            this(new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.mediacodec.c
                @Override // com.google.common.base.k
                public final Object get() {
                    return b.C0844b.c(i10);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.mediacodec.d
                @Override // com.google.common.base.k
                public final Object get() {
                    return b.C0844b.d(i10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(b.e(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread d(int i10) {
            return new HandlerThread(b.f(i10));
        }

        private static boolean e(Format format) {
            int i10 = Util.f58026a;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || MimeTypes.isVideo(format.f57309o);
        }

        public void experimentalSetAsyncCryptoFlagEnabled(boolean z10) {
            this.f60065d = z10;
        }

        public C0844b(com.google.common.base.k kVar, com.google.common.base.k kVar2) {
            this.f60063b = kVar;
            this.f60064c = kVar2;
            this.f60065d = false;
        }

        @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        public b createAdapter(MediaCodecAdapter.Configuration configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            l eVar;
            int i10;
            String str = configuration.f59988a.f59995a;
            b bVar = null;
            try {
                TraceUtil.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.f60065d && e(configuration.f59990c)) {
                        eVar = new w(mediaCodecCreateByCodecName);
                        i10 = 4;
                    } else {
                        eVar = new e(mediaCodecCreateByCodecName, (HandlerThread) this.f60064c.get());
                        i10 = 0;
                    }
                    l lVar = eVar;
                    int i11 = i10;
                    b bVar2 = new b(mediaCodecCreateByCodecName, (HandlerThread) this.f60063b.get(), lVar, configuration.f59993f);
                    try {
                        TraceUtil.endSection();
                        Surface surface = configuration.f59991d;
                        if (surface == null && configuration.f59988a.f60005k && Util.f58026a >= 35) {
                            i11 |= 8;
                        }
                        bVar2.h(configuration.f59989b, surface, configuration.f59992e, i11);
                        return bVar2;
                    } catch (Exception e10) {
                        e = e10;
                        bVar = bVar2;
                        if (bVar != null) {
                            bVar.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(int i10) {
        return g(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(int i10) {
        return g(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String g(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        j jVar;
        this.f60058b.initialize(this.f60057a);
        TraceUtil.beginSection("configureCodec");
        this.f60057a.configure(mediaFormat, surface, mediaCrypto, i10);
        TraceUtil.endSection();
        this.f60059c.start();
        TraceUtil.beginSection("startCodec");
        this.f60057a.start();
        TraceUtil.endSection();
        if (Util.f58026a >= 35 && (jVar = this.f60060d) != null) {
            jVar.addMediaCodec(this.f60057a);
        }
        this.f60062f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(MediaCodecAdapter.b bVar, MediaCodec mediaCodec, long j10, long j11) {
        bVar.onFrameRendered(this, j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public int dequeueInputBufferIndex() {
        this.f60059c.maybeThrowException();
        return this.f60058b.dequeueInputBufferIndex();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        this.f60059c.maybeThrowException();
        return this.f60058b.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    @RequiresApi(35)
    public void detachOutputSurface() {
        this.f60057a.detachOutputSurface();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f60059c.flush();
        this.f60057a.flush();
        this.f60058b.flush();
        this.f60057a.start();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    @Nullable
    public ByteBuffer getInputBuffer(int i10) {
        return this.f60057a.getInputBuffer(i10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    @RequiresApi(26)
    public PersistableBundle getMetrics() {
        return this.f60057a.getMetrics();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    @Nullable
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f60057a.getOutputBuffer(i10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public MediaFormat getOutputFormat() {
        return this.f60058b.getOutputFormat();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f60059c.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void queueSecureInputBuffer(int i10, int i11, q7.c cVar, long j10, int i12) {
        this.f60059c.queueSecureInputBuffer(i10, i11, cVar, j10, i12);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public boolean registerOnBufferAvailableListener(MediaCodecAdapter.a aVar) {
        this.f60058b.setOnBufferAvailableListener(aVar);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void release() {
        j jVar;
        j jVar2;
        try {
            if (this.f60062f == 1) {
                this.f60059c.shutdown();
                this.f60058b.shutdown();
            }
            this.f60062f = 2;
            if (this.f60061e) {
                return;
            }
            try {
                int i10 = Util.f58026a;
                if (i10 >= 30 && i10 < 33) {
                    this.f60057a.stop();
                }
                if (i10 >= 35 && (jVar2 = this.f60060d) != null) {
                    jVar2.removeMediaCodec(this.f60057a);
                }
                this.f60057a.release();
                this.f60061e = true;
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f60061e) {
                try {
                    int i11 = Util.f58026a;
                    if (i11 >= 30 && i11 < 33) {
                        this.f60057a.stop();
                    }
                    if (i11 >= 35 && (jVar = this.f60060d) != null) {
                        jVar.removeMediaCodec(this.f60057a);
                    }
                    this.f60057a.release();
                    this.f60061e = true;
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f60057a.releaseOutputBuffer(i10, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setOnFrameRenderedListener(final MediaCodecAdapter.b bVar, Handler handler) {
        this.f60057a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: io.bidmachine.media3.exoplayer.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f60055a.i(bVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setOutputSurface(Surface surface) {
        this.f60057a.setOutputSurface(surface);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setParameters(Bundle bundle) {
        this.f60059c.setParameters(bundle);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i10) {
        this.f60057a.setVideoScalingMode(i10);
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, l lVar, j jVar) {
        this.f60057a = mediaCodec;
        this.f60058b = new g(handlerThread);
        this.f60059c = lVar;
        this.f60060d = jVar;
        this.f60062f = 0;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i10, long j10) {
        this.f60057a.releaseOutputBuffer(i10, j10);
    }
}
