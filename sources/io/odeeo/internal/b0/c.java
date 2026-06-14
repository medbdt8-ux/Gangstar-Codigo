package io.odeeo.internal.b0;

import io.odeeo.internal.s0.e0;
import io.odeeo.internal.s0.w;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends io.odeeo.internal.u.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f70371a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f70372b = new w();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f70373c;

    @Override // io.odeeo.internal.u.g
    public io.odeeo.internal.u.a a(io.odeeo.internal.u.d dVar, ByteBuffer byteBuffer) {
        e0 e0Var = this.f70373c;
        if (e0Var == null || dVar.f75280i != e0Var.getTimestampOffsetUs()) {
            e0 e0Var2 = new e0(dVar.f72048e);
            this.f70373c = e0Var2;
            e0Var2.adjustSampleTimestamp(dVar.f72048e - dVar.f75280i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f70371a.reset(bArrArray, iLimit);
        this.f70372b.reset(bArrArray, iLimit);
        this.f70372b.skipBits(39);
        long bits = (((long) this.f70372b.readBits(1)) << 32) | ((long) this.f70372b.readBits(32));
        this.f70372b.skipBits(20);
        int bits2 = this.f70372b.readBits(12);
        int bits3 = this.f70372b.readBits(8);
        this.f70371a.skipBytes(14);
        a.b bVarA = bits3 != 0 ? bits3 != 255 ? bits3 != 4 ? bits3 != 5 ? bits3 != 6 ? null : g.a(this.f70371a, bits, this.f70373c) : d.a(this.f70371a, bits, this.f70373c) : f.a(this.f70371a) : a.a(this.f70371a, bits2, bits) : new e();
        return bVarA == null ? new io.odeeo.internal.u.a(new a.b[0]) : new io.odeeo.internal.u.a(bVarA);
    }
}
