package io.bidmachine.media3.extractor;

import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements e8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f61714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e8.g f61717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f61718g;

    public i(int i10, int i11, String str) {
        this.f61712a = i10;
        this.f61713b = i11;
        this.f61714c = str;
    }

    private void a(String str) {
        k kVarTrack = this.f61717f.track(1024, 4);
        this.f61718g = kVarTrack;
        kVarTrack.format(new Format.b().setContainerMimeType(str).setSampleMimeType(str).build());
        this.f61717f.endTracks();
        this.f61717f.seekMap(new j(-9223372036854775807L));
        this.f61716e = 1;
    }

    private void b(e8.f fVar) throws IOException {
        int iSampleData = ((k) Assertions.checkNotNull(this.f61718g)).sampleData((io.bidmachine.media3.common.f) fVar, 1024, true);
        if (iSampleData != -1) {
            this.f61715d += iSampleData;
            return;
        }
        this.f61716e = 2;
        this.f61718g.sampleMetadata(0L, 1, this.f61715d, 0, null);
        this.f61715d = 0;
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
    public void init(e8.g gVar) {
        this.f61717f = gVar;
        a(this.f61714c);
    }

    @Override // e8.e
    public int read(e8.f fVar, n nVar) throws IOException {
        int i10 = this.f61716e;
        if (i10 == 1) {
            b(fVar);
            return 0;
        }
        if (i10 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        if (j10 == 0 || this.f61716e == 1) {
            this.f61716e = 1;
            this.f61715d = 0;
        }
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        Assertions.checkState((this.f61712a == -1 || this.f61713b == -1) ? false : true);
        v vVar = new v(this.f61713b);
        fVar.peekFully(vVar.getData(), 0, this.f61713b);
        return vVar.readUnsignedShort() == this.f61712a;
    }
}
