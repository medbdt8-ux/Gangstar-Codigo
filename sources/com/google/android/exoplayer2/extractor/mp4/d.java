package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public class d implements l2.f {
    public static final l2.j I = new l2.j() { // from class: com.google.android.exoplayer2.extractor.mp4.b
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return d.h();
        }
    };
    private static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format K = new Format.b().setSampleMimeType("application/x-emsg").build();
    private int A;
    private int B;
    private int C;
    private boolean D;
    private l2.h E;
    private com.google.android.exoplayer2.extractor.h[] F;
    private com.google.android.exoplayer2.extractor.h[] G;
    private boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f22302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f22303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f22304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f22305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f22306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f22307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f22308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f22309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TimestampAdjuster f22310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r2.b f22311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f22312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayDeque f22313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque f22314n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.extractor.h f22315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22316p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22317q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f22318r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22319s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q f22320t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f22321u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22322v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f22323w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f22324x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f22325y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f22326z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f22328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22329c;

        public a(long j10, boolean z10, int i10) {
            this.f22327a = j10;
            this.f22328b = z10;
            this.f22329c = i10;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.extractor.h f22330a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l f22333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.android.exoplayer2.extractor.mp4.a f22334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f22335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f22336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f22337h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f22338i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f22341l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f22331b = new k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q f22332c = new q();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final q f22339j = new q(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final q f22340k = new q();

        public b(com.google.android.exoplayer2.extractor.h hVar, l lVar, com.google.android.exoplayer2.extractor.mp4.a aVar) {
            this.f22330a = hVar;
            this.f22333d = lVar;
            this.f22334e = aVar;
            reset(lVar, aVar);
        }

        public int getCurrentSampleFlags() {
            int i10 = !this.f22341l ? this.f22333d.f22420g[this.f22335f] : this.f22331b.f22406k[this.f22335f] ? 1 : 0;
            return getEncryptionBoxIfEncrypted() != null ? i10 | 1073741824 : i10;
        }

        public long getCurrentSampleOffset() {
            return !this.f22341l ? this.f22333d.f22416c[this.f22335f] : this.f22331b.f22402g[this.f22337h];
        }

        public long getCurrentSamplePresentationTimeUs() {
            return !this.f22341l ? this.f22333d.f22419f[this.f22335f] : this.f22331b.getSamplePresentationTimeUs(this.f22335f);
        }

        public int getCurrentSampleSize() {
            return !this.f22341l ? this.f22333d.f22417d[this.f22335f] : this.f22331b.f22404i[this.f22335f];
        }

        @Nullable
        public j getEncryptionBoxIfEncrypted() {
            if (!this.f22341l) {
                return null;
            }
            int i10 = ((com.google.android.exoplayer2.extractor.mp4.a) Util.castNonNull(this.f22331b.f22396a)).f22296a;
            j sampleDescriptionEncryptionBox = this.f22331b.f22409n;
            if (sampleDescriptionEncryptionBox == null) {
                sampleDescriptionEncryptionBox = this.f22333d.f22414a.getSampleDescriptionEncryptionBox(i10);
            }
            if (sampleDescriptionEncryptionBox == null || !sampleDescriptionEncryptionBox.f22391a) {
                return null;
            }
            return sampleDescriptionEncryptionBox;
        }

        public boolean next() {
            this.f22335f++;
            if (!this.f22341l) {
                return false;
            }
            int i10 = this.f22336g + 1;
            this.f22336g = i10;
            int[] iArr = this.f22331b.f22403h;
            int i11 = this.f22337h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f22337h = i11 + 1;
            this.f22336g = 0;
            return false;
        }

        public int outputSampleEncryptionData(int i10, int i11) {
            q qVar;
            j encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            int length = encryptionBoxIfEncrypted.f22394d;
            if (length != 0) {
                qVar = this.f22331b.f22410o;
            } else {
                byte[] bArr = (byte[]) Util.castNonNull(encryptionBoxIfEncrypted.f22395e);
                this.f22340k.reset(bArr, bArr.length);
                q qVar2 = this.f22340k;
                length = bArr.length;
                qVar = qVar2;
            }
            boolean zSampleHasSubsampleEncryptionTable = this.f22331b.sampleHasSubsampleEncryptionTable(this.f22335f);
            boolean z10 = zSampleHasSubsampleEncryptionTable || i11 != 0;
            this.f22339j.getData()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f22339j.setPosition(0);
            this.f22330a.sampleData(this.f22339j, 1, 1);
            this.f22330a.sampleData(qVar, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zSampleHasSubsampleEncryptionTable) {
                this.f22332c.reset(8);
                byte[] data = this.f22332c.getData();
                data[0] = 0;
                data[1] = 1;
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                data[4] = (byte) ((i10 >> 24) & 255);
                data[5] = (byte) ((i10 >> 16) & 255);
                data[6] = (byte) ((i10 >> 8) & 255);
                data[7] = (byte) (i10 & 255);
                this.f22330a.sampleData(this.f22332c, 8, 1);
                return length + 9;
            }
            q qVar3 = this.f22331b.f22410o;
            int unsignedShort = qVar3.readUnsignedShort();
            qVar3.skipBytes(-2);
            int i12 = (unsignedShort * 6) + 2;
            if (i11 != 0) {
                this.f22332c.reset(i12);
                byte[] data2 = this.f22332c.getData();
                qVar3.readBytes(data2, 0, i12);
                int i13 = (((data2[2] & 255) << 8) | (data2[3] & 255)) + i11;
                data2[2] = (byte) ((i13 >> 8) & 255);
                data2[3] = (byte) (i13 & 255);
                qVar3 = this.f22332c;
            }
            this.f22330a.sampleData(qVar3, i12, 1);
            return length + 1 + i12;
        }

        public void reset(l lVar, com.google.android.exoplayer2.extractor.mp4.a aVar) {
            this.f22333d = lVar;
            this.f22334e = aVar;
            this.f22330a.format(lVar.f22414a.f22385f);
            resetFragmentInfo();
        }

        public void resetFragmentInfo() {
            this.f22331b.reset();
            this.f22335f = 0;
            this.f22337h = 0;
            this.f22336g = 0;
            this.f22338i = 0;
            this.f22341l = false;
        }

        public void seek(long j10) {
            int i10 = this.f22335f;
            while (true) {
                k kVar = this.f22331b;
                if (i10 >= kVar.f22401f || kVar.getSamplePresentationTimeUs(i10) >= j10) {
                    return;
                }
                if (this.f22331b.f22406k[i10]) {
                    this.f22338i = i10;
                }
                i10++;
            }
        }

        public void skipSampleEncryptionData() {
            j encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return;
            }
            q qVar = this.f22331b.f22410o;
            int i10 = encryptionBoxIfEncrypted.f22394d;
            if (i10 != 0) {
                qVar.skipBytes(i10);
            }
            if (this.f22331b.sampleHasSubsampleEncryptionTable(this.f22335f)) {
                qVar.skipBytes(qVar.readUnsignedShort() * 6);
            }
        }

        public void updateDrmInitData(DrmInitData drmInitData) {
            j sampleDescriptionEncryptionBox = this.f22333d.f22414a.getSampleDescriptionEncryptionBox(((com.google.android.exoplayer2.extractor.mp4.a) Util.castNonNull(this.f22331b.f22396a)).f22296a);
            this.f22330a.format(this.f22333d.f22414a.f22385f.buildUpon().setDrmInitData(drmInitData.copyWithSchemeType(sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f22392b : null)).build());
        }
    }

    public d() {
        this(0);
    }

    private static Pair A(q qVar) {
        qVar.setPosition(12);
        return Pair.create(Integer.valueOf(qVar.readInt()), new com.google.android.exoplayer2.extractor.mp4.a(qVar.readInt() - 1, qVar.readInt(), qVar.readInt(), qVar.readInt()));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int B(com.google.android.exoplayer2.extractor.mp4.d.b r34, int r35, int r36, com.google.android.exoplayer2.util.q r37, int r38) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.d.B(com.google.android.exoplayer2.extractor.mp4.d$b, int, int, com.google.android.exoplayer2.util.q, int):int");
    }

    private static void C(Atom.a aVar, b bVar, int i10) throws ParserException {
        List list = aVar.f22253c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Atom.b bVar2 = (Atom.b) list.get(i13);
            if (bVar2.f22251a == 1953658222) {
                q qVar = bVar2.f22255b;
                qVar.setPosition(12);
                int unsignedIntToInt = qVar.readUnsignedIntToInt();
                if (unsignedIntToInt > 0) {
                    i12 += unsignedIntToInt;
                    i11++;
                }
            }
        }
        bVar.f22337h = 0;
        bVar.f22336g = 0;
        bVar.f22335f = 0;
        bVar.f22331b.initTables(i11, i12);
        int i14 = 0;
        int iB = 0;
        for (int i15 = 0; i15 < size; i15++) {
            Atom.b bVar3 = (Atom.b) list.get(i15);
            if (bVar3.f22251a == 1953658222) {
                iB = B(bVar, i14, i10, bVar3.f22255b, iB);
                i14++;
            }
        }
    }

    private static void D(q qVar, k kVar, byte[] bArr) throws ParserException {
        qVar.setPosition(8);
        qVar.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            u(qVar, 16, kVar);
        }
    }

    private void E(long j10) throws ParserException {
        while (!this.f22313m.isEmpty() && ((Atom.a) this.f22313m.peek()).f22252b == j10) {
            j((Atom.a) this.f22313m.pop());
        }
        c();
    }

    private boolean F(l2.g gVar) throws IOException {
        if (this.f22319s == 0) {
            if (!gVar.readFully(this.f22312l.getData(), 0, 8, true)) {
                return false;
            }
            this.f22319s = 8;
            this.f22312l.setPosition(0);
            this.f22318r = this.f22312l.readUnsignedInt();
            this.f22317q = this.f22312l.readInt();
        }
        long j10 = this.f22318r;
        if (j10 == 1) {
            gVar.readFully(this.f22312l.getData(), 8, 8);
            this.f22319s += 8;
            this.f22318r = this.f22312l.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = gVar.getLength();
            if (length == -1 && !this.f22313m.isEmpty()) {
                length = ((Atom.a) this.f22313m.peek()).f22252b;
            }
            if (length != -1) {
                this.f22318r = (length - gVar.getPosition()) + ((long) this.f22319s);
            }
        }
        if (this.f22318r < this.f22319s) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = gVar.getPosition() - ((long) this.f22319s);
        int i10 = this.f22317q;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.H) {
            this.E.seekMap(new g.b(this.f22324x, position));
            this.H = true;
        }
        if (this.f22317q == 1836019558) {
            int size = this.f22304d.size();
            for (int i11 = 0; i11 < size; i11++) {
                k kVar = ((b) this.f22304d.valueAt(i11)).f22331b;
                kVar.f22397b = position;
                kVar.f22399d = position;
                kVar.f22398c = position;
            }
        }
        int i12 = this.f22317q;
        if (i12 == 1835295092) {
            this.f22326z = null;
            this.f22321u = position + this.f22318r;
            this.f22316p = 2;
            return true;
        }
        if (J(i12)) {
            long position2 = (gVar.getPosition() + this.f22318r) - 8;
            this.f22313m.push(new Atom.a(this.f22317q, position2));
            if (this.f22318r == this.f22319s) {
                E(position2);
            } else {
                c();
            }
        } else if (K(this.f22317q)) {
            if (this.f22319s != 8) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            long j11 = this.f22318r;
            if (j11 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            q qVar = new q((int) j11);
            System.arraycopy(this.f22312l.getData(), 0, qVar.getData(), 0, 8);
            this.f22320t = qVar;
            this.f22316p = 1;
        } else {
            if (this.f22318r > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f22320t = null;
            this.f22316p = 1;
        }
        return true;
    }

    private void G(l2.g gVar) throws IOException {
        int i10 = ((int) this.f22318r) - this.f22319s;
        q qVar = this.f22320t;
        if (qVar != null) {
            gVar.readFully(qVar.getData(), 8, i10);
            l(new Atom.b(this.f22317q, qVar), gVar.getPosition());
        } else {
            gVar.skipFully(i10);
        }
        E(gVar.getPosition());
    }

    private void H(l2.g gVar) throws IOException {
        int size = this.f22304d.size();
        long j10 = Long.MAX_VALUE;
        b bVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = ((b) this.f22304d.valueAt(i10)).f22331b;
            if (kVar.f22411p) {
                long j11 = kVar.f22399d;
                if (j11 < j10) {
                    bVar = (b) this.f22304d.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVar == null) {
            this.f22316p = 3;
            return;
        }
        int position = (int) (j10 - gVar.getPosition());
        if (position < 0) {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        gVar.skipFully(position);
        bVar.f22331b.fillEncryptionData(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean I(l2.g gVar) throws IOException {
        int iSampleData;
        b bVarF = this.f22326z;
        Throwable th = null;
        if (bVarF == null) {
            bVarF = f(this.f22304d);
            if (bVarF == null) {
                int position = (int) (this.f22321u - gVar.getPosition());
                if (position < 0) {
                    throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                gVar.skipFully(position);
                c();
                return false;
            }
            int currentSampleOffset = (int) (bVarF.getCurrentSampleOffset() - gVar.getPosition());
            if (currentSampleOffset < 0) {
                Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                currentSampleOffset = 0;
            }
            gVar.skipFully(currentSampleOffset);
            this.f22326z = bVarF;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.f22316p == 3) {
            int currentSampleSize = bVarF.getCurrentSampleSize();
            this.A = currentSampleSize;
            if (bVarF.f22335f < bVarF.f22338i) {
                gVar.skipFully(currentSampleSize);
                bVarF.skipSampleEncryptionData();
                if (!bVarF.next()) {
                    this.f22326z = null;
                }
                this.f22316p = 3;
                return true;
            }
            if (bVarF.f22333d.f22414a.f22386g == 1) {
                this.A = currentSampleSize - 8;
                gVar.skipFully(8);
            }
            if (MimeTypes.AUDIO_AC4.equals(bVarF.f22333d.f22414a.f22385f.f21098m)) {
                this.B = bVarF.outputSampleEncryptionData(this.A, 7);
                Ac4Util.getAc4SampleHeader(this.A, this.f22309i);
                bVarF.f22330a.sampleData(this.f22309i, 7);
                this.B += 7;
            } else {
                this.B = bVarF.outputSampleEncryptionData(this.A, 0);
            }
            this.A += this.B;
            this.f22316p = 4;
            this.C = 0;
        }
        i iVar = bVarF.f22333d.f22414a;
        com.google.android.exoplayer2.extractor.h hVar = bVarF.f22330a;
        long currentSamplePresentationTimeUs = bVarF.getCurrentSamplePresentationTimeUs();
        TimestampAdjuster timestampAdjuster = this.f22310j;
        if (timestampAdjuster != null) {
            currentSamplePresentationTimeUs = timestampAdjuster.adjustSampleTimestamp(currentSamplePresentationTimeUs);
        }
        long j10 = currentSamplePresentationTimeUs;
        if (iVar.f22389j == 0) {
            while (true) {
                int i12 = this.B;
                int i13 = this.A;
                if (i12 >= i13) {
                    break;
                }
                this.B += hVar.sampleData((f3.d) gVar, i13 - i12, false);
            }
        } else {
            byte[] data = this.f22306f.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i14 = iVar.f22389j;
            int i15 = i14 + 1;
            int i16 = 4 - i14;
            while (this.B < this.A) {
                int i17 = this.C;
                if (i17 == 0) {
                    gVar.readFully(data, i16, i15);
                    this.f22306f.setPosition(0);
                    int i18 = this.f22306f.readInt();
                    if (i18 < i11) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", th);
                    }
                    this.C = i18 - 1;
                    this.f22305e.setPosition(0);
                    hVar.sampleData(this.f22305e, i10);
                    hVar.sampleData(this.f22306f, i11);
                    this.D = (this.G.length <= 0 || !NalUnitUtil.isNalUnitSei(iVar.f22385f.f21098m, data[i10])) ? 0 : i11;
                    this.B += 5;
                    this.A += i16;
                } else {
                    if (this.D) {
                        this.f22307g.reset(i17);
                        gVar.readFully(this.f22307g.getData(), 0, this.C);
                        hVar.sampleData(this.f22307g, this.C);
                        iSampleData = this.C;
                        int iUnescapeStream = NalUnitUtil.unescapeStream(this.f22307g.getData(), this.f22307g.limit());
                        this.f22307g.setPosition("video/hevc".equals(iVar.f22385f.f21098m) ? 1 : 0);
                        this.f22307g.setLimit(iUnescapeStream);
                        CeaUtil.consume(j10, this.f22307g, this.G);
                    } else {
                        iSampleData = hVar.sampleData((f3.d) gVar, i17, false);
                    }
                    this.B += iSampleData;
                    this.C -= iSampleData;
                    th = null;
                    i10 = 4;
                    i11 = 1;
                }
            }
        }
        int currentSampleFlags = bVarF.getCurrentSampleFlags();
        j encryptionBoxIfEncrypted = bVarF.getEncryptionBoxIfEncrypted();
        hVar.sampleMetadata(j10, currentSampleFlags, this.A, 0, encryptionBoxIfEncrypted != null ? encryptionBoxIfEncrypted.f22393c : null);
        o(j10);
        if (!bVarF.next()) {
            this.f22326z = null;
        }
        this.f22316p = 3;
        return true;
    }

    private static boolean J(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    private static boolean K(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    private static int b(int i10) throws ParserException {
        if (i10 >= 0) {
            return i10;
        }
        throw ParserException.createForMalformedContainer("Unexpected negative value: " + i10, null);
    }

    private void c() {
        this.f22316p = 0;
        this.f22319s = 0;
    }

    private com.google.android.exoplayer2.extractor.mp4.a d(SparseArray sparseArray, int i10) {
        return sparseArray.size() == 1 ? (com.google.android.exoplayer2.extractor.mp4.a) sparseArray.valueAt(0) : (com.google.android.exoplayer2.extractor.mp4.a) Assertions.checkNotNull((com.google.android.exoplayer2.extractor.mp4.a) sparseArray.get(i10));
    }

    private static DrmInitData e(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            Atom.b bVar = (Atom.b) list.get(i10);
            if (bVar.f22251a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = bVar.f22255b.getData();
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

    private static b f(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) sparseArray.valueAt(i10);
            if ((bVar2.f22341l || bVar2.f22335f != bVar2.f22333d.f22415b) && (!bVar2.f22341l || bVar2.f22337h != bVar2.f22331b.f22400e)) {
                long currentSampleOffset = bVar2.getCurrentSampleOffset();
                if (currentSampleOffset < j10) {
                    bVar = bVar2;
                    j10 = currentSampleOffset;
                }
            }
        }
        return bVar;
    }

    private void g() {
        int i10;
        com.google.android.exoplayer2.extractor.h[] hVarArr = new com.google.android.exoplayer2.extractor.h[2];
        this.F = hVarArr;
        com.google.android.exoplayer2.extractor.h hVar = this.f22315o;
        int i11 = 0;
        if (hVar != null) {
            hVarArr[0] = hVar;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f22301a & 4) != 0) {
            hVarArr[i10] = this.E.track(100, 5);
            i12 = 101;
            i10++;
        }
        com.google.android.exoplayer2.extractor.h[] hVarArr2 = (com.google.android.exoplayer2.extractor.h[]) Util.nullSafeArrayCopy(this.F, i10);
        this.F = hVarArr2;
        for (com.google.android.exoplayer2.extractor.h hVar2 : hVarArr2) {
            hVar2.format(K);
        }
        this.G = new com.google.android.exoplayer2.extractor.h[this.f22303c.size()];
        while (i11 < this.G.length) {
            com.google.android.exoplayer2.extractor.h hVarTrack = this.E.track(i12, 3);
            hVarTrack.format((Format) this.f22303c.get(i11));
            this.G[i11] = hVarTrack;
            i11++;
            i12++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] h() {
        return new l2.f[]{new d()};
    }

    private void j(Atom.a aVar) throws ParserException {
        int i10 = aVar.f22251a;
        if (i10 == 1836019574) {
            n(aVar);
        } else if (i10 == 1836019558) {
            m(aVar);
        } else {
            if (this.f22313m.isEmpty()) {
                return;
            }
            ((Atom.a) this.f22313m.peek()).add(aVar);
        }
    }

    private void k(q qVar) {
        long jScaleLargeTimestamp;
        String str;
        long jScaleLargeTimestamp2;
        String str2;
        long unsignedInt;
        long jAdjustSampleTimestamp;
        if (this.F.length == 0) {
            return;
        }
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        if (fullAtomVersion == 0) {
            String str3 = (String) Assertions.checkNotNull(qVar.readNullTerminatedString());
            String str4 = (String) Assertions.checkNotNull(qVar.readNullTerminatedString());
            long unsignedInt2 = qVar.readUnsignedInt();
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(qVar.readUnsignedInt(), 1000000L, unsignedInt2);
            long j10 = this.f22325y;
            long j11 = j10 != -9223372036854775807L ? j10 + jScaleLargeTimestamp : -9223372036854775807L;
            str = str3;
            jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(qVar.readUnsignedInt(), 1000L, unsignedInt2);
            str2 = str4;
            unsignedInt = qVar.readUnsignedInt();
            jAdjustSampleTimestamp = j11;
        } else {
            if (fullAtomVersion != 1) {
                Log.w("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + fullAtomVersion);
                return;
            }
            long unsignedInt3 = qVar.readUnsignedInt();
            jAdjustSampleTimestamp = Util.scaleLargeTimestamp(qVar.readUnsignedLongToLong(), 1000000L, unsignedInt3);
            long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(qVar.readUnsignedInt(), 1000L, unsignedInt3);
            long unsignedInt4 = qVar.readUnsignedInt();
            str = (String) Assertions.checkNotNull(qVar.readNullTerminatedString());
            jScaleLargeTimestamp2 = jScaleLargeTimestamp3;
            unsignedInt = unsignedInt4;
            str2 = (String) Assertions.checkNotNull(qVar.readNullTerminatedString());
            jScaleLargeTimestamp = -9223372036854775807L;
        }
        byte[] bArr = new byte[qVar.bytesLeft()];
        qVar.readBytes(bArr, 0, qVar.bytesLeft());
        q qVar2 = new q(this.f22311k.encode(new EventMessage(str, str2, jScaleLargeTimestamp2, unsignedInt, bArr)));
        int iBytesLeft = qVar2.bytesLeft();
        for (com.google.android.exoplayer2.extractor.h hVar : this.F) {
            qVar2.setPosition(0);
            hVar.sampleData(qVar2, iBytesLeft);
        }
        if (jAdjustSampleTimestamp == -9223372036854775807L) {
            this.f22314n.addLast(new a(jScaleLargeTimestamp, true, iBytesLeft));
            this.f22322v += iBytesLeft;
            return;
        }
        if (!this.f22314n.isEmpty()) {
            this.f22314n.addLast(new a(jAdjustSampleTimestamp, false, iBytesLeft));
            this.f22322v += iBytesLeft;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.f22310j;
        if (timestampAdjuster != null) {
            jAdjustSampleTimestamp = timestampAdjuster.adjustSampleTimestamp(jAdjustSampleTimestamp);
        }
        for (com.google.android.exoplayer2.extractor.h hVar2 : this.F) {
            hVar2.sampleMetadata(jAdjustSampleTimestamp, 1, iBytesLeft, 0, null);
        }
    }

    private void l(Atom.b bVar, long j10) throws ParserException {
        if (!this.f22313m.isEmpty()) {
            ((Atom.a) this.f22313m.peek()).add(bVar);
            return;
        }
        int i10 = bVar.f22251a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                k(bVar.f22255b);
            }
        } else {
            Pair pairW = w(bVar.f22255b, j10);
            this.f22325y = ((Long) pairW.first).longValue();
            this.E.seekMap((com.google.android.exoplayer2.extractor.g) pairW.second);
            this.H = true;
        }
    }

    private void m(Atom.a aVar) throws ParserException {
        q(aVar, this.f22304d, this.f22302b != null, this.f22301a, this.f22308h);
        DrmInitData drmInitDataE = e(aVar.f22253c);
        if (drmInitDataE != null) {
            int size = this.f22304d.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f22304d.valueAt(i10)).updateDrmInitData(drmInitDataE);
            }
        }
        if (this.f22323w != -9223372036854775807L) {
            int size2 = this.f22304d.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((b) this.f22304d.valueAt(i11)).seek(this.f22323w);
            }
            this.f22323w = -9223372036854775807L;
        }
    }

    private void n(Atom.a aVar) throws ParserException {
        int i10 = 0;
        Assertions.checkState(this.f22302b == null, "Unexpected moov box.");
        DrmInitData drmInitDataE = e(aVar.f22253c);
        Atom.a aVar2 = (Atom.a) Assertions.checkNotNull(aVar.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_mvex));
        SparseArray sparseArray = new SparseArray();
        int size = aVar2.f22253c.size();
        long jP = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            Atom.b bVar = (Atom.b) aVar2.f22253c.get(i11);
            int i12 = bVar.f22251a;
            if (i12 == 1953654136) {
                Pair pairA = A(bVar.f22255b);
                sparseArray.put(((Integer) pairA.first).intValue(), (com.google.android.exoplayer2.extractor.mp4.a) pairA.second);
            } else if (i12 == 1835362404) {
                jP = p(bVar.f22255b);
            }
        }
        List<l> traks = AtomParsers.parseTraks(aVar, new l2.l(), jP, drmInitDataE, (this.f22301a & 16) != 0, false, new com.google.common.base.d() { // from class: com.google.android.exoplayer2.extractor.mp4.c
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f22300a.i((i) obj);
            }
        });
        int size2 = traks.size();
        if (this.f22304d.size() != 0) {
            Assertions.checkState(this.f22304d.size() == size2);
            while (i10 < size2) {
                l lVar = traks.get(i10);
                i iVar = lVar.f22414a;
                ((b) this.f22304d.get(iVar.f22380a)).reset(lVar, d(sparseArray, iVar.f22380a));
                i10++;
            }
            return;
        }
        while (i10 < size2) {
            l lVar2 = traks.get(i10);
            i iVar2 = lVar2.f22414a;
            this.f22304d.put(iVar2.f22380a, new b(this.E.track(i10, iVar2.f22381b), lVar2, d(sparseArray, iVar2.f22380a)));
            this.f22324x = Math.max(this.f22324x, iVar2.f22384e);
            i10++;
        }
        this.E.endTracks();
    }

    private void o(long j10) {
        while (!this.f22314n.isEmpty()) {
            a aVar = (a) this.f22314n.removeFirst();
            this.f22322v -= aVar.f22329c;
            long jAdjustSampleTimestamp = aVar.f22327a;
            if (aVar.f22328b) {
                jAdjustSampleTimestamp += j10;
            }
            TimestampAdjuster timestampAdjuster = this.f22310j;
            if (timestampAdjuster != null) {
                jAdjustSampleTimestamp = timestampAdjuster.adjustSampleTimestamp(jAdjustSampleTimestamp);
            }
            for (com.google.android.exoplayer2.extractor.h hVar : this.F) {
                hVar.sampleMetadata(jAdjustSampleTimestamp, 1, aVar.f22329c, this.f22322v, null);
            }
        }
    }

    private static long p(q qVar) {
        qVar.setPosition(8);
        return Atom.parseFullAtomVersion(qVar.readInt()) == 0 ? qVar.readUnsignedInt() : qVar.readUnsignedLongToLong();
    }

    private static void q(Atom.a aVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        int size = aVar.f22254d.size();
        for (int i11 = 0; i11 < size; i11++) {
            Atom.a aVar2 = (Atom.a) aVar.f22254d.get(i11);
            if (aVar2.f22251a == 1953653094) {
                z(aVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void r(q qVar, k kVar) throws ParserException {
        qVar.setPosition(8);
        int i10 = qVar.readInt();
        if ((Atom.parseFullAtomFlags(i10) & 1) == 1) {
            qVar.skipBytes(8);
        }
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 1) {
            kVar.f22399d += Atom.parseFullAtomVersion(i10) == 0 ? qVar.readUnsignedInt() : qVar.readUnsignedLongToLong();
        } else {
            throw ParserException.createForMalformedContainer("Unexpected saio entry count: " + unsignedIntToInt, null);
        }
    }

    private static void s(j jVar, q qVar, k kVar) throws ParserException {
        int i10;
        int i11 = jVar.f22394d;
        qVar.setPosition(8);
        if ((Atom.parseFullAtomFlags(qVar.readInt()) & 1) == 1) {
            qVar.skipBytes(8);
        }
        int unsignedByte = qVar.readUnsignedByte();
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        if (unsignedIntToInt > kVar.f22401f) {
            throw ParserException.createForMalformedContainer("Saiz sample count " + unsignedIntToInt + " is greater than fragment sample count" + kVar.f22401f, null);
        }
        if (unsignedByte == 0) {
            boolean[] zArr = kVar.f22408m;
            i10 = 0;
            for (int i12 = 0; i12 < unsignedIntToInt; i12++) {
                int unsignedByte2 = qVar.readUnsignedByte();
                i10 += unsignedByte2;
                zArr[i12] = unsignedByte2 > i11;
            }
        } else {
            i10 = unsignedByte * unsignedIntToInt;
            Arrays.fill(kVar.f22408m, 0, unsignedIntToInt, unsignedByte > i11);
        }
        Arrays.fill(kVar.f22408m, unsignedIntToInt, kVar.f22401f, false);
        if (i10 > 0) {
            kVar.initEncryptionData(i10);
        }
    }

    private static void t(Atom.a aVar, String str, k kVar) throws ParserException {
        byte[] bArr = null;
        q qVar = null;
        q qVar2 = null;
        for (int i10 = 0; i10 < aVar.f22253c.size(); i10++) {
            Atom.b bVar = (Atom.b) aVar.f22253c.get(i10);
            q qVar3 = bVar.f22255b;
            int i11 = bVar.f22251a;
            if (i11 == 1935828848) {
                qVar3.setPosition(12);
                if (qVar3.readInt() == 1936025959) {
                    qVar = qVar3;
                }
            } else if (i11 == 1936158820) {
                qVar3.setPosition(12);
                if (qVar3.readInt() == 1936025959) {
                    qVar2 = qVar3;
                }
            }
        }
        if (qVar == null || qVar2 == null) {
            return;
        }
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        qVar.skipBytes(4);
        if (fullAtomVersion == 1) {
            qVar.skipBytes(4);
        }
        if (qVar.readInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        qVar2.setPosition(8);
        int fullAtomVersion2 = Atom.parseFullAtomVersion(qVar2.readInt());
        qVar2.skipBytes(4);
        if (fullAtomVersion2 == 1) {
            if (qVar2.readUnsignedInt() == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (fullAtomVersion2 >= 2) {
            qVar2.skipBytes(4);
        }
        if (qVar2.readUnsignedInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        qVar2.skipBytes(1);
        int unsignedByte = qVar2.readUnsignedByte();
        int i12 = (unsignedByte & 240) >> 4;
        int i13 = unsignedByte & 15;
        boolean z10 = qVar2.readUnsignedByte() == 1;
        if (z10) {
            int unsignedByte2 = qVar2.readUnsignedByte();
            byte[] bArr2 = new byte[16];
            qVar2.readBytes(bArr2, 0, 16);
            if (unsignedByte2 == 0) {
                int unsignedByte3 = qVar2.readUnsignedByte();
                bArr = new byte[unsignedByte3];
                qVar2.readBytes(bArr, 0, unsignedByte3);
            }
            kVar.f22407l = true;
            kVar.f22409n = new j(z10, str, unsignedByte2, bArr2, i12, i13, bArr);
        }
    }

    private static void u(q qVar, int i10, k kVar) throws ParserException {
        qVar.setPosition(i10 + 8);
        int fullAtomFlags = Atom.parseFullAtomFlags(qVar.readInt());
        if ((fullAtomFlags & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (fullAtomFlags & 2) != 0;
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 0) {
            Arrays.fill(kVar.f22408m, 0, kVar.f22401f, false);
            return;
        }
        if (unsignedIntToInt == kVar.f22401f) {
            Arrays.fill(kVar.f22408m, 0, unsignedIntToInt, z10);
            kVar.initEncryptionData(qVar.bytesLeft());
            kVar.fillEncryptionData(qVar);
        } else {
            throw ParserException.createForMalformedContainer("Senc sample count " + unsignedIntToInt + " is different from fragment sample count" + kVar.f22401f, null);
        }
    }

    private static void v(q qVar, k kVar) throws ParserException {
        u(qVar, 0, kVar);
    }

    private static Pair w(q qVar, long j10) throws ParserException {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        qVar.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(qVar.readInt());
        qVar.skipBytes(4);
        long unsignedInt = qVar.readUnsignedInt();
        if (fullAtomVersion == 0) {
            unsignedLongToLong = qVar.readUnsignedInt();
            unsignedLongToLong2 = qVar.readUnsignedInt();
        } else {
            unsignedLongToLong = qVar.readUnsignedLongToLong();
            unsignedLongToLong2 = qVar.readUnsignedLongToLong();
        }
        long j11 = unsignedLongToLong;
        long j12 = j10 + unsignedLongToLong2;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j11, 1000000L, unsignedInt);
        qVar.skipBytes(2);
        int unsignedShort = qVar.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j13 = jScaleLargeTimestamp;
        int i10 = 0;
        long j14 = j11;
        while (i10 < unsignedShort) {
            int i11 = qVar.readInt();
            if ((i11 & Integer.MIN_VALUE) != 0) {
                throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long unsignedInt2 = qVar.readUnsignedInt();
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
            qVar.skipBytes(4);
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
        return Pair.create(Long.valueOf(jScaleLargeTimestamp), new com.google.android.exoplayer2.extractor.a(iArr, jArr, jArr2, jArr3));
    }

    private static long x(q qVar) {
        qVar.setPosition(8);
        return Atom.parseFullAtomVersion(qVar.readInt()) == 1 ? qVar.readUnsignedLongToLong() : qVar.readUnsignedInt();
    }

    private static b y(q qVar, SparseArray sparseArray, boolean z10) {
        qVar.setPosition(8);
        int fullAtomFlags = Atom.parseFullAtomFlags(qVar.readInt());
        b bVar = (b) (z10 ? sparseArray.valueAt(0) : sparseArray.get(qVar.readInt()));
        if (bVar == null) {
            return null;
        }
        if ((fullAtomFlags & 1) != 0) {
            long unsignedLongToLong = qVar.readUnsignedLongToLong();
            k kVar = bVar.f22331b;
            kVar.f22398c = unsignedLongToLong;
            kVar.f22399d = unsignedLongToLong;
        }
        com.google.android.exoplayer2.extractor.mp4.a aVar = bVar.f22334e;
        bVar.f22331b.f22396a = new com.google.android.exoplayer2.extractor.mp4.a((fullAtomFlags & 2) != 0 ? qVar.readInt() - 1 : aVar.f22296a, (fullAtomFlags & 8) != 0 ? qVar.readInt() : aVar.f22297b, (fullAtomFlags & 16) != 0 ? qVar.readInt() : aVar.f22298c, (fullAtomFlags & 32) != 0 ? qVar.readInt() : aVar.f22299d);
        return bVar;
    }

    private static void z(Atom.a aVar, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        b bVarY = y(((Atom.b) Assertions.checkNotNull(aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_tfhd))).f22255b, sparseArray, z10);
        if (bVarY == null) {
            return;
        }
        k kVar = bVarY.f22331b;
        long j10 = kVar.f22412q;
        boolean z11 = kVar.f22413r;
        bVarY.resetFragmentInfo();
        bVarY.f22341l = true;
        Atom.b leafAtomOfType = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_tfdt);
        if (leafAtomOfType == null || (i10 & 2) != 0) {
            kVar.f22412q = j10;
            kVar.f22413r = z11;
        } else {
            kVar.f22412q = x(leafAtomOfType.f22255b);
            kVar.f22413r = true;
        }
        C(aVar, bVarY, i10);
        j sampleDescriptionEncryptionBox = bVarY.f22333d.f22414a.getSampleDescriptionEncryptionBox(((com.google.android.exoplayer2.extractor.mp4.a) Assertions.checkNotNull(kVar.f22396a)).f22296a);
        Atom.b leafAtomOfType2 = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_saiz);
        if (leafAtomOfType2 != null) {
            s((j) Assertions.checkNotNull(sampleDescriptionEncryptionBox), leafAtomOfType2.f22255b, kVar);
        }
        Atom.b leafAtomOfType3 = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_saio);
        if (leafAtomOfType3 != null) {
            r(leafAtomOfType3.f22255b, kVar);
        }
        Atom.b leafAtomOfType4 = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_senc);
        if (leafAtomOfType4 != null) {
            v(leafAtomOfType4.f22255b, kVar);
        }
        t(aVar, sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f22392b : null, kVar);
        int size = aVar.f22253c.size();
        for (int i11 = 0; i11 < size; i11++) {
            Atom.b bVar = (Atom.b) aVar.f22253c.get(i11);
            if (bVar.f22251a == 1970628964) {
                D(bVar.f22255b, kVar, bArr);
            }
        }
    }

    protected i i(i iVar) {
        return iVar;
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.E = hVar;
        c();
        g();
        i iVar = this.f22302b;
        if (iVar != null) {
            this.f22304d.put(0, new b(hVar.track(0, iVar.f22381b), new l(this.f22302b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new com.google.android.exoplayer2.extractor.mp4.a(0, 0, 0, 0)));
            this.E.endTracks();
        }
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        while (true) {
            int i10 = this.f22316p;
            if (i10 != 0) {
                if (i10 == 1) {
                    G(gVar);
                } else if (i10 == 2) {
                    H(gVar);
                } else if (I(gVar)) {
                    return 0;
                }
            } else if (!F(gVar)) {
                return -1;
            }
        }
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        int size = this.f22304d.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) this.f22304d.valueAt(i10)).resetFragmentInfo();
        }
        this.f22314n.clear();
        this.f22322v = 0;
        this.f22323w = j11;
        this.f22313m.clear();
        c();
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        return Sniffer.sniffFragmented(gVar);
    }

    public d(int i10) {
        this(i10, null);
    }

    public d(int i10, @Nullable TimestampAdjuster timestampAdjuster) {
        this(i10, timestampAdjuster, null, Collections.emptyList());
    }

    public d(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable i iVar) {
        this(i10, timestampAdjuster, iVar, Collections.emptyList());
    }

    public d(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable i iVar, List<Format> list) {
        this(i10, timestampAdjuster, iVar, list, null);
    }

    public d(int i10, @Nullable TimestampAdjuster timestampAdjuster, @Nullable i iVar, List<Format> list, @Nullable com.google.android.exoplayer2.extractor.h hVar) {
        this.f22301a = i10;
        this.f22310j = timestampAdjuster;
        this.f22302b = iVar;
        this.f22303c = Collections.unmodifiableList(list);
        this.f22315o = hVar;
        this.f22311k = new r2.b();
        this.f22312l = new q(16);
        this.f22305e = new q(NalUnitUtil.f25237a);
        this.f22306f = new q(5);
        this.f22307g = new q();
        byte[] bArr = new byte[16];
        this.f22308h = bArr;
        this.f22309i = new q(bArr);
        this.f22313m = new ArrayDeque();
        this.f22314n = new ArrayDeque();
        this.f22304d = new SparseArray();
        this.f22324x = -9223372036854775807L;
        this.f22323w = -9223372036854775807L;
        this.f22325y = -9223372036854775807L;
        this.E = l2.h.S8;
        this.F = new com.google.android.exoplayer2.extractor.h[0];
        this.G = new com.google.android.exoplayer2.extractor.h[0];
    }
}
