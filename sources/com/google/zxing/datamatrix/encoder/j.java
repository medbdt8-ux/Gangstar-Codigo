package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes7.dex */
final class j extends c {
    j() {
    }

    @Override // com.google.zxing.datamatrix.encoder.c
    int b(char c10, StringBuilder sb2) {
        if (c10 == '\r') {
            sb2.append((char) 0);
        } else if (c10 == ' ') {
            sb2.append((char) 3);
        } else if (c10 == '*') {
            sb2.append((char) 1);
        } else if (c10 == '>') {
            sb2.append((char) 2);
        } else if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
        } else if (c10 < 'A' || c10 > 'Z') {
            HighLevelEncoder.c(c10);
        } else {
            sb2.append((char) (c10 - '3'));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.c
    void e(h hVar, StringBuilder sb2) {
        hVar.updateSymbolInfo();
        int dataCapacity = hVar.getSymbolInfo().getDataCapacity() - hVar.getCodewordCount();
        hVar.f30631f -= sb2.length();
        if (hVar.getRemainingCharacters() > 1 || dataCapacity > 1 || hVar.getRemainingCharacters() != dataCapacity) {
            hVar.writeCodeword((char) 254);
        }
        if (hVar.getNewEncoding() < 0) {
            hVar.signalEncoderChange(0);
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.c, com.google.zxing.datamatrix.encoder.g
    public void encode(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!hVar.hasMoreCharacters()) {
                break;
            }
            char currentChar = hVar.getCurrentChar();
            hVar.f30631f++;
            b(currentChar, sb2);
            if (sb2.length() % 3 == 0) {
                c.f(hVar, sb2);
                if (HighLevelEncoder.l(hVar.getMessage(), hVar.f30631f, getEncodingMode()) != getEncodingMode()) {
                    hVar.signalEncoderChange(0);
                    break;
                }
            }
        }
        e(hVar, sb2);
    }

    @Override // com.google.zxing.datamatrix.encoder.c, com.google.zxing.datamatrix.encoder.g
    public int getEncodingMode() {
        return 3;
    }
}
