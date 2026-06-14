package io.odeeo.internal.u;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g implements b {
    @Nullable
    public abstract a a(d dVar, ByteBuffer byteBuffer);

    @Override // io.odeeo.internal.u.b
    @Nullable
    public final a decode(d dVar) {
        ByteBuffer byteBuffer = (ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(dVar.f72046c);
        io.odeeo.internal.s0.a.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (dVar.isDecodeOnly()) {
            return null;
        }
        return a(dVar, byteBuffer);
    }
}
