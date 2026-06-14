package io.odeeo.internal.w;

import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.d;
import io.odeeo.internal.u.g;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends g {
    @Override // io.odeeo.internal.u.g
    public io.odeeo.internal.u.a a(d dVar, ByteBuffer byteBuffer) {
        return new io.odeeo.internal.u.a(decode(new x(byteBuffer.array(), byteBuffer.limit())));
    }

    public a decode(x xVar) {
        return new a((String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString()), (String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString()), xVar.readLong(), xVar.readLong(), Arrays.copyOfRange(xVar.getData(), xVar.getPosition(), xVar.limit()));
    }
}
