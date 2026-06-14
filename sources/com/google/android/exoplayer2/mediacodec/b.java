package com.google.android.exoplayer2.mediacodec;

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
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.b;
import com.google.android.exoplayer2.util.TraceUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class b implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f23066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f23067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f23068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23071f;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.b$b, reason: collision with other inner class name */
    public static final class C0308b implements MediaCodecAdapter.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.k f23072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.base.k f23073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f23074d;

        public C0308b(final int i10, boolean z10) {
            this(new com.google.common.base.k() { // from class: com.google.android.exoplayer2.mediacodec.c
                @Override // com.google.common.base.k
                public final Object get() {
                    return b.C0308b.c(i10);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.mediacodec.d
                @Override // com.google.common.base.k
                public final Object get() {
                    return b.C0308b.d(i10);
                }
            }, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(b.e(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread d(int i10) {
            return new HandlerThread(b.f(i10));
        }

        C0308b(com.google.common.base.k kVar, com.google.common.base.k kVar2, boolean z10) {
            this.f23072b = kVar;
            this.f23073c = kVar2;
            this.f23074d = z10;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.a
        public b createAdapter(MediaCodecAdapter.Configuration configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            b bVar;
            String str = configuration.f23000a.f23007a;
            b bVar2 = null;
            try {
                TraceUtil.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    bVar = new b(mediaCodecCreateByCodecName, (HandlerThread) this.f23072b.get(), (HandlerThread) this.f23073c.get(), this.f23074d);
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
                mediaCodecCreateByCodecName = null;
            }
            try {
                TraceUtil.endSection();
                bVar.h(configuration.f23001b, configuration.f23003d, configuration.f23004e, configuration.f23005f);
                return bVar;
            } catch (Exception e12) {
                e = e12;
                bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.release();
                } else if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw e;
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
        this.f23067b.initialize(this.f23066a);
        TraceUtil.beginSection("configureCodec");
        this.f23066a.configure(mediaFormat, surface, mediaCrypto, i10);
        TraceUtil.endSection();
        this.f23068c.start();
        TraceUtil.beginSection("startCodec");
        this.f23066a.start();
        TraceUtil.endSection();
        this.f23071f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(MediaCodecAdapter.b bVar, MediaCodec mediaCodec, long j10, long j11) {
        bVar.onFrameRendered(this, j10, j11);
    }

    private void j() {
        if (this.f23069d) {
            try {
                this.f23068c.waitUntilQueueingComplete();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public int dequeueInputBufferIndex() {
        return this.f23067b.dequeueInputBufferIndex();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        return this.f23067b.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f23068c.flush();
        this.f23066a.flush();
        this.f23067b.flush();
        this.f23066a.start();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    public ByteBuffer getInputBuffer(int i10) {
        return this.f23066a.getInputBuffer(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @RequiresApi(26)
    public PersistableBundle getMetrics() {
        j();
        return this.f23066a.getMetrics();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f23066a.getOutputBuffer(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public MediaFormat getOutputFormat() {
        return this.f23067b.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f23068c.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void queueSecureInputBuffer(int i10, int i11, k2.c cVar, long j10, int i12) {
        this.f23068c.queueSecureInputBuffer(i10, i11, cVar, j10, i12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        try {
            if (this.f23071f == 1) {
                this.f23068c.shutdown();
                this.f23067b.shutdown();
            }
            this.f23071f = 2;
            if (this.f23070e) {
                return;
            }
            this.f23066a.release();
            this.f23070e = true;
        } catch (Throwable th) {
            if (!this.f23070e) {
                this.f23066a.release();
                this.f23070e = true;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f23066a.releaseOutputBuffer(i10, z10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setOnFrameRenderedListener(final MediaCodecAdapter.b bVar, Handler handler) {
        j();
        this.f23066a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f23064a.i(bVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setOutputSurface(Surface surface) {
        j();
        this.f23066a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setParameters(Bundle bundle) {
        j();
        this.f23066a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i10) {
        j();
        this.f23066a.setVideoScalingMode(i10);
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10) {
        this.f23066a = mediaCodec;
        this.f23067b = new g(handlerThread);
        this.f23068c = new e(mediaCodec, handlerThread2);
        this.f23069d = z10;
        this.f23071f = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i10, long j10) {
        this.f23066a.releaseOutputBuffer(i10, j10);
    }
}
