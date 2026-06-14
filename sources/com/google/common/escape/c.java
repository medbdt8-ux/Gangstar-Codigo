package com.google.common.escape;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f27451a = new a();

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    }

    static char[] a() {
        char[] cArr = (char[]) f27451a.get();
        Objects.requireNonNull(cArr);
        return cArr;
    }
}
