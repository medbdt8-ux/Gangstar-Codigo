package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
class GeneratedMessageInfoFactory implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final GeneratedMessageInfoFactory f14202a = new GeneratedMessageInfoFactory();

    private GeneratedMessageInfoFactory() {
    }

    public static GeneratedMessageInfoFactory getInstance() {
        return f14202a;
    }

    @Override // com.explorestack.protobuf.m0
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // com.explorestack.protobuf.m0
    public l0 messageInfoFor(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (l0) GeneratedMessageLite.i(cls.asSubclass(GeneratedMessageLite.class)).d();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }
}
