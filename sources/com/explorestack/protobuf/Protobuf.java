package com.explorestack.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class Protobuf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Protobuf f14406c = new Protobuf();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f14408b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f14407a = new g0();

    private Protobuf() {
    }

    public static Protobuf getInstance() {
        return f14406c;
    }

    public <T> void makeImmutable(T t10) {
        schemaFor(t10).makeImmutable(t10);
    }

    public <T> void mergeFrom(T t10, e1 e1Var) throws IOException {
        mergeFrom(t10, e1Var, ExtensionRegistryLite.getEmptyRegistry());
    }

    public h1 registerSchema(Class<?> cls, h1 h1Var) {
        Internal.b(cls, "messageType");
        Internal.b(h1Var, "schema");
        return (h1) this.f14408b.putIfAbsent(cls, h1Var);
    }

    public h1 registerSchemaOverride(Class<?> cls, h1 h1Var) {
        Internal.b(cls, "messageType");
        Internal.b(h1Var, "schema");
        return (h1) this.f14408b.put(cls, h1Var);
    }

    public <T> h1 schemaFor(Class<T> cls) {
        Internal.b(cls, "messageType");
        h1 h1Var = (h1) this.f14408b.get(cls);
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1VarCreateSchema = this.f14407a.createSchema(cls);
        h1 h1VarRegisterSchema = registerSchema(cls, h1VarCreateSchema);
        return h1VarRegisterSchema != null ? h1VarRegisterSchema : h1VarCreateSchema;
    }

    public <T> void writeTo(T t10, Writer writer) throws IOException {
        schemaFor(t10).writeTo(t10, writer);
    }

    public <T> void mergeFrom(T t10, e1 e1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        schemaFor(t10).mergeFrom(t10, e1Var, extensionRegistryLite);
    }

    public <T> h1 schemaFor(T t10) {
        return schemaFor((Class) t10.getClass());
    }
}
