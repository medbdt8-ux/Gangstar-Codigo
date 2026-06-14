package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f30493f = Pattern.compile("^[^:]+@([0-9a-zA-Z]+[0-9a-zA-Z\\-]+[0-9a-zA-Z]+\\.)+[a-zA-Z]{2,}$");

    static boolean o(String str) {
        return str != null && f30493f.matcher(str).matches();
    }

    @Override // com.google.zxing.client.result.ResultParser
    public f parse(com.google.zxing.f fVar) {
        String[] strArrM;
        String strC = ResultParser.c(fVar);
        if (!strC.startsWith("MATMSG:") || (strArrM = a.m("TO:", strC)) == null) {
            return null;
        }
        for (String str : strArrM) {
            if (!o(str)) {
                return null;
            }
        }
        return new f(strArrM, null, null, a.n("SUB:", strC, false), a.n("BODY:", strC, false));
    }
}
