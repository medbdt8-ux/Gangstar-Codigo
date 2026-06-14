package com.google.zxing.pdf417.decoder;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.zxing.FormatException;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
abstract class DecodedBitStreamParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f30740a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f30741b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger[] f30742c;

    private enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f30742c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f30742c;
            if (i10 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(bigIntegerValueOf);
            i10++;
        }
    }

    private static int a(int i10, int[] iArr, int i11, r3.g gVar) throws FormatException {
        int i12;
        int i13;
        boolean z10 = false;
        while (i11 < iArr[0] && !z10) {
            while (true) {
                i12 = iArr[0];
                if (i11 >= i12 || iArr[i11] != 927) {
                    break;
                }
                gVar.appendECI(iArr[i11 + 1]);
                i11 += 2;
            }
            if (i11 >= i12 || iArr[i11] >= 900) {
                z10 = true;
            } else {
                long j10 = 0;
                int i14 = 0;
                while (true) {
                    i13 = i11 + 1;
                    j10 = (j10 * 900) + ((long) iArr[i11]);
                    i14++;
                    if (i14 >= 5 || i13 >= iArr[0] || iArr[i13] >= 900) {
                        break;
                    }
                    i11 = i13;
                }
                if (i14 != 5 || (i10 != 924 && (i13 >= iArr[0] || iArr[i13] >= 900))) {
                    i13 -= i14;
                    while (i13 < iArr[0] && !z10) {
                        int i15 = i13 + 1;
                        int i16 = iArr[i13];
                        if (i16 < 900) {
                            gVar.append((byte) i16);
                            i13 = i15;
                        } else if (i16 == 927) {
                            i13 += 2;
                            gVar.appendECI(iArr[i15]);
                        } else {
                            z10 = true;
                        }
                    }
                } else {
                    for (int i17 = 0; i17 < 6; i17++) {
                        gVar.append((byte) (j10 >> ((5 - i17) * 8)));
                    }
                }
                i11 = i13;
            }
        }
        return i11;
    }

    static r3.b b(int[] iArr, String str) throws FormatException {
        r3.g gVar = new r3.g(iArr.length * 2);
        int iG = g(iArr, 1, gVar);
        u3.a aVar = new u3.a();
        while (iG < iArr[0]) {
            int i10 = iG + 1;
            int i11 = iArr[iG];
            if (i11 != 913) {
                switch (i11) {
                    case TypedValues.Custom.TYPE_INT /* 900 */:
                        iG = g(iArr, i10, gVar);
                        continue;
                    case 901:
                        break;
                    case 902:
                        iG = f(iArr, i10, gVar);
                        continue;
                    default:
                        switch (i11) {
                            case 922:
                            case 923:
                                throw FormatException.getFormatInstance();
                            case 924:
                                break;
                            case 925:
                                iG += 2;
                                continue;
                            case 926:
                                iG += 3;
                                continue;
                            case 927:
                                iG += 2;
                                gVar.appendECI(iArr[i10]);
                                continue;
                            case 928:
                                iG = d(iArr, i10, aVar);
                                continue;
                            default:
                                iG = g(iArr, iG, gVar);
                                continue;
                        }
                        break;
                }
                iG = a(i11, iArr, i10, gVar);
            } else {
                iG += 2;
                gVar.append((char) iArr[i10]);
            }
        }
        if (gVar.isEmpty() && aVar.getFileId() == null) {
            throw FormatException.getFormatInstance();
        }
        r3.b bVar = new r3.b(null, gVar.toString(), null, str);
        bVar.setOther(aVar);
        return bVar;
    }

    private static String c(int[] iArr, int i10) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigIntegerAdd = bigIntegerAdd.add(f30742c[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    static int d(int[] iArr, int i10, u3.a aVar) throws FormatException {
        int i11;
        if (i10 + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i12 = 0;
        while (i12 < 2) {
            iArr2[i12] = iArr[i10];
            i12++;
            i10++;
        }
        String strC = c(iArr2, 2);
        if (strC.isEmpty()) {
            aVar.setSegmentIndex(0);
        } else {
            try {
                aVar.setSegmentIndex(Integer.parseInt(strC));
            } catch (NumberFormatException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        while (i10 < iArr[0] && i10 < iArr.length && (i11 = iArr[i10]) != 922 && i11 != 923) {
            sb2.append(String.format("%03d", Integer.valueOf(i11)));
            i10++;
        }
        if (sb2.length() == 0) {
            throw FormatException.getFormatInstance();
        }
        aVar.setFileId(sb2.toString());
        int i13 = iArr[i10] == 923 ? i10 + 1 : -1;
        while (i10 < iArr[0]) {
            int i14 = iArr[i10];
            if (i14 == 922) {
                i10++;
                aVar.setLastSegment(true);
            } else {
                if (i14 != 923) {
                    throw FormatException.getFormatInstance();
                }
                switch (iArr[i10 + 1]) {
                    case 0:
                        r3.g gVar = new r3.g();
                        i10 = g(iArr, i10 + 2, gVar);
                        aVar.setFileName(gVar.toString());
                        break;
                    case 1:
                        r3.g gVar2 = new r3.g();
                        i10 = f(iArr, i10 + 2, gVar2);
                        try {
                            aVar.setSegmentCount(Integer.parseInt(gVar2.toString()));
                        } catch (NumberFormatException unused2) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 2:
                        r3.g gVar3 = new r3.g();
                        i10 = f(iArr, i10 + 2, gVar3);
                        try {
                            aVar.setTimestamp(Long.parseLong(gVar3.toString()));
                        } catch (NumberFormatException unused3) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 3:
                        r3.g gVar4 = new r3.g();
                        i10 = g(iArr, i10 + 2, gVar4);
                        aVar.setSender(gVar4.toString());
                        break;
                    case 4:
                        r3.g gVar5 = new r3.g();
                        i10 = g(iArr, i10 + 2, gVar5);
                        aVar.setAddressee(gVar5.toString());
                        break;
                    case 5:
                        r3.g gVar6 = new r3.g();
                        i10 = f(iArr, i10 + 2, gVar6);
                        try {
                            aVar.setFileSize(Long.parseLong(gVar6.toString()));
                        } catch (NumberFormatException unused4) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 6:
                        r3.g gVar7 = new r3.g();
                        i10 = f(iArr, i10 + 2, gVar7);
                        try {
                            aVar.setChecksum(Integer.parseInt(gVar7.toString()));
                        } catch (NumberFormatException unused5) {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
        }
        if (i13 != -1) {
            int i15 = i10 - i13;
            if (aVar.isLastSegment()) {
                i15--;
            }
            if (i15 > 0) {
                aVar.setOptionalData(Arrays.copyOfRange(iArr, i13, i15 + i13));
            }
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode e(int[] r16, int[] r17, int r18, r3.g r19, com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode r20) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.e(int[], int[], int, r3.g, com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode):com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0007 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int f(int[] r8, int r9, r3.g r10) {
        /*
            r0 = 15
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            r4 = r8[r1]
            if (r9 >= r4) goto L47
            if (r2 != 0) goto L47
            int r5 = r9 + 1
            r6 = r8[r9]
            r7 = 1
            if (r5 != r4) goto L15
            r2 = r7
        L15:
            r4 = 900(0x384, float:1.261E-42)
            if (r6 >= r4) goto L1f
            r0[r3] = r6
            int r3 = r3 + 1
        L1d:
            r9 = r5
            goto L32
        L1f:
            if (r6 == r4) goto L31
            r4 = 901(0x385, float:1.263E-42)
            if (r6 == r4) goto L31
            r4 = 927(0x39f, float:1.299E-42)
            if (r6 == r4) goto L31
            r4 = 928(0x3a0, float:1.3E-42)
            if (r6 == r4) goto L31
            switch(r6) {
                case 922: goto L31;
                case 923: goto L31;
                case 924: goto L31;
                default: goto L30;
            }
        L30:
            goto L1d
        L31:
            r2 = r7
        L32:
            int r4 = r3 % 15
            if (r4 == 0) goto L3c
            r4 = 902(0x386, float:1.264E-42)
            if (r6 == r4) goto L3c
            if (r2 == 0) goto L7
        L3c:
            if (r3 <= 0) goto L7
            java.lang.String r3 = c(r0, r3)
            r10.append(r3)
            r3 = r1
            goto L7
        L47:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.f(int[], int, r3.g):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003d. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static int g(int[] r11, int r12, r3.g r13) throws com.google.zxing.FormatException {
        /*
            r0 = 0
            r1 = r11[r0]
            int r2 = r1 - r12
            int r2 = r2 * 2
            int[] r2 = new int[r2]
            int r1 = r1 - r12
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA
            r4 = r0
            r5 = r4
        L12:
            r6 = r11[r0]
            if (r12 >= r6) goto L79
            if (r4 != 0) goto L79
            int r6 = r12 + 1
            r7 = r11[r12]
            r8 = 900(0x384, float:1.261E-42)
            if (r7 >= r8) goto L2e
            int r12 = r7 / 30
            r2[r5] = r12
            int r12 = r5 + 1
            int r7 = r7 % 30
            r2[r12] = r7
            int r5 = r5 + 2
        L2c:
            r12 = r6
            goto L12
        L2e:
            r9 = 913(0x391, float:1.28E-42)
            if (r7 == r9) goto L6e
            r9 = 927(0x39f, float:1.299E-42)
            if (r7 == r9) goto L49
            r9 = 928(0x3a0, float:1.3E-42)
            if (r7 == r9) goto L47
            switch(r7) {
                case 900: goto L41;
                case 901: goto L47;
                case 902: goto L47;
                default: goto L3d;
            }
        L3d:
            switch(r7) {
                case 922: goto L47;
                case 923: goto L47;
                case 924: goto L47;
                default: goto L40;
            }
        L40:
            goto L2c
        L41:
            int r12 = r5 + 1
            r2[r5] = r8
            r5 = r12
            goto L2c
        L47:
            r4 = 1
            goto L12
        L49:
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = e(r2, r1, r5, r13, r3)
            int r12 = r12 + 2
            r2 = r11[r6]
            r13.appendECI(r2)
            r2 = r11[r0]
            if (r12 > r2) goto L69
            int r3 = r2 - r12
            int r3 = r3 * 2
            int[] r3 = new int[r3]
            int r2 = r2 - r12
            int r2 = r2 * 2
            int[] r2 = new int[r2]
            r5 = r0
            r10 = r3
            r3 = r1
            r1 = r2
            r2 = r10
            goto L12
        L69:
            com.google.zxing.FormatException r11 = com.google.zxing.FormatException.getFormatInstance()
            throw r11
        L6e:
            r2[r5] = r9
            int r12 = r12 + 2
            r6 = r11[r6]
            r1[r5] = r6
            int r5 = r5 + 1
            goto L12
        L79:
            e(r2, r1, r5, r13, r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.g(int[], int, r3.g):int");
    }
}
