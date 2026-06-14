package io.odeeo.internal.t;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(23)
public final class c extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f75030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f75031c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    @GuardedBy("lock")
    public MediaFormat f75036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    @GuardedBy("lock")
    public MediaFormat f75037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @GuardedBy("lock")
    public MediaCodec.CodecException f75038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("lock")
    public long f75039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f75040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    @GuardedBy("lock")
    public IllegalStateException f75041m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f75029a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public final g f75032d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public final g f75033e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("lock")
    public final ArrayDeque<MediaCodec.BufferInfo> f75034f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("lock")
    public final ArrayDeque<MediaFormat> f75035g = new ArrayDeque<>();

    public c(HandlerThread handlerThread) {
        this.f75030b = handlerThread;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void a(@Nullable MediaCodec mediaCodec) {
        synchronized (this.f75029a) {
            try {
                if (this.f75040l) {
                    return;
                }
                long j10 = this.f75039k - 1;
                this.f75039k = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    a(new IllegalStateException());
                    return;
                }
                a();
                if (mediaCodec != null) {
                    try {
                        mediaCodec.start();
                    } catch (IllegalStateException e10) {
                        a(e10);
                    } catch (Exception e11) {
                        a(new IllegalStateException(e11));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("lock")
    public final void c() {
        d();
        e();
    }

    @GuardedBy("lock")
    public final void d() {
        IllegalStateException illegalStateException = this.f75041m;
        if (illegalStateException == null) {
            return;
        }
        this.f75041m = null;
        throw illegalStateException;
    }

    public int dequeueInputBufferIndex() {
        synchronized (this.f75029a) {
            try {
                int iRemove = -1;
                if (b()) {
                    return -1;
                }
                c();
                if (!this.f75032d.isEmpty()) {
                    iRemove = this.f75032d.remove();
                }
                return iRemove;
            } finally {
            }
        }
    }

    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f75029a) {
            try {
                if (b()) {
                    return -1;
                }
                c();
                if (this.f75033e.isEmpty()) {
                    return -1;
                }
                int iRemove = this.f75033e.remove();
                if (iRemove >= 0) {
                    io.odeeo.internal.s0.a.checkStateNotNull(this.f75036h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f75034f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iRemove == -2) {
                    this.f75036h = this.f75035g.remove();
                }
                return iRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("lock")
    public final void e() {
        MediaCodec.CodecException codecException = this.f75038j;
        if (codecException == null) {
            return;
        }
        this.f75038j = null;
        throw codecException;
    }

    public void flush(@Nullable final MediaCodec mediaCodec) {
        synchronized (this.f75029a) {
            this.f75039k++;
            ((Handler) g0.castNonNull(this.f75031c)).post(new Runnable() { // from class: ac.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3433a.a(mediaCodec);
                }
            });
        }
    }

    public MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        synchronized (this.f75029a) {
            try {
                mediaFormat = this.f75036h;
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
        io.odeeo.internal.s0.a.checkState(this.f75031c == null);
        this.f75030b.start();
        Handler handler = new Handler(this.f75030b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f75031c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f75029a) {
            this.f75038j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f75029a) {
            this.f75032d.add(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f75029a) {
            try {
                MediaFormat mediaFormat = this.f75037i;
                if (mediaFormat != null) {
                    a(mediaFormat);
                    this.f75037i = null;
                }
                this.f75033e.add(i10);
                this.f75034f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f75029a) {
            a(mediaFormat);
            this.f75037i = null;
        }
    }

    public void shutdown() {
        synchronized (this.f75029a) {
            this.f75040l = true;
            this.f75030b.quit();
            a();
        }
    }

    @GuardedBy("lock")
    public final void a() {
        if (!this.f75035g.isEmpty()) {
            this.f75037i = this.f75035g.getLast();
        }
        this.f75032d.clear();
        this.f75033e.clear();
        this.f75034f.clear();
        this.f75035g.clear();
        this.f75038j = null;
    }

    @GuardedBy("lock")
    public final void a(MediaFormat mediaFormat) {
        this.f75033e.add(-2);
        this.f75035g.add(mediaFormat);
    }

    public final void a(IllegalStateException illegalStateException) {
        synchronized (this.f75029a) {
            this.f75041m = illegalStateException;
        }
    }

    @GuardedBy("lock")
    public final boolean b() {
        return this.f75039k > 0 || this.f75040l;
    }
}
