package io.odeeo.internal.t;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.f0;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.t.h;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f75130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Surface f75131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ByteBuffer[] f75132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ByteBuffer[] f75133d;

    @RequiresApi(18)
    public static final class b {
        @DoNotInline
        public static Surface createCodecInputSurface(MediaCodec mediaCodec) {
            return mediaCodec.createInputSurface();
        }

        @DoNotInline
        public static void signalEndOfInputStream(MediaCodec mediaCodec) {
            mediaCodec.signalEndOfInputStream();
        }
    }

    public static class c implements h.b {
        public MediaCodec a(h.a aVar) throws IOException {
            io.odeeo.internal.s0.a.checkNotNull(aVar.f75056a);
            String str = aVar.f75056a.f75066a;
            f0.beginSection("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            f0.endSection();
            return mediaCodecCreateByCodecName;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [io.odeeo.internal.t.n$a] */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Surface] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        @Override // io.odeeo.internal.t.h.b
        public h createAdapter(h.a aVar) throws Throwable {
            MediaCodec mediaCodecA;
            Surface surfaceCreateCodecInputSurface;
            ?? r02 = 0;
            r02 = 0;
            r02 = 0;
            try {
                mediaCodecA = a(aVar);
                try {
                    f0.beginSection("configureCodec");
                    mediaCodecA.configure(aVar.f75057b, aVar.f75059d, aVar.f75060e, aVar.f75061f);
                    f0.endSection();
                    if (!aVar.f75062g) {
                        surfaceCreateCodecInputSurface = null;
                    } else {
                        if (g0.f74881a < 18) {
                            throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");
                        }
                        surfaceCreateCodecInputSurface = b.createCodecInputSurface(mediaCodecA);
                    }
                } catch (IOException e10) {
                    e = e10;
                } catch (RuntimeException e11) {
                    e = e11;
                }
                try {
                    f0.beginSection("startCodec");
                    mediaCodecA.start();
                    f0.endSection();
                    return new n(mediaCodecA, surfaceCreateCodecInputSurface);
                } catch (IOException | RuntimeException e12) {
                    r02 = surfaceCreateCodecInputSurface;
                    e = e12;
                    if (r02 != 0) {
                        r02.release();
                    }
                    if (mediaCodecA != null) {
                        mediaCodecA.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e13) {
                e = e13;
                mediaCodecA = null;
            }
        }
    }

    @Override // io.odeeo.internal.t.h
    public int dequeueInputBufferIndex() {
        return this.f75130a.dequeueInputBuffer(0L);
    }

    @Override // io.odeeo.internal.t.h
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f75130a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && g0.f74881a < 21) {
                this.f75133d = this.f75130a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // io.odeeo.internal.t.h
    public void flush() {
        this.f75130a.flush();
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public ByteBuffer getInputBuffer(int i10) {
        return g0.f74881a >= 21 ? this.f75130a.getInputBuffer(i10) : ((ByteBuffer[]) g0.castNonNull(this.f75132c))[i10];
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public Surface getInputSurface() {
        return this.f75131b;
    }

    @Override // io.odeeo.internal.t.h
    @Nullable
    public ByteBuffer getOutputBuffer(int i10) {
        return g0.f74881a >= 21 ? this.f75130a.getOutputBuffer(i10) : ((ByteBuffer[]) g0.castNonNull(this.f75133d))[i10];
    }

    @Override // io.odeeo.internal.t.h
    public MediaFormat getOutputFormat() {
        return this.f75130a.getOutputFormat();
    }

    @Override // io.odeeo.internal.t.h
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // io.odeeo.internal.t.h
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f75130a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // io.odeeo.internal.t.h
    public void queueSecureInputBuffer(int i10, int i11, io.odeeo.internal.g.c cVar, long j10, int i12) {
        this.f75130a.queueSecureInputBuffer(i10, i11, cVar.getFrameworkCryptoInfo(), j10, i12);
    }

    @Override // io.odeeo.internal.t.h
    public void release() {
        this.f75132c = null;
        this.f75133d = null;
        Surface surface = this.f75131b;
        if (surface != null) {
            surface.release();
        }
        this.f75130a.release();
    }

    @Override // io.odeeo.internal.t.h
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.f75130a.releaseOutputBuffer(i10, z10);
    }

    @Override // io.odeeo.internal.t.h
    @RequiresApi(23)
    public void setOnFrameRenderedListener(final h.c cVar, Handler handler) {
        this.f75130a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: ac.j
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                this.f3437a.a(cVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // io.odeeo.internal.t.h
    @RequiresApi(23)
    public void setOutputSurface(Surface surface) {
        this.f75130a.setOutputSurface(surface);
    }

    @Override // io.odeeo.internal.t.h
    @RequiresApi(19)
    public void setParameters(Bundle bundle) {
        this.f75130a.setParameters(bundle);
    }

    @Override // io.odeeo.internal.t.h
    public void setVideoScalingMode(int i10) {
        this.f75130a.setVideoScalingMode(i10);
    }

    @Override // io.odeeo.internal.t.h
    @RequiresApi(18)
    public void signalEndOfInputStream() {
        b.signalEndOfInputStream(this.f75130a);
    }

    public n(MediaCodec mediaCodec, @Nullable Surface surface) {
        this.f75130a = mediaCodec;
        this.f75131b = surface;
        if (g0.f74881a < 21) {
            this.f75132c = mediaCodec.getInputBuffers();
            this.f75133d = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h.c cVar, MediaCodec mediaCodec, long j10, long j11) {
        cVar.onFrameRendered(this, j10, j11);
    }

    @Override // io.odeeo.internal.t.h
    @RequiresApi(21)
    public void releaseOutputBuffer(int i10, long j10) {
        this.f75130a.releaseOutputBuffer(i10, j10);
    }
}
