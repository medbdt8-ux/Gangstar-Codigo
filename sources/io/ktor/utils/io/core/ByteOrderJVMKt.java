package io.ktor.utils.io.core;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteOrderJVMKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteOrder a(java.nio.ByteOrder byteOrder) {
        return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? ByteOrder.f70062c : ByteOrder.f70063e;
    }
}
