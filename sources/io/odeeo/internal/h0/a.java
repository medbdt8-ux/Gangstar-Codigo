package io.odeeo.internal.h0;

import io.odeeo.internal.f0.e;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.s0.x;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f72315o;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        x xVar = new x(list.get(0));
        this.f72315o = new b(xVar.readUnsignedShort(), xVar.readUnsignedShort());
    }

    @Override // io.odeeo.internal.f0.e
    public f a(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f72315o.reset();
        }
        return new c(this.f72315o.decode(bArr, i10));
    }
}
