package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MpegAudioUtil.a f62800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f62801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f62802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f62805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f62812n;

    public s(String str) {
        this(null, 0, str);
    }

    private void a(io.bidmachine.media3.common.util.v vVar) {
        byte[] data = vVar.getData();
        int iLimit = vVar.limit();
        for (int position = vVar.getPosition(); position < iLimit; position++) {
            byte b10 = data[position];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f62809k && (b10 & 224) == 224;
            this.f62809k = z10;
            if (z11) {
                vVar.setPosition(position + 1);
                this.f62809k = false;
                this.f62799a.getData()[1] = data[position];
                this.f62807i = 2;
                this.f62806h = 1;
                return;
            }
        }
        vVar.setPosition(iLimit);
    }

    private void b(io.bidmachine.media3.common.util.v vVar) {
        int iMin = Math.min(vVar.bytesLeft(), this.f62811m - this.f62807i);
        this.f62804f.sampleData(vVar, iMin);
        int i10 = this.f62807i + iMin;
        this.f62807i = i10;
        if (i10 < this.f62811m) {
            return;
        }
        Assertions.checkState(this.f62812n != -9223372036854775807L);
        this.f62804f.sampleMetadata(this.f62812n, 1, this.f62811m, 0, null);
        this.f62812n += this.f62810l;
        this.f62807i = 0;
        this.f62806h = 0;
    }

    private void c(io.bidmachine.media3.common.util.v vVar) {
        int iMin = Math.min(vVar.bytesLeft(), 4 - this.f62807i);
        vVar.readBytes(this.f62799a.getData(), this.f62807i, iMin);
        int i10 = this.f62807i + iMin;
        this.f62807i = i10;
        if (i10 < 4) {
            return;
        }
        this.f62799a.setPosition(0);
        if (!this.f62800b.setForHeaderData(this.f62799a.readInt())) {
            this.f62807i = 0;
            this.f62806h = 1;
            return;
        }
        MpegAudioUtil.a aVar = this.f62800b;
        this.f62811m = aVar.f61571c;
        if (!this.f62808j) {
            this.f62810l = (((long) aVar.f61575g) * 1000000) / ((long) aVar.f61572d);
            this.f62804f.format(new Format.b().setId(this.f62805g).setContainerMimeType(this.f62803e).setSampleMimeType(this.f62800b.f61570b).setMaxInputSize(4096).setChannelCount(this.f62800b.f61573e).setSampleRate(this.f62800b.f61572d).setLanguage(this.f62801c).setRoleFlags(this.f62802d).build());
            this.f62808j = true;
        }
        this.f62799a.setPosition(0);
        this.f62804f.sampleData(this.f62799a, 4);
        this.f62806h = 2;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        Assertions.checkStateNotNull(this.f62804f);
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62806h;
            if (i10 == 0) {
                a(vVar);
            } else if (i10 == 1) {
                c(vVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                b(vVar);
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62805g = dVar.getFormatId();
        this.f62804f = gVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62812n = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62806h = 0;
        this.f62807i = 0;
        this.f62809k = false;
        this.f62812n = -9223372036854775807L;
    }

    public s(@Nullable String str, int i10, String str2) {
        this.f62806h = 0;
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(4);
        this.f62799a = vVar;
        vVar.getData()[0] = -1;
        this.f62800b = new MpegAudioUtil.a();
        this.f62812n = -9223372036854775807L;
        this.f62801c = str;
        this.f62802d = i10;
        this.f62803e = str2;
    }
}
