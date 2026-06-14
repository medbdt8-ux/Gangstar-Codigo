package com.google.android.exoplayer2.extractor.jpeg;

import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.f;
import l2.g;
import l2.h;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f22115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22118e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MotionPhotoMetadata f22120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f22121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f22122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.mp4.g f22123j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f22114a = new q(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22119f = -1;

    private void a(g gVar) throws IOException {
        this.f22114a.reset(2);
        gVar.peekFully(this.f22114a.getData(), 0, 2);
        gVar.advancePeekPosition(this.f22114a.readUnsignedShort() - 2);
    }

    private void b() {
        d(new Metadata.Entry[0]);
        ((h) Assertions.checkNotNull(this.f22115b)).endTracks();
        this.f22115b.seekMap(new g.b(-9223372036854775807L));
        this.f22116c = 6;
    }

    private static MotionPhotoMetadata c(String str, long j10) {
        b bVar;
        if (j10 == -1 || (bVar = XmpMotionPhotoDescriptionParser.parse(str)) == null) {
            return null;
        }
        return bVar.getMotionPhotoMetadata(j10);
    }

    private void d(Metadata.Entry... entryArr) {
        ((h) Assertions.checkNotNull(this.f22115b)).track(1024, 4).format(new Format.b().setContainerMimeType(MimeTypes.IMAGE_JPEG).setMetadata(new Metadata(entryArr)).build());
    }

    private int e(l2.g gVar) throws IOException {
        this.f22114a.reset(2);
        gVar.peekFully(this.f22114a.getData(), 0, 2);
        return this.f22114a.readUnsignedShort();
    }

    private void f(l2.g gVar) throws IOException {
        this.f22114a.reset(2);
        gVar.readFully(this.f22114a.getData(), 0, 2);
        int unsignedShort = this.f22114a.readUnsignedShort();
        this.f22117d = unsignedShort;
        if (unsignedShort == 65498) {
            if (this.f22119f != -1) {
                this.f22116c = 4;
                return;
            } else {
                b();
                return;
            }
        }
        if ((unsignedShort < 65488 || unsignedShort > 65497) && unsignedShort != 65281) {
            this.f22116c = 1;
        }
    }

    private void g(l2.g gVar) throws IOException {
        String nullTerminatedString;
        if (this.f22117d == 65505) {
            q qVar = new q(this.f22118e);
            gVar.readFully(qVar.getData(), 0, this.f22118e);
            if (this.f22120g == null && "http://ns.adobe.com/xap/1.0/".equals(qVar.readNullTerminatedString()) && (nullTerminatedString = qVar.readNullTerminatedString()) != null) {
                MotionPhotoMetadata motionPhotoMetadataC = c(nullTerminatedString, gVar.getLength());
                this.f22120g = motionPhotoMetadataC;
                if (motionPhotoMetadataC != null) {
                    this.f22119f = motionPhotoMetadataC.f23214e;
                }
            }
        } else {
            gVar.skipFully(this.f22118e);
        }
        this.f22116c = 0;
    }

    private void h(l2.g gVar) throws IOException {
        this.f22114a.reset(2);
        gVar.readFully(this.f22114a.getData(), 0, 2);
        this.f22118e = this.f22114a.readUnsignedShort() - 2;
        this.f22116c = 2;
    }

    private void i(l2.g gVar) {
        if (!gVar.peekFully(this.f22114a.getData(), 0, 1, true)) {
            b();
            return;
        }
        gVar.resetPeekPosition();
        if (this.f22123j == null) {
            this.f22123j = new com.google.android.exoplayer2.extractor.mp4.g();
        }
        c cVar = new c(gVar, this.f22119f);
        this.f22122i = cVar;
        if (!this.f22123j.sniff(cVar)) {
            b();
        } else {
            this.f22123j.init(new d(this.f22119f, (h) Assertions.checkNotNull(this.f22115b)));
            j();
        }
    }

    private void j() {
        d((Metadata.Entry) Assertions.checkNotNull(this.f22120g));
        this.f22116c = 5;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f22115b = hVar;
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        int i10 = this.f22116c;
        if (i10 == 0) {
            f(gVar);
            return 0;
        }
        if (i10 == 1) {
            h(gVar);
            return 0;
        }
        if (i10 == 2) {
            g(gVar);
            return 0;
        }
        if (i10 == 4) {
            long position = gVar.getPosition();
            long j10 = this.f22119f;
            if (position != j10) {
                nVar.f79715a = j10;
                return 1;
            }
            i(gVar);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f22122i == null || gVar != this.f22121h) {
            this.f22121h = gVar;
            this.f22122i = new c(gVar, this.f22119f);
        }
        int i11 = ((com.google.android.exoplayer2.extractor.mp4.g) Assertions.checkNotNull(this.f22123j)).read(this.f22122i, nVar);
        if (i11 == 1) {
            nVar.f79715a += this.f22119f;
        }
        return i11;
    }

    @Override // l2.f
    public void release() {
        com.google.android.exoplayer2.extractor.mp4.g gVar = this.f22123j;
        if (gVar != null) {
            gVar.release();
        }
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f22116c = 0;
            this.f22123j = null;
        } else if (this.f22116c == 5) {
            ((com.google.android.exoplayer2.extractor.mp4.g) Assertions.checkNotNull(this.f22123j)).seek(j10, j11);
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        if (e(gVar) != 65496) {
            return false;
        }
        int iE = e(gVar);
        this.f22117d = iE;
        if (iE == 65504) {
            a(gVar);
            this.f22117d = e(gVar);
        }
        if (this.f22117d != 65505) {
            return false;
        }
        gVar.advancePeekPosition(2);
        this.f22114a.reset(6);
        gVar.peekFully(this.f22114a.getData(), 0, 6);
        return this.f22114a.readUnsignedInt() == 1165519206 && this.f22114a.readUnsignedShort() == 0;
    }
}
