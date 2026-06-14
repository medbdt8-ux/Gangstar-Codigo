package a9;

import androidx.media3.common.MimeTypes;
import e8.e;
import e8.f;
import e8.g;
import e8.n;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.i;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f3415a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3416b = new i(-1, -1, MimeTypes.IMAGE_WEBP);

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
        this.f3416b.init(gVar);
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        return this.f3416b.read(fVar, nVar);
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f3416b.seek(j10, j11);
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        this.f3415a.reset(4);
        fVar.peekFully(this.f3415a.getData(), 0, 4);
        if (this.f3415a.readUnsignedInt() != 1380533830) {
            return false;
        }
        fVar.advancePeekPosition(4);
        this.f3415a.reset(4);
        fVar.peekFully(this.f3415a.getData(), 0, 4);
        return this.f3415a.readUnsignedInt() == 1464156752;
    }

    @Override // e8.e
    public void release() {
    }
}
