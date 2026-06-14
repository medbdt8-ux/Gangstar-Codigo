package io.odeeo.internal.b;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f70364j;

    public g(boolean z10, i iVar) throws IOException {
        this.f70350a = z10;
        this.f70364j = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f70351b = iVar.b(byteBufferAllocate, 16L);
        this.f70352c = iVar.e(byteBufferAllocate, 28L);
        this.f70353d = iVar.e(byteBufferAllocate, 32L);
        this.f70354e = iVar.b(byteBufferAllocate, 42L);
        this.f70355f = iVar.b(byteBufferAllocate, 44L);
        this.f70356g = iVar.b(byteBufferAllocate, 46L);
        this.f70357h = iVar.b(byteBufferAllocate, 48L);
        this.f70358i = iVar.b(byteBufferAllocate, 50L);
    }

    @Override // io.odeeo.internal.b.d
    public c getDynamicStructure(long j10, int i10) throws IOException {
        return new a(this.f70364j, this, j10, i10);
    }

    @Override // io.odeeo.internal.b.d
    public e getProgramHeader(long j10) throws IOException {
        return new j(this.f70364j, this, j10);
    }

    @Override // io.odeeo.internal.b.d
    public f getSectionHeader(int i10) throws IOException {
        return new l(this.f70364j, this, i10);
    }
}
