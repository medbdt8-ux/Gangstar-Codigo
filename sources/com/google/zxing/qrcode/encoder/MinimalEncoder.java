package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r3.e;

/* JADX INFO: loaded from: classes7.dex */
final class MinimalEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f30853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ErrorCorrectionLevel f30854d;

    private enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30859a;

        static {
            int[] iArr = new int[Mode.values().length];
            f30859a = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30859a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30859a[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30859a[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30859a[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Mode f30860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f30863d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f30864e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f30865f;

        /* synthetic */ b(MinimalEncoder minimalEncoder, Mode mode, int i10, int i11, int i12, b bVar, Version version, a aVar) {
            this(mode, i10, i11, i12, bVar, version);
        }

        private b(Mode mode, int i10, int i11, int i12, b bVar, Version version) {
            this.f30860a = mode;
            this.f30861b = i10;
            Mode mode2 = Mode.BYTE;
            int i13 = (mode == mode2 || bVar == null) ? i11 : bVar.f30862c;
            this.f30862c = i13;
            this.f30863d = i12;
            this.f30864e = bVar;
            boolean z10 = false;
            int characterCountBits = bVar != null ? bVar.f30865f : 0;
            if ((mode == mode2 && bVar == null && i13 != 0) || (bVar != null && i13 != bVar.f30862c)) {
                z10 = true;
            }
            characterCountBits = (bVar == null || mode != bVar.f30860a || z10) ? characterCountBits + mode.getCharacterCountBits(version) + 4 : characterCountBits;
            int i14 = a.f30859a[mode.ordinal()];
            if (i14 == 1) {
                characterCountBits += 13;
            } else if (i14 == 2) {
                characterCountBits += i12 == 1 ? 6 : 11;
            } else if (i14 == 3) {
                characterCountBits += i12 != 1 ? i12 == 2 ? 7 : 10 : 4;
            } else if (i14 == 4) {
                characterCountBits += MinimalEncoder.this.f30853c.encode(MinimalEncoder.this.f30851a.substring(i10, i12 + i10), i11).length * 8;
                if (z10) {
                    characterCountBits += 12;
                }
            }
            this.f30865f = characterCountBits;
        }
    }

    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f30867a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Version f30868b;

        final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Mode f30870a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f30871b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f30872c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f30873d;

            a(Mode mode, int i10, int i11, int i12) {
                this.f30870a = mode;
                this.f30871b = i10;
                this.f30872c = i11;
                this.f30873d = i12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d(r3.a aVar) {
                aVar.appendBits(this.f30870a.getBits(), 4);
                if (this.f30873d > 0) {
                    aVar.appendBits(e(), this.f30870a.getCharacterCountBits(c.this.f30868b));
                }
                if (this.f30870a == Mode.ECI) {
                    aVar.appendBits(MinimalEncoder.this.f30853c.getECIValue(this.f30872c), 8);
                } else if (this.f30873d > 0) {
                    String str = MinimalEncoder.this.f30851a;
                    int i10 = this.f30871b;
                    Encoder.c(str.substring(i10, this.f30873d + i10), this.f30870a, aVar, MinimalEncoder.this.f30853c.getCharset(this.f30872c));
                }
            }

            private int e() {
                if (this.f30870a != Mode.BYTE) {
                    return this.f30873d;
                }
                e eVar = MinimalEncoder.this.f30853c;
                String str = MinimalEncoder.this.f30851a;
                int i10 = this.f30871b;
                return eVar.encode(str.substring(i10, this.f30873d + i10), this.f30872c).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int f(Version version) {
                int iE;
                int i10;
                int characterCountBits = this.f30870a.getCharacterCountBits(version);
                int i11 = characterCountBits + 4;
                int i12 = a.f30859a[this.f30870a.ordinal()];
                if (i12 != 1) {
                    int i13 = 0;
                    if (i12 == 2) {
                        int i14 = this.f30873d;
                        i10 = i11 + ((i14 / 2) * 11);
                        if (i14 % 2 == 1) {
                            i13 = 6;
                        }
                    } else if (i12 == 3) {
                        int i15 = this.f30873d;
                        i10 = i11 + ((i15 / 3) * 10);
                        int i16 = i15 % 3;
                        if (i16 == 1) {
                            i13 = 4;
                        } else if (i16 == 2) {
                            i13 = 7;
                        }
                    } else {
                        if (i12 != 4) {
                            return i12 != 5 ? i11 : characterCountBits + 12;
                        }
                        iE = e() * 8;
                    }
                    return i10 + i13;
                }
                iE = this.f30873d * 13;
                return i11 + iE;
            }

            private String g(String str) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (str.charAt(i10) < ' ' || str.charAt(i10) > '~') {
                        sb2.append('.');
                    } else {
                        sb2.append(str.charAt(i10));
                    }
                }
                return sb2.toString();
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f30870a);
                sb2.append('(');
                if (this.f30870a == Mode.ECI) {
                    sb2.append(MinimalEncoder.this.f30853c.getCharset(this.f30872c).displayName());
                } else {
                    String str = MinimalEncoder.this.f30851a;
                    int i10 = this.f30871b;
                    sb2.append(g(str.substring(i10, this.f30873d + i10)));
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        c(Version version, b bVar) {
            int i10;
            int i11;
            int i12 = 0;
            boolean z10 = false;
            while (true) {
                i10 = 1;
                if (bVar == null) {
                    break;
                }
                int i13 = i12 + bVar.f30863d;
                b bVar2 = bVar.f30864e;
                boolean z11 = (bVar.f30860a == Mode.BYTE && bVar2 == null && bVar.f30862c != 0) || !(bVar2 == null || bVar.f30862c == bVar2.f30862c);
                z10 = z11 ? true : z10;
                if (bVar2 == null || bVar2.f30860a != bVar.f30860a || z11) {
                    this.f30867a.add(0, new a(bVar.f30860a, bVar.f30861b, bVar.f30862c, i13));
                    i13 = 0;
                }
                if (z11) {
                    this.f30867a.add(0, new a(Mode.ECI, bVar.f30861b, bVar.f30862c, 0));
                }
                bVar = bVar2;
                i12 = i13;
            }
            if (MinimalEncoder.this.f30852b) {
                a aVar = (a) this.f30867a.get(0);
                if (aVar != null) {
                    Mode mode = aVar.f30870a;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && z10) {
                        this.f30867a.add(0, new a(mode2, 0, 0, 0));
                    }
                }
                this.f30867a.add(((a) this.f30867a.get(0)).f30870a == Mode.ECI ? 1 : 0, new a(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int versionNumber = version.getVersionNumber();
            int iOrdinal = MinimalEncoder.m(version).ordinal();
            if (iOrdinal == 0) {
                i11 = 9;
            } else if (iOrdinal != 1) {
                i10 = 27;
                i11 = 40;
            } else {
                i10 = 10;
                i11 = 26;
            }
            int iD = d(version);
            while (versionNumber < i11 && !Encoder.u(iD, Version.getVersionForNumber(versionNumber), MinimalEncoder.this.f30854d)) {
                versionNumber++;
            }
            while (versionNumber > i10 && Encoder.u(iD, Version.getVersionForNumber(versionNumber - 1), MinimalEncoder.this.f30854d)) {
                versionNumber--;
            }
            this.f30868b = Version.getVersionForNumber(versionNumber);
        }

        private int d(Version version) {
            Iterator it = this.f30867a.iterator();
            int iF = 0;
            while (it.hasNext()) {
                iF += ((a) it.next()).f(version);
            }
            return iF;
        }

        void b(r3.a aVar) {
            Iterator it = this.f30867a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).d(aVar);
            }
        }

        int c() {
            return d(this.f30868b);
        }

        Version e() {
            return this.f30868b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f30867a) {
                if (aVar != null) {
                    sb2.append(",");
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

    MinimalEncoder(String str, Charset charset, boolean z10, ErrorCorrectionLevel errorCorrectionLevel) {
        this.f30851a = str;
        this.f30852b = z10;
        this.f30853c = new e(str, charset, -1);
        this.f30854d = errorCorrectionLevel;
    }

    static c i(String str, Version version, Charset charset, boolean z10, ErrorCorrectionLevel errorCorrectionLevel) {
        return new MinimalEncoder(str, charset, z10, errorCorrectionLevel).h(version);
    }

    static int k(Mode mode) {
        int i10;
        if (mode == null || (i10 = a.f30859a[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    static Version l(VersionSize versionSize) {
        int iOrdinal = versionSize.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? Version.getVersionForNumber(40) : Version.getVersionForNumber(26) : Version.getVersionForNumber(9);
    }

    static VersionSize m(Version version) {
        return version.getVersionNumber() <= 9 ? VersionSize.SMALL : version.getVersionNumber() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    static boolean n(char c10) {
        return Encoder.o(c10) != -1;
    }

    static boolean o(char c10) {
        return Encoder.r(String.valueOf(c10));
    }

    static boolean p(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    void e(b[][][] bVarArr, int i10, b bVar) {
        b[] bVarArr2 = bVarArr[i10 + bVar.f30863d][bVar.f30862c];
        int iK = k(bVar.f30860a);
        b bVar2 = bVarArr2[iK];
        if (bVar2 == null || bVar2.f30865f > bVar.f30865f) {
            bVarArr2[iK] = bVar;
        }
    }

    void f(Version version, b[][][] bVarArr, int i10, b bVar) {
        int i11;
        int length = this.f30853c.length();
        int priorityEncoderIndex = this.f30853c.getPriorityEncoderIndex();
        if (priorityEncoderIndex < 0 || !this.f30853c.canEncode(this.f30851a.charAt(i10), priorityEncoderIndex)) {
            priorityEncoderIndex = 0;
        } else {
            length = priorityEncoderIndex + 1;
        }
        int i12 = length;
        for (int i13 = priorityEncoderIndex; i13 < i12; i13++) {
            if (this.f30853c.canEncode(this.f30851a.charAt(i10), i13)) {
                e(bVarArr, i10, new b(this, Mode.BYTE, i10, i13, 1, bVar, version, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (g(mode, this.f30851a.charAt(i10))) {
            e(bVarArr, i10, new b(this, mode, i10, 0, 1, bVar, version, null));
        }
        int length2 = this.f30851a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        if (g(mode2, this.f30851a.charAt(i10))) {
            int i14 = i10 + 1;
            e(bVarArr, i10, new b(this, mode2, i10, 0, (i14 >= length2 || !g(mode2, this.f30851a.charAt(i14))) ? 1 : 2, bVar, version, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (g(mode3, this.f30851a.charAt(i10))) {
            int i15 = i10 + 1;
            if (i15 >= length2 || !g(mode3, this.f30851a.charAt(i15))) {
                i11 = 1;
            } else {
                int i16 = i10 + 2;
                i11 = (i16 >= length2 || !g(mode3, this.f30851a.charAt(i16))) ? 2 : 3;
            }
            e(bVarArr, i10, new b(this, mode3, i10, 0, i11, bVar, version, null));
        }
    }

    boolean g(Mode mode, char c10) {
        int i10 = a.f30859a[mode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 == 4 : p(c10) : n(c10) : o(c10);
    }

    c h(Version version) throws WriterException {
        if (version != null) {
            c cVarJ = j(version);
            if (Encoder.u(cVarJ.c(), l(m(cVarJ.e())), this.f30854d)) {
                return cVarJ;
            }
            throw new WriterException("Data too big for version" + version);
        }
        Version[] versionArr = {l(VersionSize.SMALL), l(VersionSize.MEDIUM), l(VersionSize.LARGE)};
        c[] cVarArr = {j(versionArr[0]), j(versionArr[1]), j(versionArr[2])};
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 3; i12++) {
            int iC = cVarArr[i12].c();
            if (Encoder.u(iC, versionArr[i12], this.f30854d) && iC < i10) {
                i11 = i12;
                i10 = iC;
            }
        }
        if (i11 >= 0) {
            return cVarArr[i11];
        }
        throw new WriterException("Data too big for any version");
    }

    c j(Version version) throws WriterException {
        int length = this.f30851a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.f30853c.length(), 4);
        f(version, bVarArr, 0, null);
        for (int i10 = 1; i10 <= length; i10++) {
            for (int i11 = 0; i11 < this.f30853c.length(); i11++) {
                for (int i12 = 0; i12 < 4; i12++) {
                    b bVar = bVarArr[i10][i11][i12];
                    if (bVar != null && i10 < length) {
                        f(version, bVarArr, i10, bVar);
                    }
                }
            }
        }
        int i13 = -1;
        int i14 = Integer.MAX_VALUE;
        int i15 = -1;
        for (int i16 = 0; i16 < this.f30853c.length(); i16++) {
            for (int i17 = 0; i17 < 4; i17++) {
                b bVar2 = bVarArr[length][i16][i17];
                if (bVar2 != null && bVar2.f30865f < i14) {
                    i14 = bVar2.f30865f;
                    i13 = i16;
                    i15 = i17;
                }
            }
        }
        if (i13 >= 0) {
            return new c(version, bVarArr[length][i13][i15]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.f30851a + "\"");
    }
}
