package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes7.dex */
abstract class a extends ResultParser {
    a() {
    }

    static String[] m(String str, String str2) {
        return ResultParser.f(str, str2, ';', true);
    }

    static String n(String str, String str2, boolean z10) {
        return ResultParser.g(str, str2, ';', z10);
    }
}
