package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.Ac4Util;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f62562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f62563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f62565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Format f62572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f62573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f62574o;

    public f(String str) {
        this(null, 0, str);
    }

    private boolean a(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.bytesLeft(), i10 - this.f62568i);
        vVar.readBytes(bArr, this.f62568i, iMin);
        int i11 = this.f62568i + iMin;
        this.f62568i = i11;
        return i11 == i10;
    }

    private void b() {
        this.f62560a.setPosition(0);
        Ac4Util.c ac4SyncframeInfo = Ac4Util.parseAc4SyncframeInfo(this.f62560a);
        Format format = this.f62572m;
        if (format == null || ac4SyncframeInfo.f61489c != format.E || ac4SyncframeInfo.f61488b != format.F || !MimeTypes.AUDIO_AC4.equals(format.f57309o)) {
            Format formatBuild = new Format.b().setId(this.f62565f).setContainerMimeType(this.f62564e).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(ac4SyncframeInfo.f61489c).setSampleRate(ac4SyncframeInfo.f61488b).setLanguage(this.f62562c).setRoleFlags(this.f62563d).build();
            this.f62572m = formatBuild;
            this.f62566g.format(formatBuild);
        }
        this.f62573n = ac4SyncframeInfo.f61490d;
        this.f62571l = (((long) ac4SyncframeInfo.f61491e) * 1000000) / ((long) this.f62572m.F);
    }

    private boolean c(io.bidmachine.media3.common.util.v vVar) {
        int unsignedByte;
        while (true) {
            if (vVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.f62569j) {
                unsignedByte = vVar.readUnsignedByte();
                this.f62569j = unsignedByte == 172;
                if (unsignedByte == 64 || unsignedByte == 65) {
                    break;
                }
            } else {
                this.f62569j = vVar.readUnsignedByte() == 172;
            }
        }
        this.f62570k = unsignedByte == 65;
        return true;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        Assertions.checkStateNotNull(this.f62566g);
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62567h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(vVar.bytesLeft(), this.f62573n - this.f62568i);
                        this.f62566g.sampleData(vVar, iMin);
                        int i11 = this.f62568i + iMin;
                        this.f62568i = i11;
                        if (i11 == this.f62573n) {
                            Assertions.checkState(this.f62574o != -9223372036854775807L);
                            this.f62566g.sampleMetadata(this.f62574o, 1, this.f62573n, 0, null);
                            this.f62574o += this.f62571l;
                            this.f62567h = 0;
                        }
                    }
                } else if (a(vVar, this.f62561b.getData(), 16)) {
                    b();
                    this.f62561b.setPosition(0);
                    this.f62566g.sampleData(this.f62561b, 16);
                    this.f62567h = 2;
                }
            } else if (c(vVar)) {
                this.f62567h = 1;
                this.f62561b.getData()[0] = -84;
                this.f62561b.getData()[1] = (byte) (this.f62570k ? 65 : 64);
                this.f62568i = 2;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62565f = dVar.getFormatId();
        this.f62566g = gVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62574o = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62567h = 0;
        this.f62568i = 0;
        this.f62569j = false;
        this.f62570k = false;
        this.f62574o = -9223372036854775807L;
    }

    public f(@Nullable String str, int i10, String str2) {
        io.bidmachine.media3.common.util.u uVar = new io.bidmachine.media3.common.util.u(new byte[16]);
        this.f62560a = uVar;
        this.f62561b = new io.bidmachine.media3.common.util.v(uVar.f58120a);
        this.f62567h = 0;
        this.f62568i = 0;
        this.f62569j = false;
        this.f62570k = false;
        this.f62574o = -9223372036854775807L;
        this.f62562c = str;
        this.f62563d = i10;
        this.f62564e = str2;
    }
}
