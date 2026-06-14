package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final class DiscardUnknownFieldsParser {

    static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a1 f13959a;

        a(a1 a1Var) {
            this.f13959a = a1Var;
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/explorestack/protobuf/CodedInputStream;Lcom/explorestack/protobuf/ExtensionRegistryLite;)TT; */
        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Message parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            try {
                codedInputStream.a();
                return (Message) this.f13959a.parsePartialFrom(codedInputStream, extensionRegistryLite);
            } finally {
                codedInputStream.f();
            }
        }
    }

    public static final <T extends Message> a1 wrap(a1 a1Var) {
        return new a(a1Var);
    }
}
