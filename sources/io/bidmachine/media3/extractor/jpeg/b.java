package io.bidmachine.media3.extractor.jpeg;

import androidx.media3.common.MimeTypes;
import e8.f;
import e8.g;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.mp4.Mp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class b implements e8.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f61726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61729e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r8.a f61731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f61732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f61733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Mp4Extractor f61734j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f61725a = new v(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f61730f = -1;

    private void a(f fVar) throws IOException {
        this.f61725a.reset(2);
        fVar.peekFully(this.f61725a.getData(), 0, 2);
        fVar.advancePeekPosition(this.f61725a.readUnsignedShort() - 2);
    }

    private void b() {
        ((g) Assertions.checkNotNull(this.f61726b)).endTracks();
        this.f61726b.seekMap(new h.b(-9223372036854775807L));
        this.f61727c = 6;
    }

    private static r8.a c(String str, long j10) {
        c cVar;
        if (j10 == -1 || (cVar = XmpMotionPhotoDescriptionParser.parse(str)) == null) {
            return null;
        }
        return cVar.getMotionPhotoMetadata(j10);
    }

    private void d(r8.a aVar) {
        ((g) Assertions.checkNotNull(this.f61726b)).track(1024, 4).format(new Format.b().setContainerMimeType(MimeTypes.IMAGE_JPEG).setMetadata(new r(aVar)).build());
    }

    private int e(f fVar) throws IOException {
        this.f61725a.reset(2);
        fVar.peekFully(this.f61725a.getData(), 0, 2);
        return this.f61725a.readUnsignedShort();
    }

    private void f(f fVar) throws IOException {
        this.f61725a.reset(2);
        fVar.readFully(this.f61725a.getData(), 0, 2);
        int unsignedShort = this.f61725a.readUnsignedShort();
        this.f61728d = unsignedShort;
        if (unsignedShort == 65498) {
            if (this.f61730f != -1) {
                this.f61727c = 4;
                return;
            } else {
                b();
                return;
            }
        }
        if ((unsignedShort < 65488 || unsignedShort > 65497) && unsignedShort != 65281) {
            this.f61727c = 1;
        }
    }

    private void g(f fVar) throws IOException {
        String nullTerminatedString;
        if (this.f61728d == 65505) {
            v vVar = new v(this.f61729e);
            fVar.readFully(vVar.getData(), 0, this.f61729e);
            if (this.f61731g == null && "http://ns.adobe.com/xap/1.0/".equals(vVar.readNullTerminatedString()) && (nullTerminatedString = vVar.readNullTerminatedString()) != null) {
                r8.a aVarC = c(nullTerminatedString, fVar.getLength());
                this.f61731g = aVarC;
                if (aVarC != null) {
                    this.f61730f = aVarC.f82338d;
                }
            }
        } else {
            fVar.skipFully(this.f61729e);
        }
        this.f61727c = 0;
    }

    private void h(f fVar) throws IOException {
        this.f61725a.reset(2);
        fVar.readFully(this.f61725a.getData(), 0, 2);
        this.f61729e = this.f61725a.readUnsignedShort() - 2;
        this.f61727c = 2;
    }

    private void i(f fVar) {
        if (!fVar.peekFully(this.f61725a.getData(), 0, 1, true)) {
            b();
            return;
        }
        fVar.resetPeekPosition();
        if (this.f61734j == null) {
            this.f61734j = new Mp4Extractor(SubtitleParser.a.f62169a, 8);
        }
        d dVar = new d(fVar, this.f61730f);
        this.f61733i = dVar;
        if (!this.f61734j.sniff(dVar)) {
            b();
        } else {
            this.f61734j.init(new e(this.f61730f, (g) Assertions.checkNotNull(this.f61726b)));
            j();
        }
    }

    private void j() {
        d((r8.a) Assertions.checkNotNull(this.f61731g));
        this.f61727c = 5;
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
        this.f61726b = gVar;
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        int i10 = this.f61727c;
        if (i10 == 0) {
            f(fVar);
            return 0;
        }
        if (i10 == 1) {
            h(fVar);
            return 0;
        }
        if (i10 == 2) {
            g(fVar);
            return 0;
        }
        if (i10 == 4) {
            long position = fVar.getPosition();
            long j10 = this.f61730f;
            if (position != j10) {
                nVar.f54617a = j10;
                return 1;
            }
            i(fVar);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f61733i == null || fVar != this.f61732h) {
            this.f61732h = fVar;
            this.f61733i = new d(fVar, this.f61730f);
        }
        int i11 = ((Mp4Extractor) Assertions.checkNotNull(this.f61734j)).read(this.f61733i, nVar);
        if (i11 == 1) {
            nVar.f54617a += this.f61730f;
        }
        return i11;
    }

    @Override // e8.e
    public void release() {
        Mp4Extractor mp4Extractor = this.f61734j;
        if (mp4Extractor != null) {
            mp4Extractor.release();
        }
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f61727c = 0;
            this.f61734j = null;
        } else if (this.f61727c == 5) {
            ((Mp4Extractor) Assertions.checkNotNull(this.f61734j)).seek(j10, j11);
        }
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        if (e(fVar) != 65496) {
            return false;
        }
        int iE = e(fVar);
        this.f61728d = iE;
        if (iE == 65504) {
            a(fVar);
            this.f61728d = e(fVar);
        }
        if (this.f61728d != 65505) {
            return false;
        }
        fVar.advancePeekPosition(2);
        this.f61725a.reset(6);
        fVar.peekFully(this.f61725a.getData(), 0, 6);
        return this.f61725a.readUnsignedInt() == 1165519206 && this.f61725a.readUnsignedShort() == 0;
    }
}
