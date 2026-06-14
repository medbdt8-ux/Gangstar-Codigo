package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u0 f14795a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u0 f14796b = new w0();

    static u0 a() {
        return f14795a;
    }

    static u0 b() {
        return f14796b;
    }

    private static u0 c() {
        try {
            return (u0) v0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
