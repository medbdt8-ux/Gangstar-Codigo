package io.bidmachine.media3.extractor.jpeg;

import androidx.media3.common.MimeTypes;
import e8.f;
import e8.g;
import e8.n;
import io.bidmachine.media3.extractor.i;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements e8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e8.e f61724a;

    public a() {
        this(0);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f61724a.init(gVar);
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        return this.f61724a.read(fVar, nVar);
    }

    @Override // e8.e
    public void release() {
        this.f61724a.release();
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f61724a.seek(j10, j11);
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        return this.f61724a.sniff(fVar);
    }

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f61724a = new i(65496, 2, MimeTypes.IMAGE_JPEG);
        } else {
            this.f61724a = new b();
        }
    }
}
