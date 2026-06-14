package io.odeeo.internal.u0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.n;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends io.odeeo.internal.d.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.odeeo.internal.g.g f75291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f75292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f75293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public a f75294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f75295r;

    public b() {
        super(6);
        this.f75291n = new io.odeeo.internal.g.g(1);
        this.f75292o = new x();
    }

    @Override // io.odeeo.internal.d.e
    public void a(t[] tVarArr, long j10, long j11) {
        this.f75293p = j11;
    }

    @Override // io.odeeo.internal.d.e
    public void f() {
        j();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.m0.b
    public void handleMessage(int i10, @Nullable Object obj) throws n {
        if (i10 == 8) {
            this.f75294q = (a) obj;
        } else {
            super.handleMessage(i10, obj);
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        return true;
    }

    public final void j() {
        a aVar = this.f75294q;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void render(long j10, long j11) {
        while (!hasReadStreamToEnd() && this.f75295r < 100000 + j10) {
            this.f75291n.clear();
            if (a(b(), this.f75291n, 0) != -4 || this.f75291n.isEndOfStream()) {
                return;
            }
            io.odeeo.internal.g.g gVar = this.f75291n;
            this.f75295r = gVar.f72048e;
            if (this.f75294q != null && !gVar.isDecodeOnly()) {
                this.f75291n.flip();
                float[] fArrA = a((ByteBuffer) g0.castNonNull(this.f75291n.f72046c));
                if (fArrA != null) {
                    ((a) g0.castNonNull(this.f75294q)).onCameraMotion(this.f75295r - this.f75293p, fArrA);
                }
            }
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.q0
    public int supportsFormat(t tVar) {
        return "application/x-camera-motion".equals(tVar.f71248l) ? q0.create(4) : q0.create(0);
    }

    @Override // io.odeeo.internal.d.e
    public void a(long j10, boolean z10) {
        this.f75295r = Long.MIN_VALUE;
        j();
    }

    @Nullable
    public final float[] a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f75292o.reset(byteBuffer.array(), byteBuffer.limit());
        this.f75292o.setPosition(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f75292o.readLittleEndianInt());
        }
        return fArr;
    }
}
