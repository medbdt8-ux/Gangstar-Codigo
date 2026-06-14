package io.odeeo.internal.t;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.s0.g0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(23)
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("MESSAGE_PARAMS_INSTANCE_POOL")
    public static final ArrayDeque<C1013b> f75014g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f75015h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f75016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f75017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f75018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<RuntimeException> f75019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.s0.g f75020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f75021f;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b.this.a(message);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.t.b$b, reason: collision with other inner class name */
    public static class C1013b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f75026d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f75027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f75028f;

        public void setQueueParams(int i10, int i11, int i12, long j10, int i13) {
            this.f75023a = i10;
            this.f75024b = i11;
            this.f75025c = i12;
            this.f75027e = j10;
            this.f75028f = i13;
        }
    }

    public b(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new io.odeeo.internal.s0.g());
    }

    public static C1013b c() {
        ArrayDeque<C1013b> arrayDeque = f75014g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new C1013b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() throws InterruptedException {
        ((Handler) io.odeeo.internal.s0.a.checkNotNull(this.f75018c)).removeCallbacksAndMessages(null);
        a();
    }

    public final void d() {
        RuntimeException andSet = this.f75019d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    public void flush() {
        if (this.f75021f) {
            try {
                b();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        d();
        C1013b c1013bC = c();
        c1013bC.setQueueParams(i10, i11, i12, j10, i13);
        ((Handler) g0.castNonNull(this.f75018c)).obtainMessage(0, c1013bC).sendToTarget();
    }

    public void queueSecureInputBuffer(int i10, int i11, io.odeeo.internal.g.c cVar, long j10, int i12) {
        d();
        C1013b c1013bC = c();
        c1013bC.setQueueParams(i10, i11, 0, j10, i12);
        a(cVar, c1013bC.f75026d);
        ((Handler) g0.castNonNull(this.f75018c)).obtainMessage(1, c1013bC).sendToTarget();
    }

    public void shutdown() {
        if (this.f75021f) {
            flush();
            this.f75017b.quit();
        }
        this.f75021f = false;
    }

    public void start() {
        if (this.f75021f) {
            return;
        }
        this.f75017b.start();
        this.f75018c = new a(this.f75017b.getLooper());
        this.f75021f = true;
    }

    public void waitUntilQueueingComplete() throws InterruptedException {
        a();
    }

    @VisibleForTesting
    public b(MediaCodec mediaCodec, HandlerThread handlerThread, io.odeeo.internal.s0.g gVar) {
        this.f75016a = mediaCodec;
        this.f75017b = handlerThread;
        this.f75020e = gVar;
        this.f75019d = new AtomicReference<>();
    }

    public final void a() throws InterruptedException {
        this.f75020e.close();
        ((Handler) io.odeeo.internal.s0.a.checkNotNull(this.f75018c)).obtainMessage(2).sendToTarget();
        this.f75020e.block();
    }

    public final void a(Message message) {
        C1013b c1013b;
        int i10 = message.what;
        if (i10 == 0) {
            c1013b = (C1013b) message.obj;
            a(c1013b.f75023a, c1013b.f75024b, c1013b.f75025c, c1013b.f75027e, c1013b.f75028f);
        } else if (i10 != 1) {
            c1013b = null;
            if (i10 != 2) {
                androidx.compose.animation.core.a.a(this.f75019d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f75020e.open();
            }
        } else {
            c1013b = (C1013b) message.obj;
            a(c1013b.f75023a, c1013b.f75024b, c1013b.f75026d, c1013b.f75027e, c1013b.f75028f);
        }
        if (c1013b != null) {
            a(c1013b);
        }
    }

    public final void a(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f75016a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f75019d, null, e10);
        }
    }

    public final void a(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f75015h) {
                this.f75016a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            androidx.compose.animation.core.a.a(this.f75019d, null, e10);
        }
    }

    public static void a(C1013b c1013b) {
        ArrayDeque<C1013b> arrayDeque = f75014g;
        synchronized (arrayDeque) {
            arrayDeque.add(c1013b);
        }
    }

    public static void a(io.odeeo.internal.g.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f72027f;
        cryptoInfo.numBytesOfClearData = a(cVar.f72025d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = a(cVar.f72026e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) io.odeeo.internal.s0.a.checkNotNull(a(cVar.f72023b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) io.odeeo.internal.s0.a.checkNotNull(a(cVar.f72022a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f72024c;
        if (g0.f74881a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f72028g, cVar.f72029h));
        }
    }

    @Nullable
    public static int[] a(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 != null && iArr2.length >= iArr.length) {
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Nullable
    public static byte[] a(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 != null && bArr2.length >= bArr.length) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
