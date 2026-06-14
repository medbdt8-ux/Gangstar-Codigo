package k2;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f77395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f77396b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f77397c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f77398d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DecoderInputBuffer[] f77399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f[] f77400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f77402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DecoderInputBuffer f77403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DecoderException f77404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f77405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f77406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f77407m;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.m();
        }
    }

    protected h(DecoderInputBuffer[] decoderInputBufferArr, f[] fVarArr) {
        this.f77399e = decoderInputBufferArr;
        this.f77401g = decoderInputBufferArr.length;
        for (int i10 = 0; i10 < this.f77401g; i10++) {
            this.f77399e[i10] = c();
        }
        this.f77400f = fVarArr;
        this.f77402h = fVarArr.length;
        for (int i11 = 0; i11 < this.f77402h; i11++) {
            this.f77400f[i11] = d();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f77395a = aVar;
        aVar.start();
    }

    private boolean b() {
        return !this.f77397c.isEmpty() && this.f77402h > 0;
    }

    private boolean g() {
        DecoderException decoderExceptionE;
        synchronized (this.f77396b) {
            while (!this.f77406l && !b()) {
                try {
                    this.f77396b.wait();
                } finally {
                }
            }
            if (this.f77406l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f77397c.removeFirst();
            f[] fVarArr = this.f77400f;
            int i10 = this.f77402h - 1;
            this.f77402h = i10;
            f fVar = fVarArr[i10];
            boolean z10 = this.f77405k;
            this.f77405k = false;
            if (decoderInputBuffer.isEndOfStream()) {
                fVar.addFlag(4);
            } else {
                if (decoderInputBuffer.isDecodeOnly()) {
                    fVar.addFlag(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.isFirstSample()) {
                    fVar.addFlag(C.BUFFER_FLAG_FIRST_SAMPLE);
                }
                try {
                    decoderExceptionE = f(decoderInputBuffer, fVar, z10);
                } catch (OutOfMemoryError e10) {
                    decoderExceptionE = e(e10);
                } catch (RuntimeException e11) {
                    decoderExceptionE = e(e11);
                }
                if (decoderExceptionE != null) {
                    synchronized (this.f77396b) {
                        this.f77404j = decoderExceptionE;
                    }
                    return false;
                }
            }
            synchronized (this.f77396b) {
                try {
                    if (this.f77405k) {
                        fVar.release();
                    } else if (fVar.isDecodeOnly()) {
                        this.f77407m++;
                        fVar.release();
                    } else {
                        fVar.f77389c = this.f77407m;
                        this.f77407m = 0;
                        this.f77398d.addLast(fVar);
                    }
                    j(decoderInputBuffer);
                } finally {
                }
            }
            return true;
        }
    }

    private void h() {
        if (b()) {
            this.f77396b.notify();
        }
    }

    private void i() throws DecoderException {
        DecoderException decoderException = this.f77404j;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    private void j(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.clear();
        DecoderInputBuffer[] decoderInputBufferArr = this.f77399e;
        int i10 = this.f77401g;
        this.f77401g = i10 + 1;
        decoderInputBufferArr[i10] = decoderInputBuffer;
    }

    private void l(f fVar) {
        fVar.clear();
        f[] fVarArr = this.f77400f;
        int i10 = this.f77402h;
        this.f77402h = i10 + 1;
        fVarArr[i10] = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (g());
    }

    protected abstract DecoderInputBuffer c();

    protected abstract f d();

    protected abstract DecoderException e(Throwable th);

    protected abstract DecoderException f(DecoderInputBuffer decoderInputBuffer, f fVar, boolean z10);

    @Override // k2.d
    public final void flush() {
        synchronized (this.f77396b) {
            try {
                this.f77405k = true;
                this.f77407m = 0;
                DecoderInputBuffer decoderInputBuffer = this.f77403i;
                if (decoderInputBuffer != null) {
                    j(decoderInputBuffer);
                    this.f77403i = null;
                }
                while (!this.f77397c.isEmpty()) {
                    j((DecoderInputBuffer) this.f77397c.removeFirst());
                }
                while (!this.f77398d.isEmpty()) {
                    ((f) this.f77398d.removeFirst()).release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.d
    public abstract /* synthetic */ String getName();

    protected void k(f fVar) {
        synchronized (this.f77396b) {
            l(fVar);
            h();
        }
    }

    protected final void n(int i10) {
        Assertions.checkState(this.f77401g == this.f77399e.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f77399e) {
            decoderInputBuffer.ensureSpaceForWrite(i10);
        }
    }

    @Override // k2.d
    @CallSuper
    public void release() {
        synchronized (this.f77396b) {
            this.f77406l = true;
            this.f77396b.notify();
        }
        try {
            this.f77395a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // k2.d
    @Nullable
    public final DecoderInputBuffer dequeueInputBuffer() throws DecoderException {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f77396b) {
            i();
            Assertions.checkState(this.f77403i == null);
            int i10 = this.f77401g;
            if (i10 == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f77399e;
                int i11 = i10 - 1;
                this.f77401g = i11;
                decoderInputBuffer = decoderInputBufferArr[i11];
            }
            this.f77403i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // k2.d
    @Nullable
    public final f dequeueOutputBuffer() throws DecoderException {
        synchronized (this.f77396b) {
            try {
                i();
                if (this.f77398d.isEmpty()) {
                    return null;
                }
                return (f) this.f77398d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.d
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws DecoderException {
        synchronized (this.f77396b) {
            i();
            Assertions.checkArgument(decoderInputBuffer == this.f77403i);
            this.f77397c.addLast(decoderInputBuffer);
            h();
            this.f77403i = null;
        }
    }
}
