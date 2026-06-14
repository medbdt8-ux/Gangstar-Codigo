package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f22044a = new byte[4096];

    @Override // com.google.android.exoplayer2.extractor.h
    public void format(Format format) {
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public /* bridge */ /* synthetic */ int sampleData(f3.d dVar, int i10, boolean z10) throws IOException {
        return super.sampleData(dVar, i10, z10);
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable h.a aVar) {
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public /* bridge */ /* synthetic */ void sampleData(q qVar, int i10) {
        super.sampleData(qVar, i10);
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public int sampleData(f3.d dVar, int i10, boolean z10, int i11) throws IOException {
        int i12 = dVar.read(this.f22044a, 0, Math.min(this.f22044a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.exoplayer2.extractor.h
    public void sampleData(q qVar, int i10, int i11) {
        qVar.skipBytes(i10);
    }
}
