package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import io.odeeo.internal.f.f;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class w implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f71853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f71854c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f71855d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f.a f71856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f.a f71857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f.a f71858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f.a f71859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f71860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public v f71861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f71862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f71863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f71864m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f71865n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f71866o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f71867p;

    public w() {
        f.a aVar = f.a.f71682e;
        this.f71856e = aVar;
        this.f71857f = aVar;
        this.f71858g = aVar;
        this.f71859h = aVar;
        ByteBuffer byteBuffer = f.f71681a;
        this.f71862k = byteBuffer;
        this.f71863l = byteBuffer.asShortBuffer();
        this.f71864m = byteBuffer;
        this.f71853b = -1;
    }

    @Override // io.odeeo.internal.f.f
    public f.a configure(f.a aVar) throws f.b {
        if (aVar.f71685c != 2) {
            throw new f.b(aVar);
        }
        int i10 = this.f71853b;
        if (i10 == -1) {
            i10 = aVar.f71683a;
        }
        this.f71856e = aVar;
        f.a aVar2 = new f.a(i10, aVar.f71684b, 2);
        this.f71857f = aVar2;
        this.f71860i = true;
        return aVar2;
    }

    @Override // io.odeeo.internal.f.f
    public void flush() {
        if (isActive()) {
            f.a aVar = this.f71856e;
            this.f71858g = aVar;
            f.a aVar2 = this.f71857f;
            this.f71859h = aVar2;
            if (this.f71860i) {
                this.f71861j = new v(aVar.f71683a, aVar.f71684b, this.f71854c, this.f71855d, aVar2.f71683a);
            } else {
                v vVar = this.f71861j;
                if (vVar != null) {
                    vVar.flush();
                }
            }
        }
        this.f71864m = f.f71681a;
        this.f71865n = 0L;
        this.f71866o = 0L;
        this.f71867p = false;
    }

    public long getMediaDuration(long j10) {
        if (this.f71866o < 1024) {
            return (long) (((double) this.f71854c) * j10);
        }
        long pendingInputBytes = this.f71865n - ((long) ((v) io.odeeo.internal.s0.a.checkNotNull(this.f71861j)).getPendingInputBytes());
        int i10 = this.f71859h.f71683a;
        int i11 = this.f71858g.f71683a;
        return i10 == i11 ? g0.scaleLargeTimestamp(j10, pendingInputBytes, this.f71866o) : g0.scaleLargeTimestamp(j10, pendingInputBytes * ((long) i10), this.f71866o * ((long) i11));
    }

    @Override // io.odeeo.internal.f.f
    public ByteBuffer getOutput() {
        int outputSize;
        v vVar = this.f71861j;
        if (vVar != null && (outputSize = vVar.getOutputSize()) > 0) {
            if (this.f71862k.capacity() < outputSize) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(outputSize).order(ByteOrder.nativeOrder());
                this.f71862k = byteBufferOrder;
                this.f71863l = byteBufferOrder.asShortBuffer();
            } else {
                this.f71862k.clear();
                this.f71863l.clear();
            }
            vVar.getOutput(this.f71863l);
            this.f71866o += (long) outputSize;
            this.f71862k.limit(outputSize);
            this.f71864m = this.f71862k;
        }
        ByteBuffer byteBuffer = this.f71864m;
        this.f71864m = f.f71681a;
        return byteBuffer;
    }

    @Override // io.odeeo.internal.f.f
    public boolean isActive() {
        return this.f71857f.f71683a != -1 && (Math.abs(this.f71854c - 1.0f) >= 1.0E-4f || Math.abs(this.f71855d - 1.0f) >= 1.0E-4f || this.f71857f.f71683a != this.f71856e.f71683a);
    }

    @Override // io.odeeo.internal.f.f
    public boolean isEnded() {
        v vVar;
        return this.f71867p && ((vVar = this.f71861j) == null || vVar.getOutputSize() == 0);
    }

    @Override // io.odeeo.internal.f.f
    public void queueEndOfStream() {
        v vVar = this.f71861j;
        if (vVar != null) {
            vVar.queueEndOfStream();
        }
        this.f71867p = true;
    }

    @Override // io.odeeo.internal.f.f
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            v vVar = (v) io.odeeo.internal.s0.a.checkNotNull(this.f71861j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f71865n += (long) iRemaining;
            vVar.queueInput(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // io.odeeo.internal.f.f
    public void reset() {
        this.f71854c = 1.0f;
        this.f71855d = 1.0f;
        f.a aVar = f.a.f71682e;
        this.f71856e = aVar;
        this.f71857f = aVar;
        this.f71858g = aVar;
        this.f71859h = aVar;
        ByteBuffer byteBuffer = f.f71681a;
        this.f71862k = byteBuffer;
        this.f71863l = byteBuffer.asShortBuffer();
        this.f71864m = byteBuffer;
        this.f71853b = -1;
        this.f71860i = false;
        this.f71861j = null;
        this.f71865n = 0L;
        this.f71866o = 0L;
        this.f71867p = false;
    }

    public void setOutputSampleRateHz(int i10) {
        this.f71853b = i10;
    }

    public void setPitch(float f10) {
        if (this.f71855d != f10) {
            this.f71855d = f10;
            this.f71860i = true;
        }
    }

    public void setSpeed(float f10) {
        if (this.f71854c != f10) {
            this.f71854c = f10;
            this.f71860i = true;
        }
    }
}
