package io.odeeo.internal.r;

import androidx.core.view.InputDeviceCompat;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class y implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f74587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74588b = new io.odeeo.internal.s0.x(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74592f;

    public y(x xVar) {
        this.f74587a = xVar;
    }

    @Override // io.odeeo.internal.r.d0
    public void consume(io.odeeo.internal.s0.x xVar, int i10) {
        boolean z10 = (i10 & 1) != 0;
        int position = z10 ? xVar.getPosition() + xVar.readUnsignedByte() : -1;
        if (this.f74592f) {
            if (!z10) {
                return;
            }
            this.f74592f = false;
            xVar.setPosition(position);
            this.f74590d = 0;
        }
        while (xVar.bytesLeft() > 0) {
            int i11 = this.f74590d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int unsignedByte = xVar.readUnsignedByte();
                    xVar.setPosition(xVar.getPosition() - 1);
                    if (unsignedByte == 255) {
                        this.f74592f = true;
                        return;
                    }
                }
                int iMin = Math.min(xVar.bytesLeft(), 3 - this.f74590d);
                xVar.readBytes(this.f74588b.getData(), this.f74590d, iMin);
                int i12 = this.f74590d + iMin;
                this.f74590d = i12;
                if (i12 == 3) {
                    this.f74588b.setPosition(0);
                    this.f74588b.setLimit(3);
                    this.f74588b.skipBytes(1);
                    int unsignedByte2 = this.f74588b.readUnsignedByte();
                    int unsignedByte3 = this.f74588b.readUnsignedByte();
                    this.f74591e = (unsignedByte2 & 128) != 0;
                    this.f74589c = (((unsignedByte2 & 15) << 8) | unsignedByte3) + 3;
                    int iCapacity = this.f74588b.capacity();
                    int i13 = this.f74589c;
                    if (iCapacity < i13) {
                        this.f74588b.ensureCapacity(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i13, this.f74588b.capacity() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(xVar.bytesLeft(), this.f74589c - this.f74590d);
                xVar.readBytes(this.f74588b.getData(), this.f74590d, iMin2);
                int i14 = this.f74590d + iMin2;
                this.f74590d = i14;
                int i15 = this.f74589c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f74591e) {
                        this.f74588b.setLimit(i15);
                    } else {
                        if (g0.crc32(this.f74588b.getData(), 0, this.f74589c, -1) != 0) {
                            this.f74592f = true;
                            return;
                        }
                        this.f74588b.setLimit(this.f74589c - 4);
                    }
                    this.f74588b.setPosition(0);
                    this.f74587a.consume(this.f74588b);
                    this.f74590d = 0;
                }
            }
        }
    }

    @Override // io.odeeo.internal.r.d0
    public void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d0.d dVar) {
        this.f74587a.init(e0Var, jVar, dVar);
        this.f74592f = true;
    }

    @Override // io.odeeo.internal.r.d0
    public void seek() {
        this.f74592f = true;
    }
}
