package com.explorestack.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class UnsafeByteOperations {
    public static ByteString unsafeWrap(byte[] bArr) {
        return ByteString.wrap(bArr);
    }

    public static void unsafeWriteTo(ByteString byteString, j jVar) throws IOException {
        byteString.writeTo(jVar);
    }

    public static ByteString unsafeWrap(byte[] bArr, int i10, int i11) {
        return ByteString.wrap(bArr, i10, i11);
    }

    public static ByteString unsafeWrap(ByteBuffer byteBuffer) {
        return ByteString.wrap(byteBuffer);
    }
}
