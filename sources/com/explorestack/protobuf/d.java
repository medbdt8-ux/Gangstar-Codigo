package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f14688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f14689b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f14690c;

    static {
        f14690c = (f14688a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f14689b;
    }

    static boolean c() {
        return f14688a || !(f14689b == null || f14690c);
    }
}
