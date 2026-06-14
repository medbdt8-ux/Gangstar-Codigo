package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.material.internal.ViewUtils;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.AacUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public final class AdtsReader implements l {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte[] f62455x = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f62456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f62459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f62460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f62461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f62462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f62467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f62468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f62469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f62473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f62474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f62475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f62476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62477v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f62478w;

    public AdtsReader(boolean z10, String str) {
        this(z10, null, 0, str);
    }

    private void a() {
        Assertions.checkNotNull(this.f62463h);
        Util.castNonNull(this.f62477v);
        Util.castNonNull(this.f62464i);
    }

    private void b(io.bidmachine.media3.common.util.v vVar) {
        if (vVar.bytesLeft() == 0) {
            return;
        }
        this.f62457b.f58120a[0] = vVar.getData()[vVar.getPosition()];
        this.f62457b.setPosition(2);
        int bits = this.f62457b.readBits(4);
        int i10 = this.f62471p;
        if (i10 != -1 && bits != i10) {
            j();
            return;
        }
        if (!this.f62469n) {
            this.f62469n = true;
            this.f62470o = this.f62472q;
            this.f62471p = bits;
        }
        m();
    }

    private boolean c(io.bidmachine.media3.common.util.v vVar, int i10) {
        vVar.setPosition(i10 + 1);
        if (!p(vVar, this.f62457b.f58120a, 1)) {
            return false;
        }
        this.f62457b.setPosition(4);
        int bits = this.f62457b.readBits(1);
        int i11 = this.f62470o;
        if (i11 != -1 && bits != i11) {
            return false;
        }
        if (this.f62471p != -1) {
            if (!p(vVar, this.f62457b.f58120a, 1)) {
                return true;
            }
            this.f62457b.setPosition(2);
            if (this.f62457b.readBits(4) != this.f62471p) {
                return false;
            }
            vVar.setPosition(i10 + 2);
        }
        if (!p(vVar, this.f62457b.f58120a, 4)) {
            return true;
        }
        this.f62457b.setPosition(14);
        int bits2 = this.f62457b.readBits(13);
        if (bits2 < 7) {
            return false;
        }
        byte[] data = vVar.getData();
        int iLimit = vVar.limit();
        int i12 = i10 + bits2;
        if (i12 >= iLimit) {
            return true;
        }
        byte b10 = data[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iLimit) {
                return true;
            }
            return f((byte) -1, data[i13]) && ((data[i13] & 8) >> 3) == bits;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iLimit) {
            return true;
        }
        if (data[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iLimit || data[i15] == 51;
    }

    private boolean d(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.bytesLeft(), i10 - this.f62466k);
        vVar.readBytes(bArr, this.f62466k, iMin);
        int i11 = this.f62466k + iMin;
        this.f62466k = i11;
        return i11 == i10;
    }

    private void e(io.bidmachine.media3.common.util.v vVar) {
        byte[] data = vVar.getData();
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        while (position < iLimit) {
            int i10 = position + 1;
            byte b10 = data[position];
            int i11 = b10 & 255;
            if (this.f62467l == 512 && f((byte) -1, (byte) i11) && (this.f62469n || c(vVar, position - 1))) {
                this.f62472q = (b10 & 8) >> 3;
                this.f62468m = (b10 & 1) == 0;
                if (this.f62469n) {
                    m();
                } else {
                    k();
                }
                vVar.setPosition(i10);
                return;
            }
            int i12 = this.f62467l;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f62467l = ViewUtils.EDGE_TO_EDGE_FLAGS;
            } else if (i13 == 511) {
                this.f62467l = 512;
            } else if (i13 == 836) {
                this.f62467l = 1024;
            } else if (i13 == 1075) {
                n();
                vVar.setPosition(i10);
                return;
            } else if (i12 != 256) {
                this.f62467l = 256;
            }
            position = i10;
        }
        vVar.setPosition(position);
    }

    private boolean f(byte b10, byte b11) {
        return isAdtsSyncWord(((b10 & 255) << 8) | (b11 & 255));
    }

    private void g() throws ParserException {
        this.f62457b.setPosition(0);
        if (this.f62473r) {
            this.f62457b.skipBits(10);
        } else {
            int i10 = 2;
            int bits = this.f62457b.readBits(2) + 1;
            if (bits != 2) {
                Log.w("AdtsReader", "Detected audio object type: " + bits + ", but assuming AAC LC.");
            } else {
                i10 = bits;
            }
            this.f62457b.skipBits(5);
            byte[] bArrBuildAudioSpecificConfig = AacUtil.buildAudioSpecificConfig(i10, this.f62471p, this.f62457b.readBits(3));
            AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArrBuildAudioSpecificConfig);
            Format formatBuild = new Format.b().setId(this.f62462g).setContainerMimeType(this.f62461f).setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f61466c).setChannelCount(audioSpecificConfig.f61465b).setSampleRate(audioSpecificConfig.f61464a).setInitializationData(Collections.singletonList(bArrBuildAudioSpecificConfig)).setLanguage(this.f62459d).setRoleFlags(this.f62460e).build();
            this.f62474s = 1024000000 / ((long) formatBuild.F);
            this.f62463h.format(formatBuild);
            this.f62473r = true;
        }
        this.f62457b.skipBits(4);
        int bits2 = this.f62457b.readBits(13);
        int i11 = bits2 - 7;
        if (this.f62468m) {
            i11 = bits2 - 9;
        }
        o(this.f62463h, this.f62474s, 0, i11);
    }

    private void h() {
        this.f62464i.sampleData(this.f62458c, 10);
        this.f62458c.setPosition(6);
        o(this.f62464i, 0L, 10, this.f62458c.readSynchSafeInt() + 10);
    }

    private void i(io.bidmachine.media3.common.util.v vVar) {
        int iMin = Math.min(vVar.bytesLeft(), this.f62475t - this.f62466k);
        this.f62477v.sampleData(vVar, iMin);
        int i10 = this.f62466k + iMin;
        this.f62466k = i10;
        if (i10 == this.f62475t) {
            Assertions.checkState(this.f62476u != -9223372036854775807L);
            this.f62477v.sampleMetadata(this.f62476u, 1, this.f62475t, 0, null);
            this.f62476u += this.f62478w;
            l();
        }
    }

    public static boolean isAdtsSyncWord(int i10) {
        return (i10 & 65526) == 65520;
    }

    private void j() {
        this.f62469n = false;
        l();
    }

    private void k() {
        this.f62465j = 1;
        this.f62466k = 0;
    }

    private void l() {
        this.f62465j = 0;
        this.f62466k = 0;
        this.f62467l = 256;
    }

    private void m() {
        this.f62465j = 3;
        this.f62466k = 0;
    }

    private void n() {
        this.f62465j = 2;
        this.f62466k = f62455x.length;
        this.f62475t = 0;
        this.f62458c.setPosition(0);
    }

    private void o(io.bidmachine.media3.extractor.k kVar, long j10, int i10, int i11) {
        this.f62465j = 4;
        this.f62466k = i10;
        this.f62477v = kVar;
        this.f62478w = j10;
        this.f62475t = i11;
    }

    private boolean p(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        if (vVar.bytesLeft() < i10) {
            return false;
        }
        vVar.readBytes(bArr, 0, i10);
        return true;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) throws ParserException {
        a();
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62465j;
            if (i10 == 0) {
                e(vVar);
            } else if (i10 == 1) {
                b(vVar);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (d(vVar, this.f62457b.f58120a, this.f62468m ? 7 : 5)) {
                        g();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    i(vVar);
                }
            } else if (d(vVar, this.f62458c.getData(), 10)) {
                h();
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62462g = dVar.getFormatId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 1);
        this.f62463h = kVarTrack;
        this.f62477v = kVarTrack;
        if (!this.f62456a) {
            this.f62464i = new io.bidmachine.media3.extractor.c();
            return;
        }
        dVar.generateNewId();
        io.bidmachine.media3.extractor.k kVarTrack2 = gVar.track(dVar.getTrackId(), 5);
        this.f62464i = kVarTrack2;
        kVarTrack2.format(new Format.b().setId(dVar.getFormatId()).setContainerMimeType(this.f62461f).setSampleMimeType("application/id3").build());
    }

    public long getSampleDurationUs() {
        return this.f62474s;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62476u = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62476u = -9223372036854775807L;
        j();
    }

    public AdtsReader(boolean z10, @Nullable String str, int i10, String str2) {
        this.f62457b = new io.bidmachine.media3.common.util.u(new byte[7]);
        this.f62458c = new io.bidmachine.media3.common.util.v(Arrays.copyOf(f62455x, 10));
        this.f62470o = -1;
        this.f62471p = -1;
        this.f62474s = -9223372036854775807L;
        this.f62476u = -9223372036854775807L;
        this.f62456a = z10;
        this.f62459d = str;
        this.f62460e = i10;
        this.f62461f = str2;
        l();
    }
}
