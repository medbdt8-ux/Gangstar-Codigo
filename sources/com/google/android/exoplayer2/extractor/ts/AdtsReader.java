package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.material.internal.ViewUtils;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class AdtsReader implements l {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f22489v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f22490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f22508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f22510u;

    public AdtsReader(boolean z10) {
        this(z10, null);
    }

    private void a() {
        Assertions.checkNotNull(this.f22495f);
        Util.castNonNull(this.f22509t);
        Util.castNonNull(this.f22496g);
    }

    private void b(com.google.android.exoplayer2.util.q qVar) {
        if (qVar.bytesLeft() == 0) {
            return;
        }
        this.f22491b.f25346a[0] = qVar.getData()[qVar.getPosition()];
        this.f22491b.setPosition(2);
        int bits = this.f22491b.readBits(4);
        int i10 = this.f22503n;
        if (i10 != -1 && bits != i10) {
            j();
            return;
        }
        if (!this.f22501l) {
            this.f22501l = true;
            this.f22502m = this.f22504o;
            this.f22503n = bits;
        }
        m();
    }

    private boolean c(com.google.android.exoplayer2.util.q qVar, int i10) {
        qVar.setPosition(i10 + 1);
        if (!p(qVar, this.f22491b.f25346a, 1)) {
            return false;
        }
        this.f22491b.setPosition(4);
        int bits = this.f22491b.readBits(1);
        int i11 = this.f22502m;
        if (i11 != -1 && bits != i11) {
            return false;
        }
        if (this.f22503n != -1) {
            if (!p(qVar, this.f22491b.f25346a, 1)) {
                return true;
            }
            this.f22491b.setPosition(2);
            if (this.f22491b.readBits(4) != this.f22503n) {
                return false;
            }
            qVar.setPosition(i10 + 2);
        }
        if (!p(qVar, this.f22491b.f25346a, 4)) {
            return true;
        }
        this.f22491b.setPosition(14);
        int bits2 = this.f22491b.readBits(13);
        if (bits2 < 7) {
            return false;
        }
        byte[] data = qVar.getData();
        int iLimit = qVar.limit();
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

    private boolean d(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        int iMin = Math.min(qVar.bytesLeft(), i10 - this.f22498i);
        qVar.readBytes(bArr, this.f22498i, iMin);
        int i11 = this.f22498i + iMin;
        this.f22498i = i11;
        return i11 == i10;
    }

    private void e(com.google.android.exoplayer2.util.q qVar) {
        byte[] data = qVar.getData();
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        while (position < iLimit) {
            int i10 = position + 1;
            byte b10 = data[position];
            int i11 = b10 & 255;
            if (this.f22499j == 512 && f((byte) -1, (byte) i11) && (this.f22501l || c(qVar, position - 1))) {
                this.f22504o = (b10 & 8) >> 3;
                this.f22500k = (b10 & 1) == 0;
                if (this.f22501l) {
                    m();
                } else {
                    k();
                }
                qVar.setPosition(i10);
                return;
            }
            int i12 = this.f22499j;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f22499j = ViewUtils.EDGE_TO_EDGE_FLAGS;
            } else if (i13 == 511) {
                this.f22499j = 512;
            } else if (i13 == 836) {
                this.f22499j = 1024;
            } else if (i13 == 1075) {
                n();
                qVar.setPosition(i10);
                return;
            } else if (i12 != 256) {
                this.f22499j = 256;
            }
            position = i10;
        }
        qVar.setPosition(position);
    }

    private boolean f(byte b10, byte b11) {
        return isAdtsSyncWord(((b10 & 255) << 8) | (b11 & 255));
    }

    private void g() throws ParserException {
        this.f22491b.setPosition(0);
        if (this.f22505p) {
            this.f22491b.skipBits(10);
        } else {
            int i10 = 2;
            int bits = this.f22491b.readBits(2) + 1;
            if (bits != 2) {
                Log.w("AdtsReader", "Detected audio object type: " + bits + ", but assuming AAC LC.");
            } else {
                i10 = bits;
            }
            this.f22491b.skipBits(5);
            byte[] bArrBuildAudioSpecificConfig = AacUtil.buildAudioSpecificConfig(i10, this.f22503n, this.f22491b.readBits(3));
            AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArrBuildAudioSpecificConfig);
            Format formatBuild = new Format.b().setId(this.f22494e).setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f21406c).setChannelCount(audioSpecificConfig.f21405b).setSampleRate(audioSpecificConfig.f21404a).setInitializationData(Collections.singletonList(bArrBuildAudioSpecificConfig)).setLanguage(this.f22493d).build();
            this.f22506q = 1024000000 / ((long) formatBuild.A);
            this.f22495f.format(formatBuild);
            this.f22505p = true;
        }
        this.f22491b.skipBits(4);
        int bits2 = this.f22491b.readBits(13);
        int i11 = bits2 - 7;
        if (this.f22500k) {
            i11 = bits2 - 9;
        }
        o(this.f22495f, this.f22506q, 0, i11);
    }

    private void h() {
        this.f22496g.sampleData(this.f22492c, 10);
        this.f22492c.setPosition(6);
        o(this.f22496g, 0L, 10, this.f22492c.readSynchSafeInt() + 10);
    }

    private void i(com.google.android.exoplayer2.util.q qVar) {
        int iMin = Math.min(qVar.bytesLeft(), this.f22507r - this.f22498i);
        this.f22509t.sampleData(qVar, iMin);
        int i10 = this.f22498i + iMin;
        this.f22498i = i10;
        int i11 = this.f22507r;
        if (i10 == i11) {
            long j10 = this.f22508s;
            if (j10 != -9223372036854775807L) {
                this.f22509t.sampleMetadata(j10, 1, i11, 0, null);
                this.f22508s += this.f22510u;
            }
            l();
        }
    }

    public static boolean isAdtsSyncWord(int i10) {
        return (i10 & 65526) == 65520;
    }

    private void j() {
        this.f22501l = false;
        l();
    }

    private void k() {
        this.f22497h = 1;
        this.f22498i = 0;
    }

    private void l() {
        this.f22497h = 0;
        this.f22498i = 0;
        this.f22499j = 256;
    }

    private void m() {
        this.f22497h = 3;
        this.f22498i = 0;
    }

    private void n() {
        this.f22497h = 2;
        this.f22498i = f22489v.length;
        this.f22507r = 0;
        this.f22492c.setPosition(0);
    }

    private void o(com.google.android.exoplayer2.extractor.h hVar, long j10, int i10, int i11) {
        this.f22497h = 4;
        this.f22498i = i10;
        this.f22509t = hVar;
        this.f22510u = j10;
        this.f22507r = i11;
    }

    private boolean p(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        if (qVar.bytesLeft() < i10) {
            return false;
        }
        qVar.readBytes(bArr, 0, i10);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) throws ParserException {
        a();
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22497h;
            if (i10 == 0) {
                e(qVar);
            } else if (i10 == 1) {
                b(qVar);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (d(qVar, this.f22491b.f25346a, this.f22500k ? 7 : 5)) {
                        g();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    i(qVar);
                }
            } else if (d(qVar, this.f22492c.getData(), 10)) {
                h();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22494e = dVar.getFormatId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 1);
        this.f22495f = hVarTrack;
        this.f22509t = hVarTrack;
        if (!this.f22490a) {
            this.f22496g = new com.google.android.exoplayer2.extractor.c();
            return;
        }
        dVar.generateNewId();
        com.google.android.exoplayer2.extractor.h hVarTrack2 = hVar.track(dVar.getTrackId(), 5);
        this.f22496g = hVarTrack2;
        hVarTrack2.format(new Format.b().setId(dVar.getFormatId()).setSampleMimeType("application/id3").build());
    }

    public long getSampleDurationUs() {
        return this.f22506q;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22508s = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22508s = -9223372036854775807L;
        j();
    }

    public AdtsReader(boolean z10, @Nullable String str) {
        this.f22491b = new com.google.android.exoplayer2.util.p(new byte[7]);
        this.f22492c = new com.google.android.exoplayer2.util.q(Arrays.copyOf(f22489v, 10));
        l();
        this.f22502m = -1;
        this.f22503n = -1;
        this.f22506q = -9223372036854775807L;
        this.f22508s = -9223372036854775807L;
        this.f22490a = z10;
        this.f22493d = str;
    }
}
