package q7;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderException;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes9.dex */
public abstract class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f81932a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DecoderInputBuffer[] f81936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e[] f81937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f81939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DecoderInputBuffer f81940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DecoderException f81941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f81942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f81943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81944m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f81933b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f81945n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f81934c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f81935d = new ArrayDeque();

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            f.this.n();
        }
    }

    protected f(DecoderInputBuffer[] decoderInputBufferArr, e[] eVarArr) {
        this.f81936e = decoderInputBufferArr;
        this.f81938g = decoderInputBufferArr.length;
        for (int i10 = 0; i10 < this.f81938g; i10++) {
            this.f81936e[i10] = c();
        }
        this.f81937f = eVarArr;
        this.f81939h = eVarArr.length;
        for (int i11 = 0; i11 < this.f81939h; i11++) {
            this.f81937f[i11] = d();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f81932a = aVar;
        aVar.start();
    }

    private boolean b() {
        return !this.f81934c.isEmpty() && this.f81939h > 0;
    }

    private boolean g() {
        DecoderException decoderExceptionE;
        synchronized (this.f81933b) {
            while (!this.f81943l && !b()) {
                try {
                    this.f81933b.wait();
                } finally {
                }
            }
            if (this.f81943l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f81934c.removeFirst();
            e[] eVarArr = this.f81937f;
            int i10 = this.f81939h - 1;
            this.f81939h = i10;
            e eVar = eVarArr[i10];
            boolean z10 = this.f81942k;
            this.f81942k = false;
            if (decoderInputBuffer.isEndOfStream()) {
                eVar.addFlag(4);
            } else {
                eVar.f81929b = decoderInputBuffer.f58456g;
                if (decoderInputBuffer.isFirstSample()) {
                    eVar.addFlag(C.BUFFER_FLAG_FIRST_SAMPLE);
                }
                if (!h(decoderInputBuffer.f58456g)) {
                    eVar.f81931e = true;
                }
                try {
                    decoderExceptionE = f(decoderInputBuffer, eVar, z10);
                } catch (OutOfMemoryError e10) {
                    decoderExceptionE = e(e10);
                } catch (RuntimeException e11) {
                    decoderExceptionE = e(e11);
                }
                if (decoderExceptionE != null) {
                    synchronized (this.f81933b) {
                        this.f81941j = decoderExceptionE;
                    }
                    return false;
                }
            }
            synchronized (this.f81933b) {
                try {
                    if (this.f81942k) {
                        eVar.release();
                    } else if (eVar.f81931e) {
                        this.f81944m++;
                        eVar.release();
                    } else {
                        eVar.f81930c = this.f81944m;
                        this.f81944m = 0;
                        this.f81935d.addLast(eVar);
                    }
                    k(decoderInputBuffer);
                } finally {
                }
            }
            return true;
        }
    }

    private void i() {
        if (b()) {
            this.f81933b.notify();
        }
    }

    private void j() throws DecoderException {
        DecoderException decoderException = this.f81941j;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    private void k(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.clear();
        DecoderInputBuffer[] decoderInputBufferArr = this.f81936e;
        int i10 = this.f81938g;
        this.f81938g = i10 + 1;
        decoderInputBufferArr[i10] = decoderInputBuffer;
    }

    private void m(e eVar) {
        eVar.clear();
        e[] eVarArr = this.f81937f;
        int i10 = this.f81939h;
        this.f81939h = i10 + 1;
        eVarArr[i10] = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (g());
    }

    protected abstract DecoderInputBuffer c();

    protected abstract e d();

    protected abstract DecoderException e(Throwable th);

    protected abstract DecoderException f(DecoderInputBuffer decoderInputBuffer, e eVar, boolean z10);

    @Override // q7.d
    public final void flush() {
        synchronized (this.f81933b) {
            try {
                this.f81942k = true;
                this.f81944m = 0;
                DecoderInputBuffer decoderInputBuffer = this.f81940i;
                if (decoderInputBuffer != null) {
                    k(decoderInputBuffer);
                    this.f81940i = null;
                }
                while (!this.f81934c.isEmpty()) {
                    k((DecoderInputBuffer) this.f81934c.removeFirst());
                }
                while (!this.f81935d.isEmpty()) {
                    ((e) this.f81935d.removeFirst()).release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // q7.d
    public abstract /* synthetic */ String getName();

    protected final boolean h(long j10) {
        boolean z10;
        synchronized (this.f81933b) {
            long j11 = this.f81945n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    protected void l(e eVar) {
        synchronized (this.f81933b) {
            m(eVar);
            i();
        }
    }

    protected final void o(int i10) {
        Assertions.checkState(this.f81938g == this.f81936e.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f81936e) {
            decoderInputBuffer.ensureSpaceForWrite(i10);
        }
    }

    @Override // q7.d
    @CallSuper
    public void release() {
        synchronized (this.f81933b) {
            this.f81943l = true;
            this.f81933b.notify();
        }
        try {
            this.f81932a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // q7.d
    public final void setOutputStartTimeUs(long j10) {
        synchronized (this.f81933b) {
            try {
                Assertions.checkState(this.f81938g == this.f81936e.length || this.f81942k);
                this.f81945n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // q7.d
    @Nullable
    public final DecoderInputBuffer dequeueInputBuffer() throws DecoderException {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f81933b) {
            j();
            Assertions.checkState(this.f81940i == null);
            int i10 = this.f81938g;
            if (i10 == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f81936e;
                int i11 = i10 - 1;
                this.f81938g = i11;
                decoderInputBuffer = decoderInputBufferArr[i11];
            }
            this.f81940i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // q7.d
    @Nullable
    public final e dequeueOutputBuffer() throws DecoderException {
        synchronized (this.f81933b) {
            try {
                j();
                if (this.f81935d.isEmpty()) {
                    return null;
                }
                return (e) this.f81935d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // q7.d
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws DecoderException {
        synchronized (this.f81933b) {
            j();
            Assertions.checkArgument(decoderInputBuffer == this.f81940i);
            this.f81934c.addLast(decoderInputBuffer);
            i();
            this.f81940i = null;
        }
    }
}
