package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes7.dex */
class c implements g {
    c() {
    }

    private int a(h hVar, StringBuilder sb2, StringBuilder sb3, int i10) {
        int length = sb2.length();
        sb2.delete(length - i10, length);
        hVar.f30631f--;
        int iB = b(hVar.getCurrentChar(), sb3);
        hVar.resetSymbolInfo();
        return iB;
    }

    private static String d(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    static void f(h hVar, StringBuilder sb2) {
        hVar.writeCodewords(d(sb2));
        sb2.delete(0, 3);
    }

    int b(char c10, StringBuilder sb2) {
        if (c10 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
            return 1;
        }
        if (c10 >= 'A' && c10 <= 'Z') {
            sb2.append((char) (c10 - '3'));
            return 1;
        }
        if (c10 < ' ') {
            sb2.append((char) 0);
            sb2.append(c10);
            return 2;
        }
        if (c10 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '!'));
            return 2;
        }
        if (c10 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '+'));
            return 2;
        }
        if (c10 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - 'E'));
            return 2;
        }
        if (c10 > 127) {
            sb2.append("\u0001\u001e");
            return b((char) (c10 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c10 - '`'));
        return 2;
    }

    void c(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = hVar.f30631f;
        int length = 0;
        int iB = 0;
        while (hVar.hasMoreCharacters()) {
            char currentChar = hVar.getCurrentChar();
            hVar.f30631f++;
            iB = b(currentChar, sb2);
            if (sb2.length() % 3 == 0) {
                i10 = hVar.f30631f;
                length = sb2.length();
            }
        }
        if (length != sb2.length()) {
            int codewordCount = hVar.getCodewordCount() + ((sb2.length() / 3) * 2) + 1;
            hVar.updateSymbolInfo(codewordCount);
            int dataCapacity = hVar.getSymbolInfo().getDataCapacity() - codewordCount;
            int length2 = sb2.length() % 3;
            if ((length2 == 2 && dataCapacity != 2) || (length2 == 1 && (iB > 3 || dataCapacity != 1))) {
                sb2.setLength(length);
                hVar.f30631f = i10;
            }
        }
        if (sb2.length() > 0) {
            hVar.writeCodeword((char) 230);
        }
        e(hVar, sb2);
    }

    void e(h hVar, StringBuilder sb2) {
        int length = (sb2.length() / 3) * 2;
        int length2 = sb2.length() % 3;
        int codewordCount = hVar.getCodewordCount() + length;
        hVar.updateSymbolInfo(codewordCount);
        int dataCapacity = hVar.getSymbolInfo().getDataCapacity() - codewordCount;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                f(hVar, sb2);
            }
            if (hVar.hasMoreCharacters()) {
                hVar.writeCodeword((char) 254);
            }
        } else if (dataCapacity == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                f(hVar, sb2);
            }
            if (hVar.hasMoreCharacters()) {
                hVar.writeCodeword((char) 254);
            }
            hVar.f30631f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                f(hVar, sb2);
            }
            if (dataCapacity > 0 || hVar.hasMoreCharacters()) {
                hVar.writeCodeword((char) 254);
            }
        }
        hVar.signalEncoderChange(0);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void encode(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!hVar.hasMoreCharacters()) {
                break;
            }
            char currentChar = hVar.getCurrentChar();
            hVar.f30631f++;
            int iB = b(currentChar, sb2);
            int codewordCount = hVar.getCodewordCount() + ((sb2.length() / 3) * 2);
            hVar.updateSymbolInfo(codewordCount);
            int dataCapacity = hVar.getSymbolInfo().getDataCapacity() - codewordCount;
            if (!hVar.hasMoreCharacters()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && dataCapacity != 2) {
                    iB = a(hVar, sb2, sb3, iB);
                }
                while (sb2.length() % 3 == 1 && (iB > 3 || dataCapacity != 1)) {
                    iB = a(hVar, sb2, sb3, iB);
                }
            } else if (sb2.length() % 3 == 0 && HighLevelEncoder.l(hVar.getMessage(), hVar.f30631f, getEncodingMode()) != getEncodingMode()) {
                hVar.signalEncoderChange(0);
                break;
            }
        }
        e(hVar, sb2);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int getEncodingMode() {
        return 1;
    }
}
