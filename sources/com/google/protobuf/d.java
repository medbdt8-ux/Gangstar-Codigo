package com.google.protobuf;

import com.google.protobuf.FieldSet;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
abstract class d {
    d() {
    }

    abstract int extensionNumber(Map.Entry<?, ?> entry);

    abstract Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10);

    abstract FieldSet<FieldSet.FieldDescriptorLite<Object>> getExtensions(Object obj);

    abstract FieldSet<FieldSet.FieldDescriptorLite<Object>> getMutableExtensions(Object obj);

    abstract boolean hasExtensions(MessageLite messageLite);

    abstract void makeImmutable(Object obj);

    abstract <UT, UB> UB parseExtension(Object obj, y yVar, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<FieldSet.FieldDescriptorLite<Object>> fieldSet, UB ub2, d0 d0Var) throws IOException;

    abstract void parseLengthPrefixedMessageSetItem(y yVar, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<FieldSet.FieldDescriptorLite<Object>> fieldSet) throws IOException;

    abstract void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<FieldSet.FieldDescriptorLite<Object>> fieldSet) throws IOException;

    abstract void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException;

    abstract void setExtensions(Object obj, FieldSet<FieldSet.FieldDescriptorLite<Object>> fieldSet);
}
