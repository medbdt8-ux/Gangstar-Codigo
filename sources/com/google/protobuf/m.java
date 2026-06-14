package com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class m {
    private static final k FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final k LITE_SCHEMA = new l();

    m() {
    }

    static k full() {
        return FULL_SCHEMA;
    }

    static k lite() {
        return LITE_SCHEMA;
    }

    private static k loadSchemaForFullRuntime() {
        try {
            return (k) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
