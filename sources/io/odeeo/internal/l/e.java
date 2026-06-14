package io.odeeo.internal.l;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.l.d;
import io.odeeo.internal.s0.u;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f72959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f72960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f72962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f72963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72964g;

    public e(io.odeeo.internal.i.x xVar) {
        super(xVar);
        this.f72959b = new x(u.f74946a);
        this.f72960c = new x(4);
    }

    @Override // io.odeeo.internal.l.d
    public boolean a(x xVar) throws d.a {
        int unsignedByte = xVar.readUnsignedByte();
        int i10 = (unsignedByte >> 4) & 15;
        int i11 = unsignedByte & 15;
        if (i11 == 7) {
            this.f72964g = i10;
            return i10 != 5;
        }
        throw new d.a("Video format not supported: " + i11);
    }

    @Override // io.odeeo.internal.l.d
    public void seek() {
        this.f72963f = false;
    }

    @Override // io.odeeo.internal.l.d
    public boolean a(x xVar, long j10) throws g0 {
        int unsignedByte = xVar.readUnsignedByte();
        long int24 = j10 + (((long) xVar.readInt24()) * 1000);
        if (unsignedByte == 0 && !this.f72962e) {
            x xVar2 = new x(new byte[xVar.bytesLeft()]);
            xVar.readBytes(xVar2.getData(), 0, xVar.bytesLeft());
            io.odeeo.internal.t0.a aVar = io.odeeo.internal.t0.a.parse(xVar2);
            this.f72961d = aVar.f75135b;
            this.f72958a.format(new t.b().setSampleMimeType("video/avc").setCodecs(aVar.f75139f).setWidth(aVar.f75136c).setHeight(aVar.f75137d).setPixelWidthHeightRatio(aVar.f75138e).setInitializationData(aVar.f75134a).build());
            this.f72962e = true;
            return false;
        }
        if (unsignedByte != 1 || !this.f72962e) {
            return false;
        }
        int i10 = this.f72964g == 1 ? 1 : 0;
        if (!this.f72963f && i10 == 0) {
            return false;
        }
        byte[] data = this.f72960c.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i11 = 4 - this.f72961d;
        int i12 = 0;
        while (xVar.bytesLeft() > 0) {
            xVar.readBytes(this.f72960c.getData(), i11, this.f72961d);
            this.f72960c.setPosition(0);
            int unsignedIntToInt = this.f72960c.readUnsignedIntToInt();
            this.f72959b.setPosition(0);
            this.f72958a.sampleData(this.f72959b, 4);
            this.f72958a.sampleData(xVar, unsignedIntToInt);
            i12 = i12 + 4 + unsignedIntToInt;
        }
        this.f72958a.sampleMetadata(int24, i10, i12, 0, null);
        this.f72963f = true;
        return true;
    }
}
