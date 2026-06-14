package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
class e implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque f60068g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f60069h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f60070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f60071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f60072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f60073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.g f60074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f60075f;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e.this.f(message);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f60079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f60080d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f60081e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f60082f;

        b() {
        }

        public void setQueueParams(int i10, int i11, int i12, long j10, int i13) {
            this.f60077a = i10;
            this.f60078b = i11;
            this.f60079c = i12;
            this.f60081e = j10;
            this.f60082f = i13;
        }
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new io.bidmachine.media3.common.util.g());
    }

    private void b() throws InterruptedException {
        this.f60074e.close();
        ((Handler) Assertions.checkNotNull(this.f60072c)).obtainMessage(3).sendToTarget();
        this.f60074e.block();
    }

    private static void c(q7.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f81922f;
        cryptoInfo.numBytesOfClearData = e(cVar.f81920d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = e(cVar.f81921e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) Assertions.checkNotNull(d(cVar.f81918b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) Assertions.checkNotNull(d(cVar.f81917a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f81919c;
        if (Util.f58026a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f81923g, cVar.f81924h));
        }
    }

    private static byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] e(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message message) {
        b bVar;
        int i10 = message.what;
        if (i10 == 1) {
            bVar = (b) message.obj;
            g(bVar.f60077a, bVar.f60078b, bVar.f60079c, bVar.f60081e, bVar.f60082f);
        } else if (i10 != 2) {
            bVar = null;
            if (i10 == 3) {
                this.f60074e.open();
            } else if (i10 != 4) {
                androidx.compose.animation.core.a.a(this.f60073d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                i((Bundle) message.obj);
            }
        } else {
            bVar = (b) message.obj;
            h(bVar.f60077a, bVar.f60078b, bVar.f60080d, bVar.f60081e, bVar.f60082f);
        }
        if (bVar != null) {
            l(bVar);
        }
    }

    private void g(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f60070a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f60073d, null, e10);
        }
    }

    private void h(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f60069h) {
                this.f60070a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f60073d, null, e10);
        }
    }

    private void i(Bundle bundle) {
        try {
            this.f60070a.setParameters(bundle);
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f60073d, null, e10);
        }
    }

    private void j() throws InterruptedException {
        ((Handler) Assertions.checkNotNull(this.f60072c)).removeCallbacksAndMessages(null);
        b();
    }

    private static b k() {
        ArrayDeque arrayDeque = f60068g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void l(b bVar) {
        ArrayDeque arrayDeque = f60068g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void flush() {
        if (this.f60075f) {
            try {
                j();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void maybeThrowException() {
        RuntimeException runtimeException = (RuntimeException) this.f60073d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        maybeThrowException();
        b bVarK = k();
        bVarK.setQueueParams(i10, i11, i12, j10, i13);
        ((Handler) Util.castNonNull(this.f60072c)).obtainMessage(1, bVarK).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void queueSecureInputBuffer(int i10, int i11, q7.c cVar, long j10, int i12) {
        maybeThrowException();
        b bVarK = k();
        bVarK.setQueueParams(i10, i11, 0, j10, i12);
        c(cVar, bVarK.f60080d);
        ((Handler) Util.castNonNull(this.f60072c)).obtainMessage(2, bVarK).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void setParameters(Bundle bundle) {
        maybeThrowException();
        ((Handler) Util.castNonNull(this.f60072c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void shutdown() {
        if (this.f60075f) {
            flush();
            this.f60071b.quit();
        }
        this.f60075f = false;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void start() {
        if (this.f60075f) {
            return;
        }
        this.f60071b.start();
        this.f60072c = new a(this.f60071b.getLooper());
        this.f60075f = true;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.l
    public void waitUntilQueueingComplete() throws InterruptedException {
        b();
    }

    e(MediaCodec mediaCodec, HandlerThread handlerThread, io.bidmachine.media3.common.util.g gVar) {
        this.f60070a = mediaCodec;
        this.f60071b = handlerThread;
        this.f60074e = gVar;
        this.f60073d = new AtomicReference();
    }
}
