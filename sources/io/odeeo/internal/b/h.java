package io.odeeo.internal.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class h extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f70365j;

    public h(boolean z10, i iVar) throws IOException {
        this.f70350a = z10;
        this.f70365j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f70351b = iVar.b(byteBufferAllocate, 16L);
        this.f70352c = iVar.c(byteBufferAllocate, 32L);
        this.f70353d = iVar.c(byteBufferAllocate, 40L);
        this.f70354e = iVar.b(byteBufferAllocate, 54L);
        this.f70355f = iVar.b(byteBufferAllocate, 56L);
        this.f70356g = iVar.b(byteBufferAllocate, 58L);
        this.f70357h = iVar.b(byteBufferAllocate, 60L);
        this.f70358i = iVar.b(byteBufferAllocate, 62L);
    }

    @Override // io.odeeo.internal.b.d
    public c getDynamicStructure(long j10, int i10) throws IOException {
        return new b(this.f70365j, this, j10, i10);
    }

    @Override // io.odeeo.internal.b.d
    public e getProgramHeader(long j10) throws IOException {
        return new k(this.f70365j, this, j10);
    }

    @Override // io.odeeo.internal.b.d
    public f getSectionHeader(int i10) throws IOException {
        return new m(this.f70365j, this, i10);
    }
}
