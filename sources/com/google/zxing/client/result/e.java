package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends a {
    @Override // com.google.zxing.client.result.ResultParser
    public m parse(com.google.zxing.f fVar) {
        String text = fVar.getText();
        if (!text.startsWith("MEBKM:")) {
            return null;
        }
        String strN = a.n("TITLE:", text, true);
        String[] strArrM = a.m("URL:", text);
        if (strArrM == null) {
            return null;
        }
        String str = strArrM[0];
        if (n.m(str)) {
            return new m(str, strN);
        }
        return null;
    }
}
