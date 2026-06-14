package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import kotlin.e;

/* JADX INFO: loaded from: classes5.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return e.f77732g.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
