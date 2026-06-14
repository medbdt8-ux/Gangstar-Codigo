package io.odeeo.internal.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class m extends f {
    public m(i iVar, d dVar, int i10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f70350a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f70363a = iVar.e(byteBufferAllocate, dVar.f70353d + ((long) (i10 * dVar.f70356g)) + 44);
    }
}
