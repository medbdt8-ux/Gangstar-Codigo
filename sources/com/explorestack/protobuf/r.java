package com.explorestack.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class r {
    r() {
    }

    abstract int a(Map.Entry entry);

    abstract Object b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10);

    abstract FieldSet c(Object obj);

    abstract boolean d(MessageLite messageLite);

    abstract void e(Object obj);

    abstract Object f(e1 e1Var, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj2, u1 u1Var);

    abstract void g(e1 e1Var, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    abstract FieldSet getExtensions(Object obj);

    abstract void h(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet);

    abstract void i(Writer writer, Map.Entry entry);
}
