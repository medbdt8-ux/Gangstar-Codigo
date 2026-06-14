package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class HighLevelEncoder {
    private static int a(float[] fArr, int[] iArr, int i10, byte[] bArr) {
        for (int i11 = 0; i11 < 6; i11++) {
            int iCeil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = iCeil;
            if (i10 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = iCeil;
            }
            if (i10 == iCeil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    private static int b(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 += bArr[i11];
        }
        return i10;
    }

    static void c(char c10) {
        String hexString = Integer.toHexString(c10);
        throw new IllegalArgumentException("Illegal character: " + c10 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    static boolean d(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static int determineConsecutiveDigitCount(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = i10;
        while (i11 < length && d(charSequence.charAt(i11))) {
            i11++;
        }
        return i11 - i10;
    }

    static boolean e(char c10) {
        return c10 >= 128 && c10 <= 255;
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, SymbolShapeHint.FORCE_NONE, null, null, false);
    }

    static boolean f(char c10) {
        return c10 == ' ' || (c10 >= '0' && c10 <= '9') || (c10 >= 'A' && c10 <= 'Z');
    }

    static boolean g(char c10) {
        return c10 >= ' ' && c10 <= '^';
    }

    static boolean h(char c10) {
        return c10 == ' ' || (c10 >= '0' && c10 <= '9') || (c10 >= 'a' && c10 <= 'z');
    }

    static boolean i(char c10) {
        return k(c10) || c10 == ' ' || (c10 >= '0' && c10 <= '9') || (c10 >= 'A' && c10 <= 'Z');
    }

    private static boolean j(char c10) {
        return false;
    }

    private static boolean k(char c10) {
        return c10 == '\r' || c10 == '*' || c10 == '>';
    }

    static int l(CharSequence charSequence, int i10, int i11) {
        int iM = m(charSequence, i10, i11);
        if (i11 == 3 && iM == 3) {
            int iMin = Math.min(i10 + 3, charSequence.length());
            while (i10 < iMin) {
                if (!i(charSequence.charAt(i10))) {
                    return 0;
                }
                i10++;
            }
        } else if (i11 == 4 && iM == 4) {
            int iMin2 = Math.min(i10 + 4, charSequence.length());
            while (i10 < iMin2) {
                if (!g(charSequence.charAt(i10))) {
                    return 0;
                }
                i10++;
            }
        }
        return iM;
    }

    static int m(CharSequence charSequence, int i10, int i11) {
        float[] fArr;
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 >= charSequence.length()) {
            return i11;
        }
        float f10 = 2.0f;
        int i16 = 5;
        int i17 = 2;
        int i18 = 4;
        int i19 = 3;
        if (i11 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i11] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i20 = 0;
        while (true) {
            int i21 = i10 + i20;
            if (i21 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iA = a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iB = b(bArr);
                if (iArr[0] == iA) {
                    return 0;
                }
                if (iB == 1) {
                    if (bArr[i16] > 0) {
                        return i16;
                    }
                    if (bArr[i18] > 0) {
                        return i18;
                    }
                    if (bArr[i17] > 0) {
                        return i17;
                    }
                    if (bArr[i19] > 0) {
                        return i19;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i21);
            i20++;
            if (d(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (e(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f10;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (f(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (h(cCharAt)) {
                fArr[i17] = fArr[i17] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[i17] = fArr[i17] + 2.6666667f;
            } else {
                fArr[i17] = fArr[i17] + 1.3333334f;
            }
            if (i(cCharAt)) {
                fArr[i19] = fArr[i19] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[i19] = fArr[i19] + 4.3333335f;
            } else {
                fArr[i19] = fArr[i19] + 3.3333333f;
            }
            if (g(cCharAt)) {
                fArr[i18] = fArr[i18] + 0.75f;
            } else if (e(cCharAt)) {
                fArr[i18] = fArr[i18] + 4.25f;
            } else {
                fArr[i18] = fArr[i18] + 3.25f;
            }
            if (j(cCharAt)) {
                i12 = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                i12 = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i20 >= i18) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                a(fArr, iArr, Integer.MAX_VALUE, bArr);
                if (iArr[0] < o(iArr[i12], iArr[1], iArr[i17], iArr[i19], iArr[i18])) {
                    return 0;
                }
                int i22 = iArr[i12];
                if (i22 < iArr[0] || i22 + 1 < n(iArr[1], iArr[2], iArr[3], iArr[i18])) {
                    return 5;
                }
                if (iArr[i18] + 1 < o(iArr[5], iArr[1], iArr[2], iArr[3], iArr[0])) {
                    return i18;
                }
                if (iArr[2] + 1 < o(iArr[5], iArr[1], iArr[i18], iArr[3], iArr[0])) {
                    return 2;
                }
                if (iArr[3] + 1 < o(iArr[5], iArr[1], iArr[4], iArr[2], iArr[0])) {
                    return 3;
                }
                i13 = 4;
                i15 = 2;
                if (iArr[1] + 1 < n(iArr[0], iArr[5], iArr[4], iArr[2])) {
                    int i23 = iArr[1];
                    int i24 = iArr[3];
                    if (i23 < i24) {
                        return 1;
                    }
                    if (i23 == i24) {
                        for (int i25 = i10 + i20 + 1; i25 < charSequence.length(); i25++) {
                            char cCharAt2 = charSequence.charAt(i25);
                            if (k(cCharAt2)) {
                                return 3;
                            }
                            if (!i(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                    i14 = 3;
                } else {
                    i14 = 3;
                }
                i16 = 5;
            } else {
                i16 = i12;
                i13 = i18;
                i14 = i19;
                i15 = i17;
            }
            i18 = i13;
            i17 = i15;
            i19 = i14;
            f10 = 2.0f;
        }
    }

    private static int n(int i10, int i11, int i12, int i13) {
        return Math.min(i10, Math.min(i11, Math.min(i12, i13)));
    }

    private static int o(int i10, int i11, int i12, int i13, int i14) {
        return Math.min(n(i10, i11, i12, i13), i14);
    }

    private static char p(int i10) {
        int i11 = (i10 * 149) % 253;
        int i12 = i11 + 130;
        if (i12 > 254) {
            i12 = i11 - 124;
        }
        return (char) i12;
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, com.google.zxing.c cVar, com.google.zxing.c cVar2) {
        return encodeHighLevel(str, symbolShapeHint, cVar, cVar2, false);
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, com.google.zxing.c cVar, com.google.zxing.c cVar2, boolean z10) {
        c cVar3 = new c();
        int newEncoding = 0;
        g[] gVarArr = {new a(), cVar3, new i(), new j(), new f(), new b()};
        h hVar = new h(str);
        hVar.setSymbolShape(symbolShapeHint);
        hVar.setSizeConstraints(cVar, cVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.writeCodeword((char) 236);
            hVar.setSkipAtEnd(2);
            hVar.f30631f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.writeCodeword((char) 237);
            hVar.setSkipAtEnd(2);
            hVar.f30631f += 7;
        }
        if (z10) {
            cVar3.c(hVar);
            newEncoding = hVar.getNewEncoding();
            hVar.resetEncoderSignal();
        }
        while (hVar.hasMoreCharacters()) {
            gVarArr[newEncoding].encode(hVar);
            if (hVar.getNewEncoding() >= 0) {
                newEncoding = hVar.getNewEncoding();
                hVar.resetEncoderSignal();
            }
        }
        int codewordCount = hVar.getCodewordCount();
        hVar.updateSymbolInfo();
        int dataCapacity = hVar.getSymbolInfo().getDataCapacity();
        if (codewordCount < dataCapacity && newEncoding != 0 && newEncoding != 5 && newEncoding != 4) {
            hVar.writeCodeword((char) 254);
        }
        StringBuilder codewords = hVar.getCodewords();
        if (codewords.length() < dataCapacity) {
            codewords.append((char) 129);
        }
        while (codewords.length() < dataCapacity) {
            codewords.append(p(codewords.length() + 1));
        }
        return hVar.getCodewords().toString();
    }
}
