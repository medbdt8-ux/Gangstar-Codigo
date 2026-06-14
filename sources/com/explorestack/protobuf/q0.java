package com.explorestack.protobuf;

import com.explorestack.protobuf.FieldSet;
import com.explorestack.protobuf.GeneratedMessageLite;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.b0;
import com.explorestack.protobuf.g;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class q0 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageLite f14784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u1 f14785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f14787d;

    private q0(u1 u1Var, r rVar, MessageLite messageLite) {
        this.f14785b = u1Var;
        this.f14786c = rVar.d(messageLite);
        this.f14787d = rVar;
        this.f14784a = messageLite;
    }

    private int a(u1 u1Var, Object obj) {
        return u1Var.i(u1Var.g(obj));
    }

    private void b(u1 u1Var, r rVar, Object obj, e1 e1Var, ExtensionRegistryLite extensionRegistryLite) {
        Object objF = u1Var.f(obj);
        FieldSet fieldSetC = rVar.c(obj);
        while (e1Var.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!d(e1Var, extensionRegistryLite, rVar, fieldSetC, u1Var, objF)) {
                    return;
                }
            } finally {
                u1Var.o(obj, objF);
            }
        }
    }

    static q0 c(u1 u1Var, r rVar, MessageLite messageLite) {
        return new q0(u1Var, rVar, messageLite);
    }

    private boolean d(e1 e1Var, ExtensionRegistryLite extensionRegistryLite, r rVar, FieldSet fieldSet, u1 u1Var, Object obj) throws IOException {
        int tag = e1Var.getTag();
        if (tag != WireFormat.f14517a) {
            if (WireFormat.getTagWireType(tag) != 2) {
                return e1Var.skipField();
            }
            Object objB = rVar.b(extensionRegistryLite, this.f14784a, WireFormat.getTagFieldNumber(tag));
            if (objB == null) {
                return u1Var.m(obj, e1Var);
            }
            rVar.g(e1Var, objB, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objB2 = null;
        int uInt32 = 0;
        ByteString bytes = null;
        while (e1Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = e1Var.getTag();
            if (tag2 == WireFormat.f14519c) {
                uInt32 = e1Var.readUInt32();
                objB2 = rVar.b(extensionRegistryLite, this.f14784a, uInt32);
            } else if (tag2 == WireFormat.f14520d) {
                if (objB2 != null) {
                    rVar.g(e1Var, objB2, extensionRegistryLite, fieldSet);
                } else {
                    bytes = e1Var.readBytes();
                }
            } else if (!e1Var.skipField()) {
                break;
            }
        }
        if (e1Var.getTag() != WireFormat.f14518b) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (bytes != null) {
            if (objB2 != null) {
                rVar.h(bytes, objB2, extensionRegistryLite, fieldSet);
            } else {
                u1Var.d(obj, uInt32, bytes);
            }
        }
        return true;
    }

    private void e(u1 u1Var, Object obj, Writer writer) {
        u1Var.s(u1Var.g(obj), writer);
    }

    @Override // com.explorestack.protobuf.h1
    public boolean equals(Object obj, Object obj2) {
        if (!this.f14785b.g(obj).equals(this.f14785b.g(obj2))) {
            return false;
        }
        if (this.f14786c) {
            return this.f14787d.getExtensions(obj).equals(this.f14787d.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.explorestack.protobuf.h1
    public int getSerializedSize(Object obj) {
        int iA = a(this.f14785b, obj);
        return this.f14786c ? iA + this.f14787d.getExtensions(obj).getMessageSetSerializedSize() : iA;
    }

    @Override // com.explorestack.protobuf.h1
    public int hashCode(Object obj) {
        int iHashCode = this.f14785b.g(obj).hashCode();
        return this.f14786c ? (iHashCode * 53) + this.f14787d.getExtensions(obj).hashCode() : iHashCode;
    }

    @Override // com.explorestack.protobuf.h1
    public final boolean isInitialized(Object obj) {
        return this.f14787d.getExtensions(obj).isInitialized();
    }

    @Override // com.explorestack.protobuf.h1
    public void makeImmutable(Object obj) {
        this.f14785b.j(obj);
        this.f14787d.e(obj);
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, Object obj2) {
        SchemaUtil.H(this.f14785b, obj, obj2);
        if (this.f14786c) {
            SchemaUtil.F(this.f14787d, obj, obj2);
        }
    }

    @Override // com.explorestack.protobuf.h1
    public Object newInstance() {
        return this.f14784a.newBuilderForType().buildPartial();
    }

    @Override // com.explorestack.protobuf.h1
    public void writeTo(Object obj, Writer writer) throws IOException {
        for (Map.Entry entry : this.f14787d.getExtensions(obj)) {
            FieldSet.b bVar = (FieldSet.b) entry.getKey();
            if (bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof b0.b) {
                writer.writeMessageSetItem(bVar.getNumber(), ((b0.b) entry).getField().toByteString());
            } else {
                writer.writeMessageSetItem(bVar.getNumber(), entry.getValue());
            }
        }
        e(this.f14785b, obj, writer);
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, byte[] bArr, int i10, int i11, g.a aVar) throws IOException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        if (generatedMessageLite.f14204a == UnknownFieldSetLite.getDefaultInstance()) {
            generatedMessageLite.f14204a = UnknownFieldSetLite.f();
        }
        ((GeneratedMessageLite.b) obj).l();
        if (i10 < i11) {
            g.G(bArr, i10, aVar);
            throw null;
        }
        if (i10 != i11) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.explorestack.protobuf.h1
    public void mergeFrom(Object obj, e1 e1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        b(this.f14785b, this.f14787d, obj, e1Var, extensionRegistryLite);
    }
}
