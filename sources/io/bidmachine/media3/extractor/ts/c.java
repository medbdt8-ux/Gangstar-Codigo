package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.Ac3Util;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f62535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f62536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f62538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f62543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Format f62544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f62546n;

    public c(String str) {
        this(null, 0, str);
    }

    private boolean a(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.bytesLeft(), i10 - this.f62541i);
        vVar.readBytes(bArr, this.f62541i, iMin);
        int i11 = this.f62541i + iMin;
        this.f62541i = i11;
        return i11 == i10;
    }

    private void b() {
        this.f62533a.setPosition(0);
        Ac3Util.b ac3SyncframeInfo = Ac3Util.parseAc3SyncframeInfo(this.f62533a);
        Format format = this.f62544l;
        if (format == null || ac3SyncframeInfo.f61476d != format.E || ac3SyncframeInfo.f61475c != format.F || !Objects.equals(ac3SyncframeInfo.f61473a, format.f57309o)) {
            Format.b peakBitrate = new Format.b().setId(this.f62538f).setContainerMimeType(this.f62537e).setSampleMimeType(ac3SyncframeInfo.f61473a).setChannelCount(ac3SyncframeInfo.f61476d).setSampleRate(ac3SyncframeInfo.f61475c).setLanguage(this.f62535c).setRoleFlags(this.f62536d).setPeakBitrate(ac3SyncframeInfo.f61479g);
            if ("audio/ac3".equals(ac3SyncframeInfo.f61473a)) {
                peakBitrate.setAverageBitrate(ac3SyncframeInfo.f61479g);
            }
            Format formatBuild = peakBitrate.build();
            this.f62544l = formatBuild;
            this.f62539g.format(formatBuild);
        }
        this.f62545m = ac3SyncframeInfo.f61477e;
        this.f62543k = (((long) ac3SyncframeInfo.f61478f) * 1000000) / ((long) this.f62544l.F);
    }

    private boolean c(io.bidmachine.media3.common.util.v vVar) {
        while (true) {
            if (vVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.f62542j) {
                int unsignedByte = vVar.readUnsignedByte();
                if (unsignedByte == 119) {
                    this.f62542j = false;
                    return true;
                }
                this.f62542j = unsignedByte == 11;
            } else {
                this.f62542j = vVar.readUnsignedByte() == 11;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        Assertions.checkStateNotNull(this.f62539g);
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62540h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(vVar.bytesLeft(), this.f62545m - this.f62541i);
                        this.f62539g.sampleData(vVar, iMin);
                        int i11 = this.f62541i + iMin;
                        this.f62541i = i11;
                        if (i11 == this.f62545m) {
                            Assertions.checkState(this.f62546n != -9223372036854775807L);
                            this.f62539g.sampleMetadata(this.f62546n, 1, this.f62545m, 0, null);
                            this.f62546n += this.f62543k;
                            this.f62540h = 0;
                        }
                    }
                } else if (a(vVar, this.f62534b.getData(), 128)) {
                    b();
                    this.f62534b.setPosition(0);
                    this.f62539g.sampleData(this.f62534b, 128);
                    this.f62540h = 2;
                }
            } else if (c(vVar)) {
                this.f62540h = 1;
                this.f62534b.getData()[0] = 11;
                this.f62534b.getData()[1] = 119;
                this.f62541i = 2;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62538f = dVar.getFormatId();
        this.f62539g = gVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62546n = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62540h = 0;
        this.f62541i = 0;
        this.f62542j = false;
        this.f62546n = -9223372036854775807L;
    }

    public c(@Nullable String str, int i10, String str2) {
        io.bidmachine.media3.common.util.u uVar = new io.bidmachine.media3.common.util.u(new byte[128]);
        this.f62533a = uVar;
        this.f62534b = new io.bidmachine.media3.common.util.v(uVar.f58120a);
        this.f62540h = 0;
        this.f62546n = -9223372036854775807L;
        this.f62535c = str;
        this.f62536d = i10;
        this.f62537e = str2;
    }
}
