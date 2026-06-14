package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f61656a = new byte[4096];

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void durationUs(long j10) {
        super.durationUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public void format(Format format) {
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
        return super.sampleData(fVar, i10, z10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable k.a aVar) {
    }

    @Override // io.bidmachine.media3.extractor.k
    public /* bridge */ /* synthetic */ void sampleData(v vVar, int i10) {
        super.sampleData(vVar, i10);
    }

    @Override // io.bidmachine.media3.extractor.k
    public int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException {
        int i12 = fVar.read(this.f61656a, 0, Math.min(this.f61656a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // io.bidmachine.media3.extractor.k
    public void sampleData(v vVar, int i10, int i11) {
        vVar.skipBytes(i10);
    }
}
