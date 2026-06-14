package io.odeeo.internal.p;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import androidx.work.WorkRequest;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.r;
import io.odeeo.internal.p.a;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import io.odeeo.internal.w0.h1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f73634a = g0.getUtf8Bytes("OpusHead");

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f73636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f73638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f73639e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final x f73640f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final x f73641g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f73642h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f73643i;

        public a(x xVar, x xVar2, boolean z10) throws io.odeeo.internal.d.g0 {
            this.f73641g = xVar;
            this.f73640f = xVar2;
            this.f73639e = z10;
            xVar2.setPosition(12);
            this.f73635a = xVar2.readUnsignedIntToInt();
            xVar.setPosition(12);
            this.f73643i = xVar.readUnsignedIntToInt();
            io.odeeo.internal.i.k.checkContainerInput(xVar.readInt() == 1, "first_chunk must be 1");
            this.f73636b = -1;
        }

        public boolean moveNext() {
            int i10 = this.f73636b + 1;
            this.f73636b = i10;
            if (i10 == this.f73635a) {
                return false;
            }
            this.f73638d = this.f73639e ? this.f73640f.readUnsignedLongToLong() : this.f73640f.readUnsignedInt();
            if (this.f73636b == this.f73642h) {
                this.f73637c = this.f73641g.readUnsignedIntToInt();
                this.f73641g.skipBytes(4);
                int i11 = this.f73643i - 1;
                this.f73643i = i11;
                this.f73642h = i11 > 0 ? this.f73641g.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.p.b$b, reason: collision with other inner class name */
    public interface InterfaceC0996b {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l[] f73644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public t f73645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73647d = 0;

        public c(int i10) {
            this.f73644a = new l[i10];
        }
    }

    public static final class d implements InterfaceC0996b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final x f73650c;

        public d(a.b bVar, t tVar) {
            x xVar = bVar.f73633b;
            this.f73650c = xVar;
            xVar.setPosition(12);
            int unsignedIntToInt = xVar.readUnsignedIntToInt();
            if ("audio/raw".equals(tVar.f71248l)) {
                int pcmFrameSize = g0.getPcmFrameSize(tVar.A, tVar.f71261y);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    p.w("AtomParsers", "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.f73648a = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.f73649b = xVar.readUnsignedIntToInt();
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int getFixedSampleSize() {
            return this.f73648a;
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int getSampleCount() {
            return this.f73649b;
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int readNextSampleSize() {
            int i10 = this.f73648a;
            return i10 == -1 ? this.f73650c.readUnsignedIntToInt() : i10;
        }
    }

    public static final class e implements InterfaceC0996b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f73651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f73655e;

        public e(a.b bVar) {
            x xVar = bVar.f73633b;
            this.f73651a = xVar;
            xVar.setPosition(12);
            this.f73653c = xVar.readUnsignedIntToInt() & 255;
            this.f73652b = xVar.readUnsignedIntToInt();
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int getSampleCount() {
            return this.f73652b;
        }

        @Override // io.odeeo.internal.p.b.InterfaceC0996b
        public int readNextSampleSize() {
            int i10 = this.f73653c;
            if (i10 == 8) {
                return this.f73651a.readUnsignedByte();
            }
            if (i10 == 16) {
                return this.f73651a.readUnsignedShort();
            }
            int i11 = this.f73654d;
            this.f73654d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f73655e & 15;
            }
            int unsignedByte = this.f73651a.readUnsignedByte();
            this.f73655e = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f73657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73658c;

        public f(int i10, long j10, int i11) {
            this.f73656a = i10;
            this.f73657b = j10;
            this.f73658c = i11;
        }
    }

    public static int a(int i10) {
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

    @Nullable
    public static io.odeeo.internal.u.a b(x xVar, int i10) {
        xVar.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (xVar.getPosition() < i10) {
            a.b ilstElement = io.odeeo.internal.p.f.parseIlstElement(xVar);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new io.odeeo.internal.u.a(arrayList);
    }

    public static Pair<Long, String> c(x xVar) {
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        xVar.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = xVar.readUnsignedInt();
        xVar.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = xVar.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    @Nullable
    public static io.odeeo.internal.u.a d(x xVar, int i10) {
        xVar.skipBytes(12);
        while (xVar.getPosition() < i10) {
            int position = xVar.getPosition();
            int i11 = xVar.readInt();
            if (xVar.readInt() == 1935766900) {
                if (i11 < 14) {
                    return null;
                }
                xVar.skipBytes(5);
                int unsignedByte = xVar.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f10 = unsignedByte == 12 ? 240.0f : 120.0f;
                xVar.skipBytes(1);
                return new io.odeeo.internal.u.a(new io.odeeo.internal.a0.d(f10, xVar.readUnsignedByte()));
            }
            xVar.setPosition(position + i11);
        }
        return null;
    }

    @Nullable
    public static io.odeeo.internal.u.a e(x xVar, int i10) {
        xVar.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(xVar);
        while (xVar.getPosition() < i10) {
            int position = xVar.getPosition();
            int i11 = xVar.readInt();
            if (xVar.readInt() == 1768715124) {
                xVar.setPosition(position);
                return b(xVar, position + i11);
            }
            xVar.setPosition(position + i11);
        }
        return null;
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(x xVar) {
        int position = xVar.getPosition();
        xVar.skipBytes(4);
        if (xVar.readInt() != 1751411826) {
            position += 4;
        }
        xVar.setPosition(position);
    }

    @Nullable
    public static io.odeeo.internal.u.a parseMdtaFromMeta(a.C0995a c0995a) {
        a.b leafAtomOfType = c0995a.getLeafAtomOfType(Atom.TYPE_hdlr);
        a.b leafAtomOfType2 = c0995a.getLeafAtomOfType(Atom.TYPE_keys);
        a.b leafAtomOfType3 = c0995a.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || b(leafAtomOfType.f73633b) != 1835299937) {
            return null;
        }
        x xVar = leafAtomOfType2.f73633b;
        xVar.setPosition(12);
        int i10 = xVar.readInt();
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = xVar.readInt();
            xVar.skipBytes(4);
            strArr[i11] = xVar.readString(i12 - 8);
        }
        x xVar2 = leafAtomOfType3.f73633b;
        xVar2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (xVar2.bytesLeft() > 8) {
            int position = xVar2.getPosition();
            int i13 = xVar2.readInt();
            int i14 = xVar2.readInt() - 1;
            if (i14 < 0 || i14 >= i10) {
                p.w("AtomParsers", "Skipped metadata with unknown key index: " + i14);
            } else {
                io.odeeo.internal.a0.a mdtaMetadataEntryFromIlst = io.odeeo.internal.p.f.parseMdtaMetadataEntryFromIlst(xVar2, position + i13, strArr[i14]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            xVar2.setPosition(position + i13);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new io.odeeo.internal.u.a(arrayList);
    }

    public static List<n> parseTraks(a.C0995a c0995a, r rVar, long j10, @Nullable io.odeeo.internal.h.e eVar, boolean z10, boolean z11, io.odeeo.internal.v0.k<k, k> kVar) throws io.odeeo.internal.d.g0 {
        k kVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c0995a.f73632d.size(); i10++) {
            a.C0995a c0995a2 = c0995a.f73632d.get(i10);
            if (c0995a2.f73629a == 1953653099 && (kVarApply = kVar.apply(a(c0995a2, (a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a.getLeafAtomOfType(Atom.TYPE_mvhd)), j10, eVar, z10, z11))) != null) {
                arrayList.add(a(kVarApply, (a.C0995a) io.odeeo.internal.s0.a.checkNotNull(((a.C0995a) io.odeeo.internal.s0.a.checkNotNull(((a.C0995a) io.odeeo.internal.s0.a.checkNotNull(c0995a2.getContainerAtomOfType(Atom.TYPE_mdia))).getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl)), rVar));
            }
        }
        return arrayList;
    }

    public static Pair<io.odeeo.internal.u.a, io.odeeo.internal.u.a> parseUdta(a.b bVar) {
        x xVar = bVar.f73633b;
        xVar.setPosition(8);
        io.odeeo.internal.u.a aVarE = null;
        io.odeeo.internal.u.a aVarD = null;
        while (xVar.bytesLeft() >= 8) {
            int position = xVar.getPosition();
            int i10 = xVar.readInt();
            int i11 = xVar.readInt();
            if (i11 == 1835365473) {
                xVar.setPosition(position);
                aVarE = e(xVar, position + i10);
            } else if (i11 == 1936553057) {
                xVar.setPosition(position);
                aVarD = d(xVar, position + i10);
            }
            xVar.setPosition(position + i10);
        }
        return Pair.create(aVarE, aVarD);
    }

    @Nullable
    public static k a(a.C0995a c0995a, a.b bVar, long j10, @Nullable io.odeeo.internal.h.e eVar, boolean z10, boolean z11) throws io.odeeo.internal.d.g0 {
        a.b bVar2;
        long j11;
        long[] jArr;
        long[] jArr2;
        a.C0995a containerAtomOfType;
        Pair<long[], long[]> pairA;
        a.C0995a c0995a2 = (a.C0995a) io.odeeo.internal.s0.a.checkNotNull(c0995a.getContainerAtomOfType(Atom.TYPE_mdia));
        int iA = a(b(((a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a2.getLeafAtomOfType(Atom.TYPE_hdlr))).f73633b));
        if (iA == -1) {
            return null;
        }
        f fVarE = e(((a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a.getLeafAtomOfType(Atom.TYPE_tkhd))).f73633b);
        if (j10 == -9223372036854775807L) {
            bVar2 = bVar;
            j11 = fVarE.f73657b;
        } else {
            bVar2 = bVar;
            j11 = j10;
        }
        long jD = d(bVar2.f73633b);
        long jScaleLargeTimestamp = j11 != -9223372036854775807L ? g0.scaleLargeTimestamp(j11, 1000000L, jD) : -9223372036854775807L;
        a.C0995a c0995a3 = (a.C0995a) io.odeeo.internal.s0.a.checkNotNull(((a.C0995a) io.odeeo.internal.s0.a.checkNotNull(c0995a2.getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl));
        Pair<Long, String> pairC = c(((a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a2.getLeafAtomOfType(Atom.TYPE_mdhd))).f73633b);
        c cVarA = a(((a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a3.getLeafAtomOfType(Atom.TYPE_stsd))).f73633b, fVarE.f73656a, fVarE.f73658c, (String) pairC.second, eVar, z11);
        if (z10 || (containerAtomOfType = c0995a.getContainerAtomOfType(Atom.TYPE_edts)) == null || (pairA = a(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairA.first;
            jArr2 = (long[]) pairA.second;
            jArr = jArr3;
        }
        if (cVarA.f73645b == null) {
            return null;
        }
        return new k(fVarE.f73656a, iA, ((Long) pairC.first).longValue(), jD, jScaleLargeTimestamp, cVarA.f73645b, cVarA.f73647d, cVarA.f73644a, cVarA.f73646c, jArr, jArr2);
    }

    public static int b(x xVar) {
        xVar.setPosition(16);
        return xVar.readInt();
    }

    @Nullable
    public static byte[] b(x xVar, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            xVar.setPosition(i12);
            int i13 = xVar.readInt();
            if (xVar.readInt() == 1886547818) {
                return Arrays.copyOfRange(xVar.getData(), i12, i13 + i12);
            }
            i12 += i13;
        }
        return null;
    }

    public static float c(x xVar, int i10) {
        xVar.setPosition(i10 + 8);
        return xVar.readUnsignedIntToInt() / xVar.readUnsignedIntToInt();
    }

    public static f e(x xVar) {
        long j10;
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        xVar.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i10 = xVar.readInt();
        xVar.skipBytes(4);
        int position = xVar.getPosition();
        int i11 = fullAtomVersion == 0 ? 4 : 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i13 < i11) {
                if (xVar.getData()[position + i13] != -1) {
                    long unsignedInt = fullAtomVersion == 0 ? xVar.readUnsignedInt() : xVar.readUnsignedLongToLong();
                    if (unsignedInt != 0) {
                        j10 = unsignedInt;
                    }
                } else {
                    i13++;
                }
            } else {
                xVar.skipBytes(i11);
                break;
            }
        }
        xVar.skipBytes(16);
        int i14 = xVar.readInt();
        int i15 = xVar.readInt();
        xVar.skipBytes(4);
        int i16 = xVar.readInt();
        int i17 = xVar.readInt();
        if (i14 == 0 && i15 == 65536 && i16 == -65536 && i17 == 0) {
            i12 = 90;
        } else if (i14 == 0 && i15 == -65536 && i16 == 65536 && i17 == 0) {
            i12 = 270;
        } else if (i14 == -65536 && i15 == 0 && i16 == 0 && i17 == -65536) {
            i12 = 180;
        }
        return new f(i10, j10, i12);
    }

    public static long d(x xVar) {
        xVar.setPosition(8);
        xVar.skipBytes(io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt()) != 0 ? 16 : 8);
        return xVar.readUnsignedInt();
    }

    @Nullable
    public static Pair<Integer, l> c(x xVar, int i10, int i11) throws io.odeeo.internal.d.g0 {
        Pair<Integer, l> pairA;
        int position = xVar.getPosition();
        while (position - i10 < i11) {
            xVar.setPosition(position);
            int i12 = xVar.readInt();
            io.odeeo.internal.i.k.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (xVar.readInt() == 1936289382 && (pairA = a(xVar, position, i12)) != null) {
                return pairA;
            }
            position += i12;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x042b A[EDGE_INSN: B:209:0x042b->B:170:0x042b BREAK  A[LOOP:2: B:153:0x03c8->B:169:0x0423], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.p.n a(io.odeeo.internal.p.k r38, io.odeeo.internal.p.a.C0995a r39, io.odeeo.internal.i.r r40) throws io.odeeo.internal.d.g0 {
        /*
            Method dump skipped, instruction units count: 1303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p.b.a(io.odeeo.internal.p.k, io.odeeo.internal.p.a$a, io.odeeo.internal.i.r):io.odeeo.internal.p.n");
    }

    public static c a(x xVar, int i10, int i11, String str, @Nullable io.odeeo.internal.h.e eVar, boolean z10) throws io.odeeo.internal.d.g0 {
        int i12;
        xVar.setPosition(12);
        int i13 = xVar.readInt();
        c cVar = new c(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            int position = xVar.getPosition();
            int i15 = xVar.readInt();
            io.odeeo.internal.i.k.checkContainerInput(i15 > 0, "childAtomSize must be positive");
            int i16 = xVar.readInt();
            if (i16 == 1635148593 || i16 == 1635148595 || i16 == 1701733238 || i16 == 1831958048 || i16 == 1836070006 || i16 == 1752589105 || i16 == 1751479857 || i16 == 1932670515 || i16 == 1211250227 || i16 == 1987063864 || i16 == 1987063865 || i16 == 1635135537 || i16 == 1685479798 || i16 == 1685479729 || i16 == 1685481573 || i16 == 1685481521) {
                i12 = position;
                a(xVar, i16, i12, i15, i10, i11, eVar, cVar, i14);
            } else if (i16 == 1836069985 || i16 == 1701733217 || i16 == 1633889587 || i16 == 1700998451 || i16 == 1633889588 || i16 == 1835823201 || i16 == 1685353315 || i16 == 1685353317 || i16 == 1685353320 || i16 == 1685353324 || i16 == 1685353336 || i16 == 1935764850 || i16 == 1935767394 || i16 == 1819304813 || i16 == 1936684916 || i16 == 1953984371 || i16 == 778924082 || i16 == 778924083 || i16 == 1835557169 || i16 == 1835560241 || i16 == 1634492771 || i16 == 1634492791 || i16 == 1970037111 || i16 == 1332770163 || i16 == 1716281667) {
                i12 = position;
                a(xVar, i16, position, i15, i10, str, z10, eVar, cVar, i14);
            } else {
                if (i16 == 1414810956 || i16 == 1954034535 || i16 == 2004251764 || i16 == 1937010800 || i16 == 1664495672) {
                    a(xVar, i16, position, i15, i10, str, cVar);
                } else if (i16 == 1835365492) {
                    a(xVar, i16, position, i10, cVar);
                } else if (i16 == 1667329389) {
                    cVar.f73645b = new t.b().setId(i10).setSampleMimeType("application/x-camera-motion").build();
                }
                i12 = position;
            }
            xVar.setPosition(i12 + i15);
        }
        return cVar;
    }

    public static void a(x xVar, int i10, int i11, int i12, int i13, String str, c cVar) {
        xVar.setPosition(i11 + 16);
        String str2 = "application/ttml+xml";
        h1 h1VarOf = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                xVar.readBytes(bArr, 0, i14);
                h1VarOf = h1.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else if (i10 == 1664495672) {
                cVar.f73647d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f73645b = new t.b().setId(i13).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j10).setInitializationData(h1VarOf).build();
    }

    public static void a(x xVar, int i10, int i11, int i12, int i13, int i14, @Nullable io.odeeo.internal.h.e eVar, c cVar, int i15) throws io.odeeo.internal.d.g0 {
        String str;
        io.odeeo.internal.h.e eVar2;
        int i16;
        int i17;
        byte[] bArr;
        float f10;
        List<byte[]> list;
        String str2;
        int i18 = i11;
        int i19 = i12;
        io.odeeo.internal.h.e eVarCopyWithSchemeType = eVar;
        c cVar2 = cVar;
        xVar.setPosition(i18 + 16);
        xVar.skipBytes(16);
        int unsignedShort = xVar.readUnsignedShort();
        int unsignedShort2 = xVar.readUnsignedShort();
        xVar.skipBytes(50);
        int position = xVar.getPosition();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, l> pairC = c(xVar, i18, i19);
            if (pairC != null) {
                iIntValue = ((Integer) pairC.first).intValue();
                eVarCopyWithSchemeType = eVarCopyWithSchemeType == null ? null : eVarCopyWithSchemeType.copyWithSchemeType(((l) pairC.second).f73764b);
                cVar2.f73644a[i15] = (l) pairC.second;
            }
            xVar.setPosition(position);
        }
        String str3 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fC = 1.0f;
        byte[] bArrB = null;
        String str4 = null;
        List<byte[]> listOf = null;
        int i20 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i21 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferA = null;
        boolean z10 = false;
        while (true) {
            if (position - i18 >= i19) {
                eVar2 = eVarCopyWithSchemeType;
                break;
            }
            xVar.setPosition(position);
            int position2 = xVar.getPosition();
            String str5 = str3;
            int i22 = xVar.readInt();
            if (i22 == 0) {
                eVar2 = eVarCopyWithSchemeType;
                if (xVar.getPosition() - i18 == i19) {
                    break;
                }
            } else {
                eVar2 = eVarCopyWithSchemeType;
            }
            io.odeeo.internal.i.k.checkContainerInput(i22 > 0, "childAtomSize must be positive");
            int i23 = xVar.readInt();
            if (i23 == 1635148611) {
                io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                xVar.setPosition(position2 + 8);
                io.odeeo.internal.t0.a aVar = io.odeeo.internal.t0.a.parse(xVar);
                listOf = aVar.f75134a;
                cVar2.f73646c = aVar.f75135b;
                if (!z10) {
                    fC = aVar.f75138e;
                }
                str4 = aVar.f75139f;
                str2 = "video/avc";
            } else if (i23 == 1752589123) {
                io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                xVar.setPosition(position2 + 8);
                io.odeeo.internal.t0.f fVar = io.odeeo.internal.t0.f.parse(xVar);
                listOf = fVar.f75173a;
                cVar2.f73646c = fVar.f75174b;
                if (!z10) {
                    fC = fVar.f75177e;
                }
                str4 = fVar.f75178f;
                str2 = "video/hevc";
            } else {
                if (i23 == 1685480259 || i23 == 1685485123) {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = bArrB;
                    f10 = fC;
                    list = listOf;
                    io.odeeo.internal.t0.c cVar3 = io.odeeo.internal.t0.c.parse(xVar);
                    if (cVar3 != null) {
                        str4 = cVar3.f75148c;
                        str = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else if (i23 == 1987076931) {
                    io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                    str2 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else if (i23 == 1635135811) {
                    io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                    str2 = "video/av01";
                } else if (i23 == 1668050025) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer = byteBufferA;
                    byteBuffer.position(21);
                    byteBuffer.putShort(xVar.readShort());
                    byteBuffer.putShort(xVar.readShort());
                    byteBufferA = byteBuffer;
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    cVar2 = cVar;
                    str3 = str5;
                    eVarCopyWithSchemeType = eVar2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else if (i23 == 1835295606) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer2 = byteBufferA;
                    short s10 = xVar.readShort();
                    short s11 = xVar.readShort();
                    short s12 = xVar.readShort();
                    i17 = iIntValue;
                    short s13 = xVar.readShort();
                    short s14 = xVar.readShort();
                    List<byte[]> list2 = listOf;
                    short s15 = xVar.readShort();
                    byte[] bArr2 = bArrB;
                    short s16 = xVar.readShort();
                    float f11 = fC;
                    short s17 = xVar.readShort();
                    long unsignedInt = xVar.readUnsignedInt();
                    long unsignedInt2 = xVar.readUnsignedInt();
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
                    bArrB = bArr2;
                    fC = f11;
                    position += i22;
                    i18 = i11;
                    i19 = i12;
                    cVar2 = cVar;
                    str3 = str5;
                    eVarCopyWithSchemeType = eVar2;
                    iIntValue = i17;
                    unsignedShort2 = i16;
                } else {
                    i16 = unsignedShort2;
                    i17 = iIntValue;
                    bArr = bArrB;
                    f10 = fC;
                    list = listOf;
                    if (i23 == 1681012275) {
                        io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                        str = str5;
                    } else if (i23 == 1702061171) {
                        io.odeeo.internal.i.k.checkContainerInput(str == null, null);
                        Pair<String, byte[]> pairA = a(xVar, position2);
                        String str6 = (String) pairA.first;
                        byte[] bArr3 = (byte[]) pairA.second;
                        if (bArr3 != null) {
                            listOf = h1.of(bArr3);
                            str = str6;
                            bArrB = bArr;
                            fC = f10;
                            position += i22;
                            i18 = i11;
                            i19 = i12;
                            cVar2 = cVar;
                            str3 = str5;
                            eVarCopyWithSchemeType = eVar2;
                            iIntValue = i17;
                            unsignedShort2 = i16;
                        } else {
                            str = str6;
                        }
                    } else {
                        if (i23 == 1885434736) {
                            fC = c(xVar, position2);
                            listOf = list;
                            bArrB = bArr;
                            z10 = true;
                        } else if (i23 == 1937126244) {
                            bArrB = b(xVar, position2, i22);
                            listOf = list;
                            fC = f10;
                        } else if (i23 == 1936995172) {
                            int unsignedByte = xVar.readUnsignedByte();
                            xVar.skipBytes(3);
                            if (unsignedByte == 0) {
                                int unsignedByte2 = xVar.readUnsignedByte();
                                if (unsignedByte2 == 0) {
                                    listOf = list;
                                    bArrB = bArr;
                                    fC = f10;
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
                            int i24 = xVar.readInt();
                            if (i24 != 1852009592 && i24 != 1852009571) {
                                p.w("AtomParsers", "Unsupported color type: " + io.odeeo.internal.p.a.getAtomTypeString(i24));
                            } else {
                                int unsignedShort3 = xVar.readUnsignedShort();
                                int unsignedShort4 = xVar.readUnsignedShort();
                                xVar.skipBytes(2);
                                boolean z11 = i22 == 19 && (xVar.readUnsignedByte() & 128) != 0;
                                iIsoColorPrimariesToColorSpace = io.odeeo.internal.t0.b.isoColorPrimariesToColorSpace(unsignedShort3);
                                i21 = z11 ? 1 : 2;
                                iIsoTransferCharacteristicsToColorTransfer = io.odeeo.internal.t0.b.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                            }
                        }
                        position += i22;
                        i18 = i11;
                        i19 = i12;
                        cVar2 = cVar;
                        str3 = str5;
                        eVarCopyWithSchemeType = eVar2;
                        iIntValue = i17;
                        unsignedShort2 = i16;
                    }
                }
                listOf = list;
                bArrB = bArr;
                fC = f10;
                position += i22;
                i18 = i11;
                i19 = i12;
                cVar2 = cVar;
                str3 = str5;
                eVarCopyWithSchemeType = eVar2;
                iIntValue = i17;
                unsignedShort2 = i16;
            }
            str = str2;
            i16 = unsignedShort2;
            i17 = iIntValue;
            position += i22;
            i18 = i11;
            i19 = i12;
            cVar2 = cVar;
            str3 = str5;
            eVarCopyWithSchemeType = eVar2;
            iIntValue = i17;
            unsignedShort2 = i16;
        }
        int i25 = unsignedShort2;
        byte[] bArr4 = bArrB;
        float f12 = fC;
        List<byte[]> list3 = listOf;
        if (str == null) {
            return;
        }
        t.b drmInitData = new t.b().setId(i13).setSampleMimeType(str).setCodecs(str4).setWidth(unsignedShort).setHeight(i25).setPixelWidthHeightRatio(f12).setRotationDegrees(i14).setProjectionData(bArr4).setStereoMode(i20).setInitializationData(list3).setDrmInitData(eVar2);
        int i26 = iIsoColorPrimariesToColorSpace;
        int i27 = i21;
        int i28 = iIsoTransferCharacteristicsToColorTransfer;
        if (i26 != -1 || i27 != -1 || i28 != -1 || byteBufferA != null) {
            drmInitData.setColorInfo(new io.odeeo.internal.t0.b(i26, i27, i28, byteBufferA != null ? byteBufferA.array() : null));
        }
        cVar.f73645b = drmInitData.build();
    }

    public static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static void a(x xVar, int i10, int i11, int i12, c cVar) {
        xVar.setPosition(i11 + 16);
        if (i10 == 1835365492) {
            xVar.readNullTerminatedString();
            String nullTerminatedString = xVar.readNullTerminatedString();
            if (nullTerminatedString != null) {
                cVar.f73645b = new t.b().setId(i12).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    @Nullable
    public static Pair<long[], long[]> a(a.C0995a c0995a) {
        a.b leafAtomOfType = c0995a.getLeafAtomOfType(Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        x xVar = leafAtomOfType.f73633b;
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        int unsignedIntToInt = xVar.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            jArr[i10] = fullAtomVersion == 1 ? xVar.readUnsignedLongToLong() : xVar.readUnsignedInt();
            jArr2[i10] = fullAtomVersion == 1 ? xVar.readLong() : xVar.readInt();
            if (xVar.readShort() == 1) {
                xVar.skipBytes(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(io.odeeo.internal.s0.x r22, int r23, int r24, int r25, int r26, java.lang.String r27, boolean r28, @androidx.annotation.Nullable io.odeeo.internal.h.e r29, io.odeeo.internal.p.b.c r30, int r31) throws io.odeeo.internal.d.g0 {
        /*
            Method dump skipped, instruction units count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p.b.a(io.odeeo.internal.s0.x, int, int, int, int, java.lang.String, boolean, io.odeeo.internal.h.e, io.odeeo.internal.p.b$c, int):void");
    }

    public static int a(x xVar, int i10, int i11, int i12) throws io.odeeo.internal.d.g0 {
        int position = xVar.getPosition();
        io.odeeo.internal.i.k.checkContainerInput(position >= i11, null);
        while (position - i11 < i12) {
            xVar.setPosition(position);
            int i13 = xVar.readInt();
            io.odeeo.internal.i.k.checkContainerInput(i13 > 0, "childAtomSize must be positive");
            if (xVar.readInt() == i10) {
                return position;
            }
            position += i13;
        }
        return -1;
    }

    public static Pair<String, byte[]> a(x xVar, int i10) {
        xVar.setPosition(i10 + 12);
        xVar.skipBytes(1);
        a(xVar);
        xVar.skipBytes(2);
        int unsignedByte = xVar.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            xVar.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            xVar.skipBytes(xVar.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            xVar.skipBytes(2);
        }
        xVar.skipBytes(1);
        a(xVar);
        String mimeTypeFromMp4ObjectType = io.odeeo.internal.s0.t.getMimeTypeFromMp4ObjectType(xVar.readUnsignedByte());
        if (!"audio/mpeg".equals(mimeTypeFromMp4ObjectType) && !"audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) && !"audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            xVar.skipBytes(12);
            xVar.skipBytes(1);
            int iA = a(xVar);
            byte[] bArr = new byte[iA];
            xVar.readBytes(bArr, 0, iA);
            return Pair.create(mimeTypeFromMp4ObjectType, bArr);
        }
        return Pair.create(mimeTypeFromMp4ObjectType, null);
    }

    @Nullable
    public static Pair<Integer, l> a(x xVar, int i10, int i11) throws io.odeeo.internal.d.g0 {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            xVar.setPosition(i12);
            int i15 = xVar.readInt();
            int i16 = xVar.readInt();
            if (i16 == 1718775137) {
                numValueOf = Integer.valueOf(xVar.readInt());
            } else if (i16 == 1935894637) {
                xVar.skipBytes(4);
                string = xVar.readString(4);
            } else if (i16 == 1935894633) {
                i13 = i12;
                i14 = i15;
            }
            i12 += i15;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        io.odeeo.internal.i.k.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        io.odeeo.internal.i.k.checkContainerInput(i13 != -1, "schi atom is mandatory");
        l lVarA = a(xVar, i13, i14, string);
        io.odeeo.internal.i.k.checkContainerInput(lVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (l) g0.castNonNull(lVarA));
    }

    @Nullable
    public static l a(x xVar, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            xVar.setPosition(i14);
            int i15 = xVar.readInt();
            if (xVar.readInt() == 1952804451) {
                int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
                xVar.skipBytes(1);
                if (fullAtomVersion == 0) {
                    xVar.skipBytes(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int unsignedByte = xVar.readUnsignedByte();
                    i12 = unsignedByte & 15;
                    i13 = (unsignedByte & 240) >> 4;
                }
                boolean z10 = xVar.readUnsignedByte() == 1;
                int unsignedByte2 = xVar.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                xVar.readBytes(bArr2, 0, 16);
                if (z10 && unsignedByte2 == 0) {
                    int unsignedByte3 = xVar.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    xVar.readBytes(bArr, 0, unsignedByte3);
                }
                return new l(z10, str, unsignedByte2, bArr2, i13, i12, bArr);
            }
            i14 += i15;
        }
    }

    public static int a(x xVar) {
        int unsignedByte = xVar.readUnsignedByte();
        int i10 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = xVar.readUnsignedByte();
            i10 = (i10 << 7) | (unsignedByte & 127);
        }
        return i10;
    }

    public static boolean a(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[g0.constrainValue(4, 0, length)] && jArr[g0.constrainValue(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }
}
