package com.explorestack.protobuf;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface d0 extends d1 {
    void add(ByteString byteString);

    void add(byte[] bArr);

    boolean addAllByteArray(Collection<byte[]> collection);

    boolean addAllByteString(Collection<? extends ByteString> collection);

    List<byte[]> asByteArrayList();

    @Override // com.explorestack.protobuf.d1
    /* synthetic */ List asByteStringList();

    byte[] getByteArray(int i10);

    ByteString getByteString(int i10);

    Object getRaw(int i10);

    List<?> getUnderlyingElements();

    d0 getUnmodifiableView();

    void mergeFrom(d0 d0Var);

    void set(int i10, ByteString byteString);

    void set(int i10, byte[] bArr);
}
