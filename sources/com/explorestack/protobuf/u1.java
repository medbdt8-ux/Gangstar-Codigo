package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
abstract class u1 {
    u1() {
    }

    abstract void a(Object obj, int i10, int i11);

    abstract void b(Object obj, int i10, long j10);

    abstract void c(Object obj, int i10, Object obj2);

    abstract void d(Object obj, int i10, ByteString byteString);

    abstract void e(Object obj, int i10, long j10);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final void l(Object obj, e1 e1Var) {
        while (e1Var.getFieldNumber() != Integer.MAX_VALUE && m(obj, e1Var)) {
        }
    }

    final boolean m(Object obj, e1 e1Var) throws InvalidProtocolBufferException {
        int tag = e1Var.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            e(obj, tagFieldNumber, e1Var.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            b(obj, tagFieldNumber, e1Var.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            d(obj, tagFieldNumber, e1Var.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            a(obj, tagFieldNumber, e1Var.readFixed32());
            return true;
        }
        Object objN = n();
        int iA = WireFormat.a(tagFieldNumber, 4);
        l(objN, e1Var);
        if (iA != e1Var.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        c(obj, tagFieldNumber, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(e1 e1Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, Writer writer);

    abstract void t(Object obj, Writer writer);
}
