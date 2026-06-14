package k8;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import androidx.media3.extractor.mp4.Sniffer;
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
    private final v f77466a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f77467b = new i(-1, -1, MimeTypes.IMAGE_HEIF);

    private boolean a(f fVar, int i10) throws IOException {
        this.f77466a.reset(4);
        fVar.peekFully(this.f77466a.getData(), 0, 4);
        return this.f77466a.readUnsignedInt() == ((long) i10);
    }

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
        this.f77467b.init(gVar);
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        return this.f77467b.read(fVar, nVar);
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f77467b.seek(j10, j11);
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        fVar.advancePeekPosition(4);
        return a(fVar, Atom.TYPE_ftyp) && a(fVar, Sniffer.BRAND_HEIC);
    }

    @Override // e8.e
    public void release() {
    }
}
