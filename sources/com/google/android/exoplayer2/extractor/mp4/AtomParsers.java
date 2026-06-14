package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AtomParsers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f22256a = Util.getUtf8Bytes("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f22260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f22261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final q f22262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final q f22263g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f22264h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22265i;

        public a(q qVar, q qVar2, boolean z10) throws ParserException {
            this.f22263g = qVar;
            this.f22262f = qVar2;
            this.f22261e = z10;
            qVar2.setPosition(12);
            this.f22257a = qVar2.readUnsignedIntToInt();
            qVar.setPosition(12);
            this.f22265i = qVar.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(qVar.readInt() == 1, "first_chunk must be 1");
            this.f22258b = -1;
        }

        public boolean moveNext() {
            int i10 = this.f22258b + 1;
            this.f22258b = i10;
            if (i10 == this.f22257a) {
                return false;
            }
            this.f22260d = this.f22261e ? this.f22262f.readUnsignedLongToLong() : this.f22262f.readUnsignedInt();
            if (this.f22258b == this.f22264h) {
                this.f22259c = this.f22263g.readUnsignedIntToInt();
                this.f22263g.skipBytes(4);
                int i11 = this.f22265i - 1;
                this.f22265i = i11;
                this.f22264h = i11 > 0 ? this.f22263g.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f22266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f22267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f22268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f22269d;

        public b(String str, byte[] bArr, long j10, long j11) {
            this.f22266a = str;
            this.f22267b = bArr;
            this.f22268c = j10;
            this.f22269d = j11;
        }
    }

    private interface c {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j[] f22270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Format f22271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22273d = 0;

        public d(int i10) {
            this.f22270a = new j[i10];
        }
    }

    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q f22276c;

        public e(Atom.b bVar, Format format) {
            q qVar = bVar.f22255b;
            this.f22276c = qVar;
            qVar.setPosition(12);
            int unsignedIntToInt = qVar.readUnsignedIntToInt();
            if ("audio/raw".equals(format.f21098m)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.B, format.f21111z);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w("AtomParsers", "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.f22274a = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.f22275b = qVar.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int getFixedSampleSize() {
            return this.f22274a;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int getSampleCount() {
            return this.f22275b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int readNextSampleSize() {
            int i10 = this.f22274a;
            return i10 == -1 ? this.f22276c.readUnsignedIntToInt() : i10;
        }
    }

    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f22277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22281e;

        public f(Atom.b bVar) {
            q qVar = bVar.f22255b;
            this.f22277a = qVar;
            qVar.setPosition(12);
            this.f22279c = qVar.readUnsignedIntToInt() & 255;
            this.f22278b = qVar.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int getSampleCount() {
            return this.f22278b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.c
        public int readNextSampleSize() {
            int i10 = this.f22279c;
            if (i10 == 8) {
                return this.f22277a.readUnsignedByte();
            }
            if (i10 == 16) {
                return this.f22277a.readUnsignedShort();
            }
            int i11 = this.f22280d;
            this.f22280d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f22281e & 15;
            }
            int unsignedByte = this.f22277a.readUnsignedByte();
            this.f22281e = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f22283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22284c;

        public g(int i10, long j10, int i11) {
            this.f22282a = i10;
            this.f22283b = j10;
            this.f22284c = i11;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static int c(q qVar, int i10, int i11, int i12) throws ParserException {
        int position = qVar.getPosition();
        ExtractorUtil.checkContainerInput(position >= i11, null);
        while (position - i11 < i12) {
            qVar.setPosition(position);
            int i13 = qVar.readInt();
            ExtractorUtil.checkContainerInput(i13 > 0, "childAtomSize must be positive");
            if (qVar.readInt() == i10) {
                return position;
            }
            position += i13;
        }
        return -1;
    }

    private static int d(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void e(com.google.android.exoplayer2.util.q r22, int r23, int r24, int r25, int r26, java.lang.String r27, boolean r28, com.google.android.exoplayer2.drm.DrmInitData r29, com.google.android.exoplayer2.extractor.mp4.AtomParsers.d r30, int r31) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.e(com.google.android.exoplayer2.util.q, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.AtomParsers$d, int):void");
    }

    static Pair f(q qVar, int i10, int i11) throws ParserException {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            qVar.setPosition(i12);
            int i15 = qVar.readInt();
            int i16 = qVar.readInt();
            if (i16 == 1718775137) {
                numValueOf = Integer.valueOf(qVar.readInt());
            } else if (i16 == 1935894637) {
                qVar.skipBytes(4);
                string = qVar.readString(4);
            } else if (i16 == 1935894633) {
                i13 = i12;
                i14 = i15;
            }
            i12 += i15;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i13 != -1, "schi atom is mandatory");
        j jVarR = r(qVar, i13, i14, string);
        ExtractorUtil.checkContainerInput(jVarR != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (j) Util.castNonNull(jVarR));
    }

    private static Pair g(Atom.a aVar) {
        Atom.b leafAtomOfType = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        q qVar = leafAtomOfType.f22255b;
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            jArr[i10] = fullAtomVersion == 1 ? qVar.readUnsignedLongToLong() : qVar.readUnsignedInt();
            jArr2[i10] = fullAtomVersion == 1 ? qVar.readLong() : qVar.readInt();
            if (qVar.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            qVar.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static b h(q qVar, int i10) {
        qVar.setPosition(i10 + 12);
        qVar.skipBytes(1);
        i(qVar);
        qVar.skipBytes(2);
        int unsignedByte = qVar.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            qVar.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            qVar.skipBytes(qVar.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            qVar.skipBytes(2);
        }
        qVar.skipBytes(1);
        i(qVar);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(qVar.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return new b(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        qVar.skipBytes(4);
        long unsignedInt = qVar.readUnsignedInt();
        long unsignedInt2 = qVar.readUnsignedInt();
        qVar.skipBytes(1);
        int i11 = i(qVar);
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        return new b(mimeTypeFromMp4ObjectType, bArr, unsignedInt2 > 0 ? unsignedInt2 : -1L, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int i(q qVar) {
        int unsignedByte = qVar.readUnsignedByte();
        int i10 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = qVar.readUnsignedByte();
            i10 = (i10 << 7) | (unsignedByte & 127);
        }
        return i10;
    }

    private static int j(q qVar) {
        qVar.setPosition(16);
        return qVar.readInt();
    }

    private static Metadata k(q qVar, int i10) {
        qVar.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (qVar.getPosition() < i10) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(qVar);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair l(q qVar) {
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        qVar.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = qVar.readUnsignedInt();
        qVar.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = qVar.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static void m(q qVar, int i10, int i11, int i12, d dVar) {
        qVar.setPosition(i11 + 16);
        if (i10 == 1835365492) {
            qVar.readNullTerminatedString();
            String nullTerminatedString = qVar.readNullTerminatedString();
            if (nullTerminatedString != null) {
                dVar.f22271b = new Format.b().setId(i12).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(q qVar) {
        int position = qVar.getPosition();
        qVar.skipBytes(4);
        if (qVar.readInt() != 1751411826) {
            position += 4;
        }
        qVar.setPosition(position);
    }

    private static long n(q qVar) {
        qVar.setPosition(8);
        qVar.skipBytes(Atom.parseFullAtomVersion(qVar.readInt()) != 0 ? 16 : 8);
        return qVar.readUnsignedInt();
    }

    private static float o(q qVar, int i10) {
        qVar.setPosition(i10 + 8);
        return qVar.readUnsignedIntToInt() / qVar.readUnsignedIntToInt();
    }

    private static byte[] p(q qVar, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            qVar.setPosition(i12);
            int i13 = qVar.readInt();
            if (qVar.readInt() == 1886547818) {
                return Arrays.copyOfRange(qVar.getData(), i12, i13 + i12);
            }
            i12 += i13;
        }
        return null;
    }

    @Nullable
    public static Metadata parseMdtaFromMeta(Atom.a aVar) {
        Atom.b leafAtomOfType = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_hdlr);
        Atom.b leafAtomOfType2 = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_keys);
        Atom.b leafAtomOfType3 = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || j(leafAtomOfType.f22255b) != 1835299937) {
            return null;
        }
        q qVar = leafAtomOfType2.f22255b;
        qVar.setPosition(12);
        int i10 = qVar.readInt();
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = qVar.readInt();
            qVar.skipBytes(4);
            strArr[i11] = qVar.readString(i12 - 8);
        }
        q qVar2 = leafAtomOfType3.f22255b;
        qVar2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (qVar2.bytesLeft() > 8) {
            int position = qVar2.getPosition();
            int i13 = qVar2.readInt();
            int i14 = qVar2.readInt() - 1;
            if (i14 < 0 || i14 >= i10) {
                Log.w("AtomParsers", "Skipped metadata with unknown key index: " + i14);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(qVar2, position + i13, strArr[i14]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            qVar2.setPosition(position + i13);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static List<l> parseTraks(Atom.a aVar, l2.l lVar, long j10, @Nullable DrmInitData drmInitData, boolean z10, boolean z11, com.google.common.base.d dVar) throws ParserException {
        i iVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < aVar.f22254d.size(); i10++) {
            Atom.a aVar2 = (Atom.a) aVar.f22254d.get(i10);
            if (aVar2.f22251a == 1953653099 && (iVar = (i) dVar.apply(x(aVar2, (Atom.b) Assertions.checkNotNull(aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_mvhd)), j10, drmInitData, z10, z11))) != null) {
                arrayList.add(t(iVar, (Atom.a) Assertions.checkNotNull(((Atom.a) Assertions.checkNotNull(((Atom.a) Assertions.checkNotNull(aVar2.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_mdia))).getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_minf))).getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_stbl)), lVar));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> parseUdta(Atom.b bVar) {
        q qVar = bVar.f22255b;
        qVar.setPosition(8);
        Metadata metadataY = null;
        Metadata metadataS = null;
        while (qVar.bytesLeft() >= 8) {
            int position = qVar.getPosition();
            int i10 = qVar.readInt();
            int i11 = qVar.readInt();
            if (i11 == 1835365473) {
                qVar.setPosition(position);
                metadataY = y(qVar, position + i10);
            } else if (i11 == 1936553057) {
                qVar.setPosition(position);
                metadataS = s(qVar, position + i10);
            }
            qVar.setPosition(position + i10);
        }
        return Pair.create(metadataY, metadataS);
    }

    private static Pair q(q qVar, int i10, int i11) throws ParserException {
        Pair pairF;
        int position = qVar.getPosition();
        while (position - i10 < i11) {
            qVar.setPosition(position);
            int i12 = qVar.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (qVar.readInt() == 1936289382 && (pairF = f(qVar, position, i12)) != null) {
                return pairF;
            }
            position += i12;
        }
        return null;
    }

    private static j r(q qVar, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            qVar.setPosition(i14);
            int i15 = qVar.readInt();
            if (qVar.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
                qVar.skipBytes(1);
                if (fullAtomVersion == 0) {
                    qVar.skipBytes(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int unsignedByte = qVar.readUnsignedByte();
                    i12 = unsignedByte & 15;
                    i13 = (unsignedByte & 240) >> 4;
                }
                boolean z10 = qVar.readUnsignedByte() == 1;
                int unsignedByte2 = qVar.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                qVar.readBytes(bArr2, 0, 16);
                if (z10 && unsignedByte2 == 0) {
                    int unsignedByte3 = qVar.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    qVar.readBytes(bArr, 0, unsignedByte3);
                }
                return new j(z10, str, unsignedByte2, bArr2, i13, i12, bArr);
            }
            i14 += i15;
        }
    }

    private static Metadata s(q qVar, int i10) {
        qVar.skipBytes(12);
        while (qVar.getPosition() < i10) {
            int position = qVar.getPosition();
            int i11 = qVar.readInt();
            if (qVar.readInt() == 1935766900) {
                if (i11 < 14) {
                    return null;
                }
                qVar.skipBytes(5);
                int unsignedByte = qVar.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f10 = unsignedByte == 12 ? 240.0f : 120.0f;
                qVar.skipBytes(1);
                return new Metadata(new SmtaMetadataEntry(f10, qVar.readUnsignedByte()));
            }
            qVar.setPosition(position + i11);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0429 A[EDGE_INSN: B:211:0x0429->B:170:0x0429 BREAK  A[LOOP:2: B:153:0x03c8->B:169:0x0422], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.exoplayer2.extractor.mp4.l t(com.google.android.exoplayer2.extractor.mp4.i r38, com.google.android.exoplayer2.extractor.mp4.Atom.a r39, l2.l r40) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.t(com.google.android.exoplayer2.extractor.mp4.i, com.google.android.exoplayer2.extractor.mp4.Atom$a, l2.l):com.google.android.exoplayer2.extractor.mp4.l");
    }

    private static d u(q qVar, int i10, int i11, String str, DrmInitData drmInitData, boolean z10) throws ParserException {
        int i12;
        qVar.setPosition(12);
        int i13 = qVar.readInt();
        d dVar = new d(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            int position = qVar.getPosition();
            int i15 = qVar.readInt();
            ExtractorUtil.checkContainerInput(i15 > 0, "childAtomSize must be positive");
            int i16 = qVar.readInt();
            if (i16 == 1635148593 || i16 == 1635148595 || i16 == 1701733238 || i16 == 1831958048 || i16 == 1836070006 || i16 == 1752589105 || i16 == 1751479857 || i16 == 1932670515 || i16 == 1211250227 || i16 == 1987063864 || i16 == 1987063865 || i16 == 1635135537 || i16 == 1685479798 || i16 == 1685479729 || i16 == 1685481573 || i16 == 1685481521) {
                i12 = position;
                z(qVar, i16, i12, i15, i10, i11, drmInitData, dVar, i14);
            } else if (i16 == 1836069985 || i16 == 1701733217 || i16 == 1633889587 || i16 == 1700998451 || i16 == 1633889588 || i16 == 1835823201 || i16 == 1685353315 || i16 == 1685353317 || i16 == 1685353320 || i16 == 1685353324 || i16 == 1685353336 || i16 == 1935764850 || i16 == 1935767394 || i16 == 1819304813 || i16 == 1936684916 || i16 == 1953984371 || i16 == 778924082 || i16 == 778924083 || i16 == 1835557169 || i16 == 1835560241 || i16 == 1634492771 || i16 == 1634492791 || i16 == 1970037111 || i16 == 1332770163 || i16 == 1716281667) {
                i12 = position;
                e(qVar, i16, position, i15, i10, str, z10, drmInitData, dVar, i14);
            } else {
                if (i16 == 1414810956 || i16 == 1954034535 || i16 == 2004251764 || i16 == 1937010800 || i16 == 1664495672) {
                    v(qVar, i16, position, i15, i10, str, dVar);
                } else if (i16 == 1835365492) {
                    m(qVar, i16, position, i10, dVar);
                } else if (i16 == 1667329389) {
                    dVar.f22271b = new Format.b().setId(i10).setSampleMimeType("application/x-camera-motion").build();
                }
                i12 = position;
            }
            qVar.setPosition(i12 + i15);
        }
        return dVar;
    }

    private static void v(q qVar, int i10, int i11, int i12, int i13, String str, d dVar) {
        qVar.setPosition(i11 + 16);
        String str2 = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                qVar.readBytes(bArr, 0, i14);
                immutableListOf = ImmutableList.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f22273d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f22271b = new Format.b().setId(i13).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j10).setInitializationData(immutableListOf).build();
    }

    private static g w(q qVar) {
        long j10;
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        qVar.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i10 = qVar.readInt();
        qVar.skipBytes(4);
        int position = qVar.getPosition();
        int i11 = fullAtomVersion == 0 ? 4 : 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i13 >= i11) {
                qVar.skipBytes(i11);
                break;
            }
            if (qVar.getData()[position + i13] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? qVar.readUnsignedInt() : qVar.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j10 = unsignedInt;
                }
            } else {
                i13++;
            }
        }
        qVar.skipBytes(16);
        int i14 = qVar.readInt();
        int i15 = qVar.readInt();
        qVar.skipBytes(4);
        int i16 = qVar.readInt();
        int i17 = qVar.readInt();
        if (i14 == 0 && i15 == 65536 && i16 == -65536 && i17 == 0) {
            i12 = 90;
        } else if (i14 == 0 && i15 == -65536 && i16 == 65536 && i17 == 0) {
            i12 = 270;
        } else if (i14 == -65536 && i15 == 0 && i16 == 0 && i17 == -65536) {
            i12 = 180;
        }
        return new g(i10, j10, i12);
    }

    private static i x(Atom.a aVar, Atom.b bVar, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws ParserException {
        Atom.b bVar2;
        long j11;
        long[] jArr;
        long[] jArr2;
        Atom.a containerAtomOfType;
        Pair pairG;
        Atom.a aVar2 = (Atom.a) Assertions.checkNotNull(aVar.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_mdia));
        int iD = d(j(((Atom.b) Assertions.checkNotNull(aVar2.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_hdlr))).f22255b));
        if (iD == -1) {
            return null;
        }
        g gVarW = w(((Atom.b) Assertions.checkNotNull(aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_tkhd))).f22255b);
        if (j10 == -9223372036854775807L) {
            bVar2 = bVar;
            j11 = gVarW.f22283b;
        } else {
            bVar2 = bVar;
            j11 = j10;
        }
        long jN = n(bVar2.f22255b);
        long jScaleLargeTimestamp = j11 != -9223372036854775807L ? Util.scaleLargeTimestamp(j11, 1000000L, jN) : -9223372036854775807L;
        Atom.a aVar3 = (Atom.a) Assertions.checkNotNull(((Atom.a) Assertions.checkNotNull(aVar2.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_minf))).getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_stbl));
        Pair pairL = l(((Atom.b) Assertions.checkNotNull(aVar2.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_mdhd))).f22255b);
        d dVarU = u(((Atom.b) Assertions.checkNotNull(aVar3.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_stsd))).f22255b, gVarW.f22282a, gVarW.f22284c, (String) pairL.second, drmInitData, z11);
        if (z10 || (containerAtomOfType = aVar.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_edts)) == null || (pairG = g(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairG.first;
            jArr2 = (long[]) pairG.second;
            jArr = jArr3;
        }
        if (dVarU.f22271b == null) {
            return null;
        }
        return new i(gVarW.f22282a, iD, ((Long) pairL.first).longValue(), jN, jScaleLargeTimestamp, dVarU.f22271b, dVarU.f22273d, dVarU.f22270a, dVarU.f22272c, jArr, jArr2);
    }

    private static Metadata y(q qVar, int i10) {
        qVar.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(qVar);
        while (qVar.getPosition() < i10) {
            int position = qVar.getPosition();
            int i11 = qVar.readInt();
            if (qVar.readInt() == 1768715124) {
                qVar.setPosition(position);
                return k(qVar, position + i11);
            }
            qVar.setPosition(position + i11);
        }
        return null;
    }

    private static void z(q qVar, int i10, int i11, int i12, int i13, int i14, DrmInitData drmInitData, d dVar, int i15) throws ParserException {
        DrmInitData drmInitData2;
        int i16;
        int i17;
        byte[] bArr;
        float f10;
        List<byte[]> list;
        String str;
        int i18 = i11;
        int i19 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        d dVar2 = dVar;
        qVar.setPosition(i18 + 16);
        qVar.skipBytes(16);
        int unsignedShort = qVar.readUnsignedShort();
        int unsignedShort2 = qVar.readUnsignedShort();
        qVar.skipBytes(50);
        int position = qVar.getPosition();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair pairQ = q(qVar, i18, i19);
            if (pairQ != null) {
                iIntValue = ((Integer) pairQ.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((j) pairQ.second).f22392b);
                dVar2.f22270a[i15] = (j) pairQ.second;
            }
            qVar.setPosition(position);
        }
        String str2 = "video/3gpp";
        String str3 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fO = 1.0f;
        byte[] bArrP = null;
        String str4 = null;
        List<byte[]> listOf = null;
        int i20 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i21 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferA = null;
        b bVarH = null;
        boolean z10 = false;
        while (true) {
            if (position - i18 >= i19) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                break;
            }
            qVar.setPosition(position);
            int position2 = qVar.getPosition();
            String str5 = str2;
            int i22 = qVar.readInt();
            if (i22 == 0) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                if (qVar.getPosition() - i18 == i19) {
                    break;
                }
            } else {
                drmInitData2 = drmInitDataCopyWithSchemeType;
            }
            ExtractorUtil.checkContainerInput(i22 > 0, "childAtomSize must be positive");
            int i23 = qVar.readInt();
            if (i23 == 1635148611) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                qVar.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(qVar);
                listOf = avcConfig.f25389a;
                dVar2.f22272c = avcConfig.f25390b;
                if (!z10) {
                    fO = avcConfig.f25393e;
                }
                str4 = avcConfig.f25394f;
                str = "video/avc";
            } else if (i23 == 1752589123) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                qVar.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(qVar);
                listOf = hevcConfig.f25405a;
                dVar2.f22272c = hevcConfig.f25406b;
                if (!z10) {
                    fO = hevcConfig.f25409e;
                }
                str4 = hevcConfig.f25410f;
                str = "video/hevc";
            } else {
                if (i23 == 1685480259 || i23 == 1685485123) {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = bArrP;
                    f10 = fO;
                    list = listOf;
                    DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(qVar);
                    if (dolbyVisionConfig != null) {
                        str4 = dolbyVisionConfig.f25404c;
                        str3 = androidx.media3.common.MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else if (i23 == 1987076931) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else if (i23 == 1635135811) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str = "video/av01";
                } else if (i23 == 1668050025) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer = byteBufferA;
                    byteBuffer.position(21);
                    byteBuffer.putShort(qVar.readShort());
                    byteBuffer.putShort(qVar.readShort());
                    byteBufferA = byteBuffer;
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else if (i23 == 1835295606) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer2 = byteBufferA;
                    short s10 = qVar.readShort();
                    short s11 = qVar.readShort();
                    short s12 = qVar.readShort();
                    i17 = iIntValue;
                    short s13 = qVar.readShort();
                    short s14 = qVar.readShort();
                    List<byte[]> list2 = listOf;
                    short s15 = qVar.readShort();
                    byte[] bArr2 = bArrP;
                    short s16 = qVar.readShort();
                    float f11 = fO;
                    short s17 = qVar.readShort();
                    long unsignedInt = qVar.readUnsignedInt();
                    long unsignedInt2 = qVar.readUnsignedInt();
                    i16 = unsignedShort2;
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(s14);
                    byteBuffer2.putShort(s15);
                    byteBuffer2.putShort(s10);
                    byteBuffer2.putShort(s11);
                    byteBuffer2.putShort(s12);
                    byteBuffer2.putShort(s13);
                    byteBuffer2.putShort(s16);
                    byteBuffer2.putShort(s17);
                    byteBuffer2.putShort((short) (unsignedInt / WorkRequest.MIN_BACKOFF_MILLIS));
                    byteBuffer2.putShort((short) (unsignedInt2 / WorkRequest.MIN_BACKOFF_MILLIS));
                    byteBufferA = byteBuffer2;
                    listOf = list2;
                    bArrP = bArr2;
                    fO = f11;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = bArrP;
                    f10 = fO;
                    list = listOf;
                    if (i23 == 1681012275) {
                        ExtractorUtil.checkContainerInput(str3 == null, null);
                        str3 = str5;
                    } else if (i23 == 1702061171) {
                        ExtractorUtil.checkContainerInput(str3 == null, null);
                        bVarH = h(qVar, position2);
                        String str6 = bVarH.f22266a;
                        byte[] bArr3 = bVarH.f22267b;
                        listOf = bArr3 != null ? ImmutableList.of(bArr3) : list;
                        str3 = str6;
                        bArrP = bArr;
                        fO = f10;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1885434736) {
                        fO = o(qVar, position2);
                        listOf = list;
                        bArrP = bArr;
                        z10 = true;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1937126244) {
                        bArrP = p(qVar, position2, i22);
                        listOf = list;
                        fO = f10;
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    } else if (i23 == 1936995172) {
                        int unsignedByte = qVar.readUnsignedByte();
                        qVar.skipBytes(3);
                        if (unsignedByte == 0) {
                            int unsignedByte2 = qVar.readUnsignedByte();
                            if (unsignedByte2 == 0) {
                                i20 = 0;
                            } else if (unsignedByte2 == 1) {
                                i20 = 1;
                            } else if (unsignedByte2 == 2) {
                                i20 = 2;
                            } else if (unsignedByte2 == 3) {
                                i20 = 3;
                            }
                        }
                    } else if (i23 == 1668246642) {
                        int i24 = qVar.readInt();
                        if (i24 == 1852009592 || i24 == 1852009571) {
                            int unsignedShort3 = qVar.readUnsignedShort();
                            int unsignedShort4 = qVar.readUnsignedShort();
                            qVar.skipBytes(2);
                            boolean z11 = i22 == 19 && (qVar.readUnsignedByte() & 128) != 0;
                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                            i21 = z11 ? 1 : 2;
                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                        } else {
                            Log.w("AtomParsers", "Unsupported color type: " + Atom.getAtomTypeString(i24));
                        }
                    }
                }
                listOf = list;
                bArrP = bArr;
                fO = f10;
                position += i22;
                i18 = i11;
                i19 = i12;
                dVar2 = dVar;
                str2 = str5;
                drmInitDataCopyWithSchemeType = drmInitData2;
                iIntValue = i17;
                unsignedShort2 = i16;
            }
            str3 = str;
            i16 = unsignedShort2;
            i17 = iIntValue;
            position += i22;
            i18 = i11;
            i19 = i12;
            dVar2 = dVar;
            str2 = str5;
            drmInitDataCopyWithSchemeType = drmInitData2;
            iIntValue = i17;
            unsignedShort2 = i16;
        }
        int i25 = unsignedShort2;
        byte[] bArr4 = bArrP;
        float f12 = fO;
        List<byte[]> list3 = listOf;
        if (str3 == null) {
            return;
        }
        Format.b drmInitData3 = new Format.b().setId(i13).setSampleMimeType(str3).setCodecs(str4).setWidth(unsignedShort).setHeight(i25).setPixelWidthHeightRatio(f12).setRotationDegrees(i14).setProjectionData(bArr4).setStereoMode(i20).setInitializationData(list3).setDrmInitData(drmInitData2);
        int i26 = iIsoColorPrimariesToColorSpace;
        int i27 = i21;
        int i28 = iIsoTransferCharacteristicsToColorTransfer;
        if (i26 != -1 || i27 != -1 || i28 != -1 || byteBufferA != null) {
            drmInitData3.setColorInfo(new ColorInfo(i26, i27, i28, byteBufferA != null ? byteBufferA.array() : null));
        }
        if (bVarH != null) {
            drmInitData3.setAverageBitrate(Ints.saturatedCast(bVarH.f22268c)).setPeakBitrate(Ints.saturatedCast(bVarH.f22269d));
        }
        dVar.f22271b = drmInitData3.build();
    }
}
