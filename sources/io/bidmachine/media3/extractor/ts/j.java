package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.DtsUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62613a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f62615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f62616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f62618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62619g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f62623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Format f62624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62625m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f62626n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62620h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f62629q = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f62614b = new AtomicInteger();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62627o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62628p = -1;

    public j(@Nullable String str, int i10, int i11, String str2) {
        this.f62613a = new io.bidmachine.media3.common.util.v(new byte[i11]);
        this.f62615c = str;
        this.f62616d = i10;
        this.f62617e = str2;
    }

    private boolean a(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.bytesLeft(), i10 - this.f62621i);
        vVar.readBytes(bArr, this.f62621i, iMin);
        int i11 = this.f62621i + iMin;
        this.f62621i = i11;
        return i11 == i10;
    }

    private void b() {
        byte[] data = this.f62613a.getData();
        if (this.f62624l == null) {
            Format dtsFormat = DtsUtil.parseDtsFormat(data, this.f62618f, this.f62615c, this.f62616d, this.f62617e, null);
            this.f62624l = dtsFormat;
            this.f62619g.format(dtsFormat);
        }
        this.f62625m = DtsUtil.getDtsFrameSize(data);
        this.f62623k = Ints.checkedCast(Util.sampleCountToDurationUs(DtsUtil.parseDtsAudioSampleCount(data), this.f62624l.F));
    }

    private void c() throws ParserException {
        DtsUtil.b dtsHdHeader = DtsUtil.parseDtsHdHeader(this.f62613a.getData());
        f(dtsHdHeader);
        this.f62625m = dtsHdHeader.f61542d;
        long j10 = dtsHdHeader.f61543e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f62623k = j10;
    }

    private void d() throws ParserException {
        DtsUtil.b dtsUhdHeader = DtsUtil.parseDtsUhdHeader(this.f62613a.getData(), this.f62614b);
        if (this.f62626n == 3) {
            f(dtsUhdHeader);
        }
        this.f62625m = dtsUhdHeader.f61542d;
        long j10 = dtsUhdHeader.f61543e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f62623k = j10;
    }

    private boolean e(io.bidmachine.media3.common.util.v vVar) {
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62622j << 8;
            this.f62622j = i10;
            int unsignedByte = i10 | vVar.readUnsignedByte();
            this.f62622j = unsignedByte;
            int frameType = DtsUtil.getFrameType(unsignedByte);
            this.f62626n = frameType;
            if (frameType != 0) {
                byte[] data = this.f62613a.getData();
                int i11 = this.f62622j;
                data[0] = (byte) ((i11 >> 24) & 255);
                data[1] = (byte) ((i11 >> 16) & 255);
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                this.f62621i = 4;
                this.f62622j = 0;
                return true;
            }
        }
        return false;
    }

    private void f(DtsUtil.b bVar) {
        int i10;
        int i11 = bVar.f61540b;
        if (i11 == -2147483647 || (i10 = bVar.f61541c) == -1) {
            return;
        }
        Format format = this.f62624l;
        if (format != null && i10 == format.E && i11 == format.F && Objects.equals(bVar.f61539a, format.f57309o)) {
            return;
        }
        Format format2 = this.f62624l;
        Format formatBuild = (format2 == null ? new Format.b() : format2.buildUpon()).setId(this.f62618f).setContainerMimeType(this.f62617e).setSampleMimeType(bVar.f61539a).setChannelCount(bVar.f61541c).setSampleRate(bVar.f61540b).setLanguage(this.f62615c).setRoleFlags(this.f62616d).build();
        this.f62624l = formatBuild;
        this.f62619g.format(formatBuild);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) throws ParserException {
        Assertions.checkStateNotNull(this.f62619g);
        while (vVar.bytesLeft() > 0) {
            switch (this.f62620h) {
                case 0:
                    if (e(vVar)) {
                        int i10 = this.f62626n;
                        if (i10 == 3 || i10 == 4) {
                            this.f62620h = 4;
                        } else if (i10 != 1) {
                            this.f62620h = 2;
                        } else {
                            this.f62620h = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(vVar, this.f62613a.getData(), 18)) {
                        b();
                        this.f62613a.setPosition(0);
                        this.f62619g.sampleData(this.f62613a, 18);
                        this.f62620h = 6;
                    }
                    break;
                case 2:
                    if (a(vVar, this.f62613a.getData(), 7)) {
                        this.f62627o = DtsUtil.parseDtsHdHeaderSize(this.f62613a.getData());
                        this.f62620h = 3;
                    }
                    break;
                case 3:
                    if (a(vVar, this.f62613a.getData(), this.f62627o)) {
                        c();
                        this.f62613a.setPosition(0);
                        this.f62619g.sampleData(this.f62613a, this.f62627o);
                        this.f62620h = 6;
                    }
                    break;
                case 4:
                    if (a(vVar, this.f62613a.getData(), 6)) {
                        int dtsUhdHeaderSize = DtsUtil.parseDtsUhdHeaderSize(this.f62613a.getData());
                        this.f62628p = dtsUhdHeaderSize;
                        int i11 = this.f62621i;
                        if (i11 > dtsUhdHeaderSize) {
                            int i12 = i11 - dtsUhdHeaderSize;
                            this.f62621i = i11 - i12;
                            vVar.setPosition(vVar.getPosition() - i12);
                        }
                        this.f62620h = 5;
                    }
                    break;
                case 5:
                    if (a(vVar, this.f62613a.getData(), this.f62628p)) {
                        d();
                        this.f62613a.setPosition(0);
                        this.f62619g.sampleData(this.f62613a, this.f62628p);
                        this.f62620h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(vVar.bytesLeft(), this.f62625m - this.f62621i);
                    this.f62619g.sampleData(vVar, iMin);
                    int i13 = this.f62621i + iMin;
                    this.f62621i = i13;
                    if (i13 == this.f62625m) {
                        Assertions.checkState(this.f62629q != -9223372036854775807L);
                        this.f62619g.sampleMetadata(this.f62629q, this.f62626n == 4 ? 0 : 1, this.f62625m, 0, null);
                        this.f62629q += this.f62623k;
                        this.f62620h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62618f = dVar.getFormatId();
        this.f62619g = gVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62629q = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62620h = 0;
        this.f62621i = 0;
        this.f62622j = 0;
        this.f62629q = -9223372036854775807L;
        this.f62614b.set(0);
    }
}
