package com.google.zxing.datamatrix.encoder;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.work.WorkInfo;
import com.ironsource.D5;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class MinimalEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f30587a = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', D5.T, '>', '?', '@', '[', '\\', ']', '^', '_'};

    enum Mode {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30595a;

        static {
            int[] iArr = new int[SymbolShapeHint.values().length];
            f30595a = iArr;
            try {
                iArr[SymbolShapeHint.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30595a[SymbolShapeHint.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int[] f30596g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int[] f30597h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int[] f30598i = {5, 10, 16, 33, 32, 49};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f30599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Mode f30600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f30602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f30603e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f30604f;

        /* synthetic */ b(c cVar, Mode mode, int i10, int i11, b bVar, a aVar) {
            this(cVar, mode, i10, i11, bVar);
        }

        static byte[] h(int i10) {
            return new byte[]{(byte) i10};
        }

        static byte[] i(int i10, int i11) {
            return new byte[]{(byte) i10, (byte) i11};
        }

        private static int j(boolean z10, int i10, char c10, int i11) {
            if (c10 == i11) {
                return 27;
            }
            if (z10) {
                if (c10 <= 31) {
                    return c10;
                }
                if (c10 == ' ') {
                    return 3;
                }
                return c10 <= '/' ? c10 - '!' : c10 <= '9' ? c10 - ',' : c10 <= '@' ? c10 - '+' : c10 <= 'Z' ? c10 - '3' : c10 <= '_' ? c10 - 'E' : c10 <= 127 ? c10 - '`' : c10;
            }
            if (c10 != 0) {
                if (i10 == 0 && c10 <= 3) {
                    return c10 - 1;
                }
                if (i10 == 1 && c10 <= 31) {
                    return c10;
                }
                if (c10 == ' ') {
                    return 3;
                }
                if (c10 >= '!' && c10 <= '/') {
                    return c10 - '!';
                }
                if (c10 >= '0' && c10 <= '9') {
                    return c10 - ',';
                }
                if (c10 >= ':' && c10 <= '@') {
                    return c10 - '+';
                }
                if (c10 >= 'A' && c10 <= 'Z') {
                    return c10 - '@';
                }
                if (c10 >= '[' && c10 <= '_') {
                    return c10 - 'E';
                }
                if (c10 != '`') {
                    return (c10 < 'a' || c10 > 'z') ? (c10 < '{' || c10 > 127) ? c10 : c10 - '`' : c10 - 'S';
                }
            }
            return 0;
        }

        static int v(char c10, boolean z10, int i10) {
            if (!(z10 && MinimalEncoder.k(c10)) && (z10 || !MinimalEncoder.m(c10))) {
                return (!(z10 && MinimalEncoder.l(c10, i10)) && (z10 || !MinimalEncoder.n(c10, i10))) ? 2 : 1;
            }
            return 0;
        }

        private static int w(char c10) {
            if (c10 == '\r') {
                return 0;
            }
            if (c10 == '*') {
                return 1;
            }
            if (c10 == '>') {
                return 2;
            }
            if (c10 == ' ') {
                return 3;
            }
            return (c10 < '0' || c10 > '9') ? (c10 < 'A' || c10 > 'Z') ? c10 : c10 - '3' : c10 - ',';
        }

        static void y(byte[] bArr, int i10, int i11, int i12, int i13) {
            int i14 = ((i11 & 255) * 1600) + ((i12 & 255) * 40) + (i13 & 255) + 1;
            bArr[i10] = (byte) (i14 / 256);
            bArr[i10 + 1] = (byte) (i14 % 256);
        }

        int g() {
            int i10 = 0;
            for (b bVar = this; bVar != null && bVar.f30600b == Mode.B256 && i10 <= 250; bVar = bVar.f30603e) {
                i10++;
            }
            return i10;
        }

        byte[] k(boolean z10, int i10) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f30602d; i11++) {
                char cCharAt = this.f30599a.charAt(this.f30601c + i11);
                if ((z10 && HighLevelEncoder.f(cCharAt)) || (!z10 && HighLevelEncoder.h(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) j(z10, 0, cCharAt, i10)));
                } else if (MinimalEncoder.j(cCharAt, i10)) {
                    char c10 = (char) ((cCharAt & 255) + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT);
                    if (!(z10 && HighLevelEncoder.f(c10)) && (z10 || !HighLevelEncoder.h(c10))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iV = v(c10, z10, i10);
                        arrayList.add(Byte.valueOf((byte) iV));
                        arrayList.add(Byte.valueOf((byte) j(z10, iV, c10, i10)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) j(z10, 0, c10, i10)));
                    }
                } else {
                    int iV2 = v(cCharAt, z10, i10);
                    arrayList.add(Byte.valueOf((byte) iV2));
                    arrayList.add(Byte.valueOf((byte) j(z10, iV2, cCharAt, i10)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i12 = 0;
            for (int i13 = 0; i13 < arrayList.size(); i13 += 3) {
                y(bArr, i12, ((Byte) arrayList.get(i13)).byteValue() & 255, ((Byte) arrayList.get(i13 + 1)).byteValue() & 255, ((Byte) arrayList.get(i13 + 2)).byteValue() & 255);
                i12 += 2;
            }
            return bArr;
        }

        int l(int i10) {
            return r(i10) - i10;
        }

        byte[] m() {
            int iOrdinal = this.f30600b.ordinal();
            return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? new byte[0] : h(this.f30599a.charAt(this.f30601c)) : n() : x() : k(false, this.f30599a.getFNC1Character()) : k(true, this.f30599a.getFNC1Character()) : this.f30599a.isECI(this.f30601c) ? i(241, this.f30599a.getECIValue(this.f30601c) + 1) : MinimalEncoder.j(this.f30599a.charAt(this.f30601c), this.f30599a.getFNC1Character()) ? i(235, this.f30599a.charAt(this.f30601c) - 127) : this.f30602d == 2 ? h(((this.f30599a.charAt(this.f30601c) - '0') * 10) + this.f30599a.charAt(this.f30601c + 1) + 82) : this.f30599a.isFNC1(this.f30601c) ? h(232) : h(this.f30599a.charAt(this.f30601c) + 1);
        }

        byte[] n() {
            int iCeil = (int) Math.ceil(((double) this.f30602d) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i10 = this.f30601c;
            int iMin = Math.min((this.f30602d + i10) - 1, this.f30599a.length() - 1);
            for (int i11 = 0; i11 < iCeil; i11 += 3) {
                int[] iArr = new int[4];
                for (int i12 = 0; i12 < 4; i12++) {
                    if (i10 <= iMin) {
                        iArr[i12] = this.f30599a.charAt(i10) & '?';
                        i10++;
                    } else {
                        iArr[i12] = i10 == iMin + 1 ? 31 : 0;
                    }
                }
                int i13 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i11] = (byte) ((i13 >> 16) & 255);
                bArr[i11 + 1] = (byte) ((i13 >> 8) & 255);
                bArr[i11 + 2] = (byte) (i13 & 255);
            }
            return bArr;
        }

        Mode o() {
            if (this.f30600b == Mode.EDF) {
                if (this.f30602d < 4) {
                    return Mode.ASCII;
                }
                int iP = p();
                if (iP > 0 && l(this.f30604f + iP) <= 2 - iP) {
                    return Mode.ASCII;
                }
            }
            Mode mode = this.f30600b;
            if (mode == Mode.C40 || mode == Mode.TEXT || mode == Mode.X12) {
                if (this.f30601c + this.f30602d >= this.f30599a.length() && l(this.f30604f) == 0) {
                    return Mode.ASCII;
                }
                if (p() == 1 && l(this.f30604f + 1) == 0) {
                    return Mode.ASCII;
                }
            }
            return this.f30600b;
        }

        int p() {
            int length = this.f30599a.length();
            int i10 = this.f30601c + this.f30602d;
            int i11 = length - i10;
            if (i11 <= 4 && i10 < length) {
                if (i11 == 1) {
                    return MinimalEncoder.j(this.f30599a.charAt(i10), this.f30599a.getFNC1Character()) ? 0 : 1;
                }
                if (i11 == 2) {
                    if (!MinimalEncoder.j(this.f30599a.charAt(i10), this.f30599a.getFNC1Character())) {
                        int i12 = i10 + 1;
                        if (!MinimalEncoder.j(this.f30599a.charAt(i12), this.f30599a.getFNC1Character())) {
                            return (HighLevelEncoder.d(this.f30599a.charAt(i10)) && HighLevelEncoder.d(this.f30599a.charAt(i12))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i11 == 3) {
                    if (HighLevelEncoder.d(this.f30599a.charAt(i10)) && HighLevelEncoder.d(this.f30599a.charAt(i10 + 1)) && !MinimalEncoder.j(this.f30599a.charAt(i10 + 2), this.f30599a.getFNC1Character())) {
                        return 2;
                    }
                    return (HighLevelEncoder.d(this.f30599a.charAt(i10 + 1)) && HighLevelEncoder.d(this.f30599a.charAt(i10 + 2)) && !MinimalEncoder.j(this.f30599a.charAt(i10), this.f30599a.getFNC1Character())) ? 2 : 0;
                }
                if (HighLevelEncoder.d(this.f30599a.charAt(i10)) && HighLevelEncoder.d(this.f30599a.charAt(i10 + 1)) && HighLevelEncoder.d(this.f30599a.charAt(i10 + 2)) && HighLevelEncoder.d(this.f30599a.charAt(i10 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        byte[] q() {
            /*
                r12 = this;
                com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode r0 = r12.t()
                int r0 = r0.ordinal()
                r1 = 230(0xe6, float:3.22E-43)
                r2 = 239(0xef, float:3.35E-43)
                r3 = 238(0xee, float:3.34E-43)
                r4 = 240(0xf0, float:3.36E-43)
                r5 = 231(0xe7, float:3.24E-43)
                r6 = 5
                r7 = 4
                r8 = 3
                r9 = 2
                r10 = 1
                if (r0 == 0) goto L5f
                if (r0 == r10) goto L24
                if (r0 == r9) goto L24
                if (r0 == r8) goto L24
                if (r0 == r7) goto L6f
                if (r0 == r6) goto L5f
                goto L6f
            L24:
                com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode r0 = r12.f30600b
                com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode r11 = r12.t()
                if (r0 == r11) goto L6f
                com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode r0 = r12.f30600b
                int r0 = r0.ordinal()
                r11 = 254(0xfe, float:3.56E-43)
                if (r0 == 0) goto L5a
                if (r0 == r10) goto L55
                if (r0 == r9) goto L50
                if (r0 == r8) goto L4b
                if (r0 == r7) goto L46
                if (r0 == r6) goto L41
                goto L6f
            L41:
                byte[] r0 = i(r11, r5)
                return r0
            L46:
                byte[] r0 = i(r11, r4)
                return r0
            L4b:
                byte[] r0 = i(r11, r3)
                return r0
            L50:
                byte[] r0 = i(r11, r2)
                return r0
            L55:
                byte[] r0 = i(r11, r1)
                return r0
            L5a:
                byte[] r0 = h(r11)
                return r0
            L5f:
                com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode r0 = r12.f30600b
                int r0 = r0.ordinal()
                if (r0 == r10) goto L87
                if (r0 == r9) goto L82
                if (r0 == r8) goto L7d
                if (r0 == r7) goto L78
                if (r0 == r6) goto L73
            L6f:
                r0 = 0
                byte[] r0 = new byte[r0]
                return r0
            L73:
                byte[] r0 = h(r5)
                return r0
            L78:
                byte[] r0 = h(r4)
                return r0
            L7d:
                byte[] r0 = h(r3)
                return r0
            L82:
                byte[] r0 = h(r2)
                return r0
            L87:
                byte[] r0 = h(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.MinimalEncoder.b.q():byte[]");
        }

        int r(int i10) {
            int i11 = a.f30595a[this.f30599a.g().ordinal()];
            if (i11 == 1) {
                for (int i12 : f30597h) {
                    if (i12 >= i10) {
                        return i12;
                    }
                }
            } else if (i11 == 2) {
                for (int i13 : f30598i) {
                    if (i13 >= i10) {
                        return i13;
                    }
                }
            }
            for (int i14 : f30596g) {
                if (i14 >= i10) {
                    return i14;
                }
            }
            int[] iArr = f30596g;
            return iArr[iArr.length - 1];
        }

        Mode s() {
            return this.f30600b;
        }

        Mode t() {
            b bVar = this.f30603e;
            return bVar == null ? Mode.ASCII : bVar.o();
        }

        Mode u() {
            b bVar = this.f30603e;
            return bVar == null ? Mode.ASCII : bVar.f30600b;
        }

        byte[] x() {
            int i10 = (this.f30602d / 3) * 2;
            byte[] bArr = new byte[i10];
            for (int i11 = 0; i11 < i10; i11 += 2) {
                int i12 = (i11 / 2) * 3;
                y(bArr, i11, w(this.f30599a.charAt(this.f30601c + i12)), w(this.f30599a.charAt(this.f30601c + i12 + 1)), w(this.f30599a.charAt(this.f30601c + i12 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0046 A[PHI: r11
          0x0046: PHI (r11v7 int) = (r11v4 int), (r11v4 int), (r11v4 int), (r11v10 int), (r11v10 int), (r11v18 int) binds: [B:77:0x00c1, B:79:0x00c5, B:81:0x00c9, B:58:0x0090, B:60:0x0094, B:26:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[PHI: r11
          0x0056: PHI (r11v12 int) = (r11v10 int), (r11v10 int), (r11v10 int), (r11v18 int), (r11v18 int), (r11v18 int) binds: [B:64:0x009b, B:66:0x009f, B:67:0x00a1, B:29:0x004c, B:31:0x0050, B:33:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private b(com.google.zxing.datamatrix.encoder.MinimalEncoder.c r7, com.google.zxing.datamatrix.encoder.MinimalEncoder.Mode r8, int r9, int r10, com.google.zxing.datamatrix.encoder.MinimalEncoder.b r11) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.MinimalEncoder.b.<init>(com.google.zxing.datamatrix.encoder.MinimalEncoder$c, com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode, int, int, com.google.zxing.datamatrix.encoder.MinimalEncoder$b):void");
        }
    }

    private static final class c extends r3.h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SymbolShapeHint f30605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f30606d;

        /* synthetic */ c(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11, a aVar) {
            this(str, charset, i10, symbolShapeHint, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int f() {
            return this.f30606d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SymbolShapeHint g() {
            return this.f30605c;
        }

        private c(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11) {
            super(str, charset, i10);
            this.f30605c = symbolShapeHint;
            this.f30606d = i11;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f30607a;

        d(b bVar) {
            int i10;
            c cVar = bVar.f30599a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i11 = 0;
            int iB = ((bVar.f30600b == Mode.C40 || bVar.f30600b == Mode.TEXT || bVar.f30600b == Mode.X12) && bVar.o() != Mode.ASCII) ? b(b.h(254), arrayList) : 0;
            for (b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.f30603e) {
                iB += b(bVar2.m(), arrayList);
                if (bVar2.f30603e == null || bVar2.u() != bVar2.s()) {
                    if (bVar2.s() == Mode.B256) {
                        if (iB <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iB));
                            i10 = iB + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iB % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)));
                            arrayList.add(0, Byte.valueOf((byte) ((iB / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249)));
                            i10 = iB + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i10));
                    }
                    b(bVar2.q(), arrayList);
                    iB = 0;
                }
            }
            if (cVar.f() == 5) {
                b(b.h(236), arrayList);
            } else if (cVar.f() == 6) {
                b(b.h(237), arrayList);
            }
            if (cVar.getFNC1Character() > 0) {
                b(b.h(232), arrayList);
            }
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i12)).intValue(), ((Integer) arrayList3.get(i12)).intValue());
            }
            int iR = bVar.r(arrayList.size());
            if (arrayList.size() < iR) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < iR) {
                arrayList.add(Byte.valueOf((byte) c(arrayList.size() + 1)));
            }
            this.f30607a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.f30607a;
                if (i11 >= bArr.length) {
                    return;
                }
                bArr[i11] = ((Byte) arrayList.get(i11)).byteValue();
                i11++;
            }
        }

        static void a(List list, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                int iByteValue = (((Byte) list.get(i13)).byteValue() & 255) + (((i13 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i13, Byte.valueOf((byte) iByteValue));
            }
        }

        static int b(byte[] bArr, List list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        private static int c(int i10) {
            int i11 = (i10 * 149) % 253;
            int i12 = i11 + 130;
            return i12 <= 254 ? i12 : i11 - 124;
        }

        public byte[] getBytes() {
            return this.f30607a;
        }
    }

    static void e(b[][] bVarArr, b bVar) {
        int i10 = bVar.f30601c + bVar.f30602d;
        if (bVarArr[i10][bVar.o().ordinal()] == null || bVarArr[i10][bVar.o().ordinal()].f30604f > bVar.f30604f) {
            bVarArr[i10][bVar.o().ordinal()] = bVar;
        }
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, null, -1, SymbolShapeHint.FORCE_NONE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void f(c cVar, b[][] bVarArr, int i10, b bVar) {
        if (cVar.isECI(i10)) {
            e(bVarArr, new b(cVar, Mode.ASCII, i10, 1, bVar, null));
            return;
        }
        char cCharAt = cVar.charAt(i10);
        char c10 = 0;
        if (bVar == null || bVar.o() != Mode.EDF) {
            if (HighLevelEncoder.d(cCharAt) && cVar.haveNCharacters(i10, 2) && HighLevelEncoder.d(cVar.charAt(i10 + 1))) {
                e(bVarArr, new b(cVar, Mode.ASCII, i10, 2, bVar, null));
            } else {
                e(bVarArr, new b(cVar, Mode.ASCII, i10, 1, bVar, null));
            }
            Mode[] modeArr = {Mode.C40, Mode.TEXT};
            int i11 = 0;
            while (i11 < 2) {
                Mode mode = modeArr[i11];
                int[] iArr = new int[1];
                if (i(cVar, i10, mode == Mode.C40 ? 1 : c10, iArr) > 0) {
                    e(bVarArr, new b(cVar, mode, i10, iArr[c10], bVar, null));
                }
                i11++;
                c10 = 0;
            }
            if (cVar.haveNCharacters(i10, 3) && HighLevelEncoder.i(cVar.charAt(i10)) && HighLevelEncoder.i(cVar.charAt(i10 + 1)) && HighLevelEncoder.i(cVar.charAt(i10 + 2))) {
                e(bVarArr, new b(cVar, Mode.X12, i10, 3, bVar, null));
            }
            e(bVarArr, new b(cVar, Mode.B256, i10, 1, bVar, null));
        }
        int i12 = 0;
        while (i12 < 3) {
            int i13 = i10 + i12;
            if (!cVar.haveNCharacters(i13, 1) || !HighLevelEncoder.g(cVar.charAt(i13))) {
                break;
            }
            i12++;
            e(bVarArr, new b(cVar, Mode.EDF, i10, i12, bVar, null));
        }
        if (i12 == 3 && cVar.haveNCharacters(i10, 4) && HighLevelEncoder.g(cVar.charAt(i10 + 3))) {
            e(bVarArr, new b(cVar, Mode.EDF, i10, 4, bVar, null));
        }
    }

    static byte[] g(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint, int i11) {
        return h(new c(str, charset, i10, symbolShapeHint, i11, null)).getBytes();
    }

    static d h(c cVar) {
        int length = cVar.length();
        int i10 = 0;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, 6);
        f(cVar, bVarArr, 0, null);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < 6; i12++) {
                b bVar = bVarArr[i11][i12];
                if (bVar != null && i11 < length) {
                    f(cVar, bVarArr, i11, bVar);
                }
            }
            for (int i13 = 0; i13 < 6; i13++) {
                bVarArr[i11 - 1][i13] = null;
            }
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        while (i10 < 6) {
            b bVar2 = bVarArr[length][i10];
            if (bVar2 != null) {
                int i16 = (i10 < 1 || i10 > 3) ? bVar2.f30604f : bVar2.f30604f + 1;
                if (i16 < i15) {
                    i14 = i10;
                    i15 = i16;
                }
            }
            i10++;
        }
        if (i14 >= 0) {
            return new d(bVarArr[length][i14]);
        }
        throw new IllegalStateException("Failed to encode \"" + cVar + "\"");
    }

    static int i(c cVar, int i10, boolean z10, int[] iArr) {
        int i11 = 0;
        for (int i12 = i10; i12 < cVar.length(); i12++) {
            if (cVar.isECI(i12)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = cVar.charAt(i12);
            if ((z10 && HighLevelEncoder.f(cCharAt)) || (!z10 && HighLevelEncoder.h(cCharAt))) {
                i11++;
            } else if (j(cCharAt, cVar.getFNC1Character())) {
                int i13 = cCharAt & 255;
                i11 = (i13 < 128 || (!(z10 && HighLevelEncoder.f((char) (i13 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT))) && (z10 || !HighLevelEncoder.h((char) (i13 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT))))) ? i11 + 4 : i11 + 3;
            } else {
                i11 += 2;
            }
            if (i11 % 3 == 0 || ((i11 - 2) % 3 == 0 && i12 + 1 == cVar.length())) {
                iArr[0] = (i12 - i10) + 1;
                return (int) Math.ceil(((double) i11) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    static boolean j(char c10, int i10) {
        return c10 != i10 && c10 >= 128 && c10 <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(char c10) {
        return c10 <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(char c10, int i10) {
        for (char c11 : f30587a) {
            if (c11 == c10) {
                return true;
            }
        }
        return c10 == i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(char c10) {
        return k(c10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n(char c10, int i10) {
        return l(c10, i10);
    }

    public static String encodeHighLevel(String str, Charset charset, int i10, SymbolShapeHint symbolShapeHint) {
        int i11;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i11 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i11 = 6;
        } else {
            i11 = 0;
        }
        return new String(g(str, charset, i10, symbolShapeHint, i11), StandardCharsets.ISO_8859_1);
    }
}
