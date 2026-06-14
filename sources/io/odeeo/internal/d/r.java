package io.odeeo.internal.d;

import java.util.HashSet;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f71232a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f71233b = "goog.exo.core";

    public static synchronized void registerModule(String str) {
        if (f71232a.add(str)) {
            f71233b += ", " + str;
        }
    }

    public static synchronized String registeredModules() {
        return f71233b;
    }
}
