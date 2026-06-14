package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
final class Protobuf {
    private static final Protobuf INSTANCE = new Protobuf();
    private final ConcurrentMap<Class<?>, z> schemaCache = new ConcurrentHashMap();
    private final a0 schemaFactory = new j();

    private Protobuf() {
    }

    public static Protobuf getInstance() {
        return INSTANCE;
    }

    int getTotalSchemaSize() {
        int schemaSize = 0;
        for (z zVar : this.schemaCache.values()) {
            if (zVar instanceof q) {
                schemaSize += ((q) zVar).getSchemaSize();
            }
        }
        return schemaSize;
    }

    <T> boolean isInitialized(T t10) {
        return schemaFor(t10).isInitialized(t10);
    }

    public <T> void makeImmutable(T t10) {
        schemaFor(t10).makeImmutable(t10);
    }

    public <T> void mergeFrom(T t10, y yVar) throws IOException {
        mergeFrom(t10, yVar, ExtensionRegistryLite.getEmptyRegistry());
    }

    public z registerSchema(Class<?> cls, z zVar) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(zVar, "schema");
        return this.schemaCache.putIfAbsent(cls, zVar);
    }

    public z registerSchemaOverride(Class<?> cls, z zVar) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(zVar, "schema");
        return this.schemaCache.put(cls, zVar);
    }

    public <T> z schemaFor(Class<T> cls) {
        Internal.checkNotNull(cls, "messageType");
        z zVar = this.schemaCache.get(cls);
        if (zVar != null) {
            return zVar;
        }
        z zVarCreateSchema = this.schemaFactory.createSchema(cls);
        z zVarRegisterSchema = registerSchema(cls, zVarCreateSchema);
        return zVarRegisterSchema != null ? zVarRegisterSchema : zVarCreateSchema;
    }

    public <T> void writeTo(T t10, Writer writer) throws IOException {
        schemaFor(t10).writeTo(t10, writer);
    }

    public <T> void mergeFrom(T t10, y yVar, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        schemaFor(t10).mergeFrom(t10, yVar, extensionRegistryLite);
    }

    public <T> z schemaFor(T t10) {
        return schemaFor((Class) t10.getClass());
    }
}
