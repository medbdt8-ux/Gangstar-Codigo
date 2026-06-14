package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Extension extends q {

    protected enum ExtensionType {
        IMMUTABLE,
        MUTABLE,
        PROTO1
    }

    public enum MessageType {
        PROTO1,
        PROTO2
    }

    @Override // com.explorestack.protobuf.q
    final boolean a() {
        return false;
    }

    protected abstract Object b(Object obj);

    protected abstract ExtensionType c();

    protected abstract Object d(Object obj);

    protected abstract Object e(Object obj);

    protected abstract Object f(Object obj);

    public abstract Descriptors.FieldDescriptor getDescriptor();

    @Override // com.explorestack.protobuf.q
    public abstract Message getMessageDefaultInstance();

    public MessageType getMessageType() {
        return MessageType.PROTO2;
    }
}
