package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque f23077g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f23078h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f23079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f23080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f23081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f23082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f23083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23084f;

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
        public int f23086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f23089d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f23090e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23091f;

        b() {
        }

        public void setQueueParams(int i10, int i11, int i12, long j10, int i13) {
            this.f23086a = i10;
            this.f23087b = i11;
            this.f23088c = i12;
            this.f23090e = j10;
            this.f23091f = i13;
        }
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new com.google.android.exoplayer2.util.c());
    }

    private void b() throws InterruptedException {
        this.f23083e.close();
        ((Handler) Assertions.checkNotNull(this.f23081c)).obtainMessage(2).sendToTarget();
        this.f23083e.block();
    }

    private static void c(k2.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f77369f;
        cryptoInfo.numBytesOfClearData = e(cVar.f77367d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = e(cVar.f77368e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) Assertions.checkNotNull(d(cVar.f77365b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) Assertions.checkNotNull(d(cVar.f77364a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f77366c;
        if (Util.f25287a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f77370g, cVar.f77371h));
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
        if (i10 == 0) {
            bVar = (b) message.obj;
            g(bVar.f23086a, bVar.f23087b, bVar.f23088c, bVar.f23090e, bVar.f23091f);
        } else if (i10 != 1) {
            bVar = null;
            if (i10 != 2) {
                androidx.compose.animation.core.a.a(this.f23082d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f23083e.open();
            }
        } else {
            bVar = (b) message.obj;
            h(bVar.f23086a, bVar.f23087b, bVar.f23089d, bVar.f23090e, bVar.f23091f);
        }
        if (bVar != null) {
            l(bVar);
        }
    }

    private void g(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f23079a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f23082d, null, e10);
        }
    }

    private void h(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f23078h) {
                this.f23079a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f23082d, null, e10);
        }
    }

    private void i() throws InterruptedException {
        ((Handler) Assertions.checkNotNull(this.f23081c)).removeCallbacksAndMessages(null);
        b();
    }

    private static b j() {
        ArrayDeque arrayDeque = f23077g;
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

    private void k() {
        RuntimeException runtimeException = (RuntimeException) this.f23082d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    private static void l(b bVar) {
        ArrayDeque arrayDeque = f23077g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    public void flush() {
        if (this.f23084f) {
            try {
                i();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        k();
        b bVarJ = j();
        bVarJ.setQueueParams(i10, i11, i12, j10, i13);
        ((Handler) Util.castNonNull(this.f23081c)).obtainMessage(0, bVarJ).sendToTarget();
    }

    public void queueSecureInputBuffer(int i10, int i11, k2.c cVar, long j10, int i12) {
        k();
        b bVarJ = j();
        bVarJ.setQueueParams(i10, i11, 0, j10, i12);
        c(cVar, bVarJ.f23089d);
        ((Handler) Util.castNonNull(this.f23081c)).obtainMessage(1, bVarJ).sendToTarget();
    }

    public void shutdown() {
        if (this.f23084f) {
            flush();
            this.f23080b.quit();
        }
        this.f23084f = false;
    }

    public void start() {
        if (this.f23084f) {
            return;
        }
        this.f23080b.start();
        this.f23081c = new a(this.f23080b.getLooper());
        this.f23084f = true;
    }

    public void waitUntilQueueingComplete() throws InterruptedException {
        b();
    }

    e(MediaCodec mediaCodec, HandlerThread handlerThread, com.google.android.exoplayer2.util.c cVar) {
        this.f23079a = mediaCodec;
        this.f23080b = handlerThread;
        this.f23083e = cVar;
        this.f23082d = new AtomicReference();
    }
}
