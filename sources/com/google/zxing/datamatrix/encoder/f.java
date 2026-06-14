package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes7.dex */
final class f implements g {
    f() {
    }

    private static void a(char c10, StringBuilder sb2) {
        if (c10 >= ' ' && c10 <= '?') {
            sb2.append(c10);
        } else if (c10 < '@' || c10 > '^') {
            HighLevelEncoder.c(c10);
        } else {
            sb2.append((char) (c10 - '@'));
        }
    }

    private static String b(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c10 = (char) ((iCharAt >> 16) & 255);
        char c11 = (char) ((iCharAt >> 8) & 255);
        char c12 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        if (length >= 2) {
            sb2.append(c11);
        }
        if (length >= 3) {
            sb2.append(c12);
        }
        return sb2.toString();
    }

    private static void c(h hVar, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z10 = true;
            if (length == 1) {
                hVar.updateSymbolInfo();
                int dataCapacity = hVar.getSymbolInfo().getDataCapacity() - hVar.getCodewordCount();
                int remainingCharacters = hVar.getRemainingCharacters();
                if (remainingCharacters > dataCapacity) {
                    hVar.updateSymbolInfo(hVar.getCodewordCount() + 1);
                    dataCapacity = hVar.getSymbolInfo().getDataCapacity() - hVar.getCodewordCount();
                }
                if (remainingCharacters <= dataCapacity && dataCapacity <= 2) {
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i10 = length - 1;
            String strB = b(charSequence);
            if (hVar.hasMoreCharacters() || i10 > 2) {
                z10 = false;
            }
            if (i10 <= 2) {
                hVar.updateSymbolInfo(hVar.getCodewordCount() + i10);
                if (hVar.getSymbolInfo().getDataCapacity() - hVar.getCodewordCount() >= 3) {
                    hVar.updateSymbolInfo(hVar.getCodewordCount() + strB.length());
                    z10 = false;
                }
            }
            if (z10) {
                hVar.resetSymbolInfo();
                hVar.f30631f -= i10;
            } else {
                hVar.writeCodewords(strB);
            }
        } finally {
            hVar.signalEncoderChange(0);
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void encode(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!hVar.hasMoreCharacters()) {
                break;
            }
            a(hVar.getCurrentChar(), sb2);
            hVar.f30631f++;
            if (sb2.length() >= 4) {
                hVar.writeCodewords(b(sb2));
                sb2.delete(0, 4);
                if (HighLevelEncoder.l(hVar.getMessage(), hVar.f30631f, getEncodingMode()) != getEncodingMode()) {
                    hVar.signalEncoderChange(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        c(hVar, sb2);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int getEncodingMode() {
        return 4;
    }
}
