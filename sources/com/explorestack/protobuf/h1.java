package com.explorestack.protobuf;

import com.explorestack.protobuf.g;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
interface h1 {
    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, e1 e1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void mergeFrom(Object obj, Object obj2);

    void mergeFrom(Object obj, byte[] bArr, int i10, int i11, g.a aVar) throws IOException;

    Object newInstance();

    void writeTo(Object obj, Writer writer) throws IOException;
}
