package com.google.common.primitives;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f28060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f28061b;

    private d(String str, int i10) {
        this.f28060a = str;
        this.f28061b = i10;
    }

    static d a(String str) {
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        char cCharAt = str.charAt(0);
        int i10 = 16;
        if (str.startsWith("0x") || str.startsWith("0X")) {
            str = str.substring(2);
        } else if (cCharAt == '#') {
            str = str.substring(1);
        } else if (cCharAt != '0' || str.length() <= 1) {
            i10 = 10;
        } else {
            str = str.substring(1);
            i10 = 8;
        }
        return new d(str, i10);
    }
}
