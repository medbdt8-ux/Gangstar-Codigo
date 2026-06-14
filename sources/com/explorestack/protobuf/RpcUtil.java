package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final class RpcUtil {

    public static final class AlreadyCalledException extends RuntimeException {
        private static final long serialVersionUID = 5469741279507848266L;

        public AlreadyCalledException() {
            super("This RpcCallback was already called and cannot be called multiple times.");
        }
    }

    static class a implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f14426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Message f14427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g1 f14428c;

        a(Class cls, Message message, g1 g1Var) {
            this.f14426a = cls;
            this.f14427b = message;
            this.f14428c = g1Var;
        }

        @Override // com.explorestack.protobuf.g1
        public void run(Message message) {
            Message messageB;
            try {
                messageB = (Message) this.f14426a.cast(message);
            } catch (ClassCastException unused) {
                messageB = RpcUtil.b(this.f14427b, message);
            }
            this.f14428c.run(messageB);
        }
    }

    static class b implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14429a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g1 f14430b;

        b(g1 g1Var) {
            this.f14430b = g1Var;
        }

        @Override // com.explorestack.protobuf.g1
        public void run(ParameterType parametertype) {
            synchronized (this) {
                if (this.f14429a) {
                    throw new AlreadyCalledException();
                }
                this.f14429a = true;
            }
            this.f14430b.run(parametertype);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Message b(Message message, Message message2) {
        return message.newBuilderForType().mergeFrom(message2).build();
    }

    public static <Type extends Message> g1 generalizeCallback(g1 g1Var, Class<Type> cls, Type type) {
        return new a(cls, type, g1Var);
    }

    public static <ParameterType> g1 newOneTimeCallback(g1 g1Var) {
        return new b(g1Var);
    }

    public static <Type extends Message> g1 specializeCallback(g1 g1Var) {
        return g1Var;
    }
}
