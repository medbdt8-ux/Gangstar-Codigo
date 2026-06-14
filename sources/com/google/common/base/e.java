package com.google.common.base;

import j$.time.Duration;

/* JADX INFO: loaded from: classes6.dex */
abstract class e {
    static long a(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }
}
