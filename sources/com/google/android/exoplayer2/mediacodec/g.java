package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes5.dex */
final class g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f23094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f23095c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f23100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f23101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f23102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f23103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IllegalStateException f23105m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23093a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f23096d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f23097e = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f23098f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f23099g = new ArrayDeque();

    g(HandlerThread handlerThread) {
        this.f23094b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f23097e.add(-2);
        this.f23099g.add(mediaFormat);
    }

    private void c() {
        if (!this.f23099g.isEmpty()) {
            this.f23101i = (MediaFormat) this.f23099g.getLast();
        }
        this.f23096d.clear();
        this.f23097e.clear();
        this.f23098f.clear();
        this.f23099g.clear();
        this.f23102j = null;
    }

    private boolean d() {
        return this.f23103k > 0 || this.f23104l;
    }

    private void e() {
        f();
        g();
    }

    private void f() {
        IllegalStateException illegalStateException = this.f23105m;
        if (illegalStateException == null) {
            return;
        }
        this.f23105m = null;
        throw illegalStateException;
    }

    private void g() {
        MediaCodec.CodecException codecException = this.f23102j;
        if (codecException == null) {
            return;
        }
        this.f23102j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.f23093a) {
            try {
                if (this.f23104l) {
                    return;
                }
                long j10 = this.f23103k - 1;
                this.f23103k = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    i(new IllegalStateException());
                } else {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(IllegalStateException illegalStateException) {
        synchronized (this.f23093a) {
            this.f23105m = illegalStateException;
        }
    }

    public int dequeueInputBufferIndex() {
        synchronized (this.f23093a) {
            try {
                int iRemove = -1;
                if (d()) {
                    return -1;
                }
                e();
                if (!this.f23096d.isEmpty()) {
                    iRemove = this.f23096d.remove();
                }
                return iRemove;
            } finally {
            }
        }
    }

    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f23093a) {
            try {
                if (d()) {
                    return -1;
                }
                e();
                if (this.f23097e.isEmpty()) {
                    return -1;
                }
                int iRemove = this.f23097e.remove();
                if (iRemove >= 0) {
                    Assertions.checkStateNotNull(this.f23100h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f23098f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iRemove == -2) {
                    this.f23100h = (MediaFormat) this.f23099g.remove();
                }
                return iRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void flush() {
        synchronized (this.f23093a) {
            this.f23103k++;
            ((Handler) Util.castNonNull(this.f23095c)).post(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23092a.h();
                }
            });
        }
    }

    public MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        synchronized (this.f23093a) {
            try {
                mediaFormat = this.f23100h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void initialize(MediaCodec mediaCodec) {
        Assertions.checkState(this.f23095c == null);
        this.f23094b.start();
        Handler handler = new Handler(this.f23094b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f23095c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f23093a) {
            this.f23102j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f23093a) {
            this.f23096d.add(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f23093a) {
            try {
                MediaFormat mediaFormat = this.f23101i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f23101i = null;
                }
                this.f23097e.add(i10);
                this.f23098f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f23093a) {
            b(mediaFormat);
            this.f23101i = null;
        }
    }

    public void shutdown() {
        synchronized (this.f23093a) {
            this.f23104l = true;
            this.f23094b.quit();
            c();
        }
    }
}
