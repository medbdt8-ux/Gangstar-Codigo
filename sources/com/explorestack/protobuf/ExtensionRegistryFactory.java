package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f14020a = c();

    private static final ExtensionRegistryLite a(String str) {
        Class cls = f14020a;
        if (cls == null) {
            return null;
        }
        try {
            return (ExtensionRegistryLite) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean b(ExtensionRegistryLite extensionRegistryLite) {
        Class cls = f14020a;
        return cls != null && cls.isAssignableFrom(extensionRegistryLite.getClass());
    }

    static Class c() {
        try {
            ExtensionRegistry extensionRegistry = ExtensionRegistry.f14010j;
            return ExtensionRegistry.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static ExtensionRegistryLite create() {
        ExtensionRegistryLite extensionRegistryLiteA = a("newInstance");
        return extensionRegistryLiteA != null ? extensionRegistryLiteA : new ExtensionRegistryLite();
    }

    public static ExtensionRegistryLite createEmpty() {
        ExtensionRegistryLite extensionRegistryLiteA = a("getEmptyRegistry");
        return extensionRegistryLiteA != null ? extensionRegistryLiteA : ExtensionRegistryLite.f14024e;
    }
}
