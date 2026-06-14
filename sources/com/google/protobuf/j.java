package com.google.protobuf;

import com.unity3d.services.core.fid.Constants;

/* JADX INFO: loaded from: classes7.dex */
final class j implements a0 {
    private static final o EMPTY_FACTORY = new a();
    private final o messageInfoFactory;

    class a implements o {
        a() {
        }

        @Override // com.google.protobuf.o
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.protobuf.o
        public n messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$ProtoSyntax;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            $SwitchMap$com$google$protobuf$ProtoSyntax = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c implements o {
        private o[] factories;

        c(o... oVarArr) {
            this.factories = oVarArr;
        }

        @Override // com.google.protobuf.o
        public boolean isSupported(Class<?> cls) {
            for (o oVar : this.factories) {
                if (oVar.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.o
        public n messageInfoFor(Class<?> cls) {
            for (o oVar : this.factories) {
                if (oVar.isSupported(cls)) {
                    return oVar.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public j() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(n nVar) {
        return b.$SwitchMap$com$google$protobuf$ProtoSyntax[nVar.getSyntax().ordinal()] != 1;
    }

    private static o getDefaultMessageInfoFactory() {
        return new c(GeneratedMessageInfoFactory.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static o getDescriptorMessageInfoFactory() {
        try {
            return (o) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static <T> z newSchema(Class<T> cls, n nVar) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? allowExtensions(nVar) ? q.newSchema(cls, nVar, u.lite(), i.lite(), SchemaUtil.unknownFieldSetLiteSchema(), f.lite(), m.lite()) : q.newSchema(cls, nVar, u.lite(), i.lite(), SchemaUtil.unknownFieldSetLiteSchema(), null, m.lite()) : allowExtensions(nVar) ? q.newSchema(cls, nVar, u.full(), i.full(), SchemaUtil.unknownFieldSetFullSchema(), f.full(), m.full()) : q.newSchema(cls, nVar, u.full(), i.full(), SchemaUtil.unknownFieldSetFullSchema(), null, m.full());
    }

    @Override // com.google.protobuf.a0
    public <T> z createSchema(Class<T> cls) {
        SchemaUtil.requireGeneratedMessage(cls);
        n nVarMessageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        return nVarMessageInfoFor.isMessageSetWireFormat() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? r.newSchema(SchemaUtil.unknownFieldSetLiteSchema(), f.lite(), nVarMessageInfoFor.getDefaultInstance()) : r.newSchema(SchemaUtil.unknownFieldSetFullSchema(), f.full(), nVarMessageInfoFor.getDefaultInstance()) : newSchema(cls, nVarMessageInfoFor);
    }

    private j(o oVar) {
        this.messageInfoFactory = (o) Internal.checkNotNull(oVar, "messageInfoFactory");
    }
}
