package com.google.common.io;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
abstract class i {
    static void a(Buffer buffer) {
        buffer.clear();
    }

    static void b(Buffer buffer) {
        buffer.flip();
    }

    static void c(Buffer buffer, int i10) {
        buffer.limit(i10);
    }

    static void d(Buffer buffer, int i10) {
        buffer.position(i10);
    }
}
