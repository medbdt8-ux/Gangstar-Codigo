package com.google.common.base;

/* JADX INFO: loaded from: classes6.dex */
abstract class CommonPattern {
    CommonPattern() {
    }

    public static CommonPattern compile(String str) {
        return h.a(str);
    }

    public static boolean isPcreLike() {
        return h.g();
    }

    public abstract int flags();

    public abstract b matcher(CharSequence charSequence);

    public abstract String pattern();

    public abstract String toString();
}
