package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: classes7.dex */
final class a implements g {
    a() {
    }

    private static char a(char c10, char c11) {
        if (HighLevelEncoder.d(c10) && HighLevelEncoder.d(c11)) {
            return (char) (((c10 - '0') * 10) + (c11 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void encode(h hVar) {
        if (HighLevelEncoder.determineConsecutiveDigitCount(hVar.getMessage(), hVar.f30631f) >= 2) {
            hVar.writeCodeword(a(hVar.getMessage().charAt(hVar.f30631f), hVar.getMessage().charAt(hVar.f30631f + 1)));
            hVar.f30631f += 2;
            return;
        }
        char currentChar = hVar.getCurrentChar();
        int iL = HighLevelEncoder.l(hVar.getMessage(), hVar.f30631f, getEncodingMode());
        if (iL == getEncodingMode()) {
            if (!HighLevelEncoder.e(currentChar)) {
                hVar.writeCodeword((char) (currentChar + 1));
                hVar.f30631f++;
                return;
            } else {
                hVar.writeCodeword((char) 235);
                hVar.writeCodeword((char) (currentChar - 127));
                hVar.f30631f++;
                return;
            }
        }
        if (iL == 1) {
            hVar.writeCodeword((char) 230);
            hVar.signalEncoderChange(1);
            return;
        }
        if (iL == 2) {
            hVar.writeCodeword((char) 239);
            hVar.signalEncoderChange(2);
            return;
        }
        if (iL == 3) {
            hVar.writeCodeword((char) 238);
            hVar.signalEncoderChange(3);
            return;
        }
        if (iL == 4) {
            hVar.writeCodeword((char) 240);
            hVar.signalEncoderChange(4);
        } else if (iL == 5) {
            hVar.writeCodeword((char) 231);
            hVar.signalEncoderChange(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iL);
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int getEncodingMode() {
        return 0;
    }
}
