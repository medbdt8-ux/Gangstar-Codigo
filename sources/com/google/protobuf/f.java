package com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class f {
    private static final d LITE_SCHEMA = new e();
    private static final d FULL_SCHEMA = loadSchemaForFullRuntime();

    f() {
    }

    static d full() {
        d dVar = FULL_SCHEMA;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static d lite() {
        return LITE_SCHEMA;
    }

    private static d loadSchemaForFullRuntime() {
        try {
            return (d) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
