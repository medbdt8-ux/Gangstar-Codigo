package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class Code128Writer extends n {

    private enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static final class MinimalEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[][] f30647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Latch[][] f30648b;

        private enum Charset {
            A,
            B,
            C,
            NONE
        }

        private enum Latch {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        private MinimalEncoder() {
        }

        private static void b(Collection collection, int i10, int[] iArr, int[] iArr2, int i11) {
            collection.add(c.f30673a[i10]);
            if (i11 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i10 * iArr2[0]);
        }

        private boolean c(CharSequence charSequence, Charset charset, int i10) {
            int i11;
            char cCharAt = charSequence.charAt(i10);
            int iOrdinal = charset.ordinal();
            if (iOrdinal == 0) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(cCharAt) >= 0;
            }
            if (iOrdinal == 1) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(cCharAt) >= 0;
            }
            if (iOrdinal != 2) {
                return false;
            }
            return cCharAt == 241 || ((i11 = i10 + 1) < charSequence.length() && f(cCharAt) && f(charSequence.charAt(i11)));
        }

        private int d(CharSequence charSequence, Charset charset, int i10) {
            int iD;
            int iD2;
            int i11 = this.f30647a[charset.ordinal()][i10];
            if (i11 > 0) {
                return i11;
            }
            Latch latch = Latch.NONE;
            int i12 = i10 + 1;
            int i13 = 0;
            boolean z10 = i12 >= charSequence.length();
            Charset[] charsetArr = {Charset.A, Charset.B};
            int i14 = Integer.MAX_VALUE;
            while (true) {
                if (i13 > 1) {
                    break;
                }
                if (c(charSequence, charsetArr[i13], i10)) {
                    Latch latchValueOf = Latch.NONE;
                    Charset charset2 = charsetArr[i13];
                    if (charset != charset2) {
                        latchValueOf = Latch.valueOf(charset2.toString());
                        iD2 = 2;
                    } else {
                        iD2 = 1;
                    }
                    if (!z10) {
                        iD2 += d(charSequence, charsetArr[i13], i12);
                    }
                    if (iD2 < i14) {
                        latch = latchValueOf;
                        i14 = iD2;
                    }
                    if (charset == charsetArr[(i13 + 1) % 2]) {
                        Latch latch2 = Latch.SHIFT;
                        int iD3 = z10 ? 2 : 2 + d(charSequence, charset, i12);
                        if (iD3 < i14) {
                            i14 = iD3;
                            latch = latch2;
                        }
                    }
                }
                i13++;
            }
            Charset charset3 = Charset.C;
            if (c(charSequence, charset3, i10)) {
                Latch latch3 = Latch.NONE;
                if (charset != charset3) {
                    latch3 = Latch.C;
                    iD = 2;
                } else {
                    iD = 1;
                }
                int i15 = (charSequence.charAt(i10) != 241 ? 2 : 1) + i10;
                if (i15 < charSequence.length()) {
                    iD += d(charSequence, charset3, i15);
                }
                if (iD < i14) {
                    latch = latch3;
                    i14 = iD;
                }
            }
            if (i14 != Integer.MAX_VALUE) {
                this.f30647a[charset.ordinal()][i10] = i14;
                this.f30648b[charset.ordinal()][i10] = latch;
                return i14;
            }
            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) charSequence.charAt(i10)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean[] e(String str) {
            this.f30647a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.f30648b = (Latch[][]) Array.newInstance((Class<?>) Latch.class, 4, str.length());
            Charset charset = Charset.NONE;
            d(str, charset, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i10 = 0;
            while (i10 < length) {
                Latch latch = this.f30648b[charset.ordinal()][i10];
                int iOrdinal = latch.ordinal();
                int iCharAt = 101;
                if (iOrdinal == 0) {
                    charset = Charset.A;
                    b(arrayList, i10 == 0 ? 103 : 101, iArr, iArr2, i10);
                } else if (iOrdinal == 1) {
                    charset = Charset.B;
                    b(arrayList, i10 == 0 ? 104 : 100, iArr, iArr2, i10);
                } else if (iOrdinal == 2) {
                    charset = Charset.C;
                    b(arrayList, i10 == 0 ? 105 : 99, iArr, iArr2, i10);
                } else if (iOrdinal == 3) {
                    b(arrayList, 98, iArr, iArr2, i10);
                }
                if (charset != Charset.C) {
                    switch (str.charAt(i10)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            if ((charset != Charset.A || latch == Latch.SHIFT) && (charset != Charset.B || latch != Latch.SHIFT)) {
                                iCharAt = 100;
                            }
                            break;
                        default:
                            iCharAt = str.charAt(i10) - ' ';
                            break;
                    }
                    if (((charset == Charset.A && latch != Latch.SHIFT) || (charset == Charset.B && latch == Latch.SHIFT)) && iCharAt < 0) {
                        iCharAt += 96;
                    }
                    b(arrayList, iCharAt, iArr, iArr2, i10);
                } else if (str.charAt(i10) == 241) {
                    b(arrayList, 102, iArr, iArr2, i10);
                } else {
                    b(arrayList, Integer.parseInt(str.substring(i10, i10 + 2)), iArr, iArr2, i10);
                    int i11 = i10 + 1;
                    if (i11 < length) {
                        i10 = i11;
                    }
                }
                i10++;
            }
            this.f30647a = null;
            this.f30648b = null;
            return Code128Writer.i(arrayList, iArr[0]);
        }

        private static boolean f(char c10) {
            return c10 >= '0' && c10 <= '9';
        }
    }

    private static int e(String str, Map map) {
        String string;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.FORCE_CODE_SET;
            if (map.containsKey(encodeHintType)) {
                string = map.get(encodeHintType).toString();
                string.hashCode();
                switch (string) {
                    case "A":
                        break;
                    case "B":
                        break;
                    case "C":
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported code set hint: " + string);
                }
            }
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) cCharAt));
                    }
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:195)
                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                Method dump skipped, instruction units count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Writer.e(java.lang.String, java.util.Map):int");
        }

        private static int f(CharSequence charSequence, int i10, int i11) {
            CType cTypeH;
            CType cTypeH2;
            char cCharAt;
            CType cTypeH3 = h(charSequence, i10);
            CType cType = CType.ONE_DIGIT;
            if (cTypeH3 == cType) {
                return i11 == 101 ? 101 : 100;
            }
            CType cType2 = CType.UNCODABLE;
            if (cTypeH3 == cType2) {
                return (i10 >= charSequence.length() || ((cCharAt = charSequence.charAt(i10)) >= ' ' && (i11 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
            }
            if (i11 == 101 && cTypeH3 == CType.FNC_1) {
                return 101;
            }
            if (i11 == 99) {
                return 99;
            }
            if (i11 != 100) {
                if (cTypeH3 == CType.FNC_1) {
                    cTypeH3 = h(charSequence, i10 + 1);
                }
                return cTypeH3 == CType.TWO_DIGITS ? 99 : 100;
            }
            CType cType3 = CType.FNC_1;
            if (cTypeH3 == cType3 || (cTypeH = h(charSequence, i10 + 2)) == cType2 || cTypeH == cType) {
                return 100;
            }
            if (cTypeH == cType3) {
                return h(charSequence, i10 + 3) == CType.TWO_DIGITS ? 99 : 100;
            }
            int i12 = i10 + 4;
            while (true) {
                cTypeH2 = h(charSequence, i12);
                if (cTypeH2 != CType.TWO_DIGITS) {
                    break;
                }
                i12 += 2;
            }
            return cTypeH2 == CType.ONE_DIGIT ? 100 : 99;
        }

        private static boolean[] g(String str, int i10) {
            int length = str.length();
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 1;
            while (i11 < length) {
                int iF = i10 == -1 ? f(str, i11, i13) : i10;
                int iCharAt = 100;
                if (iF == i13) {
                    switch (str.charAt(i11)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            if (i13 == 101) {
                                iCharAt = 101;
                            }
                            break;
                        default:
                            if (i13 == 100) {
                                iCharAt = str.charAt(i11) - ' ';
                            } else if (i13 == 101) {
                                char cCharAt = str.charAt(i11);
                                iCharAt = cCharAt - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt + '@';
                                }
                            } else {
                                int i15 = i11 + 1;
                                if (i15 == length) {
                                    throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                                }
                                iCharAt = Integer.parseInt(str.substring(i11, i11 + 2));
                                i11 = i15;
                            }
                            break;
                    }
                    i11++;
                } else {
                    iCharAt = i13 == 0 ? iF != 100 ? iF != 101 ? 105 : 103 : 104 : iF;
                    i13 = iF;
                }
                arrayList.add(c.f30673a[iCharAt]);
                i12 += iCharAt * i14;
                if (i11 != 0) {
                    i14++;
                }
            }
            return i(arrayList, i12);
        }

        private static CType h(CharSequence charSequence, int i10) {
            int length = charSequence.length();
            if (i10 >= length) {
                return CType.UNCODABLE;
            }
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt == 241) {
                return CType.FNC_1;
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return CType.UNCODABLE;
            }
            int i11 = i10 + 1;
            if (i11 >= length) {
                return CType.ONE_DIGIT;
            }
            char cCharAt2 = charSequence.charAt(i11);
            return (cCharAt2 < '0' || cCharAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
        }

        static boolean[] i(Collection collection, int i10) {
            int i11 = i10 % 103;
            if (i11 < 0) {
                throw new IllegalArgumentException("Unable to compute a valid input checksum");
            }
            int[][] iArr = c.f30673a;
            collection.add(iArr[i11]);
            collection.add(iArr[106]);
            Iterator it = collection.iterator();
            int iA = 0;
            int i12 = 0;
            while (it.hasNext()) {
                for (int i13 : (int[]) it.next()) {
                    i12 += i13;
                }
            }
            boolean[] zArr = new boolean[i12];
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                iA += n.a(zArr, iA, (int[]) it2.next(), true);
            }
            return zArr;
        }

        @Override // com.google.zxing.oned.n
        protected Collection c() {
            return Collections.singleton(BarcodeFormat.CODE_128);
        }

        @Override // com.google.zxing.oned.n
        public boolean[] encode(String str) {
            return encode(str, null);
        }

        @Override // com.google.zxing.oned.n
        public boolean[] encode(String str, Map<EncodeHintType, ?> map) {
            int iE = e(str, map);
            if (map != null) {
                EncodeHintType encodeHintType = EncodeHintType.CODE128_COMPACT;
                if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                    return new MinimalEncoder().e(str);
                }
            }
            return g(str, iE);
        }
    }
