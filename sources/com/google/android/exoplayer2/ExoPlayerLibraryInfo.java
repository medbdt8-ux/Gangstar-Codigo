package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class ExoPlayerLibraryInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f21085a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f21086b = "goog.exo.core";

    public static synchronized void registerModule(String str) {
        if (f21085a.add(str)) {
            f21086b += ", " + str;
        }
    }

    public static synchronized String registeredModules() {
        return f21086b;
    }
}
