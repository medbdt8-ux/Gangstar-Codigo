package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h0 f14716a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0 f14717b = new j0();

    static h0 a() {
        return f14716a;
    }

    static h0 b() {
        return f14717b;
    }

    private static h0 c() {
        try {
            return (h0) i0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
