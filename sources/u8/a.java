package u8;

import androidx.media3.common.MimeTypes;
import e8.e;
import e8.f;
import e8.g;
import e8.n;
import io.bidmachine.media3.extractor.i;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f82747a = new i(35152, 2, MimeTypes.IMAGE_PNG);

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f82747a.init(gVar);
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        return this.f82747a.read(fVar, nVar);
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f82747a.seek(j10, j11);
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        return this.f82747a.sniff(fVar);
    }

    @Override // e8.e
    public void release() {
    }
}
