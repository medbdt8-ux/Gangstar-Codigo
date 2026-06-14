package io.bidmachine.media3.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.Mp4Box;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.CeaUtil;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import n7.e;

/* JADX INFO: loaded from: classes9.dex */
public class FragmentedMp4Extractor implements e8.e {
    public static final e8.i M = new e8.i() { // from class: io.bidmachine.media3.extractor.mp4.c
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return FragmentedMp4Extractor.n();
        }
    };
    private static final byte[] N = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format O = new Format.b().setSampleMimeType("application/x-emsg").build();
    private long A;
    private long B;
    private b C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private boolean H;
    private e8.g I;
    private io.bidmachine.media3.extractor.k[] J;
    private io.bidmachine.media3.extractor.k[] K;
    private boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SubtitleParser.a f61953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f61955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f61956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray f61957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f61958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f61959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f61960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f61961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f61962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TimestampAdjuster f61963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n8.c f61964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f61965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque f61966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f61967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final n7.e f61968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.k f61969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImmutableList f61970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f61971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f61972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f61973u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f61974v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private v f61975w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f61976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f61977y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f61978z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f61979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f61980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61981c;

        public a(long j10, boolean z10, int i10) {
            this.f61979a = j10;
            this.f61980b = z10;
            this.f61981c = i10;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.bidmachine.media3.extractor.k f61982a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p f61985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public io.bidmachine.media3.extractor.mp4.b f61986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f61987f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f61988g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f61989h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f61990i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f61991j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f61994m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f61983b = new o();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v f61984c = new v();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final v f61992k = new v(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final v f61993l = new v();

        public b(io.bidmachine.media3.extractor.k kVar, p pVar, io.bidmachine.media3.extractor.mp4.b bVar, String str) {
            this.f61982a = kVar;
            this.f61985d = pVar;
            this.f61986e = bVar;
            this.f61991j = str;
            reset(pVar, bVar);
        }

        public int getCurrentSampleFlags() {
            int i10 = !this.f61994m ? this.f61985d.f62095g[this.f61987f] : this.f61983b.f62081k[this.f61987f] ? 1 : 0;
            return getEncryptionBoxIfEncrypted() != null ? i10 | 1073741824 : i10;
        }

        public long getCurrentSampleOffset() {
            return !this.f61994m ? this.f61985d.f62091c[this.f61987f] : this.f61983b.f62077g[this.f61989h];
        }

        public long getCurrentSamplePresentationTimeUs() {
            return !this.f61994m ? this.f61985d.f62094f[this.f61987f] : this.f61983b.getSamplePresentationTimeUs(this.f61987f);
        }

        public int getCurrentSampleSize() {
            return !this.f61994m ? this.f61985d.f62092d[this.f61987f] : this.f61983b.f62079i[this.f61987f];
        }

        @Nullable
        public n getEncryptionBoxIfEncrypted() {
            if (!this.f61994m) {
                return null;
            }
            int i10 = ((io.bidmachine.media3.extractor.mp4.b) Util.castNonNull(this.f61983b.f62071a)).f62034a;
            n sampleDescriptionEncryptionBox = this.f61983b.f62084n;
            if (sampleDescriptionEncryptionBox == null) {
                sampleDescriptionEncryptionBox = this.f61985d.f62089a.getSampleDescriptionEncryptionBox(i10);
            }
            if (sampleDescriptionEncryptionBox == null || !sampleDescriptionEncryptionBox.f62066a) {
                return null;
            }
            return sampleDescriptionEncryptionBox;
        }

        public boolean next() {
            this.f61987f++;
            if (!this.f61994m) {
                return false;
            }
            int i10 = this.f61988g + 1;
            this.f61988g = i10;
            int[] iArr = this.f61983b.f62078h;
            int i11 = this.f61989h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f61989h = i11 + 1;
            this.f61988g = 0;
            return false;
        }

        public int outputSampleEncryptionData(int i10, int i11) {
            v vVar;
            n encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            int length = encryptionBoxIfEncrypted.f62069d;
            if (length != 0) {
                vVar = this.f61983b.f62085o;
            } else {
                byte[] bArr = (byte[]) Util.castNonNull(encryptionBoxIfEncrypted.f62070e);
                this.f61993l.reset(bArr, bArr.length);
                v vVar2 = this.f61993l;
                length = bArr.length;
                vVar = vVar2;
            }
            boolean zSampleHasSubsampleEncryptionTable = this.f61983b.sampleHasSubsampleEncryptionTable(this.f61987f);
            boolean z10 = zSampleHasSubsampleEncryptionTable || i11 != 0;
            this.f61992k.getData()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f61992k.setPosition(0);
            this.f61982a.sampleData(this.f61992k, 1, 1);
            this.f61982a.sampleData(vVar, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zSampleHasSubsampleEncryptionTable) {
                this.f61984c.reset(8);
                byte[] data = this.f61984c.getData();
                data[0] = 0;
                data[1] = 1;
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                data[4] = (byte) ((i10 >> 24) & 255);
                data[5] = (byte) ((i10 >> 16) & 255);
                data[6] = (byte) ((i10 >> 8) & 255);
                data[7] = (byte) (i10 & 255);
                this.f61982a.sampleData(this.f61984c, 8, 1);
                return length + 9;
            }
            v vVar3 = this.f61983b.f62085o;
            int unsignedShort = vVar3.readUnsignedShort();
            vVar3.skipBytes(-2);
            int i12 = (unsignedShort * 6) + 2;
            if (i11 != 0) {
                this.f61984c.reset(i12);
                byte[] data2 = this.f61984c.getData();
                vVar3.readBytes(data2, 0, i12);
                int i13 = (((data2[2] & 255) << 8) | (data2[3] & 255)) + i11;
                data2[2] = (byte) ((i13 >> 8) & 255);
                data2[3] = (byte) (i13 & 255);
                vVar3 = this.f61984c;
            }
            this.f61982a.sampleData(vVar3, i12, 1);
            return length + 1 + i12;
        }

        public void reset(p pVar, io.bidmachine.media3.extractor.mp4.b bVar) {
            this.f61985d = pVar;
            this.f61986e = bVar;
            this.f61982a.format(pVar.f62089a.f62060g.buildUpon().setContainerMimeType(this.f61991j).build());
            resetFragmentInfo();
        }

        public void resetFragmentInfo() {
            this.f61983b.reset();
            this.f61987f = 0;
            this.f61989h = 0;
            this.f61988g = 0;
            this.f61990i = 0;
            this.f61994m = false;
        }

        public void seek(long j10) {
            int i10 = this.f61987f;
            while (true) {
                o oVar = this.f61983b;
                if (i10 >= oVar.f62076f || oVar.getSamplePresentationTimeUs(i10) > j10) {
                    return;
                }
                if (this.f61983b.f62081k[i10]) {
                    this.f61990i = i10;
                }
                i10++;
            }
        }

        public void skipSampleEncryptionData() {
            n encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return;
            }
            v vVar = this.f61983b.f62085o;
            int i10 = encryptionBoxIfEncrypted.f62069d;
            if (i10 != 0) {
                vVar.skipBytes(i10);
            }
            if (this.f61983b.sampleHasSubsampleEncryptionTable(this.f61987f)) {
                vVar.skipBytes(vVar.readUnsignedShort() * 6);
            }
        }

        public void updateDrmInitData(DrmInitData drmInitData) {
            n sampleDescriptionEncryptionBox = this.f61985d.f62089a.getSampleDescriptionEncryptionBox(((io.bidmachine.media3.extractor.mp4.b) Util.castNonNull(this.f61983b.f62071a)).f62034a);
            this.f61982a.format(this.f61985d.f62089a.f62060g.buildUpon().setContainerMimeType(this.f61991j).setDrmInitData(drmInitData.copyWithSchemeType(sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f62067b : null)).build());
        }
    }

    @Deprecated
    public FragmentedMp4Extractor() {
        this(SubtitleParser.a.f62169a, 32, null, null, ImmutableList.of(), null);
    }

    private static void A(v vVar, int i10, o oVar) throws ParserException {
        vVar.setPosition(i10 + 8);
        int fullBoxFlags = BoxParser.parseFullBoxFlags(vVar.readInt());
        if ((fullBoxFlags & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (fullBoxFlags & 2) != 0;
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 0) {
            Arrays.fill(oVar.f62083m, 0, oVar.f62076f, false);
            return;
        }
        if (unsignedIntToInt == oVar.f62076f) {
            Arrays.fill(oVar.f62083m, 0, unsignedIntToInt, z10);
            oVar.initEncryptionData(vVar.bytesLeft());
            oVar.fillEncryptionData(vVar);
        } else {
            throw ParserException.createForMalformedContainer("Senc sample count " + unsignedIntToInt + " is different from fragment sample count" + oVar.f62076f, null);
        }
    }

    private static void B(v vVar, o oVar) throws ParserException {
        A(vVar, 0, oVar);
    }

    private static Pair C(v vVar, long j10) throws ParserException {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        vVar.setPosition(8);
        int fullBoxVersion = BoxParser.parseFullBoxVersion(vVar.readInt());
        vVar.skipBytes(4);
        long unsignedInt = vVar.readUnsignedInt();
        if (fullBoxVersion == 0) {
            unsignedLongToLong = vVar.readUnsignedInt();
            unsignedLongToLong2 = vVar.readUnsignedInt();
        } else {
            unsignedLongToLong = vVar.readUnsignedLongToLong();
            unsignedLongToLong2 = vVar.readUnsignedLongToLong();
        }
        long j11 = unsignedLongToLong;
        long j12 = j10 + unsignedLongToLong2;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j11, 1000000L, unsignedInt);
        vVar.skipBytes(2);
        int unsignedShort = vVar.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j13 = jScaleLargeTimestamp;
        int i10 = 0;
        long j14 = j11;
        while (i10 < unsignedShort) {
            int i11 = vVar.readInt();
            if ((i11 & Integer.MIN_VALUE) != 0) {
                throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long unsignedInt2 = vVar.readUnsignedInt();
            iArr[i10] = i11 & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = j13;
            long j15 = j14 + unsignedInt2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i12 = unsignedShort;
            int[] iArr2 = iArr;
            long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(j15, 1000000L, unsignedInt);
            jArr4[i10] = jScaleLargeTimestamp2 - jArr5[i10];
            vVar.skipBytes(4);
            j12 += (long) iArr2[i10];
            i10++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            unsignedShort = i12;
            j14 = j15;
            j13 = jScaleLargeTimestamp2;
        }
        return Pair.create(Long.valueOf(jScaleLargeTimestamp), new io.bidmachine.media3.extractor.a(iArr, jArr, jArr2, jArr3));
    }

    private static long D(v vVar) {
        vVar.setPosition(8);
        return BoxParser.parseFullBoxVersion(vVar.readInt()) == 1 ? vVar.readUnsignedLongToLong() : vVar.readUnsignedInt();
    }

    private static b E(v vVar, SparseArray sparseArray, boolean z10) {
        vVar.setPosition(8);
        int fullBoxFlags = BoxParser.parseFullBoxFlags(vVar.readInt());
        b bVar = (b) (z10 ? sparseArray.valueAt(0) : sparseArray.get(vVar.readInt()));
        if (bVar == null) {
            return null;
        }
        if ((fullBoxFlags & 1) != 0) {
            long unsignedLongToLong = vVar.readUnsignedLongToLong();
            o oVar = bVar.f61983b;
            oVar.f62073c = unsignedLongToLong;
            oVar.f62074d = unsignedLongToLong;
        }
        io.bidmachine.media3.extractor.mp4.b bVar2 = bVar.f61986e;
        bVar.f61983b.f62071a = new io.bidmachine.media3.extractor.mp4.b((fullBoxFlags & 2) != 0 ? vVar.readInt() - 1 : bVar2.f62034a, (fullBoxFlags & 8) != 0 ? vVar.readInt() : bVar2.f62035b, (fullBoxFlags & 16) != 0 ? vVar.readInt() : bVar2.f62036c, (fullBoxFlags & 32) != 0 ? vVar.readInt() : bVar2.f62037d);
        return bVar;
    }

    private static void F(Mp4Box.b bVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        b bVarE = E(((Mp4Box.c) Assertions.checkNotNull(bVar.getLeafBoxOfType(Atom.TYPE_tfhd))).f58152b, sparseArray, z10);
        if (bVarE == null) {
            return;
        }
        o oVar = bVarE.f61983b;
        long j10 = oVar.f62087q;
        boolean z11 = oVar.f62088r;
        bVarE.resetFragmentInfo();
        bVarE.f61994m = true;
        Mp4Box.c leafBoxOfType = bVar.getLeafBoxOfType(Atom.TYPE_tfdt);
        if (leafBoxOfType == null || (i10 & 2) != 0) {
            oVar.f62087q = j10;
            oVar.f62088r = z11;
        } else {
            oVar.f62087q = D(leafBoxOfType.f58152b);
            oVar.f62088r = true;
        }
        I(bVar, bVarE, i10);
        n sampleDescriptionEncryptionBox = bVarE.f61985d.f62089a.getSampleDescriptionEncryptionBox(((io.bidmachine.media3.extractor.mp4.b) Assertions.checkNotNull(oVar.f62071a)).f62034a);
        Mp4Box.c leafBoxOfType2 = bVar.getLeafBoxOfType(Atom.TYPE_saiz);
        if (leafBoxOfType2 != null) {
            y((n) Assertions.checkNotNull(sampleDescriptionEncryptionBox), leafBoxOfType2.f58152b, oVar);
        }
        Mp4Box.c leafBoxOfType3 = bVar.getLeafBoxOfType(Atom.TYPE_saio);
        if (leafBoxOfType3 != null) {
            x(leafBoxOfType3.f58152b, oVar);
        }
        Mp4Box.c leafBoxOfType4 = bVar.getLeafBoxOfType(Atom.TYPE_senc);
        if (leafBoxOfType4 != null) {
            B(leafBoxOfType4.f58152b, oVar);
        }
        z(bVar, sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f62067b : null, oVar);
        int size = bVar.f58150c.size();
        for (int i11 = 0; i11 < size; i11++) {
            Mp4Box.c cVar = (Mp4Box.c) bVar.f58150c.get(i11);
            if (cVar.f58148a == 1970628964) {
                J(cVar.f58152b, oVar, bArr);
            }
        }
    }

    private static Pair G(v vVar) {
        vVar.setPosition(12);
        return Pair.create(Integer.valueOf(vVar.readInt()), new io.bidmachine.media3.extractor.mp4.b(vVar.readInt() - 1, vVar.readInt(), vVar.readInt(), vVar.readInt()));
    }

    private static int H(b bVar, int i10, int i11, v vVar, int i12) throws ParserException {
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        boolean z12;
        boolean z13;
        boolean z14;
        int i15;
        b bVar2 = bVar;
        vVar.setPosition(8);
        int fullBoxFlags = BoxParser.parseFullBoxFlags(vVar.readInt());
        m mVar = bVar2.f61985d.f62089a;
        o oVar = bVar2.f61983b;
        io.bidmachine.media3.extractor.mp4.b bVar3 = (io.bidmachine.media3.extractor.mp4.b) Util.castNonNull(oVar.f62071a);
        oVar.f62078h[i10] = vVar.readUnsignedIntToInt();
        long[] jArr = oVar.f62077g;
        long j10 = oVar.f62073c;
        jArr[i10] = j10;
        if ((fullBoxFlags & 1) != 0) {
            jArr[i10] = j10 + ((long) vVar.readInt());
        }
        boolean z15 = (fullBoxFlags & 4) != 0;
        int i16 = bVar3.f62037d;
        if (z15) {
            i16 = vVar.readInt();
        }
        boolean z16 = (fullBoxFlags & 256) != 0;
        boolean z17 = (fullBoxFlags & 512) != 0;
        boolean z18 = (fullBoxFlags & 1024) != 0;
        boolean z19 = (fullBoxFlags & 2048) != 0;
        long j11 = k(mVar) ? ((long[]) Util.castNonNull(mVar.f62063j))[0] : 0L;
        int[] iArr = oVar.f62079i;
        long[] jArr2 = oVar.f62080j;
        boolean[] zArr = oVar.f62081k;
        int i17 = i16;
        boolean z20 = mVar.f62055b == 2 && (i11 & 1) != 0;
        int i18 = i12 + oVar.f62078h[i10];
        boolean z21 = z20;
        long j12 = mVar.f62056c;
        long j13 = oVar.f62087q;
        int i19 = i12;
        while (i19 < i18) {
            int iE = e(z16 ? vVar.readInt() : bVar3.f62035b);
            if (z17) {
                i13 = vVar.readInt();
                z10 = z16;
            } else {
                z10 = z16;
                i13 = bVar3.f62036c;
            }
            int iE2 = e(i13);
            if (z18) {
                z11 = z15;
                i14 = vVar.readInt();
            } else if (i19 == 0 && z15) {
                z11 = z15;
                i14 = i17;
            } else {
                z11 = z15;
                i14 = bVar3.f62037d;
            }
            if (z19) {
                z12 = z19;
                z13 = z17;
                z14 = z18;
                i15 = vVar.readInt();
            } else {
                z12 = z19;
                z13 = z17;
                z14 = z18;
                i15 = 0;
            }
            long jScaleLargeTimestamp = Util.scaleLargeTimestamp((((long) i15) + j13) - j11, 1000000L, j12);
            jArr2[i19] = jScaleLargeTimestamp;
            if (!oVar.f62088r) {
                jArr2[i19] = jScaleLargeTimestamp + bVar2.f61985d.f62096h;
            }
            iArr[i19] = iE2;
            zArr[i19] = ((i14 >> 16) & 1) == 0 && (!z21 || i19 == 0);
            j13 += (long) iE;
            i19++;
            bVar2 = bVar;
            z16 = z10;
            z15 = z11;
            z19 = z12;
            z17 = z13;
            z18 = z14;
        }
        oVar.f62087q = j13;
        return i18;
    }

    private static void I(Mp4Box.b bVar, b bVar2, int i10) throws ParserException {
        List list = bVar.f58150c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Mp4Box.c cVar = (Mp4Box.c) list.get(i13);
            if (cVar.f58148a == 1953658222) {
                v vVar = cVar.f58152b;
                vVar.setPosition(12);
                int unsignedIntToInt = vVar.readUnsignedIntToInt();
                if (unsignedIntToInt > 0) {
                    i12 += unsignedIntToInt;
                    i11++;
                }
            }
        }
        bVar2.f61989h = 0;
        bVar2.f61988g = 0;
        bVar2.f61987f = 0;
        bVar2.f61983b.initTables(i11, i12);
        int i14 = 0;
        int iH = 0;
        for (int i15 = 0; i15 < size; i15++) {
            Mp4Box.c cVar2 = (Mp4Box.c) list.get(i15);
            if (cVar2.f58148a == 1953658222) {
                iH = H(bVar2, i14, i10, cVar2.f58152b, iH);
                i14++;
            }
        }
    }

    private static void J(v vVar, o oVar, byte[] bArr) throws ParserException {
        vVar.setPosition(8);
        vVar.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, N)) {
            A(vVar, 16, oVar);
        }
    }

    private void K(long j10) throws ParserException {
        while (!this.f61966n.isEmpty() && ((Mp4Box.b) this.f61966n.peek()).f58149b == j10) {
            p((Mp4Box.b) this.f61966n.pop());
        }
        f();
    }

    private boolean L(e8.f fVar) throws IOException {
        if (this.f61974v == 0) {
            if (!fVar.readFully(this.f61965m.getData(), 0, 8, true)) {
                return false;
            }
            this.f61974v = 8;
            this.f61965m.setPosition(0);
            this.f61973u = this.f61965m.readUnsignedInt();
            this.f61972t = this.f61965m.readInt();
        }
        long j10 = this.f61973u;
        if (j10 == 1) {
            fVar.readFully(this.f61965m.getData(), 8, 8);
            this.f61974v += 8;
            this.f61973u = this.f61965m.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = fVar.getLength();
            if (length == -1 && !this.f61966n.isEmpty()) {
                length = ((Mp4Box.b) this.f61966n.peek()).f58149b;
            }
            if (length != -1) {
                this.f61973u = (length - fVar.getPosition()) + ((long) this.f61974v);
            }
        }
        if (this.f61973u < this.f61974v) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = fVar.getPosition() - ((long) this.f61974v);
        int i10 = this.f61972t;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.L) {
            this.I.seekMap(new h.b(this.A, position));
            this.L = true;
        }
        if (this.f61972t == 1836019558) {
            int size = this.f61957e.size();
            for (int i11 = 0; i11 < size; i11++) {
                o oVar = ((b) this.f61957e.valueAt(i11)).f61983b;
                oVar.f62072b = position;
                oVar.f62074d = position;
                oVar.f62073c = position;
            }
        }
        int i12 = this.f61972t;
        if (i12 == 1835295092) {
            this.C = null;
            this.f61976x = position + this.f61973u;
            this.f61971s = 2;
            return true;
        }
        if (P(i12)) {
            long position2 = (fVar.getPosition() + this.f61973u) - 8;
            this.f61966n.push(new Mp4Box.b(this.f61972t, position2));
            if (this.f61973u == this.f61974v) {
                K(position2);
            } else {
                f();
            }
        } else if (Q(this.f61972t)) {
            if (this.f61974v != 8) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f61973u > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            v vVar = new v((int) this.f61973u);
            System.arraycopy(this.f61965m.getData(), 0, vVar.getData(), 0, 8);
            this.f61975w = vVar;
            this.f61971s = 1;
        } else {
            if (this.f61973u > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f61975w = null;
            this.f61971s = 1;
        }
        return true;
    }

    private void M(e8.f fVar) throws IOException {
        int i10 = (int) (this.f61973u - ((long) this.f61974v));
        v vVar = this.f61975w;
        if (vVar != null) {
            fVar.readFully(vVar.getData(), 8, i10);
            r(new Mp4Box.c(this.f61972t, vVar), fVar.getPosition());
        } else {
            fVar.skipFully(i10);
        }
        K(fVar.getPosition());
    }

    private void N(e8.f fVar) throws IOException {
        int size = this.f61957e.size();
        long j10 = Long.MAX_VALUE;
        b bVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            o oVar = ((b) this.f61957e.valueAt(i10)).f61983b;
            if (oVar.f62086p) {
                long j11 = oVar.f62074d;
                if (j11 < j10) {
                    bVar = (b) this.f61957e.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVar == null) {
            this.f61971s = 3;
            return;
        }
        int position = (int) (j10 - fVar.getPosition());
        if (position < 0) {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        fVar.skipFully(position);
        bVar.f61983b.fillEncryptionData(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean O(e8.f r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor.O(e8.f):boolean");
    }

    private static boolean P(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    private static boolean Q(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    public static int codecsToParseWithinGopSampleDependenciesAsFlags(int i10) {
        int i11 = (i10 & 1) != 0 ? 64 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    private boolean d(Format format) {
        return Objects.equals(format.f57309o, "video/avc") ? (this.f61954b & 64) != 0 : Objects.equals(format.f57309o, "video/hevc") && (this.f61954b & 128) != 0;
    }

    private static int e(int i10) throws ParserException {
        if (i10 >= 0) {
            return i10;
        }
        throw ParserException.createForMalformedContainer("Unexpected negative value: " + i10, null);
    }

    private void f() {
        this.f61971s = 0;
        this.f61974v = 0;
    }

    private io.bidmachine.media3.extractor.mp4.b g(SparseArray sparseArray, int i10) {
        return sparseArray.size() == 1 ? (io.bidmachine.media3.extractor.mp4.b) sparseArray.valueAt(0) : (io.bidmachine.media3.extractor.mp4.b) Assertions.checkNotNull((io.bidmachine.media3.extractor.mp4.b) sparseArray.get(i10));
    }

    private static DrmInitData h(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            Mp4Box.c cVar = (Mp4Box.c) list.get(i10);
            if (cVar.f58148a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = cVar.f58152b.getData();
                UUID uuid = PsshAtomUtil.parseUuid(data);
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, "video/mp4", data));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private static b i(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) sparseArray.valueAt(i10);
            if ((bVar2.f61994m || bVar2.f61987f != bVar2.f61985d.f62090b) && (!bVar2.f61994m || bVar2.f61989h != bVar2.f61983b.f62075e)) {
                long currentSampleOffset = bVar2.getCurrentSampleOffset();
                if (currentSampleOffset < j10) {
                    bVar = bVar2;
                    j10 = currentSampleOffset;
                }
            }
        }
        return bVar;
    }

    private void j() {
        int i10;
        io.bidmachine.media3.extractor.k[] kVarArr = new io.bidmachine.media3.extractor.k[2];
        this.J = kVarArr;
        io.bidmachine.media3.extractor.k kVar = this.f61969q;
        int i11 = 0;
        if (kVar != null) {
            kVarArr[0] = kVar;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f61954b & 4) != 0) {
            kVarArr[i10] = this.I.track(100, 5);
            i12 = 101;
            i10++;
        }
        io.bidmachine.media3.extractor.k[] kVarArr2 = (io.bidmachine.media3.extractor.k[]) Util.nullSafeArrayCopy(this.J, i10);
        this.J = kVarArr2;
        for (io.bidmachine.media3.extractor.k kVar2 : kVarArr2) {
            kVar2.format(O);
        }
        this.K = new io.bidmachine.media3.extractor.k[this.f61956d.size()];
        while (i11 < this.K.length) {
            io.bidmachine.media3.extractor.k kVarTrack = this.I.track(i12, 3);
            kVarTrack.format((Format) this.f61956d.get(i11));
            this.K[i11] = kVarTrack;
            i11++;
            i12++;
        }
    }

    private static boolean k(m mVar) {
        long[] jArr = mVar.f62062i;
        if (jArr == null || jArr.length != 1 || mVar.f62063j == null) {
            return false;
        }
        long j10 = jArr[0];
        return j10 == 0 || Util.scaleLargeTimestamp(j10, 1000000L, mVar.f62057d) + Util.scaleLargeTimestamp(mVar.f62063j[0], 1000000L, mVar.f62056c) >= mVar.f62058e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(long j10, v vVar) {
        CeaUtil.consume(j10, vVar, this.K);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] m(SubtitleParser.a aVar) {
        return new e8.e[]{new FragmentedMp4Extractor(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] n() {
        return new e8.e[]{new FragmentedMp4Extractor(SubtitleParser.a.f62169a, 32)};
    }

    public static e8.i newFactory(final SubtitleParser.a aVar) {
        return new e8.i() { // from class: io.bidmachine.media3.extractor.mp4.d
            @Override // e8.i
            public final e8.e[] createExtractors() {
                return FragmentedMp4Extractor.m(aVar);
            }
        };
    }

    private void p(Mp4Box.b bVar) throws ParserException {
        int i10 = bVar.f58148a;
        if (i10 == 1836019574) {
            t(bVar);
        } else if (i10 == 1836019558) {
            s(bVar);
        } else {
            if (this.f61966n.isEmpty()) {
                return;
            }
            ((Mp4Box.b) this.f61966n.peek()).add(bVar);
        }
    }

    private void q(v vVar) {
        long jScaleLargeTimestamp;
        String str;
        long jScaleLargeTimestamp2;
        String str2;
        long unsignedInt;
        long jAdjustSampleTimestamp;
        if (this.J.length == 0) {
            return;
        }
        vVar.setPosition(8);
        int fullBoxVersion = BoxParser.parseFullBoxVersion(vVar.readInt());
        if (fullBoxVersion == 0) {
            String str3 = (String) Assertions.checkNotNull(vVar.readNullTerminatedString());
            String str4 = (String) Assertions.checkNotNull(vVar.readNullTerminatedString());
            long unsignedInt2 = vVar.readUnsignedInt();
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(vVar.readUnsignedInt(), 1000000L, unsignedInt2);
            long j10 = this.B;
            long j11 = j10 != -9223372036854775807L ? j10 + jScaleLargeTimestamp : -9223372036854775807L;
            str = str3;
            jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(vVar.readUnsignedInt(), 1000L, unsignedInt2);
            str2 = str4;
            unsignedInt = vVar.readUnsignedInt();
            jAdjustSampleTimestamp = j11;
        } else {
            if (fullBoxVersion != 1) {
                Log.w("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + fullBoxVersion);
                return;
            }
            long unsignedInt3 = vVar.readUnsignedInt();
            jAdjustSampleTimestamp = Util.scaleLargeTimestamp(vVar.readUnsignedLongToLong(), 1000000L, unsignedInt3);
            long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(vVar.readUnsignedInt(), 1000L, unsignedInt3);
            long unsignedInt4 = vVar.readUnsignedInt();
            str = (String) Assertions.checkNotNull(vVar.readNullTerminatedString());
            jScaleLargeTimestamp2 = jScaleLargeTimestamp3;
            unsignedInt = unsignedInt4;
            str2 = (String) Assertions.checkNotNull(vVar.readNullTerminatedString());
            jScaleLargeTimestamp = -9223372036854775807L;
        }
        byte[] bArr = new byte[vVar.bytesLeft()];
        vVar.readBytes(bArr, 0, vVar.bytesLeft());
        v vVar2 = new v(this.f61964l.encode(new n8.a(str, str2, jScaleLargeTimestamp2, unsignedInt, bArr)));
        int iBytesLeft = vVar2.bytesLeft();
        for (io.bidmachine.media3.extractor.k kVar : this.J) {
            vVar2.setPosition(0);
            kVar.sampleData(vVar2, iBytesLeft);
        }
        if (jAdjustSampleTimestamp == -9223372036854775807L) {
            this.f61967o.addLast(new a(jScaleLargeTimestamp, true, iBytesLeft));
            this.f61977y += iBytesLeft;
            return;
        }
        if (!this.f61967o.isEmpty()) {
            this.f61967o.addLast(new a(jAdjustSampleTimestamp, false, iBytesLeft));
            this.f61977y += iBytesLeft;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.f61963k;
        if (timestampAdjuster != null && !timestampAdjuster.isInitialized()) {
            this.f61967o.addLast(new a(jAdjustSampleTimestamp, false, iBytesLeft));
            this.f61977y += iBytesLeft;
            return;
        }
        TimestampAdjuster timestampAdjuster2 = this.f61963k;
        if (timestampAdjuster2 != null) {
            jAdjustSampleTimestamp = timestampAdjuster2.adjustSampleTimestamp(jAdjustSampleTimestamp);
        }
        for (io.bidmachine.media3.extractor.k kVar2 : this.J) {
            kVar2.sampleMetadata(jAdjustSampleTimestamp, 1, iBytesLeft, 0, null);
        }
    }

    private void r(Mp4Box.c cVar, long j10) throws ParserException {
        if (!this.f61966n.isEmpty()) {
            ((Mp4Box.b) this.f61966n.peek()).add(cVar);
            return;
        }
        int i10 = cVar.f58148a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                q(cVar.f58152b);
            }
        } else {
            Pair pairC = C(cVar.f58152b, j10);
            this.B = ((Long) pairC.first).longValue();
            this.I.seekMap((io.bidmachine.media3.extractor.h) pairC.second);
            this.L = true;
        }
    }

    private void s(Mp4Box.b bVar) throws ParserException {
        w(bVar, this.f61957e, this.f61955c != null, this.f61954b, this.f61961i);
        DrmInitData drmInitDataH = h(bVar.f58150c);
        if (drmInitDataH != null) {
            int size = this.f61957e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f61957e.valueAt(i10)).updateDrmInitData(drmInitDataH);
            }
        }
        if (this.f61978z != -9223372036854775807L) {
            int size2 = this.f61957e.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((b) this.f61957e.valueAt(i11)).seek(this.f61978z);
            }
            this.f61978z = -9223372036854775807L;
        }
    }

    private void t(Mp4Box.b bVar) throws ParserException {
        int i10 = 0;
        Assertions.checkState(this.f61955c == null, "Unexpected moov box.");
        DrmInitData drmInitDataH = h(bVar.f58150c);
        Mp4Box.b bVar2 = (Mp4Box.b) Assertions.checkNotNull(bVar.getContainerBoxOfType(Atom.TYPE_mvex));
        SparseArray sparseArray = new SparseArray();
        int size = bVar2.f58150c.size();
        long jV = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            Mp4Box.c cVar = (Mp4Box.c) bVar2.f58150c.get(i11);
            int i12 = cVar.f58148a;
            if (i12 == 1953654136) {
                Pair pairG = G(cVar.f58152b);
                sparseArray.put(((Integer) pairG.first).intValue(), (io.bidmachine.media3.extractor.mp4.b) pairG.second);
            } else if (i12 == 1835362404) {
                jV = v(cVar.f58152b);
            }
        }
        List<p> traks = BoxParser.parseTraks(bVar, new e8.k(), jV, drmInitDataH, (this.f61954b & 16) != 0, false, new com.google.common.base.d() { // from class: io.bidmachine.media3.extractor.mp4.f
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f62040a.o((m) obj);
            }
        });
        int size2 = traks.size();
        if (this.f61957e.size() != 0) {
            Assertions.checkState(this.f61957e.size() == size2);
            while (i10 < size2) {
                p pVar = traks.get(i10);
                m mVar = pVar.f62089a;
                ((b) this.f61957e.get(mVar.f62054a)).reset(pVar, g(sparseArray, mVar.f62054a));
                i10++;
            }
            return;
        }
        String containerMimeType = MimeTypeResolver.getContainerMimeType(traks);
        while (i10 < size2) {
            p pVar2 = traks.get(i10);
            m mVar2 = pVar2.f62089a;
            io.bidmachine.media3.extractor.k kVarTrack = this.I.track(i10, mVar2.f62055b);
            kVarTrack.durationUs(mVar2.f62058e);
            this.f61957e.put(mVar2.f62054a, new b(kVarTrack, pVar2, g(sparseArray, mVar2.f62054a), containerMimeType));
            this.A = Math.max(this.A, mVar2.f62058e);
            i10++;
        }
        this.I.endTracks();
    }

    private void u(long j10) {
        while (!this.f61967o.isEmpty()) {
            a aVar = (a) this.f61967o.removeFirst();
            this.f61977y -= aVar.f61981c;
            long jAdjustSampleTimestamp = aVar.f61979a;
            if (aVar.f61980b) {
                jAdjustSampleTimestamp += j10;
            }
            TimestampAdjuster timestampAdjuster = this.f61963k;
            if (timestampAdjuster != null) {
                jAdjustSampleTimestamp = timestampAdjuster.adjustSampleTimestamp(jAdjustSampleTimestamp);
            }
            for (io.bidmachine.media3.extractor.k kVar : this.J) {
                kVar.sampleMetadata(jAdjustSampleTimestamp, 1, aVar.f61981c, this.f61977y, null);
            }
        }
    }

    private static long v(v vVar) {
        vVar.setPosition(8);
        return BoxParser.parseFullBoxVersion(vVar.readInt()) == 0 ? vVar.readUnsignedInt() : vVar.readUnsignedLongToLong();
    }

    private static void w(Mp4Box.b bVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        int size = bVar.f58151d.size();
        for (int i11 = 0; i11 < size; i11++) {
            Mp4Box.b bVar2 = (Mp4Box.b) bVar.f58151d.get(i11);
            if (bVar2.f58148a == 1953653094) {
                F(bVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void x(v vVar, o oVar) throws ParserException {
        vVar.setPosition(8);
        int i10 = vVar.readInt();
        if ((BoxParser.parseFullBoxFlags(i10) & 1) == 1) {
            vVar.skipBytes(8);
        }
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 1) {
            oVar.f62074d += BoxParser.parseFullBoxVersion(i10) == 0 ? vVar.readUnsignedInt() : vVar.readUnsignedLongToLong();
        } else {
            throw ParserException.createForMalformedContainer("Unexpected saio entry count: " + unsignedIntToInt, null);
        }
    }

    private static void y(n nVar, v vVar, o oVar) throws ParserException {
        int i10;
        int i11 = nVar.f62069d;
        vVar.setPosition(8);
        if ((BoxParser.parseFullBoxFlags(vVar.readInt()) & 1) == 1) {
            vVar.skipBytes(8);
        }
        int unsignedByte = vVar.readUnsignedByte();
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        if (unsignedIntToInt > oVar.f62076f) {
            throw ParserException.createForMalformedContainer("Saiz sample count " + unsignedIntToInt + " is greater than fragment sample count" + oVar.f62076f, null);
        }
        if (unsignedByte == 0) {
            boolean[] zArr = oVar.f62083m;
            i10 = 0;
            for (int i12 = 0; i12 < unsignedIntToInt; i12++) {
                int unsignedByte2 = vVar.readUnsignedByte();
                i10 += unsignedByte2;
                zArr[i12] = unsignedByte2 > i11;
            }
        } else {
            i10 = unsignedByte * unsignedIntToInt;
            Arrays.fill(oVar.f62083m, 0, unsignedIntToInt, unsignedByte > i11);
        }
        Arrays.fill(oVar.f62083m, unsignedIntToInt, oVar.f62076f, false);
        if (i10 > 0) {
            oVar.initEncryptionData(i10);
        }
    }

    private static void z(Mp4Box.b bVar, String str, o oVar) throws ParserException {
        byte[] bArr = null;
        v vVar = null;
        v vVar2 = null;
        for (int i10 = 0; i10 < bVar.f58150c.size(); i10++) {
            Mp4Box.c cVar = (Mp4Box.c) bVar.f58150c.get(i10);
            v vVar3 = cVar.f58152b;
            int i11 = cVar.f58148a;
            if (i11 == 1935828848) {
                vVar3.setPosition(12);
                if (vVar3.readInt() == 1936025959) {
                    vVar = vVar3;
                }
            } else if (i11 == 1936158820) {
                vVar3.setPosition(12);
                if (vVar3.readInt() == 1936025959) {
                    vVar2 = vVar3;
                }
            }
        }
        if (vVar == null || vVar2 == null) {
            return;
        }
        vVar.setPosition(8);
        int fullBoxVersion = BoxParser.parseFullBoxVersion(vVar.readInt());
        vVar.skipBytes(4);
        if (fullBoxVersion == 1) {
            vVar.skipBytes(4);
        }
        if (vVar.readInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        vVar2.setPosition(8);
        int fullBoxVersion2 = BoxParser.parseFullBoxVersion(vVar2.readInt());
        vVar2.skipBytes(4);
        if (fullBoxVersion2 == 1) {
            if (vVar2.readUnsignedInt() == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (fullBoxVersion2 >= 2) {
            vVar2.skipBytes(4);
        }
        if (vVar2.readUnsignedInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        vVar2.skipBytes(1);
        int unsignedByte = vVar2.readUnsignedByte();
        int i12 = (unsignedByte & 240) >> 4;
        int i13 = unsignedByte & 15;
        boolean z10 = vVar2.readUnsignedByte() == 1;
        if (z10) {
            int unsignedByte2 = vVar2.readUnsignedByte();
            byte[] bArr2 = new byte[16];
            vVar2.readBytes(bArr2, 0, 16);
            if (unsignedByte2 == 0) {
                int unsignedByte3 = vVar2.readUnsignedByte();
                bArr = new byte[unsignedByte3];
                vVar2.readBytes(bArr, 0, unsignedByte3);
            }
            oVar.f62082l = true;
            oVar.f62084n = new n(z10, str, unsignedByte2, bArr2, i12, i13, bArr);
        }
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        if ((this.f61954b & 32) == 0) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f61953a);
        }
        this.I = gVar;
        f();
        j();
        m mVar = this.f61955c;
        if (mVar != null) {
            this.f61957e.put(0, new b(this.I.track(0, mVar.f62055b), new p(this.f61955c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new io.bidmachine.media3.extractor.mp4.b(0, 0, 0, 0), MimeTypeResolver.getContainerMimeType(this.f61955c.f62060g)));
            this.I.endTracks();
        }
    }

    protected m o(m mVar) {
        return mVar;
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        while (true) {
            int i10 = this.f61971s;
            if (i10 != 0) {
                if (i10 == 1) {
                    M(fVar);
                } else if (i10 == 2) {
                    N(fVar);
                } else if (O(fVar)) {
                    return 0;
                }
            } else if (!L(fVar)) {
                this.f61968p.flush();
                return -1;
            }
        }
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        int size = this.f61957e.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) this.f61957e.valueAt(i10)).resetFragmentInfo();
        }
        this.f61967o.clear();
        this.f61977y = 0;
        this.f61968p.clear();
        this.f61978z = j11;
        this.f61966n.clear();
        f();
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        e8.p pVarSniffFragmented = Sniffer.sniffFragmented(fVar);
        this.f61970r = pVarSniffFragmented != null ? ImmutableList.of(pVarSniffFragmented) : ImmutableList.of();
        return pVarSniffFragmented == null;
    }

    @Override // e8.e
    public ImmutableList<e8.p> getSniffFailureDetails() {
        return this.f61970r;
    }

    public FragmentedMp4Extractor(SubtitleParser.a aVar) {
        this(aVar, 0, null, null, ImmutableList.of(), null);
    }

    @Deprecated
    public FragmentedMp4Extractor(int i10) {
        this(SubtitleParser.a.f62169a, i10 | 32, null, null, ImmutableList.of(), null);
    }

    public FragmentedMp4Extractor(SubtitleParser.a aVar, int i10) {
        this(aVar, i10, null, null, ImmutableList.of(), null);
    }

    @Deprecated
    public FragmentedMp4Extractor(int i10, @Nullable TimestampAdjuster timestampAdjuster) {
        this(SubtitleParser.a.f62169a, i10 | 32, timestampAdjuster, null, ImmutableList.of(), null);
    }

    @Deprecated
    public FragmentedMp4Extractor(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable m mVar) {
        this(SubtitleParser.a.f62169a, i10 | 32, timestampAdjuster, mVar, ImmutableList.of(), null);
    }

    @Deprecated
    public FragmentedMp4Extractor(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable m mVar, List<Format> list) {
        this(SubtitleParser.a.f62169a, i10 | 32, timestampAdjuster, mVar, list, null);
    }

    @Deprecated
    public FragmentedMp4Extractor(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable m mVar, List<Format> list, @Nullable io.bidmachine.media3.extractor.k kVar) {
        this(SubtitleParser.a.f62169a, i10 | 32, timestampAdjuster, mVar, list, kVar);
    }

    public FragmentedMp4Extractor(SubtitleParser.a aVar, int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable m mVar, List<Format> list, @Nullable io.bidmachine.media3.extractor.k kVar) {
        this.f61953a = aVar;
        this.f61954b = i10;
        this.f61963k = timestampAdjuster;
        this.f61955c = mVar;
        this.f61956d = Collections.unmodifiableList(list);
        this.f61969q = kVar;
        this.f61964l = new n8.c();
        this.f61965m = new v(16);
        this.f61958f = new v(NalUnitUtil.f58156a);
        this.f61959g = new v(6);
        this.f61960h = new v();
        byte[] bArr = new byte[16];
        this.f61961i = bArr;
        this.f61962j = new v(bArr);
        this.f61966n = new ArrayDeque();
        this.f61967o = new ArrayDeque();
        this.f61957e = new SparseArray();
        this.f61970r = ImmutableList.of();
        this.A = -9223372036854775807L;
        this.f61978z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = e8.g.N8;
        this.J = new io.bidmachine.media3.extractor.k[0];
        this.K = new io.bidmachine.media3.extractor.k[0];
        this.f61968p = new n7.e(new e.b() { // from class: io.bidmachine.media3.extractor.mp4.e
            @Override // n7.e.b
            public final void consume(long j10, v vVar) {
                this.f62039a.l(j10, vVar);
            }
        });
    }
}
