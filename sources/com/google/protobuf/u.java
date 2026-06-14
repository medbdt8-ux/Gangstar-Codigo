package com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class u {
    private static final s FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final s LITE_SCHEMA = new t();

    u() {
    }

    static s full() {
        return FULL_SCHEMA;
    }

    static s lite() {
        return LITE_SCHEMA;
    }

    private static s loadSchemaForFullRuntime() {
        try {
            return (s) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
