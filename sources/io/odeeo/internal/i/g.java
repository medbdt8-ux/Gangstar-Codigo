package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.x;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72535a = new byte[4096];

    @Override // io.odeeo.internal.i.x
    public void format(io.odeeo.internal.d.t tVar) {
    }

    @Override // io.odeeo.internal.i.x
    public /* bridge */ /* synthetic */ int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10) throws IOException {
        return super.sampleData(gVar, i10, z10);
    }

    @Override // io.odeeo.internal.i.x
    public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable x.a aVar) {
    }

    @Override // io.odeeo.internal.i.x
    public /* bridge */ /* synthetic */ void sampleData(io.odeeo.internal.s0.x xVar, int i10) {
        super.sampleData(xVar, i10);
    }

    @Override // io.odeeo.internal.i.x
    public int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10, int i11) throws IOException {
        int i12 = gVar.read(this.f72535a, 0, Math.min(this.f72535a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // io.odeeo.internal.i.x
    public void sampleData(io.odeeo.internal.s0.x xVar, int i10, int i11) {
        xVar.skipBytes(i10);
    }
}
