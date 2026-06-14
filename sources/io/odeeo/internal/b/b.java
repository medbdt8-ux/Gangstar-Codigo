package io.odeeo.internal.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class b extends c {
    public b(i iVar, d dVar, long j10, int i10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f70350a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = j10 + ((long) (i10 * 16));
        this.f70348a = iVar.c(byteBufferAllocate, j11);
        this.f70349b = iVar.c(byteBufferAllocate, j11 + 8);
    }
}
