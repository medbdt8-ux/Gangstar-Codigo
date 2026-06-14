package io.odeeo.internal.t;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.s0.f0;
import io.odeeo.internal.t.a;
import io.odeeo.internal.t.h;
import io.odeeo.internal.v0.b0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(23)
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f75002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f75003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.t.b f75004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f75007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f75008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Surface f75009h;

    public static final class b implements h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b0<HandlerThread> f75010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b0<HandlerThread> f75011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f75012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f75013e;

        public b(final int i10, boolean z10, boolean z11) {
            this(new b0() { // from class: ac.b
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return a.b.a(i10);
                }
            }, new b0() { // from class: ac.c
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return a.b.b(i10);
                }
            }, z10, z11);
        }

        public static /* synthetic */ HandlerThread a(int i10) {
            return new HandlerThread(a.c(i10));
        }

        public static /* synthetic */ HandlerThread b(int i10) {
            return new HandlerThread(a.d(i10));
        }

        @VisibleForTesting
        public b(b0<HandlerThread> b0Var, b0<HandlerThread> b0Var2, boolean z10, boolean z11) {
            this.f75010b = b0Var;
            this.f75011c = b0Var2;
            this.f75012d = z10;
            this.f75013e = z11;
        }

        @Override // io.odeeo.internal.t.h.b
        public a createAdapter(h.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            a aVar2;
            String str = aVar.f75056a.f75066a;
            a aVar3 = null;
            try {
                f0.beginSection("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    aVar2 = new a(mediaCodecCreateByCodecName, this.f75010b.get(), this.f75011c.get(), this.f75012d, this.f75013e);
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    f0.endSection();
                    aVar2.a(aVar.f75057b, aVar.f75059d, aVar.f75060e, aVar.f75061f, aVar.f75062g);
                    return aVar2;
                } catch (Exception e11) {
                    e = e11;
                    aVar3 = aVar2;
                    if (aVar3 != null) {
                        aVar3.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    public static String c(int i10) {
        return a(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    public static String d(int i10) {
        return a(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    @Override // io.odeeo.internal.t.h
    public int dequeueInputBufferIndex() {
        return this.f75003b.dequeueInputBufferIndex();
    }

    @Override // io.odeeo.internal.t.h
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        return this.f75003b.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // io.odeeo.internal.t.h
    public void flush() {
        this.f75004c.flush();
        this.f75002a.flush();
        if (!this.f75006e) {
            this.f75003b.flush(this.f75002a);
        } else {
            this.f75003b.flush(null);
            this.f75002a.start();
        }
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public ByteBuffer getInputBuffer(int i10) {
        return this.f75002a.getInputBuffer(i10);
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public Surface getInputSurface() {
        return this.f75009h;
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public ByteBuffer getOutputBuffer(int i10) {
        return this.f75002a.getOutputBuffer(i10);
    }

    @Override // io.odeeo.internal.t.h
    public MediaFormat getOutputFormat() {
        return this.f75003b.getOutputFormat();
    }

    @Override // io.odeeo.internal.t.h
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // io.odeeo.internal.t.h
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f75004c.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // io.odeeo.internal.t.h
    public void queueSecureInputBuffer(int i10, int i11, io.odeeo.internal.g.c cVar, long j10, int i12) {
        this.f75004c.queueSecureInputBuffer(i10, i11, cVar, j10, i12);
    }

    @Override // io.odeeo.internal.t.h
    public void release() {
        try {
            if (this.f75008g == 1) {
                this.f75004c.shutdown();
                this.f75003b.shutdown();
            }
            this.f75008g = 2;
            Surface surface = this.f75009h;
            if (surface != null) {
                surface.release();
            }
            if (this.f75007f) {
                return;
            }
            this.f75002a.release();
            this.f75007f = true;
        } catch (Throwable th) {
            Surface surface2 = this.f75009h;
            if (surface2 != null) {
                surface2.release();
            }
            if (!this.f75007f) {
                this.f75002a.release();
                this.f75007f = true;
            }
            throw th;
        }
    }

    @Override // io.odeeo.internal.t.h
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f75002a.releaseOutputBuffer(i10, z10);
    }

    @Override // io.odeeo.internal.t.h
    public void setOnFrameRenderedListener(final h.c cVar, Handler handler) {
        a();
        this.f75002a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: ac.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f3429a.a(cVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // io.odeeo.internal.t.h
    public void setOutputSurface(Surface surface) {
        a();
        this.f75002a.setOutputSurface(surface);
    }

    @Override // io.odeeo.internal.t.h
    public void setParameters(Bundle bundle) {
        a();
        this.f75002a.setParameters(bundle);
    }

    @Override // io.odeeo.internal.t.h
    public void setVideoScalingMode(int i10) {
        a();
        this.f75002a.setVideoScalingMode(i10);
    }

    @Override // io.odeeo.internal.t.h
    public void signalEndOfInputStream() {
        a();
        this.f75002a.signalEndOfInputStream();
    }

    public a(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10, boolean z11) {
        this.f75002a = mediaCodec;
        this.f75003b = new c(handlerThread);
        this.f75004c = new io.odeeo.internal.t.b(mediaCodec, handlerThread2);
        this.f75005d = z10;
        this.f75006e = z11;
        this.f75008g = 0;
    }

    @Override // io.odeeo.internal.t.h
    public void releaseOutputBuffer(int i10, long j10) {
        this.f75002a.releaseOutputBuffer(i10, j10);
    }

    public final void a(@Nullable MediaFormat mediaFormat, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i10, boolean z10) {
        this.f75003b.initialize(this.f75002a);
        f0.beginSection("configureCodec");
        this.f75002a.configure(mediaFormat, surface, mediaCrypto, i10);
        f0.endSection();
        if (z10) {
            this.f75009h = this.f75002a.createInputSurface();
        }
        this.f75004c.start();
        f0.beginSection("startCodec");
        this.f75002a.start();
        f0.endSection();
        this.f75008g = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h.c cVar, MediaCodec mediaCodec, long j10, long j11) {
        cVar.onFrameRendered(this, j10, j11);
    }

    public final void a() {
        if (this.f75005d) {
            try {
                this.f75004c.waitUntilQueueingComplete();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    public static String a(int i10, String str) {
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
}
