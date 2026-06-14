package com.singular.sdk.internal.utils;

import android.net.Uri;

/* JADX INFO: loaded from: classes8.dex */
public class UriUtils {
    private UriUtils() {
    }

    public static boolean isValid(Uri uri) {
        return uri != null && uri.isHierarchical() && uri.isAbsolute();
    }
}
