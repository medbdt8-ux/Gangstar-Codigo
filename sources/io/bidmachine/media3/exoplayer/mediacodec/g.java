package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.collection.CircularIntArray;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes9.dex */
final class g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f60085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f60086c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f60091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f60092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f60093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f60094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f60095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f60096m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f60097n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediaCodecAdapter.a f60098o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f60084a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CircularIntArray f60087d = new CircularIntArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CircularIntArray f60088e = new CircularIntArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f60089f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f60090g = new ArrayDeque();

    g(HandlerThread handlerThread) {
        this.f60085b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f60088e.addLast(-2);
        this.f60090g.add(mediaFormat);
    }

    private void c() {
        if (!this.f60090g.isEmpty()) {
            this.f60092i = (MediaFormat) this.f60090g.getLast();
        }
        this.f60087d.clear();
        this.f60088e.clear();
        this.f60089f.clear();
        this.f60090g.clear();
    }

    private boolean d() {
        return this.f60095l > 0 || this.f60096m;
    }

    private void e() {
        f();
        h();
        g();
    }

    private void f() {
        IllegalStateException illegalStateException = this.f60097n;
        if (illegalStateException == null) {
            return;
        }
        this.f60097n = null;
        throw illegalStateException;
    }

    private void g() {
        MediaCodec.CryptoException cryptoException = this.f60094k;
        if (cryptoException == null) {
            return;
        }
        this.f60094k = null;
        throw cryptoException;
    }

    private void h() {
        MediaCodec.CodecException codecException = this.f60093j;
        if (codecException == null) {
            return;
        }
        this.f60093j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f60084a) {
            try {
                if (this.f60096m) {
                    return;
                }
                long j10 = this.f60095l - 1;
                this.f60095l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    j(new IllegalStateException());
                } else {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j(IllegalStateException illegalStateException) {
        synchronized (this.f60084a) {
            this.f60097n = illegalStateException;
        }
    }

    public int dequeueInputBufferIndex() {
        synchronized (this.f60084a) {
            try {
                e();
                int iPopFirst = -1;
                if (d()) {
                    return -1;
                }
                if (!this.f60087d.isEmpty()) {
                    iPopFirst = this.f60087d.popFirst();
                }
                return iPopFirst;
            } finally {
            }
        }
    }

    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f60084a) {
            try {
                e();
                if (d()) {
                    return -1;
                }
                if (this.f60088e.isEmpty()) {
                    return -1;
                }
                int iPopFirst = this.f60088e.popFirst();
                if (iPopFirst >= 0) {
                    Assertions.checkStateNotNull(this.f60091h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f60089f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iPopFirst == -2) {
                    this.f60091h = (MediaFormat) this.f60090g.remove();
                }
                return iPopFirst;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void flush() {
        synchronized (this.f60084a) {
            this.f60095l++;
            ((Handler) Util.castNonNull(this.f60086c)).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.mediacodec.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60083a.i();
                }
            });
        }
    }

    public MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        synchronized (this.f60084a) {
            try {
                mediaFormat = this.f60091h;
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
        Assertions.checkState(this.f60086c == null);
        this.f60085b.start();
        Handler handler = new Handler(this.f60085b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f60086c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f60084a) {
            this.f60094k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f60084a) {
            this.f60093j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f60084a) {
            try {
                this.f60087d.addLast(i10);
                MediaCodecAdapter.a aVar = this.f60098o;
                if (aVar != null) {
                    aVar.onInputBufferAvailable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f60084a) {
            try {
                MediaFormat mediaFormat = this.f60092i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f60092i = null;
                }
                this.f60088e.addLast(i10);
                this.f60089f.add(bufferInfo);
                MediaCodecAdapter.a aVar = this.f60098o;
                if (aVar != null) {
                    aVar.onOutputBufferAvailable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f60084a) {
            b(mediaFormat);
            this.f60092i = null;
        }
    }

    public void setOnBufferAvailableListener(MediaCodecAdapter.a aVar) {
        synchronized (this.f60084a) {
            this.f60098o = aVar;
        }
    }

    public void shutdown() {
        synchronized (this.f60084a) {
            this.f60096m = true;
            this.f60085b.quit();
            c();
        }
    }
}
