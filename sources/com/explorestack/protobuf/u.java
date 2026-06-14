package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f14792a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r f14793b = c();

    static r a() {
        r rVar = f14793b;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static r b() {
        return f14792a;
    }

    private static r c() {
        try {
            int i10 = s.f14789b;
            return (r) s.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
