package com.explorestack.protobuf;

import com.unity3d.services.core.fid.Constants;

/* JADX INFO: loaded from: classes4.dex */
final class g0 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f14706b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f14707a;

    static class a implements m0 {
        a() {
        }

        @Override // com.explorestack.protobuf.m0
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.explorestack.protobuf.m0
        public l0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    private static class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private m0[] f14708a;

        b(m0... m0VarArr) {
            this.f14708a = m0VarArr;
        }

        @Override // com.explorestack.protobuf.m0
        public boolean isSupported(Class<?> cls) {
            for (m0 m0Var : this.f14708a) {
                if (m0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.explorestack.protobuf.m0
        public l0 messageInfoFor(Class<?> cls) {
            for (m0 m0Var : this.f14708a) {
                if (m0Var.isSupported(cls)) {
                    return m0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public g0() {
        this(a());
    }

    private static m0 a() {
        return new b(GeneratedMessageInfoFactory.getInstance(), b());
    }

    private static m0 b() {
        try {
            int i10 = DescriptorMessageInfoFactory.f13670d;
            return (m0) DescriptorMessageInfoFactory.class.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            return f14706b;
        }
    }

    private static boolean c(l0 l0Var) {
        return l0Var.getSyntax() == ProtoSyntax.PROTO2;
    }

    private static h1 d(Class cls, l0 l0Var) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? c(l0Var) ? p0.G(cls, l0Var, x0.b(), e0.b(), SchemaUtil.unknownFieldSetLiteSchema(), u.b(), k0.b()) : p0.G(cls, l0Var, x0.b(), e0.b(), SchemaUtil.unknownFieldSetLiteSchema(), null, k0.b()) : c(l0Var) ? p0.G(cls, l0Var, x0.a(), e0.a(), SchemaUtil.proto2UnknownFieldSetSchema(), u.a(), k0.a()) : p0.G(cls, l0Var, x0.a(), e0.a(), SchemaUtil.proto3UnknownFieldSetSchema(), null, k0.a());
    }

    @Override // com.explorestack.protobuf.i1
    public <T> h1 createSchema(Class<T> cls) {
        SchemaUtil.requireGeneratedMessage(cls);
        l0 l0VarMessageInfoFor = this.f14707a.messageInfoFor(cls);
        return l0VarMessageInfoFor.isMessageSetWireFormat() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? q0.c(SchemaUtil.unknownFieldSetLiteSchema(), u.b(), l0VarMessageInfoFor.getDefaultInstance()) : q0.c(SchemaUtil.proto2UnknownFieldSetSchema(), u.a(), l0VarMessageInfoFor.getDefaultInstance()) : d(cls, l0VarMessageInfoFor);
    }

    private g0(m0 m0Var) {
        this.f14707a = (m0) Internal.b(m0Var, "messageInfoFactory");
    }
}
