package io.odeeo.internal.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class j extends e {
    public j(i iVar, d dVar, long j10) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f70350a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = dVar.f70352c + (j10 * ((long) dVar.f70354e));
        this.f70359a = iVar.e(byteBufferAllocate, j11);
        this.f70360b = iVar.e(byteBufferAllocate, 4 + j11);
        this.f70361c = iVar.e(byteBufferAllocate, 8 + j11);
        this.f70362d = iVar.e(byteBufferAllocate, j11 + 20);
    }
}
