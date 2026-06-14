package io.bidmachine.analytics.internal.a;

import kotlin.text.j;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b {
    public static final Float a(Object obj) {
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            return j.toFloatOrNull((String) obj);
        }
        return null;
    }
}
