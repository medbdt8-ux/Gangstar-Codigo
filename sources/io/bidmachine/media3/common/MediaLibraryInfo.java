package io.bidmachine.media3.common;

import java.util.HashSet;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaLibraryInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f57502a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f57503b = "media3.common";

    public static synchronized void registerModule(String str) {
        if (f57502a.add(str)) {
            f57503b += ", " + str;
        }
    }

    public static synchronized String registeredModules() {
        return f57503b;
    }
}
